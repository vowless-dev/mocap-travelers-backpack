package net.vowless.mocapbackpack;

import com.tiviacz.travelersbackpack.component.ComponentUtils;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BackpackAccessFabric implements BackpackAccess
{
	@Override public ItemStack get(Player player)
	{
		return ComponentUtils.getWearingBackpack(player);
	}

	@Override public void set(Player player, ItemStack backpack)
	{
		ComponentUtils.getComponentOptional(player).ifPresent((data) ->
		{
			data.remove();
			if (!backpack.isEmpty()) { data.equipBackpack(backpack); }
			data.synchronise();
		});
	}
}
