package net.kedgamer.kedsmod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties POOP = new FoodProperties.Builder()
            .fast()
            .alwaysEat()
            .nutrition(10)
            .saturationMod(20)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 600), 1f)
            .build();
}
