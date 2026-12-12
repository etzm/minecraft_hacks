package de.etzm.hacks.module;

import net.minecraft.client.Minecraft;

/**
 * Basisklasse fuer alle Module. Ein Modul ist an/aus und bekommt jeden
 * Client-Tick onTick() aufgerufen, solange es an ist.
 */
public abstract class Module {
	protected static final Minecraft mc = Minecraft.getInstance();

	private final String name;
	private final String description;
	private final Category category;
	/** GLFW-Tastencode, -1 = keine Taste. */
	private final int defaultKey;
	private boolean enabled;

	protected Module(String name, String description, Category category, int defaultKey) {
		this.name = name;
		this.description = description;
		this.category = category;
		this.defaultKey = defaultKey;
	}

	public String getName() { return name; }
	public String getDescription() { return description; }
	public Category getCategory() { return category; }
	public int getDefaultKey() { return defaultKey; }
	public boolean isEnabled() { return enabled; }

	public void toggle() {
		setEnabled(!enabled);
	}

	public void setEnabled(boolean value) {
		if (value == enabled) return;
		enabled = value;
		if (enabled) onEnable(); else onDisable();
	}

	protected void onEnable() {}
	protected void onDisable() {}
	public void onTick() {}
}
