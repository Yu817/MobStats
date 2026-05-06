package com.helloyu.mobstats.listeners;

import com.helloyu.mobstats.MobStats;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.projectiles.ProjectileSource;

public class MobDamageListener implements Listener {

    private final MobStats plugin;

    public MobDamageListener(MobStats plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        LivingEntity attacker = null;

        // 處理直接攻擊
        if (damager instanceof Monster monster) {
            attacker = monster;
        }
        // 處理投射物攻擊 (箭、火球等)
        else if (damager instanceof Projectile projectile) {
            ProjectileSource source = projectile.getShooter();
            if (source instanceof Monster monster) {
                attacker = monster;
            }
        }

        if (attacker != null) {
            double damageMultiplier = plugin.getConfigManager().getDamageMultiplier(attacker.getType());
            if (damageMultiplier != 1.0) {
                double newDamage = event.getDamage() * damageMultiplier;
                event.setDamage(newDamage);
            }
        }
    }
}
