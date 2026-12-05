package com.bucketstar.damageloot;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public enum ModArmorMaterials implements ArmorMaterial {
    TITAN;

    @Override
    public int getDurabilityForSlot(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> 407;
            case CHEST -> 592;
            case LEGS -> 555;
            case FEET -> 481;
            default -> 0;
        };
    }

    @Override
    public int getDefenseForSlot(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> 8;
            case CHEST -> 13;
            case LEGS -> 11;
            case FEET -> 8;
            default -> 0;
        };
    }

    @Override public int getEnchantmentValue() { return 25; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    @Override public String getName() { return "damageloot:titan"; }
    @Override public float getToughness() { return 5.0f; }
    @Override public float getKnockbackResistance() { return 0.2f; }
}