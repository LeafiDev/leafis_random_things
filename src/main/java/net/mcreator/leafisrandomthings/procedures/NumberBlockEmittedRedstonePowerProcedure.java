package net.mcreator.leafisrandomthings.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;

public class NumberBlockEmittedRedstonePowerProcedure {
	public static double execute(BlockState blockstate) {
		if ((getPropertyByName(blockstate, "num") instanceof IntegerProperty _getip1 ? blockstate.getValue(_getip1) : -1) - 1 == (getPropertyByName(blockstate, "activate") instanceof IntegerProperty _getip3 ? blockstate.getValue(_getip3) : -1)) {
			return getPropertyByName(blockstate, "num") instanceof IntegerProperty _getip5 ? blockstate.getValue(_getip5) : -1;
		}
		return 0;
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}