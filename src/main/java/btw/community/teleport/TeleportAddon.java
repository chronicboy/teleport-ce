package btw.community.teleport;

import api.BTWAddon;
import java.util.HashMap;
import java.util.Map;

public class TeleportAddon extends BTWAddon {
    private static TeleportAddon instance;
    
    // Key is the target player (who receives the request)
    public Map<String, TeleportRequest> pendingRequests = new HashMap<>();
    
    // Configuration
    public static final long REQUEST_TIMEOUT = 60000; // 60 seconds

    public static class TeleportRequest {
        public final String requesterName;
        public final boolean isTphere;
        public final long timestamp;

        public TeleportRequest(String requesterName, boolean isTphere) {
            this.requesterName = requesterName;
            this.isTphere = isTphere;
            this.timestamp = System.currentTimeMillis();
        }
    }

    public TeleportAddon() {
        super();
        this.addonName = "Teleport CE";
        this.versionString = "1.0.0";
        this.modID = "teleport-ce";
        instance = this;
    }

    public static TeleportAddon getInstance() {
        return instance;
    }

    @Override
    public void initialize() {
        this.registerAddonCommand(new CommandTpa());
        this.registerAddonCommand(new CommandTphere());
        this.registerAddonCommand(new CommandTpaccept());
        this.registerAddonCommand(new CommandTpadeny());
        this.registerAddonCommand(new CommandSethome());
        this.registerAddonCommand(new CommandHome());
    }
}
