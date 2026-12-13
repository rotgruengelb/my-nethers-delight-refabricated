package com.soytutta.mynethersdelight.common.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
//? if <26.1.2 {
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
//?}
//? if >=26.4 {
/*import net.minecraft.world.level.storage.loot.ValidationContext;
*///?}

public class AlwaysFalseCondition implements LootItemCondition {
    public static final MapCodec<AlwaysFalseCondition> CODEC = MapCodec.unit(AlwaysFalseCondition::new);
	//? if <26.1.2 {
    public static final LootItemConditionType TYPE = new LootItemConditionType(CODEC);
	//?}

    @Override
    public boolean test(LootContext context) {
        return false;
    }

	//? if >=26.1.2 {
    /*@Override
    public MapCodec<? extends LootItemCondition> codec() {
        return CODEC;
    }
	*///?} else {
    @Override
    public LootItemConditionType getType() {
        return TYPE;
    }
	//?}

	//? if >=26.4 {
	/*@Override
	public void validate(ValidationContext context) {
	}

	@Override
	public Boolean constantValue(LootItemCondition.ConstantConditionEvaluationContext context) {
		return Boolean.FALSE;
	}
	*///?}
}
