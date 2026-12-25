package net.vowless.mocapbackpack;

import com.tiviacz.travelersbackpack.attachment.AttachmentUtils;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BackpackAccessFabric implements BackpackAccess
{
	@Override public ItemStack get(Player player)
	{
		return AttachmentUtils.getWearingBackpack(player);
	}

	@Override public void set(Player player, ItemStack backpack)
	{
		AttachmentUtils.getAttachment(player).ifPresent((data) ->
		{
			data.remove(player);
			if (!backpack.isEmpty()) { data.equipBackpack(backpack, player); }
			data.synchronise(player);
		});
	}
}
