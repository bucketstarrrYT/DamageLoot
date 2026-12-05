package com.bucketstar.damageloot;

import net.minecraftforge.common.ForgeConfigSpec;

public class LootConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue DROP_CHANCE;
    public static final ForgeConfigSpec.IntValue COOLDOWN_TICKS;
    public static final ForgeConfigSpec.IntValue POINT_BLANK_CHANCE;
    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("damage_loot");
        DROP_CHANCE = b.comment("Chance (percent) to receive a loot drop after taking damage.")
                .defineInRange("dropChance", 100, 0, 100);
        COOLDOWN_TICKS = b.comment("Minimum ticks between damage loot triggers per player.")
                .defineInRange("cooldownTicks", 40, 0, 72000);
        POINT_BLANK_CHANCE = b.comment("Chance (percent) that a successful loot roll chooses a Point Blank item, if available.")
                .defineInRange("pointBlankChance", 18, 0, 100);
        b.pop();
        SPEC = b.build();
    }
}
