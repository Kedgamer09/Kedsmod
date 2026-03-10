package net.kedgamer.kedsmod.datagen;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.kedgamer.kedsmod.block.custom.StrawberryCropBlock;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, KedsMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.GEM_BLOCK);
        blockWithItem(ModBlocks.IMPERFECT_GEM_BLOCK);
        blockWithItem(ModBlocks.GEM_FROWN);

        blockWithItem(ModBlocks.GEM_ORE);

        blockWithItem(ModBlocks.SOUND_BLOCK);

        stairsBlock(((StairBlock) ModBlocks.GEM_STAIRS.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.GEM_SLAB.get()), blockTexture(ModBlocks.GEM_BLOCK.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));

        buttonBlock(((ButtonBlock) ModBlocks.GEM_BUTTON.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.GEM_PRESSURE_PLATE.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));

        fenceBlock(((FenceBlock) ModBlocks.GEM_FENCE.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));
        fenceGateBlock(((FenceGateBlock) ModBlocks.GEM_FENCE_GATE.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));
        wallBlock(((WallBlock) ModBlocks.GEM_WALL.get()), blockTexture(ModBlocks.GEM_BLOCK.get()));

        doorBlockWithRenderType(((DoorBlock) ModBlocks.GEM_DOOR.get()), modLoc("block/gem_door_bottom"), modLoc("block/gem_door_top"), "cutout");
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.GEM_TRAPDOOR.get()), modLoc("block/gem_trapdoor"), true, "cutout");

        makeStrawberryCrop((CropBlock) ModBlocks.STRAWBERRY_CROP.get(), "strawberry_stage", "strawberry_stage");

        simpleBlockWithItem(ModBlocks.CATMINT.get(), models().cross(blockTexture(ModBlocks.CATMINT.get()).getPath(),
                blockTexture(ModBlocks.CATMINT.get())).renderType("cutout"));
        simpleBlockWithItem(ModBlocks.POTTED_CATMINT.get(), models().singleTexture("potted_catmint", new ResourceLocation("flower_pot_cross"), "plant",
                blockTexture(ModBlocks.CATMINT.get())).renderType("cutout"));
    }

    public void makeStrawberryCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> strawberryStates(state, block, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] strawberryStates(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(((StrawberryCropBlock) block).getAgeProperty()),
                new ResourceLocation(KedsMod.MOD_ID, "block/" + textureName + state.getValue(((StrawberryCropBlock) block).getAgeProperty()))).renderType("cutout"));

        return models;
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
