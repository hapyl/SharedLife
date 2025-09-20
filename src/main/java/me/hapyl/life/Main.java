package me.hapyl.life;

import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import javax.annotation.Nonnull;

public final class Main extends JavaPlugin {
    
    private static Main instance;
    
    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(new EventListener(), this);
        
        instance = this;
    }
    
    @Override
    public void onDisable() {
        // Save inventory?
    }
    
    @Nonnull
    public static Main instance() {
        return instance;
    }
}
