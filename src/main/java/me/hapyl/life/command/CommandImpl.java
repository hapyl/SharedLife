package me.hapyl.life.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

public abstract class CommandImpl extends Command {
    
    public CommandImpl(@NotNull String name) {
        super(name);
    }
    
    public abstract void execute(@Nonnull CommandSender sender, @Nonnull String[] args);
    
    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String[] args) {
        execute(sender, args);
        
        return true;
    }
}
