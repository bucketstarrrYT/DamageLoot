package com.bucketstar.damageloot;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.ModLoadingContext;

@Mod(DamageLoot.MODID)
public class DamageLoot {
    public static final String MODID = "damageloot";

    public DamageLoot() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, LootConfig.SPEC);
    }
}
