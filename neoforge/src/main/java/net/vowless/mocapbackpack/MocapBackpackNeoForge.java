package net.vowless.mocapbackpack;

import net.minecraftforge.fml.common.Mod;

@Mod(MocapBackpack.MOD_ID)
public class MocapBackpackNeoForge
{
	public MocapBackpackNeoForge()
	{
		MocapBackpack.init(new BackpackAccessNeoForge());
	}
}
