package com.bucketstar.damageloot;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = DamageLoot.MODID)
public class LootEvents {
    private static final Map<UUID, Long> LAST_DROP = new ConcurrentHashMap<>();
    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.isCreative() || player.isSpectator()) return;
        if (event.getAmount() <= 0 || player.level().isClientSide) return;
        long now = player.level().getGameTime();
        long last = LAST_DROP.getOrDefault(player.getUUID(), Long.MIN_VALUE / 2);
        if (now - last < LootConfig.COOLDOWN_TICKS.get()) return;
        LAST_DROP.put(player.getUUID(), now);
        if (RANDOM.nextInt(100) >= LootConfig.DROP_CHANCE.get()) return;
        ItemStack reward = chooseReward(player);
        if (!reward.isEmpty()) {
            player.spawnAtLocation(reward);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal("§6✦ DamageLoot: §e" + reward.getHoverName().getString()), true);
        }
    }

    private static ItemStack chooseReward(ServerPlayer player) {
        if (RANDOM.nextInt(100) < LootConfig.POINT_BLANK_CHANCE.get()) {
            List<Item> guns = new ArrayList<>();
            for (Item item : ForgeRegistries.ITEMS.getValues()) {
                ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
                if (id != null && id.getNamespace().equals("pointblank") && item != Items.AIR) guns.add(item);
            }
            if (!guns.isEmpty()) return new ItemStack(guns.get(RANDOM.nextInt(guns.size())));
        }

        int roll = RANDOM.nextInt(18);
        return switch (roll) {
            case 0 -> new ItemStack(ModItems.STARFALL_BLADE.get());
            case 1 -> new ItemStack(ModItems.VOID_EDGE.get());
            case 2 -> new ItemStack(ModItems.TITAN_HELMET.get());
            case 3 -> new ItemStack(ModItems.TITAN_CHESTPLATE.get());
            case 4 -> new ItemStack(ModItems.TITAN_LEGGINGS.get());
            case 5 -> new ItemStack(ModItems.TITAN_BOOTS.get());
            case 6 -> new ItemStack(Items.END_PORTAL_FRAME, 1 + RANDOM.nextInt(4));
            case 7 -> new ItemStack(Items.ENDER_EYE, 2 + RANDOM.nextInt(5));
            case 8 -> new ItemStack(Items.NETHERITE_INGOT, 1 + RANDOM.nextInt(3));
            case 9 -> new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, 1 + RANDOM.nextInt(2));
            case 10 -> new ItemStack(Items.TOTEM_OF_UNDYING);
            case 11 -> new ItemStack(Items.TRIDENT);
            case 12 -> new ItemStack(Items.ELYTRA);
            case 13 -> new ItemStack(Items.BEACON);
            case 14 -> new ItemStack(Items.NETHER_STAR);
            case 15 -> new ItemStack(ModItems.PHOENIX_CHARM.get());
            case 16 -> new ItemStack(ModItems.THUNDER_ORB.get(), 1 + RANDOM.nextInt(3));
            default -> new ItemStack(Items.DIAMOND_BLOCK, 2 + RANDOM.nextInt(5));
        };
    }
}
