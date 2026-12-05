package com.bucketstar.damageloot;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DamageLoot.MODID);

    public static final RegistryObject<Item> STARFALL_BLADE = ITEMS.register("starfall_blade",
            () -> new SwordItem(Tiers.NETHERITE, 18, -2.2f, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> VOID_EDGE = ITEMS.register("void_edge",
            () -> new SwordItem(Tiers.NETHERITE, 13, -1.8f, new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> TITAN_HELMET = ITEMS.register("titan_helmet",
            () -> new ArmorItem(ModArmorMaterials.TITAN, EquipmentSlot.HEAD, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> TITAN_CHESTPLATE = ITEMS.register("titan_chestplate",
            () -> new ArmorItem(ModArmorMaterials.TITAN, EquipmentSlot.CHEST, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> TITAN_LEGGINGS = ITEMS.register("titan_leggings",
            () -> new ArmorItem(ModArmorMaterials.TITAN, EquipmentSlot.LEGS, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> TITAN_BOOTS = ITEMS.register("titan_boots",
            () -> new ArmorItem(ModArmorMaterials.TITAN, EquipmentSlot.FEET, new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> PHOENIX_CHARM = ITEMS.register("phoenix_charm",
            () -> new Item(new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> THUNDER_ORB = ITEMS.register("thunder_orb",
            () -> new Item(new Item.Properties().stacksTo(16)));
}