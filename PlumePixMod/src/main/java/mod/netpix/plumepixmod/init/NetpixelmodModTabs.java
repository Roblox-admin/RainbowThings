/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package mod.netpix.plumepixmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import mod.netpix.plumepixmod.NetpixelmodMod;

public class NetpixelmodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NetpixelmodMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RAINBOW_BLOCK_MOD = REGISTRY.register("rainbow_block_mod",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.rainbow_block_mod")).icon(() -> new ItemStack(NetpixelmodModBlocks.ANIM_RB.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModItems.RE.get());
				tabData.accept(NetpixelmodModItems.ANIM_RE.get());
				tabData.accept(NetpixelmodModItems.RED_EM.get());
				tabData.accept(NetpixelmodModItems.ORAN_EM.get());
				tabData.accept(NetpixelmodModItems.YELL_EM.get());
				tabData.accept(NetpixelmodModItems.LB_EM.get());
				tabData.accept(NetpixelmodModItems.BLUE_EM.get());
				tabData.accept(NetpixelmodModItems.CRIM_EM.get());
				tabData.accept(NetpixelmodModBlocks.ANIM_RB.get().asItem());
				tabData.accept(NetpixelmodModBlocks.RB.get().asItem());
				tabData.accept(NetpixelmodModItems.ODINR.get());
				tabData.accept(NetpixelmodModItems.DVAR.get());
				tabData.accept(NetpixelmodModItems.TRIR.get());
				tabData.accept(NetpixelmodModItems.PYATR.get());
				tabData.accept(NetpixelmodModItems.DESYATR.get());
				tabData.accept(NetpixelmodModItems.STOR.get());
				tabData.accept(NetpixelmodModItems.TISYACHYAR.get());
				tabData.accept(NetpixelmodModItems.PYATTISYACHR.get());
				tabData.accept(NetpixelmodModItems.MONEY_PACK_15_K.get());
				tabData.accept(NetpixelmodModItems.LIQUID_RAINBOW_BUCKET.get());
				tabData.accept(NetpixelmodModItems.DISKBG_1.get());
				tabData.accept(NetpixelmodModItems.DISKBG_2.get());
				tabData.accept(NetpixelmodModItems.DISKBG_3.get());
				tabData.accept(NetpixelmodModItems.DISK_RAIN_TACOS.get());
				tabData.accept(NetpixelmodModItems.DISK_SAL.get());
				tabData.accept(NetpixelmodModItems.DISK_DES_PH.get());
				tabData.accept(NetpixelmodModItems.DISK_IDK.get());
				tabData.accept(NetpixelmodModItems.DISK_RAIN_TACO_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_TACO_BOT_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_2.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_2_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_REC_ROOM.get());
				tabData.accept(NetpixelmodModItems.DISK_IDK_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_REC_ROOM_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_SA_LEXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_1_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_2_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_3_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_DES_PH_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_TACO_BOT.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_3.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_3_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_1.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_1_EXTREME.get());
			}).withSearchBar().build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PPMMONEY = REGISTRY.register("ppmmoney",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.ppmmoney")).icon(() -> new ItemStack(NetpixelmodModItems.ODINR.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModItems.ODINR.get());
				tabData.accept(NetpixelmodModItems.DVAR.get());
				tabData.accept(NetpixelmodModItems.TRIR.get());
				tabData.accept(NetpixelmodModItems.PYATR.get());
				tabData.accept(NetpixelmodModItems.DESYATR.get());
				tabData.accept(NetpixelmodModItems.STOR.get());
				tabData.accept(NetpixelmodModItems.TISYACHYAR.get());
				tabData.accept(NetpixelmodModItems.PYATTISYACHR.get());
				tabData.accept(NetpixelmodModItems.MONEY_PACK_15_K.get());
			}).withSearchBar().withTabsBefore(RAINBOW_BLOCK_MOD.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MUSIC_DISKS = REGISTRY.register("music_disks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.music_disks")).icon(() -> new ItemStack(NetpixelmodModItems.DISKBG_1.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModItems.DISKBG_1.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_1_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISKBG_2.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_2_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISKBG_3.get());
				tabData.accept(NetpixelmodModItems.DISK_BG_3_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_1.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_1_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_2.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_2_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_3.get());
				tabData.accept(NetpixelmodModItems.DISK_BGL_3_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_RAIN_TACOS.get());
				tabData.accept(NetpixelmodModItems.DISK_RAIN_TACO_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_SAL.get());
				tabData.accept(NetpixelmodModItems.DISK_SA_LEXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_DES_PH.get());
				tabData.accept(NetpixelmodModItems.DISK_DES_PH_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_IDK.get());
				tabData.accept(NetpixelmodModItems.DISK_IDK_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_TACO_BOT.get());
				tabData.accept(NetpixelmodModItems.DISK_TACO_BOT_EXTREME.get());
				tabData.accept(NetpixelmodModItems.DISK_REC_ROOM.get());
				tabData.accept(NetpixelmodModItems.DISK_REC_ROOM_EXTREME.get());
			}).withSearchBar().withTabsBefore(PPMMONEY.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EMERALDS = REGISTRY.register("emeralds",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.emeralds")).icon(() -> new ItemStack(NetpixelmodModItems.RE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModItems.RE.get());
				tabData.accept(NetpixelmodModItems.ANIM_RE.get());
				tabData.accept(NetpixelmodModItems.RED_EM.get());
				tabData.accept(NetpixelmodModItems.ORAN_EM.get());
				tabData.accept(NetpixelmodModItems.YELL_EM.get());
				tabData.accept(NetpixelmodModItems.LB_EM.get());
				tabData.accept(NetpixelmodModItems.BLUE_EM.get());
				tabData.accept(NetpixelmodModItems.CRIM_EM.get());
			}).withSearchBar().withTabsBefore(MUSIC_DISKS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EMERALD_BLOCKS = REGISTRY.register("emerald_blocks",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.emerald_blocks")).icon(() -> new ItemStack(NetpixelmodModBlocks.RB.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModBlocks.ANIM_RB.get().asItem());
				tabData.accept(NetpixelmodModBlocks.RB.get().asItem());
			}).withSearchBar().withTabsBefore(EMERALDS.getId()).build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FLUIDS = REGISTRY.register("fluids",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.netpixelmod.fluids")).icon(() -> new ItemStack(NetpixelmodModItems.LIQUID_RAINBOW_BUCKET.get())).displayItems((parameters, tabData) -> {
				tabData.accept(NetpixelmodModItems.LIQUID_RAINBOW_BUCKET.get());
			}).withSearchBar().withTabsBefore(EMERALD_BLOCKS.getId()).build());
}