package net.kedgamer.kedsmod.datagen;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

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
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
