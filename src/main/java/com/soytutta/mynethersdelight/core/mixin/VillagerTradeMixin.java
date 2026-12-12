//? if >=26.1.2 {
/*package com.soytutta.mynethersdelight.core.mixin;

import com.soytutta.mynethersdelight.common.MNDConfiguration;
import com.soytutta.mynethersdelight.common.enchantment.PoachingFilter;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
@Mixin(VillagerTrade.class)
public class VillagerTradeMixin {

	@Inject(method = "getOffer", at = @At("RETURN"), cancellable = true)
	private void mynethersdelightrefabricated$filterPoaching(LootContext lootContext, CallbackInfoReturnable<MerchantOffer> cir) {
		if (MNDConfiguration.enablePoachingInVillagerTrades()) return;

		MerchantOffer offer = cir.getReturnValue();
		if (offer == null) return;
		if (PoachingFilter.hasPoaching(offer.getResult())) {
			cir.setReturnValue(null);
		}
	}
}
*///?}
