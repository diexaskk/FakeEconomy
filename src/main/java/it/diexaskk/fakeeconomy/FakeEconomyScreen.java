package it.diexaskk.fakeeconomy;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FakeEconomyScreen extends Screen {
    private EditBox amountField;

    public FakeEconomyScreen() { super(Component.literal("FakeEconomy")); }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int top = this.height / 2 - 78;

        this.amountField = new EditBox(this.font, centerX - 100, top + 36, 200, 20,
                Component.literal("Importo fittizio"));
        this.amountField.setMaxLength(16);
        this.amountField.setValue(FakeEconomyClient.getFakeAmount());
        this.addRenderableWidget(this.amountField);

        this.addRenderableWidget(Button.builder(moneyButtonText(), button -> {
            FakeEconomyClient.setFakeMoneyEnabled(!FakeEconomyClient.isFakeMoneyEnabled());
            button.setMessage(moneyButtonText());
        }).bounds(centerX - 100, top, 200, 24).build());

        this.addRenderableWidget(Button.builder(payButtonText(), button -> {
            FakeEconomyClient.setFakePayEnabled(!FakeEconomyClient.isFakePayEnabled());
            button.setMessage(payButtonText());
        }).bounds(centerX - 100, top + 68, 200, 24).build());

        this.addRenderableWidget(Button.builder(Component.literal("salva importo"), button -> {
            FakeEconomyClient.setFakeAmount(this.amountField.getValue());
            this.amountField.setValue(FakeEconomyClient.getFakeAmount());
        }).bounds(centerX - 100, top + 98, 200, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("chiudi"), button -> this.onClose())
                .bounds(centerX - 100, top + 128, 200, 20).build());
    }

    private static Component moneyButtonText() {
        return Component.literal("fake money: " + (FakeEconomyClient.isFakeMoneyEnabled() ? "sì" : "no"));
    }
    private static Component payButtonText() {
        return Component.literal("fake pay: " + (FakeEconomyClient.isFakePayEnabled() ? "sì" : "no"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        int centerX = this.width / 2;
        int top = this.height / 2 - 78;
        graphics.drawCenteredString(this.font, "FakeEconomy", centerX, top - 28, 0xFFFFFF);
        graphics.drawString(this.font, "importo visualizzato", centerX - 100, top + 25, 0xAAAAAA);
        graphics.drawCenteredString(this.font, "solo locale: nessun saldo del server viene modificato",
                centerX, top + 158, 0x888888);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        FakeEconomyClient.setFakeAmount(this.amountField.getValue());
        this.minecraft.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
