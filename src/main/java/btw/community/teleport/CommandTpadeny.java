package btw.community.teleport;

import net.minecraft.src.CommandBase;
import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.ICommandSender;
import net.minecraft.src.WrongUsageException;
import net.minecraft.src.PlayerNotFoundException;

public class CommandTpadeny extends CommandBase {

    @Override
    public String getCommandName() {
        return "tpadeny";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0; // Allow all players to use it
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/tpadeny";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        EntityPlayerMP target = getCommandSenderAsPlayer(sender);
        String targetName = target.getCommandSenderName();
        
        TeleportAddon addon = TeleportAddon.getInstance();
        
        if (!addon.pendingRequests.containsKey(targetName)) {
            target.addChatMessage("\u00a7cYou do not have any pending teleport requests.");
            return;
        }

        TeleportAddon.TeleportRequest request = addon.pendingRequests.get(targetName);
        String requesterName = request.requesterName;
        
        target.addChatMessage("\u00a7cTeleport request from " + requesterName + " denied.");
        
        try {
            EntityPlayerMP requester = getPlayer(sender, requesterName);
            requester.addChatMessage("\u00a7c" + targetName + " has denied your teleport request.");
        } catch (PlayerNotFoundException e) {
            // Requester is offline, just ignore
        }
        
        addon.pendingRequests.remove(targetName);
    }
}
