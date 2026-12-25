
package br.com.lixclient;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;

public class ClientClickGui extends GuiScreen {

    @Override
    public void initGui() {
        buttonList.clear();

        int index = 0;

        for (ClientModule module : ModuleManager.modules) {
            int column = index % 2;
            int row = index / 2;

            int x = width / 2 - 155 + column * 160;
            int y = 55 + row * 28;

            buttonList.add(new GuiButton(
                index + 10,
                x,
                y,
                150,
                22,
                module.getName() + ": "
                    + (module.isEnabled() ? "ON" : "OFF")
            ));

            index++;
        }

        buttonList.add(new GuiButton(
            1, width / 2 - 75, height - 30,
            150, 20, "Fechar"
        ));
    }

    @Override
    protected void actionPerformed(GuiButton button)
            throws IOException {

        if (button.id == 1) {
            mc.displayGuiScreen(null);
            return;
        }

        int index = button.id - 10;

        if (index >= 0 &&
            index < ModuleManager.modules.size()) {

            ModuleManager.modules.get(index).toggle();
            initGui();
        }
    }

    @Override
    public void drawScreen(
        int mouseX,
        int mouseY,
        float partialTicks
    ) {
        drawDefaultBackground();

        drawCenteredString(
            fontRendererObj,
            "LixClient",
            width / 2,
            20,
            0x9988FF
        );

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
