package net.vowless.mocapbackpack;

import com.tiviacz.travelersbackpack.capability.AttachmentUtils;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BackpackAccessNeoForge implements BackpackAccess
{
	@Override public ItemStack get(Player player)
	{
		return AttachmentUtils.getWearingBackpack(player);
	}

	@Override public void set(Player player, ItemStack backpack)
	{
		AttachmentUtils.getAttachment(player).ifPresent((data) ->
		{
			data.removeWearable();
			if (!backpack.isEmpty())
			{
				data.setWearable(backpack);
				data.setContents(backpack);
			}
			data.synchronise();
		});
	}
}
