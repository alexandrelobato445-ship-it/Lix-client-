
package br.com.lixclient;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = "lixclient",
    name = "LixClient",
    version = "1.0",
    acceptedMinecraftVersions = "[1.8.9]"
)
public class LixClient {

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        System.out.println("LixClient iniciado!");
    }
}
