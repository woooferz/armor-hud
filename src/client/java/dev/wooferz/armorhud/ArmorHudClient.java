package dev.wooferz.armorhud;

import dev.wooferz.armorhud.element.ArmorHudElement;
import dev.wooferz.hudlib.HudManager;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class ArmorHudClient implements ClientModInitializer {
	public static final String MOD_ID = "armor-hud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		HudManager.registerHudElement(new ArmorHudElement());
	}
}