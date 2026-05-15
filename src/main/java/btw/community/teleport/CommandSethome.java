package btw.community.teleport;

import net.minecraft.src.CommandBase;
import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.ICommandSender;

public class CommandSethome extends CommandBase {

    @Override
    public String getCommandName() {
        return "sethome";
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
        return "/sethome";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        EntityPlayerMP player = getCommandSenderAsPlayer(sender);
        
        HomeManager.setHome(player);
        
        player.worldObj.playSoundAtEntity(player, "random.levelup", 0.5F, 1.0F);
        player.addChatMessage("\u00a7aHome set successfully!");
    }
}
