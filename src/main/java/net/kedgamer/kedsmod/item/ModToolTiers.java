package net.kedgamer.kedsmod.item;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.util.ModTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    public static final Tier GEM = TierSortingRegistry.registerTier(
            new ForgeTier(5, 3000, 15f, 4f, 25,
                    ModTags.Blocks.NEEDS_GEM_TOOL, () -> Ingredient.of(ModItems.GEM.get())),
            new ResourceLocation(KedsMod.MOD_ID, "gem"), List.of(Tiers.NETHERITE), List.of());


}
