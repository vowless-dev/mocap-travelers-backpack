package net.vowless.mocapbackpack;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.mt1006.mocap.api.v1.extension.MocapRecordingData;
import net.mt1006.mocap.api.v1.extension.actions.MocapActionContext;
import net.mt1006.mocap.api.v1.extension.actions.MocapStateAction;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/** Backpack on the back of the player, without items stored in it. */
public class WornBackpack implements MocapStateAction
{
	private static final List<String> CONTENTS = List.of("Inventory", "CraftingInventory");
	private static final Map<Player, Encoded> cache = new WeakHashMap<>();
	private final String backpack;

	private WornBackpack(String backpack)
	{
		this.backpack = backpack;
	}

	public WornBackpack(Reader reader)
	{
		this(reader.readString());
	}

	public static @Nullable WornBackpack fromEntity(Entity entity)
	{
		return entity instanceof Player player ? new WornBackpack(encode(player, MocapBackpack.access.get(player))) : null;
	}

	/** Backpacks can have a lot of data, so it's encoded only after they change. */
	private static String encode(Player player, ItemStack itemStack)
	{
		if (itemStack.isEmpty()) { return ""; }

		Encoded last = cache.get(player);
		if (last != null && ItemStack.matches(last.itemStack, itemStack)) { return last.data; }

		ItemStack copy = itemStack.copy();
		if (copy.getTag() != null) { CONTENTS.forEach(copy.getTag()::remove); }
		copy.setCount(1);

		String data = copy.save(new CompoundTag()).toString();
		cache.put(player, new Encoded(itemStack.copy(), data));
		return data;
	}

	@Override public boolean differs(MocapStateAction previousAction)
	{
		return !backpack.equals(((WornBackpack)previousAction).backpack);
	}

	@Override public boolean shouldBeInitialized()
	{
		return !backpack.isEmpty();
	}

	@Override public void write(Writer writer, MocapRecordingData recordingData)
	{
		writer.addString(backpack);
	}

	@Override public Result execute(MocapActionContext ctx)
	{
		if (!(ctx.getEntity() instanceof Player actor)) { return Result.IGNORED; }

		try
		{
			ItemStack itemStack = ItemStack.EMPTY;
			if (!backpack.isEmpty()) { itemStack = ItemStack.of(TagParser.parseTag(backpack)); }
			MocapBackpack.access.set(actor, itemStack);
		}
		catch (Exception e)
		{
			MocapBackpack.LOGGER.warn("Failed to load backpack", e);
			return Result.ERROR;
		}
		return Result.OK;
	}

	private record Encoded(ItemStack itemStack, String data) {}
}
