package net.vowless.mocapbackpack;

import net.neoforged.fml.common.Mod;

@Mod(MocapBackpack.MOD_ID)
public class MocapBackpackNeoForge
{
	public MocapBackpackNeoForge()
	{
		MocapBackpack.init(new BackpackAccessNeoForge());
	}
}
