package de.etzm.hacks.module.modules;

import java.util.Set;

import de.etzm.hacks.module.Category;
import de.etzm.hacks.module.Module;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.lwjgl.glfw.GLFW;

/**
 * Blendet alle Bloecke ausser Erzen und ein paar interessanten Bloecken aus.
 * Die Arbeit machen SectionCompilerMixin und BlockMixin.
 */
public class XRay extends Module {
	private static final Set<Block> VISIBLE = Set.of(
		Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE,
		Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
		Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE,
		Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE, Blocks.NETHER_GOLD_ORE,
		Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
		Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
		Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
		Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
		Blocks.NETHER_QUARTZ_ORE, Blocks.ANCIENT_DEBRIS,
		Blocks.SPAWNER, Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.BARREL,
		Blocks.LAVA
	);

	public XRay() {
		super("X-Ray", "Nur Erze und Truhen sichtbar", Category.WORLD, GLFW.GLFW_KEY_J);
	}

	public boolean isVisible(BlockState state) {
		return VISIBLE.contains(state.getBlock());
	}

	@Override
	protected void onEnable() {
		reloadChunks();
	}

	@Override
	protected void onDisable() {
		reloadChunks();
	}

	private void reloadChunks() {
		if (mc.level != null) mc.levelExtractor.allChanged();
	}
}
