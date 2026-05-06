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
import java.util.List;

public class MobStatsEditorGUI {

    public static final String GUI_TITLE_PREFIX = "§8§l編輯怪物: ";

    private final MobStats plugin;

    public MobStatsEditorGUI(MobStats plugin) {
        this.plugin = plugin;
    }

    public void open(Player player, EntityType mobType, String displayName) {
        Inventory gui = Bukkit.createInventory(null, 27, GUI_TITLE_PREFIX + displayName);

        double health = plugin.getConfigManager().getHealthMultiplier(mobType);
        double damage = plugin.getConfigManager().getDamageMultiplier(mobType);

        double defaultHealth = MobDefaultStats.getDefaultHealth(mobType);
        double defaultDamage = MobDefaultStats.getDefaultDamage(mobType);
        double currentHealth = defaultHealth * health;
        double currentDamage = defaultDamage * damage;

        // 血量設定區
        gui.setItem(1, createAdjustButton(Material.RED_STAINED_GLASS_PANE, "§c-1.0", "health", -1.0));
        gui.setItem(2, createAdjustButton(Material.ORANGE_STAINED_GLASS_PANE, "§6-0.5", "health", -0.5));
        gui.setItem(3, createAdjustButton(Material.YELLOW_STAINED_GLASS_PANE, "§e-0.1", "health", -0.1));
        gui.setItem(4, createHealthDisplayItem(health, currentHealth, defaultHealth));
        gui.setItem(5, createAdjustButton(Material.YELLOW_STAINED_GLASS_PANE, "§e+0.1", "health", 0.1));
        gui.setItem(6, createAdjustButton(Material.ORANGE_STAINED_GLASS_PANE, "§6+0.5", "health", 0.5));
        gui.setItem(7, createAdjustButton(Material.RED_STAINED_GLASS_PANE, "§c+1.0", "health", 1.0));

        // 傷害設定區
        gui.setItem(10, createAdjustButton(Material.RED_STAINED_GLASS_PANE, "§c-1.0", "damage", -1.0));
        gui.setItem(11, createAdjustButton(Material.ORANGE_STAINED_GLASS_PANE, "§6-0.5", "damage", -0.5));
        gui.setItem(12, createAdjustButton(Material.YELLOW_STAINED_GLASS_PANE, "§e-0.1", "damage", -0.1));
        gui.setItem(13, createDamageDisplayItem(damage, currentDamage, defaultDamage));
        gui.setItem(14, createAdjustButton(Material.YELLOW_STAINED_GLASS_PANE, "§e+0.1", "damage", 0.1));
        gui.setItem(15, createAdjustButton(Material.ORANGE_STAINED_GLASS_PANE, "§6+0.5", "damage", 0.5));
        gui.setItem(16, createAdjustButton(Material.RED_STAINED_GLASS_PANE, "§c+1.0", "damage", 1.0));

        // 底部按鈕
        gui.setItem(22, createResetButton());
        gui.setItem(18, createBackButton());

        player.openInventory(gui);
    }

    private ItemStack createAdjustButton(Material material, String name, String type, double amount) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            List<String> lore = new ArrayList<>();
            String typeDisplay = type.equals("health") ? "血量" : "傷害";
            lore.add("§7點擊調整" + typeDisplay + "倍率");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createHealthDisplayItem(double multiplier, double currentValue, double defaultValue) {
        ItemStack item = new ItemStack(Material.APPLE);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§c血量倍率");
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add("§f目前倍率: §a" + String.format("%.1f", multiplier) + "x");
            lore.add("§f當前血量: §e" + String.format("%.1f", currentValue));
            lore.add("§8原始血量: " + String.format("%.1f", defaultValue));
            lore.add("");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createDamageDisplayItem(double multiplier, double currentValue, double defaultValue) {
        ItemStack item = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§6傷害倍率");
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add("§f目前倍率: §a" + String.format("%.1f", multiplier) + "x");
            lore.add("§f當前傷害: §c" + String.format("%.1f", currentValue));
            lore.add("§8原始傷害: " + String.format("%.1f", defaultValue));
            lore.add("");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createResetButton() {
        ItemStack item = new ItemStack(Material.SUNFLOWER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§e重置為預設值");
            List<String> lore = new ArrayList<>();
            lore.add("§7將血量與傷害倍率重置為 1.0x");
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createBackButton() {
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§a返回列表");
            item.setItemMeta(meta);
        }
        return item;
    }

    public static String getGuiTitlePrefix() {
        return GUI_TITLE_PREFIX;
    }
}
