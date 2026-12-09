package com.soytutta.mynethersdelight.common.block.utility;

import com.soytutta.mynethersdelight.MyNethersDelight;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.sounds.SoundEvents;
//? if <26.4 {
import net.minecraft.world.level.block.SoundType;
//?}
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
//? if >=26.4 {
//import net.minecraft.world.level.block.sounds.BlockSoundSets;
//?}

public class MNDWoodTypes {
	//? if >=26.4 {
	/*public static final WoodType POWDERY = WoodTypeBuilder.copyOf(WoodType.BAMBOO)
			.blockSoundSet(BlockSoundSets.BAMBOO_WOOD)
			.hangingSignBlockSoundSet(BlockSoundSets.BAMBOO_WOOD_HANGING_SIGN)
			.fenceGateCloseSound(SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE)
			.fenceGateOpenSound(SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN)
			.build(MyNethersDelight.id("powdery"), BlockSetType.BAMBOO);
	*///?} else {
	public static final WoodType POWDERY = WoodTypeBuilder.copyOf(WoodType.BAMBOO)
			.soundGroup(SoundType.BAMBOO_WOOD)
			.hangingSignSoundGroup(SoundType.BAMBOO_WOOD_HANGING_SIGN)
			.fenceGateCloseSound(SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE)
			.fenceGateOpenSound(SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN)
			.register(MyNethersDelight.id("powdery"), BlockSetType.BAMBOO);
	//?}

	public static void initialize() {

	}
}
