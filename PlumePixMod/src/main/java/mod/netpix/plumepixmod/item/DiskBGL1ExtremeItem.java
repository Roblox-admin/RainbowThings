package mod.netpix.plumepixmod.item;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import mod.netpix.plumepixmod.NetpixelmodMod;

public class DiskBGL1ExtremeItem extends Item {
	public DiskBGL1ExtremeItem() {
		super(new Item.Properties().jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(NetpixelmodMod.MODID, "disk_bgl_1_extreme"))));
	}
}