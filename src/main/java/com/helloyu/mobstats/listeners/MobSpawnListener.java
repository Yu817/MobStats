package com.helloyu.mobstats.listeners;

import com.helloyu.mobstats.MobStats;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

public class MobSpawnListener implements Listener {

    private final MobStats plugin;

    public MobSpawnListener(MobStats plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (!(event.getEntity() instanceof Monster monster)) {
            return;
        }

        double healthMultiplier = plugin.getConfigManager().getHealthMultiplier(monster.getType());

        if (healthMultiplier != 1.0) {
            AttributeInstance maxHealthAttr = monster.getAttribute(Attribute.MAX_HEALTH);
            if (maxHealthAttr != null) {
                double newMaxHealth = maxHealthAttr.getBaseValue() * healthMultiplier;
                maxHealthAttr.setBaseValue(newMaxHealth);
                monster.setHealth(newMaxHealth);
            }
        }
    }
}
