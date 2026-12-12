package de.etzm.hacks.module.modules;

import de.etzm.hacks.module.Category;
import de.etzm.hacks.module.Module;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.lwjgl.glfw.GLFW;

/** Laesst Spieler und Mobs durch Waende leuchten (Glow-Umriss). Siehe MinecraftMixin. */
public class Esp extends Module {
	public Esp() {
		super("ESP", "Spieler und Mobs durch Waende sehen", Category.RENDER, GLFW.GLFW_KEY_K);
	}

	public boolean shouldGlow(Entity entity) {
		return entity instanceof LivingEntity && entity != mc.player;
	}
}
