package com.mounteddiarycape;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;

// Per-teleport items are read by key through DiaryTeleport, so the key names must match that enum.
@ConfigGroup(MountedDiaryCapeConfig.GROUP)
public interface MountedDiaryCapeConfig extends Config
{
	String GROUP = "mounted-diary-cape-teleport-helper";

	@ConfigSection(
		name = "Teleport names",
		description = "The name shown for each teleport. Leave blank to use the in-game name",
		position = 1
	)
	String NAMES = "names";

	@ConfigSection(
		name = "Enabled teleports",
		description = "Untick a teleport to block clicking it and its default hotkey",
		position = 2
	)
	String ENABLED = "enabled";

	@ConfigItem(
		keyName = "hideDisabled",
		name = "Hide disabled teleports",
		description = "Hide disabled teleports instead of crossing them out. Re-enable them from this panel",
		position = 0
	)
	default boolean hideDisabled()
	{
		return false;
	}

	@ConfigItem(
		keyName = "ardougneName",
		name = "Ardougne: Two-pints",
		description = "Leave blank to use the in-game name",
		position = 1,
		section = NAMES
	)
	default String ardougneName()
	{
		return DiaryTeleport.ARDOUGNE.getDefaultName();
	}

	@ConfigItem(
		keyName = "desertName",
		name = "Desert: Jarr",
		description = "Leave blank to use the in-game name",
		position = 2,
		section = NAMES
	)
	default String desertName()
	{
		return DiaryTeleport.DESERT.getDefaultName();
	}

	@ConfigItem(
		keyName = "faladorName",
		name = "Falador: Sir Rebral",
		description = "Leave blank to use the in-game name",
		position = 3,
		section = NAMES
	)
	default String faladorName()
	{
		return DiaryTeleport.FALADOR.getDefaultName();
	}

	@ConfigItem(
		keyName = "fremennikName",
		name = "Fremennik: Thorodin",
		description = "Leave blank to use the in-game name",
		position = 4,
		section = NAMES
	)
	default String fremennikName()
	{
		return DiaryTeleport.FREMENNIK.getDefaultName();
	}

	@ConfigItem(
		keyName = "kandarinName",
		name = "Kandarin: Flax keeper",
		description = "Leave blank to use the in-game name",
		position = 5,
		section = NAMES
	)
	default String kandarinName()
	{
		return DiaryTeleport.KANDARIN.getDefaultName();
	}

	@ConfigItem(
		keyName = "karamjaJackieName",
		name = "Karamja: Pirate Jackie",
		description = "Leave blank to use the in-game name",
		position = 6,
		section = NAMES
	)
	default String karamjaJackieName()
	{
		return DiaryTeleport.KARAMJA_JACKIE.getDefaultName();
	}

	@ConfigItem(
		keyName = "karamjaKalebName",
		name = "Karamja: Kaleb Paramaya",
		description = "Leave blank to use the in-game name",
		position = 7,
		section = NAMES
	)
	default String karamjaKalebName()
	{
		return DiaryTeleport.KARAMJA_KALEB.getDefaultName();
	}

	@ConfigItem(
		keyName = "karamjaForesterName",
		name = "Karamja: Jungle forester",
		description = "Leave blank to use the in-game name",
		position = 8,
		section = NAMES
	)
	default String karamjaForesterName()
	{
		return DiaryTeleport.KARAMJA_FORESTER.getDefaultName();
	}

	@ConfigItem(
		keyName = "karamjaTzhaarName",
		name = "Karamja: TzHaar-Mej",
		description = "Leave blank to use the in-game name",
		position = 9,
		section = NAMES
	)
	default String karamjaTzhaarName()
	{
		return DiaryTeleport.KARAMJA_TZHAAR.getDefaultName();
	}

	@ConfigItem(
		keyName = "kourendName",
		name = "Kourend & Kebos: Elise",
		description = "Leave blank to use the in-game name",
		position = 10,
		section = NAMES
	)
	default String kourendName()
	{
		return DiaryTeleport.KOUREND.getDefaultName();
	}

	@ConfigItem(
		keyName = "lumbridgeName",
		name = "Lumbridge & Draynor",
		description = "Leave blank to use the in-game name",
		position = 11,
		section = NAMES
	)
	default String lumbridgeName()
	{
		return DiaryTeleport.LUMBRIDGE.getDefaultName();
	}

	@ConfigItem(
		keyName = "morytaniaName",
		name = "Morytania: Le-sabrè",
		description = "Leave blank to use the in-game name",
		position = 12,
		section = NAMES
	)
	default String morytaniaName()
	{
		return DiaryTeleport.MORYTANIA.getDefaultName();
	}

