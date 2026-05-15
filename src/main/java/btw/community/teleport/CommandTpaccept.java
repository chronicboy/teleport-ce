package btw.community.teleport;

import net.minecraft.src.CommandBase;
import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.ICommandSender;
import net.minecraft.src.WrongUsageException;

public class CommandTpaccept extends CommandBase {

    @Override
    public String getCommandName() {
        return "tpaccept";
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
        return "/tpaccept";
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
        if (System.currentTimeMillis() - request.timestamp > TeleportAddon.REQUEST_TIMEOUT) {
            target.addChatMessage("\u00a7cThe teleport request has expired.");
            addon.pendingRequests.remove(targetName);
            return;
        }

        String requesterName = request.requesterName;
        EntityPlayerMP requester = getPlayer(sender, requesterName); // Will throw if not found
        
        if (requester.dimension != target.dimension) {
            target.addChatMessage("\u00a7c" + requesterName + " is in a different dimension. Teleport failed.");
            requester.addChatMessage("\u00a7cCannot teleport as you are in different dimensions.");
        } else {
            EntityPlayerMP personTeleporting = request.isTphere ? target : requester;
            EntityPlayerMP destination = request.isTphere ? requester : target;

            // Play sound at departure location
            personTeleporting.worldObj.playSoundAtEntity(personTeleporting, "mob.endermen.portal", 1.0F, 1.0F);
            
            personTeleporting.mountEntity(null);
            personTeleporting.setPositionAndUpdate(destination.posX, destination.posY, destination.posZ);
            
            // Play sound at arrival location
            destination.worldObj.playSoundAtEntity(destination, "mob.endermen.portal", 1.0F, 1.0F);
            
            if (request.isTphere) {
                target.addChatMessage("\u00a7aTeleporting to " + requesterName + "...");
                requester.addChatMessage("\u00a7a" + targetName + " has been teleported to you.");
            } else {
                requester.addChatMessage("\u00a7aTeleporting to " + targetName + "...");
                target.addChatMessage("\u00a7a" + requesterName + " has been teleported to you.");
            }
        }
        
        addon.pendingRequests.remove(targetName);
    }
}
