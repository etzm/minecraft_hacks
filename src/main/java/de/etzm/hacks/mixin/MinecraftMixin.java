package de.etzm.hacks.mixin;

import de.etzm.hacks.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ESP: Lebewesen bekommen den Glow-Umriss, der durch Waende sichtbar ist. */
@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
	private void mchacks$esp(Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if (ModuleManager.ESP.isEnabled() && ModuleManager.ESP.shouldGlow(entity)) {
			cir.setReturnValue(true);
		}
	}
}
