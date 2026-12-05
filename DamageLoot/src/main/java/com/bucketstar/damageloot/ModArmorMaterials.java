package com.bucketstar.damageloot;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public enum ModArmorMaterials implements ArmorMaterial {
    TITAN;

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> 407;
            case CHESTPLATE -> 592;
            case LEGGINGS -> 555;
            case BOOTS -> 481;
        };
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> 8;
            case CHESTPLATE -> 13;
            case LEGGINGS -> 11;
            case BOOTS -> 8;
        };
    }

    @Override public int getEnchantmentValue() { return 25; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    @Override public String getName() { return "damageloot:titan"; }
    @Override public float getToughness() { return 5.0f; }
    @Override public float getKnockbackResistance() { return 0.2f; }
}