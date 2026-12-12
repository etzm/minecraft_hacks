package de.etzm.hacks.module.modules;

import de.etzm.hacks.module.Category;
import de.etzm.hacks.module.Module;
import org.lwjgl.glfw.GLFW;

/** Alles taghell. Die eigentliche Arbeit macht LightmapMixin. */
public class Fullbright extends Module {
	public Fullbright() {
		super("Fullbright", "Macht alles hell wie mit Nachtsicht", Category.RENDER, GLFW.GLFW_KEY_G);
	}
}
