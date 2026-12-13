//? if <26.1.2 {
package com.soytutta.mynethersdelight.core.mixin;

import com.soytutta.mynethersdelight.common.MNDConfiguration;
import com.soytutta.mynethersdelight.common.enchantment.PoachingFilter;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=1.21.11 {
/*import net.minecraft.server.level.ServerLevel;
*///?}

@MixinEnvironment(type = MixinEnvironment.Env.MAIN)
@Mixin(targets = "net.minecraft.world.entity.npc.VillagerTrades$EnchantBookForEmeralds")
public class EnchantBookForEmeraldsMixin {

	//? if >=1.21.11 {
	/*@Inject(method = "getOffer", at = @At("RETURN"), cancellable = true)
	private void mynethersdelightrefabricated$filterPoaching(ServerLevel level, Entity entity, RandomSource random, CallbackInfoReturnable<MerchantOffer> cir) {
		filterPoaching(cir);
	}
	*///? } else {
	@Inject(method = "getOffer", at = @At("RETURN"), cancellable = true)
	private void mynethersdelightrefabricated$filterPoaching(Entity entity, RandomSource random, CallbackInfoReturnable<MerchantOffer> cir) {
		filterPoaching(cir);
	}
	//?}

	private static void filterPoaching(CallbackInfoReturnable<MerchantOffer> cir) {
		if (MNDConfiguration.enablePoachingInVillagerTrades()) return;

		MerchantOffer offer = cir.getReturnValue();
		if (offer == null) return;
		if (PoachingFilter.hasPoaching(offer.getResult())) {
			cir.setReturnValue(null);
		}
	}
}
//?}
