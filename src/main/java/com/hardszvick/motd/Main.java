package com.hardszvick.motd;

import com.hardszvick.motd.adapter.MOTDPluginAdapter;
import com.hardszvick.motd.domain.MOTDRotator;
import com.hardszvick.motd.service.MOTDService;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        String title = getConfig().getString("motds.title", "§lDragon§f§lCraft");
        List<String> motdList = getConfig().getStringList("motds.lists");
        int time = getConfig().getInt("motds.time", 10);

        MOTDRotator rotator = new MOTDRotator(motdList);
        MOTDService service = new MOTDService(rotator, title);

        new MOTDPluginAdapter(this, service, time);

        getLogger().info("[HardszVick] Motd ativa");
    }
}
