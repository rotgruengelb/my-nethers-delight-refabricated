package com.soytutta.mynethersdelight.core.mixin;

import com.soytutta.mynethersdelight.common.MNDConfiguration;
import com.soytutta.mynethersdelight.common.enchantment.PoachingFilter;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

//? if >=26.4 {
/*import net.minecraft.core.HolderGetter;
*///?} else {
import net.minecraft.core.RegistryAccess;
//?}

@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
@Mixin(EnchantmentMenu.class)
public class EnchantmentMenuMixin {

	//? if >=26.4 {
	/*@Inject(method = "getEnchantmentList", at = @At("RETURN"), cancellable = true)
	private void mynethersdelightrefabricated$filterPoaching(HolderGetter.Provider access, ItemStack itemStack, int slot, int cost, CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
		filterPoaching(cir);
	}
	*///? } else {
	@Inject(method = "getEnchantmentList", at = @At("RETURN"), cancellable = true)
	private void mynethersdelightrefabricated$filterPoaching(RegistryAccess registryAccess, ItemStack itemStack, int slot, int cost, CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
		filterPoaching(cir);
	}
	//?}

	private static void filterPoaching(CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
		if (MNDConfiguration.enablePoachingInEnchantingTable()) return;

		List<EnchantmentInstance> enchantments = cir.getReturnValue();
		if (enchantments == null || enchantments.isEmpty()) return;

		List<EnchantmentInstance> filtered = new ArrayList<>(enchantments);
		filtered.removeIf(instance -> PoachingFilter.isPoaching(instance));
		cir.setReturnValue(filtered);
	}
}
