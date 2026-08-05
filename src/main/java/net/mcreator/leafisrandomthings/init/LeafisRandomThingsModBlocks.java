/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;

import net.mcreator.leafisrandomthings.block.TransmutationTableBlock;
import net.mcreator.leafisrandomthings.block.RadialBlock;
import net.mcreator.leafisrandomthings.block.NumberBlockBlock;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class LeafisRandomThingsModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(LeafisRandomThingsMod.MODID);
	public static final DeferredBlock<Block> RADAR;
	public static final DeferredBlock<Block> TRANSMUTATION_TABLE;
	public static final DeferredBlock<Block> NUMBER_BLOCK;
	static {
		RADAR = REGISTRY.register("radar", RadialBlock::new);
		TRANSMUTATION_TABLE = REGISTRY.register("transmutation_table", TransmutationTableBlock::new);
		NUMBER_BLOCK = REGISTRY.register("number_block", NumberBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	@EventBusSubscriber(Dist.CLIENT)
	public static class BlocksClientSideHandler {
		@SubscribeEvent
		public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
			RadialBlock.blockColorLoad(event);
		}
	}
}