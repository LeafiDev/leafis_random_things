/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.leafisrandomthings.item.PortableRadarItem;
import net.mcreator.leafisrandomthings.item.GlassesMLGItem;
import net.mcreator.leafisrandomthings.item.GlassesItem;
import net.mcreator.leafisrandomthings.item.EarlToolItem;
import net.mcreator.leafisrandomthings.item.EarlDisplayItem;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class LeafisRandomThingsModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(LeafisRandomThingsMod.MODID);
	public static final DeferredItem<Item> RADAR;
	public static final DeferredItem<Item> GLASSES_HELMET;
	public static final DeferredItem<Item> GLASSES_MLG_HELMET;
	public static final DeferredItem<Item> EARL_TOOL;
	public static final DeferredItem<Item> PORTABLE_RADAR;
	public static final DeferredItem<Item> TRANSMUTATION_TABLE;
	public static final DeferredItem<Item> NUMBER_BLOCK;
	public static final DeferredItem<Item> GOLF_BALL_SPAWN_EGG;
	public static final DeferredItem<Item> EARL_DISPLAY;
	static {
		RADAR = block(LeafisRandomThingsModBlocks.RADAR);
		GLASSES_HELMET = REGISTRY.register("glasses_helmet", GlassesItem.Helmet::new);
		GLASSES_MLG_HELMET = REGISTRY.register("glasses_mlg_helmet", GlassesMLGItem.Helmet::new);
		EARL_TOOL = REGISTRY.register("earl_tool", EarlToolItem::new);
		PORTABLE_RADAR = REGISTRY.register("portable_radar", PortableRadarItem::new);
		TRANSMUTATION_TABLE = block(LeafisRandomThingsModBlocks.TRANSMUTATION_TABLE);
		NUMBER_BLOCK = block(LeafisRandomThingsModBlocks.NUMBER_BLOCK);
		GOLF_BALL_SPAWN_EGG = REGISTRY.register("golf_ball_spawn_egg", () -> new DeferredSpawnEggItem(LeafisRandomThingsModEntities.GOLF_BALL, -1, -1, new Item.Properties()));
		EARL_DISPLAY = REGISTRY.register("earl_display", EarlDisplayItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}