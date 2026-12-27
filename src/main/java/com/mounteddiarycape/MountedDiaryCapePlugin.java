package com.mounteddiarycape;

import com.google.inject.Provides;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import net.runelite.api.Client;
import net.runelite.api.MenuAction;
import net.runelite.api.MenuEntry;
import net.runelite.api.events.BeforeRender;
import net.runelite.api.events.MenuOpened;
import net.runelite.api.events.MenuOptionClicked;
import net.runelite.api.events.ScriptPostFired;
import net.runelite.api.events.ScriptPreFired;
import net.runelite.api.events.WidgetClosed;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.widgets.Widget;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.events.ProfileChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.JagexColors;
import net.runelite.client.util.ColorUtil;
import net.runelite.client.util.Text;

@PluginDescriptor(
	name = "Mounted Diary Cape Teleport Helper",
	description = "Rename and disable teleports in the achievement diary cape menu",
	tags = {"poh", "house", "achievement", "diary", "cape", "teleport", "rename", "names", "disable"}
)
public class MountedDiaryCapePlugin extends Plugin
{
	// Client scripts that build the teleport menus. These have no constants in the RuneLite API.
	private static final int SCRIPT_MENU_CREATE_ENTRY = 218;
	private static final int SCRIPT_MENU_SETUP = 219;
	private static final int SCRIPT_MENU_NEW_SETUP = 9142;
	private static final int SCRIPT_MENU_NEW_CREATE_ENTRY = 9143;

	@Inject
	private Client client;

	@Inject
	private ClientThread clientThread;

	@Inject
	private ConfigManager configManager;

	@Inject
	private MountedDiaryCapeConfig config;

	// Only used on the client thread
	private final List<TeleportRow> rows = new ArrayList<>();

	@Provides
	MountedDiaryCapeConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(MountedDiaryCapeConfig.class);
	}

	@Override
	protected void shutDown()
	{
		clientThread.invoke(() ->
		{
			rows.forEach(TeleportRow::restore);
			rows.clear();
		});
	}

	@Subscribe
	public void onScriptPreFired(ScriptPreFired event)
	{
		if (event.getScriptId() == SCRIPT_MENU_SETUP || event.getScriptId() == SCRIPT_MENU_NEW_SETUP)
		{
			rows.clear();
		}
	}

	@Subscribe
	public void onScriptPostFired(ScriptPostFired event)
	{
		if (event.getScriptId() != SCRIPT_MENU_CREATE_ENTRY && event.getScriptId() != SCRIPT_MENU_NEW_CREATE_ENTRY)
		{
			return;
		}

		Widget textWidget = client.getScriptActiveWidget();
		if (textWidget == null || textWidget.getText() == null)
		{
			return;
		}

		for (DiaryTeleport teleport : DiaryTeleport.values())
		{
			String originalName = teleport.findName(textWidget.getText());
			if (originalName != null)
			{
				// The row is renamed in onBeforeRender, once other plugins have read the original name
				rows.add(new TeleportRow(teleport, originalName, textWidget, client.getScriptDotWidget()));
				return;
			}
		}
	}

	@Subscribe
	public void onBeforeRender(BeforeRender event)
	{
		for (TeleportRow row : rows)
		{
			if (row.isStale())
			{
				apply(row);
			}
		}
	}

	@Subscribe
	public void onWidgetClosed(WidgetClosed event)
	{
		if (event.getGroupId() == InterfaceID.MENU || event.getGroupId() == InterfaceID.MENU_NEW)
		{
			rows.clear();
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (MountedDiaryCapeConfig.GROUP.equals(event.getGroup()))
		{
			clientThread.invoke(() -> rows.forEach(this::apply));
		}
	}

	@Subscribe
	public void onProfileChanged(ProfileChanged event)
	{
		clientThread.invoke(() -> rows.forEach(this::apply));
	}

	@Subscribe
	public void onMenuOpened(MenuOpened event)
	{
		if (rows.isEmpty())
		{
			return;
		}

		for (MenuEntry entry : event.getMenuEntries())
		{
			TeleportRow row = findRow(entry.getParam1(), entry.getParam0());
			if (row != null)
			{
				addRowOptions(row);
				return;
			}
		}
	}

	@Subscribe
	public void onMenuOptionClicked(MenuOptionClicked event)
	{
		MenuAction action = event.getMenuAction();
		if (action != MenuAction.WIDGET_CONTINUE && action != MenuAction.CC_OP)
		{
			return;
		}

		TeleportRow row = findRow(event.getParam1(), event.getParam0());
		if (row != null && !isEnabled(row.getTeleport()))
		{
			event.consume();
		}
	}

	private void addRowOptions(TeleportRow row)
	{
		DiaryTeleport teleport = row.getTeleport();
		boolean enabled = isEnabled(teleport);

		// Each entry is inserted just above Cancel, so they are listed in this order
		addOption(row, "Rename", () -> openRenameDialog(teleport, row.getOriginalName()));
		if (!teleport.getDefaultName().equals(getConfiguredName(teleport)))
		{
			addOption(row, "Reset name", () -> setName(teleport, teleport.getDefaultName()));
		}
		addOption(row, enabled ? "Disable" : "Enable", () ->
			configManager.setConfiguration(MountedDiaryCapeConfig.GROUP, teleport.getEnabledKey(), !enabled));
	}

	private void addOption(TeleportRow row, String option, Runnable onClick)
	{
		client.getMenu().createMenuEntry(1)
			.setOption(option)
			.setTarget(ColorUtil.wrapWithColorTag(getDisplayName(row), JagexColors.MENU_TARGET))
			.setType(MenuAction.RUNELITE)
			.onClick(e -> onClick.run());
	}

	/**
	 * Uses a separate window rather than the chatbox, as the menu's hotkeys are letters and
	 * numbers, so typing a name with the game focused could trigger a teleport.
	 */
	private void openRenameDialog(DiaryTeleport teleport, String originalName)
	{
		String current = getConfiguredName(teleport);
		SwingUtilities.invokeLater(() ->
		{
			Object name = JOptionPane.showInputDialog(
				client.getCanvas(),
				"New name for " + originalName + "\n(leave blank to use the in-game name)",
				"Rename teleport",
				JOptionPane.PLAIN_MESSAGE,
				null,
				null,
				current);
			if (name != null)
			{
				setName(teleport, name.toString().trim());
			}
		});
	}

	private void setName(DiaryTeleport teleport, String name)
	{
		configManager.setConfiguration(MountedDiaryCapeConfig.GROUP, teleport.getNameKey(), name);
	}

	private void apply(TeleportRow row)
	{
		row.apply(getDisplayName(row), isEnabled(row.getTeleport()), config.hideDisabled());
	}

	private TeleportRow findRow(int widgetId, int index)
	{
		for (TeleportRow row : rows)
		{
			if (row.matches(widgetId, index))
			{
				return row;
			}
		}
		return null;
	}

	private String getDisplayName(TeleportRow row)
	{
		String name = getConfiguredName(row.getTeleport()).trim();
		return name.isEmpty() ? row.getOriginalName() : Text.escapeJagex(name);
	}

	private String getConfiguredName(DiaryTeleport teleport)
	{
		String name = configManager.getConfiguration(MountedDiaryCapeConfig.GROUP, teleport.getNameKey());
		return name == null ? teleport.getDefaultName() : name;
	}

	private boolean isEnabled(DiaryTeleport teleport)
	{
		return !"false".equals(configManager.getConfiguration(MountedDiaryCapeConfig.GROUP, teleport.getEnabledKey()));
	}
}
