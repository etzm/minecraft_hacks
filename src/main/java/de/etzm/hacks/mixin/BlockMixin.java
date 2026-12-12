package de.etzm.hacks.mixin;

import de.etzm.hacks.module.ModuleManager;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** X-Ray: sichtbare Bloecke zeigen alle Seiten, auch wenn Stein daneben liegt. */
@Mixin(Block.class)
public class BlockMixin {
	@Inject(method = "shouldRenderFace", at = @At("HEAD"), cancellable = true)
	private static void mchacks$xrayFaces(BlockState state, BlockState neighborState, Direction direction,
			CallbackInfoReturnable<Boolean> cir) {
		if (ModuleManager.XRAY.isEnabled()) {
			cir.setReturnValue(ModuleManager.XRAY.isVisible(state));
		}
	}
}
