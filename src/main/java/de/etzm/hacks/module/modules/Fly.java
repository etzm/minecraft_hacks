package de.etzm.hacks.module.modules;

import de.etzm.hacks.module.Category;
import de.etzm.hacks.module.Module;
import net.minecraft.world.entity.player.Abilities;
import org.lwjgl.glfw.GLFW;

/**
 * Kreativ-Flug im Ueberlebensmodus.
 * Auf dem Server muss dafuer allow-flight=true gesetzt sein, sonst kickt Paper.
 */
public class Fly extends Module {
	public Fly() {
		super("Fly", "Fliegen wie im Kreativmodus (Leertaste doppelt)", Category.MOVEMENT, GLFW.GLFW_KEY_H);
	}

	@Override
	public void onTick() {
		Abilities abilities = mc.player.getAbilities();
		abilities.mayfly = true;
	}

	@Override
	protected void onDisable() {
		if (mc.player == null) return;
		Abilities abilities = mc.player.getAbilities();
		if (!mc.player.isCreative() && !mc.player.isSpectator()) {
			abilities.mayfly = false;
			abilities.flying = false;
		}
	}
}
