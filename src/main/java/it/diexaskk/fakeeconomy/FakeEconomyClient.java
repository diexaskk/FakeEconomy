package it.diexaskk.fakeeconomy;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class FakeEconomyClient implements ClientModInitializer {
    public static final String MOD_ID = "fakeeconomy";
    private static final Pattern PAY_PATTERN =
            Pattern.compile("(?i)^pay\\s+(\\S+)\\s+([0-9]+(?:[.,][0-9]{1,2})?)\\s*$");

    private static boolean fakeMoneyEnabled = true;
    private static boolean fakePayEnabled = true;
    private static String fakeAmount = "1000";

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );
        KeyMapping openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.fakeeconomy.open_menu",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_RIGHT_SHIFT,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                if (client.screen == null) client.setScreen(new FakeEconomyScreen());
            }
        });

        ClientSendMessageEvents.ALLOW_COMMAND.register(command -> {
            String normalized = command.stripLeading().toLowerCase(Locale.ROOT);
            if (!fakePayEnabled || !(normalized.equals("pay") || normalized.startsWith("pay "))) {
                return true;
            }
            Matcher matcher = PAY_PATTERN.matcher(command);
            if (matcher.matches()) {
                String playerName = matcher.group(1);
                String amount = matcher.group(2).replace(',', '.');
                MinecraftAccess.showMessage("§a[FakeEconomy] §fPagamento simulato: §e" + amount
                        + " §f→ §b" + playerName + " §7(client-side, non inviato al server)");
            } else {
                MinecraftAccess.showMessage("§e[FakeEconomy] §fUso simulato: /pay <giocatore> <importo>");
            }
            return false;
        });
    }

    public static boolean isFakeMoneyEnabled() { return fakeMoneyEnabled; }
    public static void setFakeMoneyEnabled(boolean enabled) { fakeMoneyEnabled = enabled; }
    public static boolean isFakePayEnabled() { return fakePayEnabled; }
    public static void setFakePayEnabled(boolean enabled) { fakePayEnabled = enabled; }
    public static String getFakeAmount() { return fakeAmount; }

    public static void setFakeAmount(String amount) {
        if (amount != null && amount.matches("[0-9]{1,12}(?:[.,][0-9]{1,2})?")) {
            fakeAmount = amount.replace(',', '.');
        }
    }
}
