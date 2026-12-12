package de.etzm.hacks;

import de.etzm.hacks.gui.ModuleListHud;
import de.etzm.hacks.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HacksClient implements ClientModInitializer {
	public static final String MOD_ID = "mchacks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitializeClient() {
		ModuleManager.registerKeys();
		ClientTickEvents.END_CLIENT_TICK.register(ModuleManager::onTick);
		HudElementRegistry.addLast(id("module_list"), new ModuleListHud());
		LOGGER.info("MC Hacks geladen: {} Module", ModuleManager.all().size());
	}
}
