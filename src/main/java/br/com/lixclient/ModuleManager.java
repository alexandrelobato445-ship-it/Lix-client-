
package br.com.lixclient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    public static final List<ClientModule> modules =
        new ArrayList<ClientModule>();

    public static void registerModules() {

        modules.clear();

        modules.add(new ClientModule("CPS Counter"));
        modules.add(new ClientModule("FPS Counter"));
        modules.add(new ClientModule("Ping Counter"));
        modules.add(new ClientModule("Toggle Sprint"));
        modules.add(new ClientModule("Free Look 360"));
        modules.add(new ClientModule("No Hurt Cam"));
        modules.add(new ClientModule("TNT Timer"));
        modules.add(new ClientModule("Timber"));
        modules.add(new ClientModule("Block Overlay"));
        modules.add(new ClientModule("Potion Effects"));
        modules.add(new ClientModule("Scoreboard"));
        modules.add(new ClientModule("GUI Scale"));
        modules.add(new ClientModule("Titles"));
        modules.add(new ClientModule("Name Tags"));
        modules.add(new ClientModule("Time Changer"));
        modules.add(new ClientModule("Chat"));
    }
}
