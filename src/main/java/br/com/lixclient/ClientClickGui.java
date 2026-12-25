
package br.com.lixclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;

@Mod(
    modid = "lixclient",
    name = "LixClient",
    version = "1.0",
    acceptedMinecraftVersions = "[1.8.9]"
)
public class LixClient {

    private static KeyBinding openMenu;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {

        ModuleManager.registerModules();

        openMenu = new KeyBinding(
            "Abrir LixClient",
            Keyboard.KEY_RSHIFT,
            "LixClient"
        );

        net.minecraftforge.fml.client.registry.ClientRegistry
            .registerKeyBinding(openMenu);

        MinecraftForge.EVENT_BUS.register(this);

        System.out.println("LixClient iniciado!");
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (openMenu.isPressed()) {
            Minecraft.getMinecraft()
                .displayGuiScreen(new ClientClickGui());
        }
    }
}

package br.com.lixclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;

@Mod(
    modid = "lixclient",
    name = "LixClient",
    version = "1.0",
    acceptedMinecraftVersions = "[1.8.9]"
)
public class LixClient {

    private static KeyBinding openMenu;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {

        ModuleManager.registerModules();

        openMenu = new KeyBinding(
            "Abrir LixClient",
            Keyboard.KEY_RSHIFT,
            "LixClient"
        );

        net.minecraftforge.fml.client.registry.ClientRegistry
            .registerKeyBinding(openMenu);

        MinecraftForge.EVENT_BUS.register(this);

        System.out.println("LixClient iniciado!");
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (openMenu.isPressed()) {
            Minecraft.getMinecraft()
                .displayGuiScreen(new ClientClickGui());
        }
    }
}
