package com.hardszvick.motd.adapter;

import com.hardszvick.motd.service.MOTDService;

import net.kyori.adventure.text.Component;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerListPingEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class MOTDPluginAdapter implements Listener {

    private final MOTDService motdService;
    private final JavaPlugin plugin;
    private final Integer seconds;

    public MOTDPluginAdapter(JavaPlugin plugin, MOTDService  motdService, Integer seconds) {
        this.plugin = plugin;
        this.motdService = motdService;
        this.seconds = seconds;
        Bukkit.getPluginManager().registerEvents(this, plugin);
        startScheduler();
    }

    private void startScheduler() {
        Bukkit.getScheduler().runTaskTimer(plugin, motdService::updateMotd, 0L, 20L * this.seconds);
    }

    @EventHandler
    public void onPing(ServerListPingEvent event) {
        event.motd(Component.text(motdService.getCurrentMotd()));
    }
}
