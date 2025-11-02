package dev.wooferz.armorhud.element;

import dev.wooferz.armorhud.ArmorHud;
import dev.wooferz.hudlib.HudAnchor;
import dev.wooferz.hudlib.hud.HUDElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ArmorHudElement extends HUDElement {
    public ArmorHudElement() {
        super("Armor HUD", 10, 0, 30, 58, 1, ArmorHud.MOD_ID, "armor-hud", HudAnchor.HorizontalAnchor.RIGHT, HudAnchor.VerticalAnchor.MIDDLE);
    }
    @Override
    public void render(int x, int y, int width, int height, GuiGraphics graphics, float v) {

        Minecraft mc = Minecraft.getInstance();

        if (mc.player != null) {
            Inventory inv = mc.player.getInventory();

            graphics.renderItem(new ItemStack(Items.IRON_HELMET), x + 1, y + 1);
            graphics.renderItem(new ItemStack(Items.IRON_CHESTPLATE), x + 1, y + 1 + 15);
            graphics.renderItem(new ItemStack(Items.IRON_LEGGINGS), x + 1, y + 1 + 15*2);
            graphics.renderItem(new ItemStack(Items.IRON_BOOTS), x + 1, y + 1 + 15*3);

        }

    }

}