	@ConfigItem(
		keyName = "varrockName",
		name = "Varrock: Toby",
		description = "Leave blank to use the in-game name",
		position = 13,
		section = NAMES
	)
	default String varrockName()
	{
		return DiaryTeleport.VARROCK.getDefaultName();
	}

	@ConfigItem(
		keyName = "wildernessName",
		name = "Wilderness: Lesser Fanatic",
		description = "Leave blank to use the in-game name",
		position = 14,
		section = NAMES
	)
	default String wildernessName()
	{
		return DiaryTeleport.WILDERNESS.getDefaultName();
	}

	@ConfigItem(
		keyName = "westernName",
		name = "Western Provinces: Elder Gnome child",
		description = "Leave blank to use the in-game name",
		position = 15,
		section = NAMES
	)
	default String westernName()
	{
		return DiaryTeleport.WESTERN.getDefaultName();
	}

	@ConfigItem(
		keyName = "twiggyName",
		name = "Twiggy O'Korn",
		description = "Leave blank to use the in-game name",
		position = 16,
		section = NAMES
	)
	default String twiggyName()
	{
		return DiaryTeleport.TWIGGY.getDefaultName();
	}

	@ConfigItem(
		keyName = "ardougneEnabled",
		name = "Ardougne: Two-pints",
		description = "Allow this teleport to be used from the menu",
		position = 1,
		section = ENABLED
	)
	default boolean ardougneEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "desertEnabled",
		name = "Desert: Jarr",
		description = "Allow this teleport to be used from the menu",
		position = 2,
		section = ENABLED
	)
	default boolean desertEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "faladorEnabled",
		name = "Falador: Sir Rebral",
		description = "Allow this teleport to be used from the menu",
		position = 3,
		section = ENABLED
	)
	default boolean faladorEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "fremennikEnabled",
		name = "Fremennik: Thorodin",
		description = "Allow this teleport to be used from the menu",
		position = 4,
		section = ENABLED
	)
	default boolean fremennikEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "kandarinEnabled",
		name = "Kandarin: Flax keeper",
		description = "Allow this teleport to be used from the menu",
		position = 5,
		section = ENABLED
	)
	default boolean kandarinEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "karamjaJackieEnabled",
		name = "Karamja: Pirate Jackie",
		description = "Allow this teleport to be used from the menu",
		position = 6,
		section = ENABLED
	)
	default boolean karamjaJackieEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "karamjaKalebEnabled",
		name = "Karamja: Kaleb Paramaya",
		description = "Allow this teleport to be used from the menu",
		position = 7,
		section = ENABLED
	)
	default boolean karamjaKalebEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "karamjaForesterEnabled",
		name = "Karamja: Jungle forester",
		description = "Allow this teleport to be used from the menu",
		position = 8,
		section = ENABLED
	)
	default boolean karamjaForesterEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "karamjaTzhaarEnabled",
		name = "Karamja: TzHaar-Mej",
		description = "Allow this teleport to be used from the menu",
		position = 9,
		section = ENABLED
	)
	default boolean karamjaTzhaarEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "kourendEnabled",
		name = "Kourend & Kebos: Elise",
		description = "Allow this teleport to be used from the menu",
		position = 10,
		section = ENABLED
	)
	default boolean kourendEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "lumbridgeEnabled",
		name = "Lumbridge & Draynor",
		description = "Allow this teleport to be used from the menu",
		position = 11,
		section = ENABLED
	)
	default boolean lumbridgeEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "morytaniaEnabled",
		name = "Morytania: Le-sabrè",
		description = "Allow this teleport to be used from the menu",
		position = 12,
		section = ENABLED
	)
	default boolean morytaniaEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "varrockEnabled",
		name = "Varrock: Toby",
		description = "Allow this teleport to be used from the menu",
		position = 13,
		section = ENABLED
	)
	default boolean varrockEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "wildernessEnabled",
		name = "Wilderness: Lesser Fanatic",
		description = "Allow this teleport to be used from the menu",
		position = 14,
		section = ENABLED
	)
	default boolean wildernessEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "westernEnabled",
		name = "Western Provinces: Elder Gnome child",
		description = "Allow this teleport to be used from the menu",
		position = 15,
		section = ENABLED
	)
	default boolean westernEnabled()
	{
		return true;
	}

	@ConfigItem(
		keyName = "twiggyEnabled",
		name = "Twiggy O'Korn",
		description = "Allow this teleport to be used from the menu",
		position = 16,
		section = ENABLED
	)
	default boolean twiggyEnabled()
	{
		return true;
	}
}
