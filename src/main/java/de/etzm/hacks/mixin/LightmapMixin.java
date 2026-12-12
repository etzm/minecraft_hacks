package de.etzm.hacks.mixin;

import de.etzm.hacks.module.ModuleManager;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Fullbright (und X-Ray): Lichtkarte wie bei Nachtsicht mit voller Helligkeit. */
@Mixin(LightmapRenderStateExtractor.class)
public class LightmapMixin {
	@Inject(method = "extract", at = @At("TAIL"))
	private void mchacks$fullbright(LightmapRenderState renderState, float partialTicks, CallbackInfo ci) {
		if (ModuleManager.FULLBRIGHT.isEnabled() || ModuleManager.XRAY.isEnabled()) {
			renderState.nightVisionEffectIntensity = 1.0F;
			renderState.brightness = 1.0F;
		}
	}
}
