package dev.wooferz.armorhud.element;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.impl.controller.TickBoxControllerBuilderImpl;
import dev.wooferz.armorhud.ArmorHud;
import dev.wooferz.armorhud.config.ArmorHudAnchor;
import dev.wooferz.armorhud.config.ArmorHudConfig;
import dev.wooferz.hudlib.HudAnchor;
import dev.wooferz.hudlib.hud.HUDConfig;
import dev.wooferz.hudlib.hud.HUDElement;
import dev.wooferz.hudlib.utils.TextUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.awt.*;


public class ArmorHudElement extends HUDElement {

    private boolean inEditor = false;

    public ArmorHudConfig config = new ArmorHudConfig();

    public ArmorHudElement() {
        super("Armor HUD", 10, 0, 48, 70, 1, ArmorHud.MOD_ID, "armor-hud", HudAnchor.HorizontalAnchor.RIGHT, HudAnchor.VerticalAnchor.MIDDLE);
    }
    @Override
    public void render(int x, int y, int width, int height, GuiGraphics graphics, float v) {

        Minecraft mc = Minecraft.getInstance();

        int distance = 17;

        if (mc.player != null) {
            Inventory inv = mc.player.getInventory();

            ItemStack helmet = inv.getItem(39);
            ItemStack chest = inv.getItem(38);
            ItemStack leggings = inv.getItem(37);
            ItemStack boots = inv.getItem(36);

            boolean armorEmpty = (helmet.isEmpty() && chest.isEmpty() && leggings.isEmpty() && boots.isEmpty());

            if (armorEmpty && inEditor) {
                helmet = new ItemStack(Items.DIAMOND_HELMET);
                chest = new ItemStack(Items.DIAMOND_CHESTPLATE);
                leggings = new ItemStack(Items.DIAMOND_LEGGINGS);
                boots = new ItemStack(Items.DIAMOND_BOOTS);
            }

            ItemStack[] armor = {helmet, chest, leggings, boots};

            int armourAmount = 0;
            for (ItemStack itemStack : armor) {
                if (!itemStack.isEmpty()) {
                    armourAmount++;
                }
            }
            int startY = 0;
            if (config.compactDisplay) {
                if (config.compactAnchor == ArmorHudAnchor.BOTTOM) {
                    startY = 70 - (armourAmount * distance + 2);
                } else if (config.compactAnchor == ArmorHudAnchor.MIDDLE) {
                    startY = 35 - (armourAmount * distance + 2) / 2;
                }
            }

            int heightNegate = 0;
            for (ItemStack itemStack : armor) {
                if (config.compactDisplay && itemStack.isEmpty()) {
                    heightNegate += distance;
                }
            }
            if (!armorEmpty || inEditor) {
                int argb = (config.bgColor.getAlpha() << 24) | (config.bgColor.getRed() << 16) | (config.bgColor.getGreen() << 8) | config.bgColor.getBlue();

                graphics.fill(x, startY+y, x + width, startY+(y + height - heightNegate), argb);

            }

            int actualY = 0;
            for (ItemStack itemStack : armor) {
                int itemX = x + 2;
                int itemY = y + 2 + distance * actualY;

                int textX = x + 20;
                int textY = y + 6 + distance * actualY;

                graphics.renderItem(itemStack, itemX, startY+itemY);

                if (config.chroma) {
                    TextUtils.drawText(graphics, mc.font, getDurabilityString(itemStack).getString(), textX, startY+textY, 0x000000, true, false, true);
                } else {
                    graphics.drawString(mc.font, getDurabilityString(itemStack), textX, startY+textY, 0xffffffff);
                }

                if (!config.compactDisplay || !itemStack.isEmpty()) {
                    actualY += 1;
                }

            }



        }


    }

    private Component getDurabilityString(ItemStack item) {
        if (item.isDamageableItem()) {

            int maxDurability = item.getMaxDamage();
            int durability = maxDurability - item.getDamageValue();
            Integer percentage = Integer.valueOf((int) (((float) durability) / ((float) maxDurability) * 100));

            ChatFormatting color;
            Integer color2 = null;
            if (config.durabilityColor) {
                color = ChatFormatting.DARK_GREEN;
                if (percentage < 20) {
                    color = ChatFormatting.RED;
                } else if (percentage < 50) {
                    color = ChatFormatting.YELLOW;
                } else if (percentage < 80) {
                    color = ChatFormatting.GREEN;
                }
            } else {
                color = ChatFormatting.WHITE;
                color2 = (config.color.getAlpha() << 24) | (config.color.getRed() << 16) | (config.color.getGreen() << 8) | config.color.getBlue();
            }
            String text = percentage.toString() + "%";
            if (config.durabilityValue) {
                text = String.valueOf(durability);
            }

            Component component = Component.literal(text).withStyle(color);
            if (color2 != null) {
                component = component.copy().withStyle(Style.EMPTY.withColor(color2));
            }

            return component;

        } else {
            return Component.empty();
        }


    }

    @Override
    public void editorClosed() {
        inEditor = false;
    }

    @Override
    public void editorOpened() {
        inEditor = true;
    }

    @Override
    public Class<?> getConfigType() {
        return ArmorHudConfig.class;
    }

    @Override
    public HUDConfig getConfig() {
        return config;
    }

    @Override
    public void setConfig(HUDConfig config) {
        if (config != null) {
            if (config instanceof ArmorHudConfig) {
                this.config = (ArmorHudConfig) config;
            }
        }
    }

    @Override
    public OptionGroup generateConfig() {
        OptionGroup optionGroup = OptionGroup.createBuilder()
                .name(Component.literal(displayName))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.literal("Durability Color"))
                        .binding(false,
                                () -> config.durabilityColor,
                                value -> config.durabilityColor = value)
                        .controller(TickBoxControllerBuilderImpl::new)
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.literal("Text Color"))
                        .binding(Color.WHITE,
                                () -> config.color,
                                newColor -> config.color = newColor)
                        .controller(ColorControllerBuilder::create)
                        .build()
                )
                .option(Option.<Color>createBuilder()
                        .name(Component.literal("Background Color"))
                        .binding(new Color(0x99000000, true),
                                () -> config.bgColor,
                                newColor -> config.bgColor = newColor)
                        .controller(opt -> ColorControllerBuilder.create(opt)
                                .allowAlpha(true))
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                                .name(Component.literal("Chroma"))
                                .binding(
                                        false,
                                        () -> config.chroma,
                                        newValue -> config.chroma = newValue
                                )
                                .controller(TickBoxControllerBuilderImpl::new)
                                .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.literal("Durability Value"))
                        .binding(false,
                                () -> config.durabilityValue,
                                value -> config.durabilityValue = value)
                        .controller(TickBoxControllerBuilderImpl::new)
                        .build())
                .option(Option.<Boolean>createBuilder()
                        .name(Component.literal("Compact Display"))
                        .binding(false,
                                () -> config.compactDisplay,
                                value -> config.compactDisplay = value)
                        .controller(TickBoxControllerBuilderImpl::new)
                        .build())
                .option(Option.<ArmorHudAnchor>createBuilder()
                        .name(Component.literal("Compact Display Anchor"))
                        .binding(ArmorHudAnchor.TOP,
                                () -> config.compactAnchor,
                                value -> config.compactAnchor = value)
                        .controller(opt -> EnumControllerBuilder.create(opt)
                                .enumClass(ArmorHudAnchor.class)
                        )
                        .build())
                .build();

        return optionGroup;
    }

}
