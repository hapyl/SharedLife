package me.hapyl.life;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.logging.Level;
import java.util.stream.Collectors;

public final class Utils {
    
    private static final Object[] emptyArray;
    private static final ItemStack emptyItemStack;
    
    static {
        emptyArray = new Object[0];
        emptyItemStack = new ItemStack(Material.AIR);
    }
    
    private Utils() {
    }
    
    @Nonnull
    @SuppressWarnings("unchecked")
    public static <T> T[] emptyArray() {
        return (T[]) emptyArray;
    }
    
    @Nonnull
    public static ItemStack emptyItemStack() {
        return emptyItemStack;
    }
    
    public static void debug(@Nullable Object object) {
        final TextComponent debug = Component.text("[DEBUG] ", NamedTextColor.RED)
                                             .append(Component.text(String.valueOf(object), NamedTextColor.GRAY, TextDecoration.ITALIC));
        
        Bukkit.getOnlinePlayers().stream()
              .filter(Player::isOp)
              .forEach(player -> player.sendMessage(debug));
        
        // Also send to console
        Bukkit.getConsoleSender().sendMessage(debug);
    }
    
}
