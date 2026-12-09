package net.justminecraft.plots.util;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;

public class PaperUtil {

    public static Location getOrigin(Entity entity) {
        return entity.getOrigin();
    }

    public static void teleportAsync(Entity entity, Location location, PlayerTeleportEvent.TeleportCause command) {
        entity.teleportAsync(location, command);
    }
}
