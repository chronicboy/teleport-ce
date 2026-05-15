package btw.community.teleport;

import net.minecraft.src.CommandBase;
import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.ICommandSender;
import net.minecraft.src.WrongUsageException;
import net.minecraft.src.PlayerNotFoundException;

public class CommandTpa extends CommandBase {

    @Override
    public String getCommandName() {
        return "tpa";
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
        return "/tpa <player>";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 1) {
            throw new WrongUsageException("commands.tpa.usage");
        }

        EntityPlayerMP requester = getCommandSenderAsPlayer(sender);
        EntityPlayerMP target = getPlayer(sender, args[0]);

        if (requester == target) {
            requester.addChatMessage("\u00a7cYou cannot teleport to yourself.");
            return;
        }

        String targetName = target.getCommandSenderName();
        String requesterName = requester.getCommandSenderName();

        TeleportAddon addon = TeleportAddon.getInstance();
        addon.pendingRequests.put(targetName, new TeleportAddon.TeleportRequest(requesterName, false));

        // Play a "ding" sound for the target to get their attention
        target.worldObj.playSoundAtEntity(target, "random.orb", 1.0F, 1.0F);

        requester.addChatMessage("\u00a7eTeleport request sent to " + targetName + ".");
        target.addChatMessage("\u00a7e" + requesterName + " has requested to teleport to you.");
        target.addChatMessage("\u00a7eType \u00a7a/tpaccept\u00a7e to accept or \u00a7c/tpadeny\u00a7e to deny.");
    }

    @Override
    public java.util.List addTabCompletionOptions(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            return getListOfStringsMatchingLastWord(args, net.minecraft.server.MinecraftServer.getServer().getAllUsernames());
        }
        return null;
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return index == 0;
    }
}
