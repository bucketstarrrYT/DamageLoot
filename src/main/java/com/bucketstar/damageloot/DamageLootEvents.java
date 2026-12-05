package com.bucketstar.damageloot;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
public final class DamageLootEvents {
    private static final String LAST_DROP_TICK = "damageloot_last_drop_tick";
    private enum Tier { COMMON, UNCOMMON, RARE, EPIC, LEGENDARY }
    @SubscribeEvent
    public static void onPlayerHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.isCreative() || player.isSpectator()) return;
        Level level = player.level();
        if (level.isClientSide) return;
        long now = level.getGameTime();
        long last = player.getPersistentData().getLong(LAST_DROP_TICK);
        if (now - last < LootConfig.HIT_COOLDOWN_TICKS.get()) return;
        player.getPersistentData().putLong(LAST_DROP_TICK, now);
        if (player.getRandom().nextInt(100) >= LootConfig.DROP_CHANCE.get()) return;
        ItemStack reward = createLoot(player, rollTier(player));
        if (!reward.isEmpty()) {
            ItemEntity drop = new ItemEntity(level, player.getX(), player.getY() + 0.35, player.getZ(), reward);
            drop.setPickUpDelay(8);
            level.addFreshEntity(drop);
        }
    }
    private static Tier rollTier(ServerPlayer p) {
        int r = p.getRandom().nextInt(100);
        if (r < 42) return Tier.COMMON;
        if (r < 68) return Tier.UNCOMMON;
        if (r < 86) return Tier.RARE;
        if (r < 97) return Tier.EPIC;
        return Tier.LEGENDARY;
    }
    private static ItemStack createLoot(ServerPlayer p, Tier tier) {
        return switch (tier) {
            case COMMON -> random(p, Items.BREAD, Items.COOKED_BEEF, Items.ARROW, Items.IRON_INGOT, Items.GOLD_INGOT, Items.TORCH, Items.COOKED_CHICKEN, Items.COBBLESTONE, Items.STRING, Items.EXPERIENCE_BOTTLE);
            case UNCOMMON -> random(p, Items.GOLDEN_APPLE, Items.DIAMOND, Items.ENDER_PEARL, Items.CROSSBOW, Items.BOW, Items.SHIELD, Items.GOLDEN_CARROT, Items.IRON_BLOCK, Items.ENDER_EYE, Items.ARROW);
            case RARE -> random(p, Items.ENDER_EYE, Items.DIAMOND_BLOCK, Items.TOTEM_OF_UNDYING, Items.ENCHANTED_GOLDEN_APPLE, Items.END_PORTAL_FRAME, Items.NETHERITE_INGOT, Items.DIAMOND_SWORD, Items.DIAMOND_CHESTPLATE);
            case EPIC -> randomEpic(p);
            case LEGENDARY -> randomLegendary(p);
        };
    }
    private static ItemStack randomEpic(ServerPlayer p) {
        return switch (p.getRandom().nextInt(5)) {
            case 0 -> enchanted(Items.NETHERITE_SWORD, Enchantments.SHARPNESS, 5, Enchantments.FIRE_ASPECT, 2, Enchantments.UNBREAKING, 3);
            case 1 -> enchanted(Items.NETHERITE_CHESTPLATE, Enchantments.PROTECTION, 4, Enchantments.UNBREAKING, 3, Enchantments.THORNS, 2);
            case 2 -> randomGun(p);
            case 3 -> random(p, Items.END_PORTAL_FRAME, Items.ENDER_EYE, Items.TOTEM_OF_UNDYING);
            default -> enchanted(Items.NETHERITE_AXE, Enchantments.SHARPNESS, 5, Enchantments.EFFICIENCY, 5, Enchantments.UNBREAKING, 3);
        };
    }
    private static ItemStack randomLegendary(ServerPlayer p) {
        return switch (p.getRandom().nextInt(5)) {
            case 0 -> enchanted(Items.NETHERITE_SWORD, Enchantments.SHARPNESS, 7, Enchantments.FIRE_ASPECT, 2, Enchantments.LOOTING, 3, Enchantments.UNBREAKING, 3);
            case 1 -> enchanted(Items.NETHERITE_CHESTPLATE, Enchantments.PROTECTION, 5, Enchantments.THORNS, 3, Enchantments.UNBREAKING, 3);
            case 2 -> randomGun(p);
            case 3 -> new ItemStack(Items.END_PORTAL_FRAME, 4 + p.getRandom().nextInt(5));
            default -> random(p, Items.TOTEM_OF_UNDYING, Items.ENCHANTED_GOLDEN_APPLE, Items.NETHERITE_BLOCK, Items.ENDER_EYE);
        };
    }
    private static ItemStack randomGun(ServerPlayer p) {
        List<Item> guns = new ArrayList<>();
        for (Item item : ForgeRegistries.ITEMS.getValues()) {
            var id = ForgeRegistries.ITEMS.getKey(item);
            if (id == null || !id.getNamespace().equals("pointblank") || item == Items.AIR || item.getMaxStackSize() != 1) continue;
            String path = id.getPath().toLowerCase(Locale.ROOT);
            if (containsAny(path, "ammo", "bullet", "magazine", "attachment", "scope", "sight", "grip", "suppressor", "silencer", "laser", "stock", "barrel", "muzzle", "shell", "casing")) continue;
            guns.add(item);
        }
        if (guns.isEmpty()) return random(p, Items.DIAMOND_SWORD, Items.CROSSBOW, Items.NETHERITE_INGOT);
        return new ItemStack(guns.get(p.getRandom().nextInt(guns.size())));
    }
    private static boolean containsAny(String value, String... words) {
        for (String word : words) if (value.contains(word)) return true;
        return false;
    }
    private static ItemStack random(ServerPlayer p, Item... items) { return new ItemStack(items[p.getRandom().nextInt(items.length)]); }
    private static ItemStack enchanted(Item item, Object... pairs) {
        ItemStack stack = new ItemStack(item);
        for (int i = 0; i < pairs.length; i += 2) stack.enchant((Enchantment) pairs[i], (Integer) pairs[i + 1]);
        return stack;
    }
    private DamageLootEvents() {}
}
