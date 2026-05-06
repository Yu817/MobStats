package com.helloyu.mobstats.commands;

import com.helloyu.mobstats.MobStats;
import com.helloyu.mobstats.gui.MobListGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class MobStatsCommand implements CommandExecutor, TabCompleter {

    private final MobStats plugin;
    private final MobListGUI mobListGUI;

    public MobStatsCommand(MobStats plugin) {
        this.plugin = plugin;
        this.mobListGUI = new MobListGUI(plugin);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
            @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("mobstats.admin")) {
            sender.sendMessage("§c你沒有權限使用此指令！");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            plugin.reload();
            sender.sendMessage("§a配置已重新載入！");
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§c此指令只能由玩家執行！");
            return true;
        }

        mobListGUI.open(player, 0);
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command,
            @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            if ("reload".startsWith(args[0].toLowerCase())) {
                completions.add("reload");
            }
        }

        return completions;
    }
}
