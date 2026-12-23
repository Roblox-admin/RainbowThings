package mod.netpix.plumepixmod.item;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import mod.netpix.plumepixmod.NetpixelmodMod;

public class DiskTacoBotExtremeItem extends Item {
	public DiskTacoBotExtremeItem() {
		super(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(NetpixelmodMod.MODID, "disk_taco_bot_extreme"))));
	}
}