package net.kedgamer.kedsmod.item;

import net.kedgamer.kedsmod.KedsMod;
import net.kedgamer.kedsmod.block.ModBlocks;
import net.kedgamer.kedsmod.item.custom.FuelItem;
import net.kedgamer.kedsmod.item.custom.GemSwordItem;
import net.kedgamer.kedsmod.item.custom.MetalDetectorItem;
import net.kedgamer.kedsmod.item.custom.ModArmorItem;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, KedsMod.MOD_ID);

    public static final RegistryObject<Item> GEM = ITEMS.register("gem",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IMPERFECT_GEM = ITEMS.register("imperfect_gem",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GEM_STICK = ITEMS.register("gem_stick",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> METAL_DETECTOR = ITEMS.register("metal_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(100)));

    public static final RegistryObject<Item> POOP = ITEMS.register("poop",
            () -> new Item(new Item.Properties().food(ModFoods.POOP)));

    public static final RegistryObject<Item> GEM_STAFF = ITEMS.register("gem_staff",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> CONDENSED_COAL = ITEMS.register("condensed_coal",
            () -> new FuelItem(new Item.Properties(), 8192));




    public static final RegistryObject<Item> GEM_SWORD = ITEMS.register("gem_sword",
            () -> new GemSwordItem(ModToolTiers.GEM, 4 , 3, new Item.Properties()));
    public static final RegistryObject<Item> GEM_PICKAXE = ITEMS.register("gem_pickaxe",
            () -> new PickaxeItem(ModToolTiers.GEM, 1 , 3, new Item.Properties()));
    public static final RegistryObject<Item> GEM_AXE = ITEMS.register("gem_axe",
            () -> new AxeItem(ModToolTiers.GEM, 7 , 1, new Item.Properties()));
    public static final RegistryObject<Item> GEM_SHOVEL = ITEMS.register("gem_shovel",
            () -> new ShovelItem(ModToolTiers.GEM, 0 , 0, new Item.Properties()));
    public static final RegistryObject<Item> GEM_HOE = ITEMS.register("gem_hoe",
            () -> new HoeItem(ModToolTiers.GEM, 0 , 0, new Item.Properties()));

    public static final RegistryObject<Item> GEM_HELMET = ITEMS.register("gem_helmet",
            () -> new ModArmorItem(ModArmorMaterials.GEM, ArmorItem.Type.HELMET , new Item.Properties()));
    public static final RegistryObject<Item> GEM_CHESTPLATE = ITEMS.register("gem_chestplate",
            () -> new ArmorItem(ModArmorMaterials.GEM, ArmorItem.Type.CHESTPLATE , new Item.Properties()));
    public static final RegistryObject<Item> GEM_LEGGINGS = ITEMS.register("gem_leggings",
            () -> new ArmorItem(ModArmorMaterials.GEM, ArmorItem.Type.LEGGINGS , new Item.Properties()));
    public static final RegistryObject<Item> GEM_BOOTS = ITEMS.register("gem_boots",
            () -> new ArmorItem(ModArmorMaterials.GEM, ArmorItem.Type.BOOTS , new Item.Properties()));


    public static final RegistryObject<Item> STRAWBERRY_SEEDS = ITEMS.register("strawberry_seeds",
            () -> new ItemNameBlockItem(ModBlocks.STRAWBERRY_CROP.get(),new Item.Properties()));



    public static final RegistryObject<Item> NOISE = ITEMS.register("noise",
            () -> new SwordItem(ModToolTiers.GEM, 694201322 , 0 , new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
