package com.bucketstar.damageloot;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

@Mod.EventBusSubscriber(modid = DamageLoot.MODID)
public class LootEvents {
    private static final Map<UUID, Long> LAST_DROP = new HashMap<>();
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

        ItemStack reward = chooseReward();
        if (!reward.isEmpty()) {
            player.spawnAtLocation(reward);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal("§6✦ DamageLoot: §e" + reward.getHoverName().getString()), true);
        }
    }

    private static ItemStack chooseReward() {
        // Guns are optional random rewards, never guaranteed.
        if (RANDOM.nextInt(100) < LootConfig.POINT_BLANK_CHANCE.get()) {
            Item gun = randomPointBlankGun();
            if (gun != null) return new ItemStack(gun);
        }

        int roll = RANDOM.nextInt(100);
        if (roll < 42) return common();
        if (roll < 66) return uncommon();
        if (roll < 84) return rare();
        if (roll < 97) return epic();
        return legendary();
    }

    private static ItemStack common() {
        return stack(Items.BREAD, Items.COOKED_BEEF, Items.COOKED_CHICKEN, Items.BAKED_POTATO,
                Items.ARROW, Items.TORCH, Items.IRON_INGOT, Items.GOLD_INGOT, Items.COBBLESTONE,
                Items.OAK_PLANKS, Items.STRING, Items.LEATHER, Items.EXPERIENCE_BOTTLE,
                Items.COOKED_PORKCHOP, Items.GOLDEN_CARROT);
    }

    private static ItemStack uncommon() {
        ItemStack out = stack(Items.ENDER_PEARL, Items.GOLDEN_APPLE, Items.DIAMOND,
                Items.BOW, Items.CROSSBOW, Items.SHIELD, Items.IRON_BLOCK, Items.GOLD_BLOCK,
                Items.ENDER_EYE, Items.GOLDEN_CARROT, Items.ARROW);
        if (out.is(Items.ENDER_EYE)) out.setCount(2 + RANDOM.nextInt(3));
        return out;
    }

    private static ItemStack rare() {
        return stack(Items.ENDER_EYE, Items.END_PORTAL_FRAME, Items.TOTEM_OF_UNDYING,
                Items.ENCHANTED_GOLDEN_APPLE, Items.NETHERITE_INGOT, Items.DIAMOND_BLOCK,
                Items.DIAMOND_SWORD, Items.DIAMOND_CHESTPLATE, Items.TRIDENT,
                Items.ELYTRA, Items.BEACON, Items.NETHER_STAR);
    }

    private static ItemStack epic() {
        return switch (RANDOM.nextInt(6)) {
            case 0 -> enchanted(Items.NETHERITE_SWORD, Enchantments.SHARPNESS, 5, Enchantments.FIRE_ASPECT, 2, Enchantments.UNBREAKING, 3, Enchantments.LOOT_BONUS_MOBS, 3);
            case 1 -> enchanted(Items.NETHERITE_CHESTPLATE, Enchantments.ALL_DAMAGE_PROTECTION, 4, Enchantments.UNBREAKING, 3, Enchantments.THORNS, 2);
            case 2 -> enchanted(Items.NETHERITE_HELMET, Enchantments.ALL_DAMAGE_PROTECTION, 4, Enchantments.RESPIRATION, 3, Enchantments.AQUA_AFFINITY, 1);
            case 3 -> enchanted(Items.NETHERITE_LEGGINGS, Enchantments.ALL_DAMAGE_PROTECTION, 4, Enchantments.UNBREAKING, 3, Enchantments.SWIFT_SNEAK, 3);
            case 4 -> enchanted(Items.NETHERITE_BOOTS, Enchantments.ALL_DAMAGE_PROTECTION, 4, Enchantments.FALL_PROTECTION, 4, Enchantments.DEPTH_STRIDER, 3);
            default -> enchanted(Items.NETHERITE_AXE, Enchantments.SHARPNESS, 5, Enchantments.DIG_SPEED, 5, Enchantments.UNBREAKING, 3);
        };
    }

    private static ItemStack legendary() {
        return switch (RANDOM.nextInt(7)) {
            case 0 -> enchanted(Items.NETHERITE_SWORD, Enchantments.SHARPNESS, 7, Enchantments.FIRE_ASPECT, 2, Enchantments.LOOT_BONUS_MOBS, 3, Enchantments.UNBREAKING, 3);
            case 1 -> enchanted(Items.NETHERITE_CHESTPLATE, Enchantments.ALL_DAMAGE_PROTECTION, 5, Enchantments.THORNS, 3, Enchantments.UNBREAKING, 3);
            case 2 -> enchanted(Items.NETHERITE_HELMET, Enchantments.ALL_DAMAGE_PROTECTION, 5, Enchantments.RESPIRATION, 3, Enchantments.AQUA_AFFINITY, 1, Enchantments.UNBREAKING, 3);
            case 3 -> enchanted(Items.NETHERITE_LEGGINGS, Enchantments.ALL_DAMAGE_PROTECTION, 5, Enchantments.SWIFT_SNEAK, 3, Enchantments.UNBREAKING, 3);
            case 4 -> enchanted(Items.NETHERITE_BOOTS, Enchantments.ALL_DAMAGE_PROTECTION, 5, Enchantments.FALL_PROTECTION, 5, Enchantments.DEPTH_STRIDER, 3, Enchantments.UNBREAKING, 3);
            case 5 -> new ItemStack(Items.END_PORTAL_FRAME, 2 + RANDOM.nextInt(4));
            default -> new ItemStack(Items.ENDER_EYE, 4 + RANDOM.nextInt(5));
        };
    }

    private static Item randomPointBlankGun() {
        List<Item> guns = new ArrayList<>();
        for (Item item : ForgeRegistries.ITEMS.getValues()) {
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
            if (id == null || !id.getNamespace().equals("pointblank") || item == Items.AIR) continue;
            String path = id.getPath().toLowerCase(Locale.ROOT);
            if (containsAny(path, "ammo", "bullet", "magazine", "attachment", "scope", "sight",
                    "grip", "suppressor", "silencer", "laser", "stock", "barrel", "muzzle",
                    "shell", "casing", "workstation", "printer")) continue;
            if (item.getMaxStackSize() != 1) continue;
            guns.add(item);
        }
        return guns.isEmpty() ? null : guns.get(RANDOM.nextInt(guns.size()));
    }

    private static boolean containsAny(String value, String... terms) {
        for (String term : terms) if (value.contains(term)) return true;
        return false;
    }

    private static ItemStack stack(Item... items) {
        return new ItemStack(items[RANDOM.nextInt(items.length)]);
    }

    private static ItemStack enchanted(Item item, Object... enchantments) {
        ItemStack stack = new ItemStack(item);
        for (int i = 0; i < enchantments.length; i += 2) {
            stack.enchant((net.minecraft.world.item.enchantment.Enchantment) enchantments[i],
                    (Integer) enchantments[i + 1]);
        }
        return stack;
    }
}
