package com.mounteddiarycape;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class MountedDiaryCapePluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(MountedDiaryCapePlugin.class);
		RuneLite.main(args);
	}
}
