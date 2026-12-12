package de.etzm.hacks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import de.etzm.hacks.module.ModuleManager;
import net.minecraft.client.renderer.chunk.RenderSectionRegion;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** X-Ray: beim Bauen der Chunk-Meshes alle uninteressanten Bloecke wie Luft behandeln. */
@Mixin(SectionCompiler.class)
public class SectionCompilerMixin {
	@WrapOperation(
		method = "compile",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/chunk/RenderSectionRegion;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"
		)
	)
	private BlockState mchacks$xray(RenderSectionRegion region, BlockPos pos, Operation<BlockState> original) {
		BlockState state = original.call(region, pos);
		if (ModuleManager.XRAY.isEnabled() && !ModuleManager.XRAY.isVisible(state)) {
			return Blocks.AIR.defaultBlockState();
		}
		return state;
	}
}
