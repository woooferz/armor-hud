package dev.wooferz.armorhud.config;

import dev.isxander.yacl3.api.NameableEnum;
import net.minecraft.network.chat.Component;

public enum ArmorHudAnchor implements NameableEnum {
    TOP,
    MIDDLE,
    BOTTOM,
    ;

    @Override
    public Component getDisplayName() {
        if (this == TOP) {
            return Component.literal("Top Anchor");
        } else if (this == MIDDLE) {
            return Component.literal("Middle Anchor");
        } else {
            return Component.literal("Bottom Anchor");
        }
    }
}
