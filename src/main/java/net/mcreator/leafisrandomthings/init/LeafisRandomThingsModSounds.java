/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class LeafisRandomThingsModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, LeafisRandomThingsMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> PING = REGISTRY.register("ping", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("leafis_random_things", "ping")));
}