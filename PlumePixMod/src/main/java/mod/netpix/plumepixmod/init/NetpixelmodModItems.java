/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package mod.netpix.plumepixmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import mod.netpix.plumepixmod.item.*;
import mod.netpix.plumepixmod.NetpixelmodMod;

@EventBusSubscriber
public class NetpixelmodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(NetpixelmodMod.MODID);
	public static final DeferredItem<Item> RE;
	public static final DeferredItem<Item> ANIM_RE;
	public static final DeferredItem<Item> RED_EM;
	public static final DeferredItem<Item> ORAN_EM;
	public static final DeferredItem<Item> YELL_EM;
	public static final DeferredItem<Item> LB_EM;
	public static final DeferredItem<Item> BLUE_EM;
	public static final DeferredItem<Item> CRIM_EM;
	public static final DeferredItem<Item> ANIM_RB;
	public static final DeferredItem<Item> RB;
	public static final DeferredItem<Item> ODINR;
	public static final DeferredItem<Item> DVAR;
	public static final DeferredItem<Item> TRIR;
	public static final DeferredItem<Item> PYATR;
	public static final DeferredItem<Item> DESYATR;
	public static final DeferredItem<Item> STOR;
	public static final DeferredItem<Item> TISYACHYAR;
	public static final DeferredItem<Item> PYATTISYACHR;
	public static final DeferredItem<Item> MONEY_PACK_15_K;
	public static final DeferredItem<Item> LIQUID_RAINBOW_BUCKET;
	public static final DeferredItem<Item> DISKBG_1;
	public static final DeferredItem<Item> DISKBG_2;
	public static final DeferredItem<Item> DISKBG_3;
	public static final DeferredItem<Item> DISK_RAIN_TACOS;
	public static final DeferredItem<Item> DISK_SAL;
	public static final DeferredItem<Item> DISK_DES_PH;
	public static final DeferredItem<Item> DISK_IDK;
	public static final DeferredItem<Item> DISK_RAIN_TACO_EXTREME;
	public static final DeferredItem<Item> DISK_TACO_BOT_EXTREME;
	public static final DeferredItem<Item> DISK_BGL_2;
	public static final DeferredItem<Item> DISK_BGL_2_EXTREME;
	public static final DeferredItem<Item> DISK_REC_ROOM;
	public static final DeferredItem<Item> DISK_IDK_EXTREME;
	public static final DeferredItem<Item> DISK_REC_ROOM_EXTREME;
	public static final DeferredItem<Item> DISK_SA_LEXTREME;
	public static final DeferredItem<Item> DISK_BG_1_EXTREME;
	public static final DeferredItem<Item> DISK_BG_2_EXTREME;
	public static final DeferredItem<Item> DISK_BG_3_EXTREME;
	public static final DeferredItem<Item> DISK_DES_PH_EXTREME;
	public static final DeferredItem<Item> DISK_TACO_BOT;
	public static final DeferredItem<Item> DISK_BGL_3;
	public static final DeferredItem<Item> DISK_BGL_3_EXTREME;
	public static final DeferredItem<Item> DISK_BGL_1;
	public static final DeferredItem<Item> DISK_BGL_1_EXTREME;
	static {
		RE = REGISTRY.register("re", ReItem::new);
		ANIM_RE = REGISTRY.register("anim_re", AnimReItem::new);
		RED_EM = REGISTRY.register("red_em", RedEmItem::new);
		ORAN_EM = REGISTRY.register("oran_em", OranEmItem::new);
		YELL_EM = REGISTRY.register("yell_em", YellEmItem::new);
		LB_EM = REGISTRY.register("lb_em", LBEmItem::new);
		BLUE_EM = REGISTRY.register("blue_em", BlueEmItem::new);
		CRIM_EM = REGISTRY.register("crim_em", CrimEmItem::new);
		ANIM_RB = block(NetpixelmodModBlocks.ANIM_RB, new Item.Properties().rarity(Rarity.EPIC));
		RB = block(NetpixelmodModBlocks.RB, new Item.Properties().rarity(Rarity.EPIC));
		ODINR = REGISTRY.register("odinr", OdinrItem::new);
		DVAR = REGISTRY.register("dvar", DvarItem::new);
		TRIR = REGISTRY.register("trir", TrirItem::new);
		PYATR = REGISTRY.register("pyatr", PyatrItem::new);
		DESYATR = REGISTRY.register("desyatr", DesyatrItem::new);
		STOR = REGISTRY.register("stor", StorItem::new);
		TISYACHYAR = REGISTRY.register("tisyachyar", TisyachyarItem::new);
		PYATTISYACHR = REGISTRY.register("pyattisyachr", PyattisyachrItem::new);
		MONEY_PACK_15_K = REGISTRY.register("money_pack_15_k", MoneyPack15KItem::new);
		LIQUID_RAINBOW_BUCKET = REGISTRY.register("liquid_rainbow_bucket", LiquidRainbowItem::new);
		DISKBG_1 = REGISTRY.register("diskbg_1", Diskbg1Item::new);
		DISKBG_2 = REGISTRY.register("diskbg_2", Diskbg2Item::new);
		DISKBG_3 = REGISTRY.register("diskbg_3", Diskbg3Item::new);
		DISK_RAIN_TACOS = REGISTRY.register("disk_rain_tacos", DiskRainTacosItem::new);
		DISK_SAL = REGISTRY.register("disk_sal", DiskSALItem::new);
		DISK_DES_PH = REGISTRY.register("disk_des_ph", DiskDesPhItem::new);
		DISK_IDK = REGISTRY.register("disk_idk", DiskIDKItem::new);
		DISK_RAIN_TACO_EXTREME = REGISTRY.register("disk_rain_taco_extreme", DiskRainTacoExtremeItem::new);
		DISK_TACO_BOT_EXTREME = REGISTRY.register("disk_taco_bot_extreme", DiskTacoBotExtremeItem::new);
		DISK_BGL_2 = REGISTRY.register("disk_bgl_2", DiskBGL2Item::new);
		DISK_BGL_2_EXTREME = REGISTRY.register("disk_bgl_2_extreme", DiskBGL2ExtremeItem::new);
		DISK_REC_ROOM = REGISTRY.register("disk_rec_room", DiskRecRoomItem::new);
		DISK_IDK_EXTREME = REGISTRY.register("disk_idk_extreme", DiskIDKExtremeItem::new);
		DISK_REC_ROOM_EXTREME = REGISTRY.register("disk_rec_room_extreme", DiskRecRoomExtremeItem::new);
		DISK_SA_LEXTREME = REGISTRY.register("disk_sa_lextreme", DiskSALextremeItem::new);
		DISK_BG_1_EXTREME = REGISTRY.register("disk_bg_1_extreme", DiskBG1ExtremeItem::new);
		DISK_BG_2_EXTREME = REGISTRY.register("disk_bg_2_extreme", DiskBG2ExtremeItem::new);
		DISK_BG_3_EXTREME = REGISTRY.register("disk_bg_3_extreme", DiskBG3ExtremeItem::new);
		DISK_DES_PH_EXTREME = REGISTRY.register("disk_des_ph_extreme", DiskDesPhExtremeItem::new);
		DISK_TACO_BOT = REGISTRY.register("disk_taco_bot", DiskTacoBotItem::new);
		DISK_BGL_3 = REGISTRY.register("disk_bgl_3", DiskBGL3Item::new);
		DISK_BGL_3_EXTREME = REGISTRY.register("disk_bgl_3_extreme", DiskBGL3ExtremeItem::new);
		DISK_BGL_1 = REGISTRY.register("disk_bgl_1", DiskBGL1Item::new);
		DISK_BGL_1_EXTREME = REGISTRY.register("disk_bgl_1_extreme", DiskBGL1ExtremeItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), LIQUID_RAINBOW_BUCKET.get());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}