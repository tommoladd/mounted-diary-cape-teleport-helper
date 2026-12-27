package com.mounteddiarycape;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.runelite.api.widgets.Widget;

/**
 * A row in the open teleport menu, and what is needed to put it back how the game made it.
 */
@RequiredArgsConstructor
class TeleportRow
{
	@Getter
	private final DiaryTeleport teleport;
	@Getter
	private final String originalName;
	private final Widget textWidget;
	private final Widget keyWidget;

	private String baseText;
	private String appliedText;
	private Object[] savedKeyListener;
	private boolean hidden;

	boolean matches(int widgetId, int index)
	{
		return textWidget.getId() == widgetId && textWidget.getIndex() == index;
	}

	/**
	 * Whether the game or another plugin has set the row's text since it was last renamed.
	 */
	boolean isStale()
	{
		String text = textWidget.getText();
		// Text without the name is a status such as "Please wait...", which should be left alone
		return text != null && !text.equals(appliedText) && text.contains(originalName);
	}

	void apply(String name, boolean enabled, boolean hideDisabled)
	{
		if (isStale())
		{
			baseText = textWidget.getText();
		}
		else if (baseText == null || !textWidget.getText().equals(appliedText))
		{
			return;
		}

		String shown = enabled ? name : "<col=808080><str>" + name + "</str></col>";
		appliedText = baseText.replace(originalName, shown);
		textWidget.setText(appliedText);

		setKeyBlocked(!enabled);
		setHidden(!enabled && hideDisabled);
	}

	void restore()
	{
		if (baseText != null && textWidget.getText().equals(appliedText))
		{
			textWidget.setText(baseText);
		}
		setKeyBlocked(false);
		setHidden(false);
	}

	private void setKeyBlocked(boolean blocked)
	{
		if (keyWidget == null)
		{
			return;
		}

		if (blocked)
		{
			Object[] listener = keyWidget.getOnKeyListener();
			if (listener != null)
			{
				savedKeyListener = listener;
				keyWidget.setOnKeyListener((Object[]) null);
			}
		}
		else if (savedKeyListener != null)
		{
			keyWidget.setOnKeyListener(savedKeyListener);
			savedKeyListener = null;
		}
	}

	private void setHidden(boolean hide)
	{
		// Only unhide rows that this plugin hid
		if (hide != hidden)
		{
			textWidget.setHidden(hide);
			hidden = hide;
		}
	}
}
