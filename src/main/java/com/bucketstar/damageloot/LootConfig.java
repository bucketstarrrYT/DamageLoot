package com.bucketstar.damageloot;
import net.minecraftforge.common.ForgeConfigSpec;
public final class LootConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.IntValue DROP_CHANCE;
    public static final ForgeConfigSpec.IntValue HIT_COOLDOWN_TICKS;
    static {
        BUILDER.push("damage_loot");
        DROP_CHANCE = BUILDER.comment("Chance (percent) that taking damage causes a loot drop.").defineInRange("dropChancePercent", 100, 0, 100);
        HIT_COOLDOWN_TICKS = BUILDER.comment("Minimum ticks between loot rolls for the same player.").defineInRange("hitCooldownTicks", 20, 0, 1200);
        BUILDER.pop();
    }
    public static final ForgeConfigSpec SPEC = BUILDER.build();
    private LootConfig() {}
}
