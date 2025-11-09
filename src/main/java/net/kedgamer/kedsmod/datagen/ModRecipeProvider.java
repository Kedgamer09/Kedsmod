package net.kedgamer.kedsmod.datagen;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.kedgamer.kedsmod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    private static final List<ItemLike> GEM_SMELTABLES = List.of(ModItems.IMPERFECT_GEM.get(),
            ModBlocks.GEM_ORE.get());
    private static final List<ItemLike> GEM_BLOCK_SMELTABLES = List.of(ModBlocks.IMPERFECT_GEM_BLOCK.get());

    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        oreSmelting(pWriter, GEM_SMELTABLES, RecipeCategory.MISC, ModItems.GEM.get(), 0.25f, 200, "gem");
        oreBlasting(pWriter, GEM_SMELTABLES, RecipeCategory.MISC, ModItems.GEM.get(), 0.25f, 100, "gem");
        oreBlasting(pWriter, GEM_BLOCK_SMELTABLES, RecipeCategory.MISC, ModBlocks.IMPERFECT_GEM_BLOCK.get(), 0.25f, 300, "gem");


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_BLOCK.get())
                .pattern("GGG")
                .pattern("GGG")
                .pattern("GGG")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.IMPERFECT_GEM_BLOCK.get())
                .pattern("GGG")
                .pattern("GGG")
                .pattern("GGG")
                .define('G', ModItems.IMPERFECT_GEM.get())
                .unlockedBy(getHasName(ModItems.IMPERFECT_GEM.get()), has(ModItems.IMPERFECT_GEM.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.GEM.get(), 9)
                .requires(ModBlocks.GEM_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.GEM_BLOCK.get()), has(ModBlocks.GEM_BLOCK.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.IMPERFECT_GEM.get(), 9)
                .requires(ModBlocks.IMPERFECT_GEM_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.IMPERFECT_GEM_BLOCK.get()), has(ModBlocks.IMPERFECT_GEM_BLOCK.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CONDENSED_COAL.get())
                .pattern("CCC")
                .pattern("C C")
                .pattern("CCC")
                .define('C', Items.COAL)
                .unlockedBy(getHasName(Items.COAL), has(Items.COAL))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.METAL_DETECTOR.get())
                .pattern("  s")
                .pattern(" sr")
                .pattern("gr ")
                .define('g', ModItems.GEM.get())
                .define('r', Items.REDSTONE)
                .define('s', Items.STICK)
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_STAIRS.get(),6)
                .pattern("  G")
                .pattern(" GG")
                .pattern("GGG")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.GEM_BUTTON.get(), 1)
                .requires(ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_PRESSURE_PLATE.get(),2)
                .pattern("   ")
                .pattern("   ")
                .pattern(" GG")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_TRAPDOOR.get(),2)
                .pattern("   ")
                .pattern("GgG")
                .pattern("GGG")
                .define('G', ModItems.GEM.get())
                .define('g', ModItems.IMPERFECT_GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_FENCE.get(),3)
                .pattern("   ")
                .pattern("GSG")
                .pattern("GSG")
                .define('G', ModItems.GEM.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_FENCE_GATE.get())
                .pattern("   ")
                .pattern("SGS")
                .pattern("SGS")
                .define('G', ModItems.GEM.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_WALL.get(),6)
                .pattern("GGG")
                .pattern("GGG")
                .pattern("   ")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_SLAB.get(),6)
                .pattern("   ")
                .pattern("GGG")
                .pattern("   ")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_DOOR.get(),3)
                .pattern(" GG")
                .pattern(" GG")
                .pattern(" GG")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_STICK.get(),4)
                .pattern("   ")
                .pattern("  G")
                .pattern("  G")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_HELMET.get())
                .pattern("   ")
                .pattern("GGG")
                .pattern("G G")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_CHESTPLATE.get())
                .pattern("G G")
                .pattern("GGG")
                .pattern("GGG")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_LEGGINGS.get())
                .pattern("GGG")
                .pattern("G G")
                .pattern("G G")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_BOOTS.get())
                .pattern("   ")
                .pattern("G G")
                .pattern("G G")
                .define('G', ModItems.GEM.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);



        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_SWORD.get())
                .pattern(" G ")
                .pattern(" G ")
                .pattern(" S ")
                .define('G', ModItems.GEM.get())
                .define('S', ModItems.GEM_STICK.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_PICKAXE.get())
                .pattern("GGG")
                .pattern(" S ")
                .pattern(" S ")
                .define('G', ModItems.GEM.get())
                .define('S', ModItems.GEM_STICK.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_AXE.get())
                .pattern("GG ")
                .pattern("GS ")
                .pattern(" S ")
                .define('G', ModItems.GEM.get())
                .define('S', ModItems.GEM_STICK.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_SHOVEL.get())
                .pattern(" G ")
                .pattern(" S ")
                .pattern(" S ")
                .define('G', ModItems.GEM.get())
                .define('S', ModItems.GEM_STICK.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GEM_HOE.get())
                .pattern("GG ")
                .pattern(" S ")
                .pattern(" S ")
                .define('G', ModItems.GEM.get())
                .define('S', ModItems.GEM_STICK.get())
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GEM_FROWN.get())
                .pattern("GGG")
                .pattern("GNG")
                .pattern("GGG")
                .define('G', ModItems.GEM.get())
                .define('N', Items.NETHERITE_BLOCK)
                .unlockedBy(getHasName(ModItems.GEM.get()), has(ModItems.GEM.get()))
                .save(pWriter);


    }


    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult,
                    pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer, KedsMod.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }

    }
}
