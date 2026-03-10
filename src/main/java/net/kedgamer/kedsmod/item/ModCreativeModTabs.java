package net.kedgamer.kedsmod.item;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KedsMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TESTING_TAB = CREATIVE_MODE_TABS.register("testing_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.GEM.get()))
                    .title(Component.translatable("creativetab.testing_tab"))
                    .displayItems((itemDisplayParameters, pOutput) -> {

                        pOutput.accept(ModItems.GEM.get());
                        pOutput.accept(ModItems.IMPERFECT_GEM.get());
                        pOutput.accept(ModItems.GEM_STICK.get());

                        pOutput.accept(ModItems.METAL_DETECTOR.get());

                        //pOutput.accept(Items.DIAMOND); //add a vanilla item

                        pOutput.accept(ModItems.POOP.get());
                        pOutput.accept(ModItems.CONDENSED_COAL.get());
                        pOutput.accept(ModItems.GEM_STAFF.get());

                        pOutput.accept(ModItems.GEM_SWORD.get());
                        pOutput.accept(ModItems.GEM_PICKAXE.get());
                        pOutput.accept(ModItems.GEM_AXE.get());
                        pOutput.accept(ModItems.GEM_SHOVEL.get());
                        pOutput.accept(ModItems.GEM_HOE.get());

                        pOutput.accept(ModItems.NOISE.get());

                        pOutput.accept(ModItems.GEM_HELMET.get());
                        pOutput.accept(ModItems.GEM_CHESTPLATE.get());
                        pOutput.accept(ModItems.GEM_LEGGINGS.get());
                        pOutput.accept(ModItems.GEM_BOOTS.get());

                        pOutput.accept(ModItems.STRAWBERRY_SEEDS.get());

                        pOutput.accept(ModBlocks.IMPERFECT_GEM_BLOCK.get());
                        pOutput.accept(ModBlocks.GEM_BLOCK.get());
                        pOutput.accept(ModBlocks.GEM_ORE.get());
                        pOutput.accept(ModBlocks.GEM_FROWN.get());

                        pOutput.accept(ModBlocks.SOUND_BLOCK.get());

                        pOutput.accept(ModBlocks.GEM_STAIRS.get());
                        pOutput.accept(ModBlocks.GEM_BUTTON.get());
                        pOutput.accept(ModBlocks.GEM_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.GEM_TRAPDOOR.get());
                        pOutput.accept(ModBlocks.GEM_FENCE.get());
                        pOutput.accept(ModBlocks.GEM_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.GEM_WALL.get());
                        pOutput.accept(ModBlocks.GEM_SLAB.get());
                        pOutput.accept(ModBlocks.GEM_DOOR.get());

                        pOutput.accept(ModBlocks.CATMINT.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register((eventBus));
    }

}
