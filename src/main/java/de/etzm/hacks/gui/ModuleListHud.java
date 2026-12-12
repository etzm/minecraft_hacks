package de.etzm.hacks.gui;

import de.etzm.hacks.module.Module;
import de.etzm.hacks.module.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Zeigt oben links den Client-Namen und alle aktiven Module. */
public class ModuleListHud implements HudElement {
	@Override
	public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker delta) {
		Minecraft mc = Minecraft.getInstance();
		Font font = mc.font;
		int y = 4;
		g.text(font, "MC Hacks", 4, y, 0xFF55FFFF, true);
		y += font.lineHeight + 2;
		for (Module m : ModuleManager.all()) {
			if (!m.isEnabled()) continue;
			g.text(font, m.getName(), 4, y, 0xFFFFFFFF, true);
			y += font.lineHeight + 1;
		}
	}
}
