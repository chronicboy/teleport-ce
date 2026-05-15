package btw.community.teleport;

import net.minecraft.server.MinecraftServer;
import net.minecraft.src.EntityPlayerMP;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class HomeManager {
    private static final Map<String, HomeLocation> homes = new HashMap<>();
    private static File getSaveFile() {
        File dataDir = MinecraftServer.getServer().worldServers[0].getSaveHandler().getMapFileFromName("dummy").getParentFile();
        return new File(dataDir, "teleport_ce_homes.properties");
    }

    public static void loadHomes() {
        homes.clear();
        File saveFile = getSaveFile();
        if (!saveFile.exists()) return;

        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(saveFile)) {
            props.load(in);
            for (String key : props.stringPropertyNames()) {
                String value = props.getProperty(key);
                String[] parts = value.split(",");
                if (parts.length == 4) {
                    double x = Double.parseDouble(parts[0]);
                    double y = Double.parseDouble(parts[1]);
                    double z = Double.parseDouble(parts[2]);
                    int dim = Integer.parseInt(parts[3]);
                    homes.put(key, new HomeLocation(x, y, z, dim));
                }
            }
        } catch (Exception e) {
            System.err.println("[Teleport CE] Failed to load homes!");
            e.printStackTrace();
        }
    }

    public static void saveHomes() {
        Properties props = new Properties();
        for (Map.Entry<String, HomeLocation> entry : homes.entrySet()) {
            HomeLocation loc = entry.getValue();
            props.setProperty(entry.getKey(), loc.x + "," + loc.y + "," + loc.z + "," + loc.dimension);
        }

        try (FileOutputStream out = new FileOutputStream(getSaveFile())) {
            props.store(out, "Teleport CE Homes");
        } catch (Exception e) {
            System.err.println("[Teleport CE] Failed to save homes!");
            e.printStackTrace();
        }
    }

    public static void setHome(EntityPlayerMP player) {
        if (homes.isEmpty()) {
            loadHomes(); // Ensure they are loaded
        }
        homes.put(player.getCommandSenderName(), new HomeLocation(player.posX, player.posY, player.posZ, player.dimension));
        saveHomes();
    }

    public static HomeLocation getHome(EntityPlayerMP player) {
        if (homes.isEmpty()) {
            loadHomes();
        }
        return homes.get(player.getCommandSenderName());
    }

    public static class HomeLocation {
        public final double x, y, z;
        public final int dimension;

        public HomeLocation(double x, double y, double z, int dimension) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.dimension = dimension;
        }
    }
}
