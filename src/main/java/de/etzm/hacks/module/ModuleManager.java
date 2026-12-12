package de.etzm.hacks.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mojang.blaze3d.platform.InputConstants;
import de.etzm.hacks.HacksClient;
import de.etzm.hacks.module.modules.Esp;
import de.etzm.hacks.module.modules.Fly;
import de.etzm.hacks.module.modules.Fullbright;
import de.etzm.hacks.module.modules.XRay;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

/** Haelt alle Module, ihre Tasten und ruft sie jeden Tick auf. */
public final class ModuleManager {
	private static final List<Module> MODULES = new ArrayList<>();
	private static final Map<Module, KeyMapping> KEYS = new HashMap<>();

	public static final Fullbright FULLBRIGHT = add(new Fullbright());
	public static final Fly FLY = add(new Fly());
	public static final XRay XRAY = add(new XRay());
	public static final Esp ESP = add(new Esp());

	private ModuleManager() {}

	private static <T extends Module> T add(T module) {
		MODULES.add(module);
		return module;
	}

	public static List<Module> all() {
		return Collections.unmodifiableList(MODULES);
	}

	/** Registriert pro Modul eine Taste unter Optionen > Steuerung > "MC Hacks". */
	public static void registerKeys() {
		KeyMapping.Category category = KeyMapping.Category.register(HacksClient.id("modules"));
		for (Module m : MODULES) {
			KeyMapping key = new KeyMapping(
				"key.mchacks." + m.getName().toLowerCase(),
				InputConstants.Type.KEYSYM,
				m.getDefaultKey() < 0 ? InputConstants.UNKNOWN.getValue() : m.getDefaultKey(),
				category
			);
			KEYS.put(m, KeyMappingHelper.registerKeyMapping(key));
		}
	}

	public static void onTick(Minecraft mc) {
		for (Module m : MODULES) {
			KeyMapping key = KEYS.get(m);
			while (key != null && key.consumeClick()) {
				m.toggle();
				if (mc.player != null) {
					mc.player.sendOverlayMessage(Component.literal(
						m.getName() + (m.isEnabled() ? " §aan" : " §caus")));
				}
			}
		}
		if (mc.player == null || mc.level == null) return;
		for (Module m : MODULES) {
			if (m.isEnabled()) m.onTick();
		}
	}
}
