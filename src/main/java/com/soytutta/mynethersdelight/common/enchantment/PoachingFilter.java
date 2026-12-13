package com.soytutta.mynethersdelight.common.enchantment;

import com.soytutta.mynethersdelight.common.tag.MNDTags;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jetbrains.annotations.Nullable;

public final class PoachingFilter {

	private PoachingFilter() {
	}

	public static boolean isPoaching(Holder<Enchantment> holder) {
		return holder.is(MNDTags.POACHING_ENCHANTMENT);
	}

	public static boolean isPoaching(EnchantmentInstance instance) {
		//? if >=1.21.11 {
		/*return isPoaching(instance.enchantment());
		*///?} else {
		return isPoaching(instance.enchantment);
		//?}
	}

	public static boolean hasPoaching(ItemStack stack) {
		return containsPoaching(stack.get(DataComponents.ENCHANTMENTS)) || containsPoaching(stack.get(DataComponents.STORED_ENCHANTMENTS));
	}

	private static boolean containsPoaching(@Nullable ItemEnchantments enchantments) {
		if (enchantments == null) return false;
		for (Holder<Enchantment> holder : enchantments.keySet()) {
			if (isPoaching(holder)) return true;
		}
		return false;
	}
}
