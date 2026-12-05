package com.bucketstar.damageloot;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
    TITAN;
    public int getDurabilityForType(ArmorItem.Type type) { return new int[]{48, 56, 60, 40}[type.ordinal()]; }
    public int getDefenseForType(ArmorItem.Type type) { return new int[]{8, 13, 11, 8}[type.ordinal()]; }
    public int getEnchantmentValue() { return 25; }
    public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
    public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    public String getName() { return "damageloot:titan"; }
    public float getToughness() { return 5.0f; }
    public float getKnockbackResistance() { return 0.2f; }
}
