package kite.autoharvest.command;

import kite.autoharvest.config.AutoHarvestConfig;
import kite.autoharvest.config.ModeEnum;
import kite.autoharvest.manager.ModeManager;
import kite.autoharvest.mode.AutoMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

public class ModeCommand {

    public static int executeToggle() {
        ModeManager.INSTANCE.toggle();
        return 1;
    }

    public static int executeSetMode(ModeEnum mode) {
        LocalPlayer player = Minecraft.getInstance().player;

        AutoMode autoMode = mode.setMode();
        ModeManager.INSTANCE.setCurrentMode(autoMode);
        AutoHarvestConfig.getInstance().thecurrentMode = mode;
        AutoHarvestConfig.save();
        if (player != null) {
            player.sendSystemMessage(Component.literal(
                    Component.translatable("autoharvest.mode.switch").getString() + autoMode.getName()));
        }
        return 1;
    }
}
