/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.leafisrandomthings.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.leafisrandomthings.potion.ParalyzeMobEffect;
import net.mcreator.leafisrandomthings.LeafisRandomThingsMod;

public class LeafisRandomThingsModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, LeafisRandomThingsMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> PARALYZE = REGISTRY.register("paralyze", () -> new ParalyzeMobEffect());
}