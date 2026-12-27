package com.mounteddiarycape;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class DiaryTeleportTest
{
	private static final String[] MENU = {
		"Ardougne: Two-pints", "Desert: Jarr", "Falador: Sir Rebral", "Fremennik: Thorodin",
		"Kandarin: Flax keeper", "Karamja: Pirate Jackie the Fruit", "Karamja: Kaleb Paramaya (retired)",
		"Karamja: Jungle forester (retired)", "Karamja: TzHaar-Mej (retired)", "Kourend & Kebos: Elise",
		"Lumbridge & Draynor: Mikasi", "Morytania: Le-sabr\u00e8", "Varrock: Toby",
		"Wilderness: Lesser Fanatic", "Western Provinces: Elder Gnome child", "Twiggy O'Korn"
	};

	@Test
	public void eachRowMatchesOnlyItsOwnTeleport()
	{
		DiaryTeleport[] teleports = DiaryTeleport.values();
		assertEquals(MENU.length, teleports.length);
		for (int i = 0; i < MENU.length; i++)
		{
			String row = "<col=ffffff>" + Integer.toString(i + 1, 17).toUpperCase() + "</col>: " + MENU[i];
			for (int j = 0; j < teleports.length; j++)
			{
				assertEquals(i == j ? MENU[i] : null, teleports[j].findName(row));
			}
		}
	}

	@Test
	public void stopsAtTrailingTag()
	{
		assertEquals("Varrock: Toby", DiaryTeleport.VARROCK.findName("<str>D: Varrock: Toby</str>"));
	}
}
