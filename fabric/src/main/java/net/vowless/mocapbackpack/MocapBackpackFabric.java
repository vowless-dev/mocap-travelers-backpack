package net.vowless.mocapbackpack;

import net.fabricmc.api.ModInitializer;

public class MocapBackpackFabric implements ModInitializer
{
	@Override public void onInitialize()
	{
		MocapBackpack.init(new BackpackAccessFabric());
	}
}
