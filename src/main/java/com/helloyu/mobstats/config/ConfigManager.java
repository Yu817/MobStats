package com.helloyu.mobstats.config;

import com.helloyu.mobstats.MobStats;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.EntityType;

import java.util.EnumMap;
import java.util.Map;

public class ConfigManager {

    private final MobStats plugin;
    private final Map<EntityType, Double> healthMultipliers = new EnumMap<>(EntityType.class);
    private final Map<EntityType, Double> damageMultipliers = new EnumMap<>(EntityType.class);

    public ConfigManager(MobStats plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        healthMultipliers.clear();
        damageMultipliers.clear();

        ConfigurationSection mobsSection = plugin.getConfig().getConfigurationSection("mobs");
        if (mobsSection == null)
            return;

        for (String key : mobsSection.getKeys(false)) {
            try {
                EntityType type = EntityType.valueOf(key.toUpperCase());
                ConfigurationSection mobConfig = mobsSection.getConfigurationSection(key);
                if (mobConfig != null) {
                    double health = mobConfig.getDouble("health", 1.0);
                    double damage = mobConfig.getDouble("damage", 1.0);
                    healthMultipliers.put(type, health);
                    damageMultipliers.put(type, damage);
                }
            } catch (IllegalArgumentException ignored) {
                plugin.getLogger().warning("未知的怪物類型: " + key);
            }
        }
    }

    public double getHealthMultiplier(EntityType type) {
        return healthMultipliers.getOrDefault(type, 1.0);
    }

    public double getDamageMultiplier(EntityType type) {
        return damageMultipliers.getOrDefault(type, 1.0);
    }

    public void setHealthMultiplier(EntityType type, double multiplier) {
        healthMultipliers.put(type, multiplier);
        saveToConfig(type);
    }

    public void setDamageMultiplier(EntityType type, double multiplier) {
        damageMultipliers.put(type, multiplier);
        saveToConfig(type);
    }

    private void saveToConfig(EntityType type) {
        String path = "mobs." + type.name();
        plugin.getConfig().set(path + ".health", healthMultipliers.getOrDefault(type, 1.0));
        plugin.getConfig().set(path + ".damage", damageMultipliers.getOrDefault(type, 1.0));
        plugin.saveConfig();
    }

    public Map<EntityType, Double> getHealthMultipliers() {
        return new EnumMap<>(healthMultipliers);
    }

    public Map<EntityType, Double> getDamageMultipliers() {
        return new EnumMap<>(damageMultipliers);
    }
}
