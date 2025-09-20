package me.hapyl.life;

import com.google.gson.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import javax.annotation.Nonnull;
import java.io.*;
import java.util.Map;

public class SharedInventory {
    
    public static final int inventorySize = 43;
    
    private SharedInventory() {
    }
    
    public static void save(@Nonnull PlayerInventory inventory) {
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        final JsonArray contentsJson = new JsonArray();
        
        for (final ItemStack itemStack : inventory.getContents()) {
            contentsJson.add(gson.toJsonTree(itemStack != null ? itemStack.serialize() : JsonNull.INSTANCE));
        }
        
        // Write to file
        try (FileWriter writer = new FileWriter(jsonFile())) {
            gson.toJson(contentsJson, writer);
            
            Utils.debug("Successfully saved inventory!");
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Nonnull
    @SuppressWarnings("unchecked")
    public static ItemStack[] load() {
        final ItemStack[] contents = new ItemStack[inventorySize];
        
        // Load from file
        final Gson gson = new Gson();
        
        try (FileReader reader = new FileReader(jsonFile())) {
            final JsonArray jsonContents = gson.fromJson(reader, JsonArray.class);
            
            for (int i = 0; i < inventorySize; i++) {
                final JsonElement jsonElement = jsonContents.get(i);
                
                if (jsonElement.isJsonNull()) {
                    continue;
                }
                
                contents[i] = ItemStack.deserialize(gson.fromJson(jsonElement, Map.class));
            }
            
            Utils.debug("Successfully loaded inventory!");
        }
        catch (FileNotFoundException ignored) { // If file not found most likely means first join
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        return contents;
    }
    
    private static File jsonFile() {
        final File folder = Main.instance().getDataFolder();
        
        if (!folder.exists()) {
            folder.mkdirs();
        }
        
        return new File(folder, "inventory.json");
    }
    
}
