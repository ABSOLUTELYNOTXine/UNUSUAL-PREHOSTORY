package com.barlinc.unusual_prehistory.items;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

public class RelicItem extends Item {

    private final int ageType;
    private final int minAge;
    private final int maxAge;

    public RelicItem(int ageType, int minAge, int maxAge, Properties properties) {
        super(properties.stacksTo(64).rarity(Rarity.RARE));
        this.ageType = ageType;
        this.minAge = minAge;
        this.maxAge = maxAge;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        tooltip.add(Component.translatable(this.getDescriptionId() + ".desc").withStyle(ChatFormatting.GRAY));

        int age = getAge(stack);
        if (age <= 0) {
            return;
        }

        tooltip.add(Component.literal(this.formatAge(age)).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        super.appendHoverText(stack, level, tooltip, flag);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, @NotNull Entity entity, int slot, boolean selected) {
        if (level.isClientSide) {
            return;
        }

        CompoundTag tag = stack.getOrCreateTag();
        if (!tag.contains("Age", Tag.TAG_INT)) {
            tag.putInt("Age", this.normalized(level.getRandom(), minAge, maxAge));
        }
    }

    public static int getAge(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.contains("Age", Tag.TAG_INT) ? tag.getInt("Age") : 0;
    }

    private String formatAge(int age) {
        return switch (ageType) {
            case 0 -> age + " CE";
            case 1 -> age + " BCE";
            case 2 -> age + " KYA";
            case 3 -> age + " MYA";
            case 4 -> this.roundAge(age) + " BYA";
            default -> String.valueOf(age);
        };
    }

    private String roundAge(int age) {
        String value = String.format(Locale.ROOT, "%.1f", age / 10.0D);
        return value.replaceAll("\\.?0+$", "");
    }

    private int normalized(RandomSource random, int min, int max) {
        double mean = (min + max) / 2.0D;
        double deviation = (max - min) / 6.0D;
        return Mth.clamp((int) (mean + random.nextGaussian() * deviation), min, max);
    }
}
