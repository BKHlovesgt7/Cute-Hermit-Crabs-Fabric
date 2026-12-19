package net.zestyblaze.cutehermitcrabs.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.zestyblaze.cutehermitcrabs.config.CHCConfig;

import java.util.function.Consumer;

public class HermitCrabShellItem extends Item {
    public HermitCrabShellItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.accept(Component.translatable("item.modifiers.sneaking").withStyle(ChatFormatting.GRAY));
        tooltipComponents.accept(Component.translatable("attribute.modifier.plus").withStyle(ChatFormatting.BLUE)
                .append(MobEffects.RESISTANCE.value().getDisplayName().copy().withStyle(ChatFormatting.BLUE))
                .append(" ")
                .append(Component.translatable("potion.potency." + (CHCConfig.resistanceLevel - 1)).withStyle(ChatFormatting.BLUE)));
        super.appendHoverText(itemStack, context, tooltipDisplay, tooltipComponents, isAdvanced);
    }
}
