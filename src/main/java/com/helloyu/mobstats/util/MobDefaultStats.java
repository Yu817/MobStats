package com.helloyu.mobstats.util;

import org.bukkit.entity.EntityType;

import java.util.EnumMap;
import java.util.Map;

/**
 * 存放各種怪物的預設屬性值
 * 基於 Minecraft 1.21 版本的數據
 */
public class MobDefaultStats {

    private static final Map<EntityType, MobStats> DEFAULT_STATS = new EnumMap<>(EntityType.class);

    static {
        // 格式: EntityType, 預設血量, 預設傷害
        register(EntityType.ZOMBIE, 20.0, 3.0);
        register(EntityType.SKELETON, 20.0, 2.0);
        register(EntityType.CREEPER, 20.0, 0.0); // 苦力怕爆炸傷害另計
        register(EntityType.SPIDER, 16.0, 2.0);
        register(EntityType.ENDERMAN, 40.0, 7.0);
        register(EntityType.WITCH, 26.0, 0.0); // 女巫用藥水攻擊
        register(EntityType.BLAZE, 20.0, 6.0);
        register(EntityType.GHAST, 10.0, 6.0); // 火球傷害
        register(EntityType.WITHER_SKELETON, 20.0, 10.0);
        register(EntityType.PHANTOM, 20.0, 6.0);
        register(EntityType.DROWNED, 20.0, 3.0);
        register(EntityType.HUSK, 20.0, 3.0);
        register(EntityType.STRAY, 20.0, 2.0);
        register(EntityType.PILLAGER, 24.0, 4.0);
        register(EntityType.VINDICATOR, 24.0, 13.0);
        register(EntityType.RAVAGER, 100.0, 12.0);
        register(EntityType.EVOKER, 24.0, 6.0);
        register(EntityType.VEX, 14.0, 9.0);
        register(EntityType.WARDEN, 500.0, 30.0);
        register(EntityType.PIGLIN, 16.0, 5.0);
        register(EntityType.PIGLIN_BRUTE, 50.0, 13.0);
        register(EntityType.HOGLIN, 40.0, 6.0);
        register(EntityType.ZOGLIN, 40.0, 8.0);
        register(EntityType.ZOMBIFIED_PIGLIN, 20.0, 8.0);
        register(EntityType.MAGMA_CUBE, 16.0, 6.0); // 大型
        register(EntityType.SLIME, 16.0, 4.0); // 大型
        register(EntityType.SILVERFISH, 8.0, 1.0);
        register(EntityType.ENDERMITE, 8.0, 2.0);
        register(EntityType.CAVE_SPIDER, 12.0, 2.0);
        register(EntityType.GUARDIAN, 30.0, 6.0);
        register(EntityType.ELDER_GUARDIAN, 80.0, 8.0);
        register(EntityType.SHULKER, 30.0, 4.0);
        register(EntityType.WITHER, 300.0, 12.0);
        register(EntityType.ENDER_DRAGON, 200.0, 15.0);
        register(EntityType.BREEZE, 30.0, 3.0);
        register(EntityType.BOGGED, 16.0, 2.0);
    }

    private static void register(EntityType type, double health, double damage) {
        DEFAULT_STATS.put(type, new MobStats(health, damage));
    }

    public static double getDefaultHealth(EntityType type) {
        MobStats stats = DEFAULT_STATS.get(type);
        return stats != null ? stats.health : 20.0;
    }

    public static double getDefaultDamage(EntityType type) {
        MobStats stats = DEFAULT_STATS.get(type);
        return stats != null ? stats.damage : 2.0;
    }

    private record MobStats(double health, double damage) {
    }
}
