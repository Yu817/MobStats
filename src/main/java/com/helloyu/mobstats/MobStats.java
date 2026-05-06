package com.helloyu.mobstats;

import com.helloyu.mobstats.commands.MobStatsCommand;
import com.helloyu.mobstats.config.ConfigManager;
import com.helloyu.mobstats.listeners.GUIListener;
import com.helloyu.mobstats.listeners.MobDamageListener;
import com.helloyu.mobstats.listeners.MobSpawnListener;
import org.bukkit.plugin.java.JavaPlugin;

public class MobStats extends JavaPlugin {

    private static MobStats instance;
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;

        // 儲存預設配置
        saveDefaultConfig();

        // 初始化配置管理器
        configManager = new ConfigManager(this);

        // 註冊監聽器
        getServer().getPluginManager().registerEvents(new MobSpawnListener(this), this);
        getServer().getPluginManager().registerEvents(new MobDamageListener(this), this);
        getServer().getPluginManager().registerEvents(new GUIListener(this), this);

        // 註冊指令
        MobStatsCommand commandExecutor = new MobStatsCommand(this);
        getCommand("mobstats").setExecutor(commandExecutor);
        getCommand("mobstats").setTabCompleter(commandExecutor);

        getLogger().info("MobStats 已啟用！");
    }

    @Override
    public void onDisable() {
        getLogger().info("MobStats 已停用！");
    }

    public static MobStats getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public void reload() {
        reloadConfig();
        configManager.reload();
    }
}
