package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.ParticleTypes;

public class TransmutationTableOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle(ParticleTypes.HAPPY_VILLAGER, (x + Mth.nextInt(RandomSource.create(), -2, 2)), (y + Mth.nextInt(RandomSource.create(), -2, 2)), (z + Mth.nextInt(RandomSource.create(), -2, 2)), 0, 0, 0);
		world.addParticle(ParticleTypes.HAPPY_VILLAGER, (x + Mth.nextInt(RandomSource.create(), -2, 2)), (y + Mth.nextInt(RandomSource.create(), -2, 2)), (z + Mth.nextInt(RandomSource.create(), -2, 2)), 0, 0, 0);
	}
}