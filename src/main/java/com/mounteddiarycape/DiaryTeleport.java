package com.mounteddiarycape;

import java.util.Arrays;
import java.util.List;
import lombok.Getter;

/**
 * The destinations in the "Diary Masters" teleport menu.
 */
@Getter
enum DiaryTeleport
{
	ARDOUGNE("ardougne", "Ardougne: Bar", "Ardougne: Two-pints"),
	DESERT("desert", "Desert: Shantay Pass", "Desert: Jarr"),
	FALADOR("falador", "Falador: Castle", "Falador: Sir Rebral"),
	FREMENNIK("fremennik", "Fremennik: POH Portal", "Fremennik: Thorodin"),
	KANDARIN("kandarin", "Kandarin: Flax", "Kandarin: Flax keeper"),
	KARAMJA_JACKIE("karamjaJackie", "Karamja: Agility Arena", "Karamja: Pirate Jackie"),
	KARAMJA_KALEB("karamjaKaleb", "Karamja: Shilo Village", "Karamja: Kaleb"),
	KARAMJA_FORESTER("karamjaForester", "Karamja: Kharazi Jungle", "Karamja: Jungle forester"),
	KARAMJA_TZHAAR("karamjaTzhaar", "Karamja: Mor-Ul-Rek", "Karamja: TzHaar-Mej"),
	KOUREND("kourend", "Kourend: Castle", "Kourend & Kebos: Elise"),
	LUMBRIDGE("lumbridge", "Lumbridge: Town Square", "Lumbridge & Draynor: Mikasi", "Lumbridge & Draynor: Hatius"),
	MORYTANIA("morytania", "Morytania: Canifis", "Morytania: Le-sabr"),
	VARROCK("varrock", "Varrock: Rooftops", "Varrock: Toby"),
	WILDERNESS("wilderness", "Wilderness: Edgeville", "Wilderness: Lesser Fanatic"),
	WESTERN("western", "Western: Gnome Stronghold", "Western Provinces: Elder Gnome child"),
	TWIGGY("twiggy", "Diary Master: Draynor Village", "Twiggy O'Korn");

	private final String nameKey;
	private final String enabledKey;
	private final String defaultName;
	/**
	 * What the in-game row name starts with. Suffixes such as "(retired)" are not included.
	 */
	private final List<String> prefixes;

	DiaryTeleport(String key, String defaultName, String... prefixes)
	{
		this.nameKey = key + "Name";
		this.enabledKey = key + "Enabled";
		this.defaultName = defaultName;
		this.prefixes = Arrays.asList(prefixes);
	}

	/**
	 * Finds the in-game destination name inside a menu row's text, which also holds the
	 * hotkey and formatting tags, e.g. {@code <col=ffffff>1</col>: Ardougne: Two-pints}.
	 *
	 * @return the name exactly as it appears in the text, or null if it is not this destination
	 */
	String findName(String rowText)
	{
		// Same length as the original, so indexes stay valid
		String haystack = rowText.replace('\u00A0', ' ').toLowerCase();
		for (String prefix : prefixes)
		{
			int start = haystack.indexOf(prefix.toLowerCase());
			if (start != -1)
			{
				int end = rowText.indexOf('<', start);
				return rowText.substring(start, end == -1 ? rowText.length() : end).trim();
			}
		}
		return null;
	}
}
