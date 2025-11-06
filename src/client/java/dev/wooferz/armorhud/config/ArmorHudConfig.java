package dev.wooferz.armorhud.config;

import dev.wooferz.hudlib.hud.HUDConfig;

import java.awt.*;

public class ArmorHudConfig extends HUDConfig {
    public Boolean durabilityColor = false;
    public Color color = Color.WHITE;
    public Color bgColor = new Color(0x99000000, true);
    public Boolean chroma = false;
    public Boolean durabilityValue = false;
    public Boolean compactDisplay = false;
    public ArmorHudAnchor compactAnchor = ArmorHudAnchor.TOP;
}
