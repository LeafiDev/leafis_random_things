/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.leafisrandomthings.block.entity.TransmutationTableBlockEntity;
import net.mcreator.leafisrandomthings.block.entity.NumberBlockBlockEntity;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

@EventBusSubscriber
public class LeafisRandomThingsModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, LeafisRandomThingsMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TransmutationTableBlockEntity>> TRANSMUTATION_TABLE = register("transmutation_table", LeafisRandomThingsModBlocks.TRANSMUTATION_TABLE, TransmutationTableBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NumberBlockBlockEntity>> NUMBER_BLOCK = register("number_block", LeafisRandomThingsModBlocks.NUMBER_BLOCK, NumberBlockBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, TRANSMUTATION_TABLE.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, NUMBER_BLOCK.get(), SidedInvWrapper::new);
	}
}