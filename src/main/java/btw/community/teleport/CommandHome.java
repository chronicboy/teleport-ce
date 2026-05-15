package btw.community.teleport;

import net.minecraft.src.CommandBase;
import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.ICommandSender;

public class CommandHome extends CommandBase {

    @Override
    public String getCommandName() {
        return "home";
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
        return "/home";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        EntityPlayerMP player = getCommandSenderAsPlayer(sender);
        
        HomeManager.HomeLocation home = HomeManager.getHome(player);
        if (home == null) {
            player.addChatMessage("\u00a7cYou have not set a home yet. Use /sethome.");
            return;
        }

        if (player.dimension != home.dimension) {
            player.addChatMessage("\u00a7cYour home is in a different dimension!");
            return;
        }

        player.worldObj.playSoundAtEntity(player, "mob.endermen.portal", 1.0F, 1.0F);
        
        player.mountEntity(null);
        player.setPositionAndUpdate(home.x, home.y, home.z);
        
        player.worldObj.playSoundAtEntity(player, "mob.endermen.portal", 1.0F, 1.0F);
        
        player.addChatMessage("\u00a7aTeleported to home.");
    }
}
