package com.YoyoShkaa.heartplugin;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class HeartPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("HeartPlugin (Dark Red Edition) увімкнено! <3");
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        String message = event.getMessage();

        if (message.contains("<3")) {
            // ЗМІНИВ ТУТ:
            // §4 - це Темно-червоний (Dark Red)
            // §l - це Жирний (Bold), щоб серце було повним
            // \u2764 - символ серця
            // §r - скидання кольору
            String heart = "§4§l\u2764§r"; 
            
            event.setMessage(message.replace("<3", heart + org.bukkit.ChatColor.getLastColors(message)));
        }
    }
}