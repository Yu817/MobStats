package com.helloyu.mobstats.listeners;

import com.helloyu.mobstats.MobStats;
import com.helloyu.mobstats.gui.MobListGUI;
import com.helloyu.mobstats.gui.MobStatsEditorGUI;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class GUIListener implements Listener {

    private final MobStats plugin;
    private final MobListGUI mobListGUI;
    private final MobStatsEditorGUI mobStatsEditorGUI;

    // 用於追蹤玩家正在編輯的怪物
    private final Map<Player, EntityType> editingMob = new HashMap<>();
    private final Map<Player, String> editingMobName = new HashMap<>();
    private final Map<Player, Integer> currentPage = new HashMap<>();

    public GUIListener(MobStats plugin) {
        this.plugin = plugin;
        this.mobListGUI = new MobListGUI(plugin);
        this.mobStatsEditorGUI = new MobStatsEditorGUI(plugin);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player))
            return;

        String title = event.getView().getTitle();

        // 處理怪物列表 GUI
        if (title.startsWith(MobListGUI.getGuiTitle())) {
            event.setCancelled(true);
            handleMobListClick(player, event);
            return;
        }

        // 處理怪物編輯 GUI
        if (title.startsWith(MobStatsEditorGUI.getGuiTitlePrefix())) {
            event.setCancelled(true);
            handleEditorClick(player, event);
        }
    }

    private void handleMobListClick(Player player, InventoryClickEvent event) {
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR)
            return;

        int slot = event.getSlot();

        // 上一頁
        if (slot == 45 && clicked.getType() == Material.ARROW) {
            int page = currentPage.getOrDefault(player, 0);
            if (page > 0) {
                currentPage.put(player, page - 1);
                mobListGUI.open(player, page - 1);
            }
            return;
        }

        // 關閉
        if (slot == 49 && clicked.getType() == Material.BARRIER) {
            player.closeInventory();
            return;
        }

        // 下一頁
        if (slot == 53 && clicked.getType() == Material.ARROW) {
            int page = currentPage.getOrDefault(player, 0);
            currentPage.put(player, page + 1);
            mobListGUI.open(player, page + 1);
            return;
        }

        // 點擊怪物項目
        if (slot < 45) {
            int page = currentPage.getOrDefault(player, 0);
            int index = page * 45 + slot;
            var entries = MobListGUI.getMobEntries();
            if (index < entries.size()) {
                MobListGUI.MobEntry entry = entries.get(index);
                editingMob.put(player, entry.type);
                editingMobName.put(player, entry.displayName);
                mobStatsEditorGUI.open(player, entry.type, entry.displayName);
            }
        }
    }

    private void handleEditorClick(Player player, InventoryClickEvent event) {
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR)
            return;

        EntityType mobType = editingMob.get(player);
        if (mobType == null)
            return;

        int slot = event.getSlot();

        // 返回按鈕
        if (slot == 18 && clicked.getType() == Material.ARROW) {
            int page = currentPage.getOrDefault(player, 0);
            mobListGUI.open(player, page);
            return;
        }

        // 重置按鈕
        if (slot == 22 && clicked.getType() == Material.SUNFLOWER) {
            plugin.getConfigManager().setHealthMultiplier(mobType, 1.0);
            plugin.getConfigManager().setDamageMultiplier(mobType, 1.0);
            mobStatsEditorGUI.open(player, mobType, editingMobName.get(player));
            player.sendMessage("§a已將 " + editingMobName.get(player) + " §a的數值重置為預設值！");
            return;
        }

        // 血量調整按鈕
        double healthChange = getHealthChangeForSlot(slot);
        if (healthChange != 0) {
            double currentHealth = plugin.getConfigManager().getHealthMultiplier(mobType);
            double newHealth = Math.max(0.1, currentHealth + healthChange);
            newHealth = Math.round(newHealth * 10.0) / 10.0; // 四捨五入到小數第一位
            plugin.getConfigManager().setHealthMultiplier(mobType, newHealth);
            mobStatsEditorGUI.open(player, mobType, editingMobName.get(player));
            return;
        }

        // 傷害調整按鈕
        double damageChange = getDamageChangeForSlot(slot);
        if (damageChange != 0) {
            double currentDamage = plugin.getConfigManager().getDamageMultiplier(mobType);
            double newDamage = Math.max(0.1, currentDamage + damageChange);
            newDamage = Math.round(newDamage * 10.0) / 10.0; // 四捨五入到小數第一位
            plugin.getConfigManager().setDamageMultiplier(mobType, newDamage);
            mobStatsEditorGUI.open(player, mobType, editingMobName.get(player));
        }
    }

    private double getHealthChangeForSlot(int slot) {
        return switch (slot) {
            case 1 -> -1.0;
            case 2 -> -0.5;
            case 3 -> -0.1;
            case 5 -> 0.1;
            case 6 -> 0.5;
            case 7 -> 1.0;
            default -> 0;
        };
    }

    private double getDamageChangeForSlot(int slot) {
        return switch (slot) {
            case 10 -> -1.0;
            case 11 -> -0.5;
            case 12 -> -0.1;
            case 14 -> 0.1;
            case 15 -> 0.5;
            case 16 -> 1.0;
            default -> 0;
        };
    }

    public MobListGUI getMobListGUI() {
        return mobListGUI;
    }
}
