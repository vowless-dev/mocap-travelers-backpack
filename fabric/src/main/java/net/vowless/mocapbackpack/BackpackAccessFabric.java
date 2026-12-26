package net.vowless.mocapbackpack;

import com.tiviacz.travelersbackpack.component.ComponentUtils;
import com.tiviacz.travelersbackpack.component.ITravelersBackpackComponent;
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
		ITravelersBackpackComponent data = ComponentUtils.getComponent(player);
		data.removeWearable();
		if (!backpack.isEmpty())
		{
			data.setWearable(backpack);
			data.setContents(backpack);
		}
		data.sync();
	}
}
