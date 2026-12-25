
package br.com.lixclient;

import java.util.ArrayDeque;
import java.util.Deque;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudRenderer {

    private final Minecraft mc = Minecraft.getMinecraft();
    private final Deque<Long> clicks = new ArrayDeque<Long>();

    @SubscribeEvent
    public void onMouse(MouseEvent event) {MinecraftForge.EVENT_BUS.register(new HudRenderer());
        if (event.button >= 0 && event.buttonstate) {
            long now = System.currentTimeMillis();
            clicks.addLast(now);
        }
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Post event) {

        if (event.type != RenderGameOverlayEvent.ElementType.ALL)
            return;

        if (mc.thePlayer == null || mc.theWorld == null)
            return;

        long now = System.currentTimeMillis();

        while (!clicks.isEmpty() &&
               now - clicks.peekFirst() > 1000) {
            clicks.removeFirst();
        }

        int cps = clicks.size();
        int fps = Minecraft.getDebugFPS();
        int ping = 0;

        NetworkPlayerInfo info =
            mc.getNetHandler().getPlayerInfo(
                mc.thePlayer.getUniqueID()
            );

        if (info != null) {
            ping = info.getResponseTime();
        }

        mc.fontRendererObj.drawStringWithShadow(
            "LixClient | CPS: " + cps,
            5, 5, 0xFFFFFFFF
        );

        mc.fontRendererObj.drawStringWithShadow(
            "FPS: " + fps,
            5, 17, 0xFF55FFFF
        );

        mc.fontRendererObj.drawStringWithShadow(
            "Ping: " + ping + " ms",
            5, 29, 0xFF55FF55
        );
    }
}MinecraftForge.EVENT_BUS.register(this);MinecraftForge.EVENT_BUS.register(new HudRenderer());
