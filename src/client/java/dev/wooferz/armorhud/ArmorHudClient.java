package dev.wooferz.armorhud;

import dev.wooferz.armorhud.element.ArmorHudElement;
import dev.wooferz.hudlib.HudManager;
import net.fabricmc.api.ClientModInitializer;

public class ArmorHudClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HudManager.registerHudElement(new ArmorHudElement());
	}
}