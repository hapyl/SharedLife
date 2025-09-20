package me.hapyl.life;

import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scheduler.BukkitRunnable;

import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

public class EventListener implements Listener {
    
    @EventHandler
    public void handlePlayerJoinEvent(PlayerJoinEvent ev) {
        final Player player = ev.getPlayer();
        final PlayerInventory inventory = player.getInventory();
        
        final Collection<? extends Player> onlinePlayers = Bukkit.getOnlinePlayers();
        
        // If the player is first online, load the inventory from the file
        if (onlinePlayers.size() == 1) {
            inventory.setContents(SharedInventory.load());
        }
        // Otherwise poll from any online player
        else {
            final Player anyPlayer = onlinePlayers.stream()
                                                  .filter(Predicate.not(player::equals))
                                                  .findAny()
                                                  .orElseThrow();
            
            inventory.setContents(anyPlayer.getInventory().getContents());
        }
    }
    
    @EventHandler
    public void handlePlayerQuitEvent(PlayerQuitEvent ev) {
        // If we're the last player online, save the inventory
        if (Bukkit.getOnlinePlayers().size() == 1) {
            SharedInventory.save(ev.getPlayer().getInventory());
        }
    }
    
    @EventHandler
    public void handlePlayerInventorySlotChangeEvent(PlayerInventorySlotChangeEvent ev) {
        onInventoryUpdated(ev.getPlayer());
    }
    
    @EventHandler
    public void handlePlayerDeathEvent(PlayerDeathEvent ev) {
        // Because of some caveats, we have to manually drop the items ¯\_(ツ)_/¯
        final Player player = ev.getPlayer();
        final Location location = player.getLocation();
        final World world = player.getWorld();
        
        final List<ItemStack> drops = ev.getDrops();
        
        for (ItemStack drop : drops) {
            world.dropItemNaturally(location, drop);
        }
        
        drops.clear();
    }
    
    public static void onInventoryUpdated(@Nonnull Player player) {
        final ItemStack[] contents = player.getInventory().getContents();
        
        // Then we broadcast the inventory to everyone EXCEPT ourselves
        Bukkit.getOnlinePlayers()
              .stream()
              .filter(Predicate.not(player::equals))
              .forEach(other -> other.getInventory().setContents(contents));
    }
    
    public static void later(@Nonnull Runnable runnable, int delay) {
        new BukkitRunnable() {
            @Override
            public void run() {
                runnable.run();
            }
        }.runTaskLater(Main.instance(), delay);
    }
    
}
