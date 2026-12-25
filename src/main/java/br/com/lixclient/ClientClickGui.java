
package br.com.lixclient;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;

public class ClientClickGui extends GuiScreen {

    @Override
    public void initGui() {
        this.buttonList.clear();

        this.buttonList.add(
            new GuiButton(0, width / 2 - 100, height / 2 - 10,
            200, 25, "LixClient - Modulos")
        );

        this.buttonList.add(
            new GuiButton(1, width / 2 - 100, height / 2 + 25,
            200, 25, "Fechar")
        );
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 1) {
            mc.displayGuiScreen(null);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        drawCenteredString(
            fontRendererObj,
            "LixClient",
            width / 2,
            height / 2 - 60,
            0x9988FF
        );

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
