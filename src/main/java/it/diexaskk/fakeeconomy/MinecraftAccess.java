package it.diexaskk.fakeeconomy;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

final class MinecraftAccess {
    private MinecraftAccess() {}
    static void showMessage(String message) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.player.displayClientMessage(Component.literal(message), false);
        }
    }
}
