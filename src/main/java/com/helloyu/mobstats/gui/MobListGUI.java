package com.helloyu.mobstats.gui;

import com.helloyu.mobstats.MobStats;
import com.helloyu.mobstats.util.MobDefaultStats;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MobListGUI {

    private static final String GUI_TITLE = "§8§l怪物屬性設定";
    private static final int ITEMS_PER_PAGE = 45;

    // 支援的怪物類型與對應的顯示材質
    private static final List<MobEntry> MOB_ENTRIES = Arrays.asList(
            new MobEntry(EntityType.ZOMBIE, Material.ZOMBIE_HEAD, "§a殭屍"),
            new MobEntry(EntityType.SKELETON, Material.SKELETON_SKULL, "§f骷髏"),
            new MobEntry(EntityType.CREEPER, Material.CREEPER_HEAD, "§2苦力怕"),
            new MobEntry(EntityType.SPIDER, Material.SPIDER_EYE, "§8蜘蛛"),
            new MobEntry(EntityType.ENDERMAN, Material.ENDER_PEARL, "§5終界使者"),
            new MobEntry(EntityType.WITCH, Material.SPLASH_POTION, "§d女巫"),
            new MobEntry(EntityType.BLAZE, Material.BLAZE_ROD, "§6烈焰使者"),
            new MobEntry(EntityType.GHAST, Material.GHAST_TEAR, "§f惡魂"),
            new MobEntry(EntityType.WITHER_SKELETON, Material.WITHER_SKELETON_SKULL, "§8凋零骷髏"),
            new MobEntry(EntityType.PHANTOM, Material.PHANTOM_MEMBRANE, "§5幻翼"),
            new MobEntry(EntityType.DROWNED, Material.TRIDENT, "§3溺屍"),
            new MobEntry(EntityType.HUSK, Material.SAND, "§e屍殼"),
            new MobEntry(EntityType.STRAY, Material.ARROW, "§f流浪者"),
            new MobEntry(EntityType.PILLAGER, Material.CROSSBOW, "§7掠奪者"),
            new MobEntry(EntityType.VINDICATOR, Material.IRON_AXE, "§7衛道士"),
            new MobEntry(EntityType.RAVAGER, Material.LEATHER, "§8劫毀獸"),
            new MobEntry(EntityType.EVOKER, Material.TOTEM_OF_UNDYING, "§7喚魔者"),
            new MobEntry(EntityType.VEX, Material.IRON_SWORD, "§c惱鬼"),
            new MobEntry(EntityType.WARDEN, Material.SCULK_CATALYST, "§9監守者"),
            new MobEntry(EntityType.PIGLIN, Material.GOLD_INGOT, "§6豬布林"),
            new MobEntry(EntityType.PIGLIN_BRUTE, Material.GOLDEN_AXE, "§6豬布林蠻兵"),
            new MobEntry(EntityType.HOGLIN, Material.COOKED_PORKCHOP, "§c疎牙豬獸"),
            new MobEntry(EntityType.ZOGLIN, Material.ROTTEN_FLESH, "§2僵屍疎牙豬獸"),
            new MobEntry(EntityType.ZOMBIFIED_PIGLIN, Material.GOLDEN_SWORD, "§6僵屍豬布林"),
            new MobEntry(EntityType.MAGMA_CUBE, Material.MAGMA_CREAM, "§c岩漿怪"),
            new MobEntry(EntityType.SLIME, Material.SLIME_BALL, "§a史萊姆"),
            new MobEntry(EntityType.SILVERFISH, Material.STONE, "§7蠹蟲"),
            new MobEntry(EntityType.ENDERMITE, Material.END_STONE, "§5終界蟎"),
            new MobEntry(EntityType.CAVE_SPIDER, Material.FERMENTED_SPIDER_EYE, "§2洞穴蜘蛛"),
            new MobEntry(EntityType.GUARDIAN, Material.PRISMARINE_SHARD, "§3守衛者"),
            new MobEntry(EntityType.ELDER_GUARDIAN, Material.PRISMARINE_CRYSTALS, "§3遠古守衛者"),
            new MobEntry(EntityType.SHULKER, Material.SHULKER_SHELL, "§d潛影怪"),
            new MobEntry(EntityType.WITHER, Material.NETHER_STAR, "§8凋靈"),
            new MobEntry(EntityType.ENDER_DRAGON, Material.DRAGON_EGG, "§5終界龍"),
            new MobEntry(EntityType.BREEZE, Material.WIND_CHARGE, "§b微風"),
            new MobEntry(EntityType.BOGGED, Material.BONE, "§2沼骸"));

    private final MobStats plugin;

    public MobListGUI(MobStats plugin) {
        this.plugin = plugin;
    }

    public void open(Player player, int page) {
        int totalPages = (int) Math.ceil((double) MOB_ENTRIES.size() / ITEMS_PER_PAGE);
        page = Math.max(0, Math.min(page, totalPages - 1));

        Inventory gui = Bukkit.createInventory(null, 54, GUI_TITLE + " §7| 第 " + (page + 1) + " 頁");

        int startIndex = page * ITEMS_PER_PAGE;
        int endIndex = Math.min(startIndex + ITEMS_PER_PAGE, MOB_ENTRIES.size());

        for (int i = startIndex; i < endIndex; i++) {
            MobEntry entry = MOB_ENTRIES.get(i);
            ItemStack item = createMobItem(entry);
            gui.setItem(i - startIndex, item);
        }

        // 導航按鈕
        if (page > 0) {
            gui.setItem(45, createNavigationItem(Material.ARROW, "§a上一頁"));
        }

        gui.setItem(49, createNavigationItem(Material.BARRIER, "§c關閉"));

        if (page < totalPages - 1) {
            gui.setItem(53, createNavigationItem(Material.ARROW, "§a下一頁"));
        }

        player.openInventory(gui);
    }

    private ItemStack createMobItem(MobEntry entry) {
        ItemStack item = new ItemStack(entry.material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(entry.displayName);

            double health = plugin.getConfigManager().getHealthMultiplier(entry.type);
            double damage = plugin.getConfigManager().getDamageMultiplier(entry.type);

            double defaultHealth = MobDefaultStats.getDefaultHealth(entry.type);
            double defaultDamage = MobDefaultStats.getDefaultDamage(entry.type);
            double currentHealth = defaultHealth * health;
            double currentDamage = defaultDamage * damage;

            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add("§7血量倍率: §e" + String.format("%.1f", health) + "x");
            lore.add("§7當前血量: §a" + String.format("%.1f", currentHealth) + " §8(原始: "
                    + String.format("%.1f", defaultHealth) + ")");
            lore.add("");
            lore.add("§7傷害倍率: §c" + String.format("%.1f", damage) + "x");
            lore.add("§7當前傷害: §a" + String.format("%.1f", currentDamage) + " §8(原始: "
                    + String.format("%.1f", defaultDamage) + ")");
            lore.add("");
            lore.add("§e點擊編輯");
            meta.setLore(lore);

            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createNavigationItem(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }
        return item;
    }

    public static List<MobEntry> getMobEntries() {
        return MOB_ENTRIES;
    }

    public static String getGuiTitle() {
        return GUI_TITLE;
    }

    public static class MobEntry {
        public final EntityType type;
        public final Material material;
        public final String displayName;

        public MobEntry(EntityType type, Material material, String displayName) {
            this.type = type;
            this.material = material;
            this.displayName = displayName;
        }
    }
}
