package com.bucketstar.damageloot;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
@Mod(DamageLoot.MOD_ID)
public class DamageLoot {
    public static final String MOD_ID = "damageloot";
    public DamageLoot() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, LootConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(DamageLootEvents.class);
    }
}
