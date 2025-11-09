package net.kedgamer.kedsmod.datagen;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.kedgamer.kedsmod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, KedsMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(ModTags.Blocks.METAL_DETECTOR_VALUABLES)
                .add(ModBlocks.GEM_ORE.get()).addTag(Tags.Blocks.ORES);

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.GEM_BLOCK.get())
                .add(ModBlocks.IMPERFECT_GEM_BLOCK.get())
                .add(ModBlocks.GEM_ORE.get())
                .add(ModBlocks.SOUND_BLOCK.get())
                .add(ModBlocks.GEM_DOOR.get())
                .add(ModBlocks.GEM_FENCE.get())
                .add(ModBlocks.GEM_BUTTON.get())
                .add(ModBlocks.GEM_WALL.get())
                .add(ModBlocks.GEM_STAIRS.get())
                .add(ModBlocks.GEM_SLAB.get())
                .add(ModBlocks.GEM_PRESSURE_PLATE.get())
                .add(ModBlocks.GEM_FENCE_GATE.get());

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.GEM_BLOCK.get())
                .add(ModBlocks.IMPERFECT_GEM_BLOCK.get())
                .add(ModBlocks.GEM_ORE.get());

        this.tag(ModTags.Blocks.NEEDS_GEM_TOOL)
                .add(ModBlocks.SOUND_BLOCK.get())
                .add(ModBlocks.GEM_DOOR.get())
                .add(ModBlocks.GEM_FENCE.get())
                .add(ModBlocks.GEM_BUTTON.get())
                .add(ModBlocks.GEM_WALL.get())
                .add(ModBlocks.GEM_STAIRS.get())
                .add(ModBlocks.GEM_SLAB.get())
                .add(ModBlocks.GEM_PRESSURE_PLATE.get())
                .add(ModBlocks.GEM_FENCE_GATE.get());

        this.tag(BlockTags.FENCES)
                .add(ModBlocks.GEM_FENCE.get());
        this.tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.GEM_FENCE_GATE.get());
        this.tag(BlockTags.WALLS)
                .add(ModBlocks.GEM_WALL.get());
    }
}
