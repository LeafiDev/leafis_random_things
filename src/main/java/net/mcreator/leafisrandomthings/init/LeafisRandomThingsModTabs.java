/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

@EventBusSubscriber
public class LeafisRandomThingsModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LeafisRandomThingsMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
			tabData.accept(LeafisRandomThingsModBlocks.RADAR.get().asItem());
			tabData.accept(LeafisRandomThingsModItems.PORTABLE_RADAR.get());
			tabData.accept(LeafisRandomThingsModBlocks.NUMBER_BLOCK.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(LeafisRandomThingsModItems.GLASSES_HELMET.get());
			tabData.accept(LeafisRandomThingsModItems.GLASSES_MLG_HELMET.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(LeafisRandomThingsModItems.EARL_TOOL.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(LeafisRandomThingsModBlocks.TRANSMUTATION_TABLE.get().asItem());
			tabData.accept(LeafisRandomThingsModItems.GOLF_BALL_SPAWN_EGG.get());
		}
	}
}