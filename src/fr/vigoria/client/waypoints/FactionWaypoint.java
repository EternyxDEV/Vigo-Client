package fr.vigoria.client.waypoints;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class FactionWaypoint {
    private static final ResourceLocation ICON = new ResourceLocation("minecraft", "textures/vigoria/waypoints/waypoint.png");
    private static final long DURATION_MS = 30000L;
    private static final Map<String, Marker> MARKERS = new ConcurrentHashMap<String, Marker>();

    private FactionWaypoint() {}

    public static void add(String sender, int dimension, int x, int y, int z) {
        MARKERS.put(sender, new Marker(sender, dimension, x, y, z, System.currentTimeMillis() + DURATION_MS));
        Minecraft mc = Minecraft.getMinecraft();
        mc.func_152344_a(() -> {
            if (mc.thePlayer != null) mc.thePlayer.playSound("random.orb", 0.6F, 1.7F);
        });
    }

    public static void sendPing(Minecraft mc) {
        if (mc.thePlayer == null || mc.theWorld == null || mc.thePlayer.sendQueue == null) return;
        net.minecraft.util.MovingObjectPosition target = mc.thePlayer.rayTrace(256.0D, 1.0F);
        if (target == null || target.typeOfHit != net.minecraft.util.MovingObjectPosition.MovingObjectType.BLOCK) return;
        int x = target.blockX;
        int y = target.blockY;
        int z = target.blockZ;
        mc.thePlayer.sendQueue.addToSendQueue(new FactionWaypointPacket(x, y, z));
    }

    public static void renderWorld(Minecraft mc, float partialTicks) {
        if (mc.thePlayer == null || mc.theWorld == null) return;
        double px = mc.thePlayer.prevPosX + (mc.thePlayer.posX - mc.thePlayer.prevPosX) * partialTicks;
        double py = mc.thePlayer.prevPosY + (mc.thePlayer.posY - mc.thePlayer.prevPosY) * partialTicks + mc.thePlayer.getEyeHeight();
        double pz = mc.thePlayer.prevPosZ + (mc.thePlayer.posZ - mc.thePlayer.prevPosZ) * partialTicks;

        for (Marker marker : MARKERS.values()) {
            if (marker.expiresAt < System.currentTimeMillis()) {
                MARKERS.remove(marker.sender, marker);
                continue;
            }
            if (mc.thePlayer.dimension != marker.dimension) continue;
            double dx = marker.x + 0.5D - px;
            double dy = marker.y + 0.5D - py;
            double dz = marker.z + 0.5D - pz;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            int metres = (int)Math.round(distance);
            float markerScale = (float)Math.max(0.025D, Math.min(0.45D, distance / 900.0D));
            String label = marker.sender + " §7(§f" + metres + "m§7)";
            GL11.glPushMatrix();
            GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_DEPTH_BUFFER_BIT | GL11.GL_COLOR_BUFFER_BIT);
            GL11.glTranslatef((float)(marker.x + 0.5D - RenderManager.renderPosX),
                    (float)(marker.y + 1.05D - RenderManager.renderPosY),
                    (float)(marker.z + 0.5D - RenderManager.renderPosZ));
            GL11.glRotatef(-RenderManager.instance.playerViewY, 0.0F, 1.0F, 0.0F);
            GL11.glRotatef(RenderManager.instance.playerViewX, 1.0F, 0.0F, 0.0F);
            GL11.glScalef(-markerScale, -markerScale, markerScale);
            GL11.glDisable(GL11.GL_LIGHTING);
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            GL11.glDepthMask(false);
            drawIcon(mc, -10, -22);
            mc.fontRenderer.drawStringWithShadow(label, -mc.fontRenderer.getStringWidth(label) / 2, 2, 0xFFFFFF);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
        }
    }

    private static void drawIcon(Minecraft mc, int x, int y) {
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1F, 1F, 1F, 1F);
        mc.getTextureManager().bindTexture(ICON);
        Tessellator t = Tessellator.instance;
        t.startDrawingQuads();
        t.addVertexWithUV(x, y + 20, 0, 0, 1);
        t.addVertexWithUV(x + 20, y + 20, 0, 1, 1);
        t.addVertexWithUV(x + 20, y, 0, 1, 0);
        t.addVertexWithUV(x, y, 0, 0, 0);
        t.draw();
        GL11.glDisable(GL11.GL_BLEND);
    }

    private static final class Marker {
        final String sender;
        final int dimension;
        final int x, y, z;
        final long expiresAt;
        Marker(String sender, int dimension, int x, int y, int z, long expiresAt) {
            this.sender = sender; this.dimension = dimension; this.x = x; this.y = y; this.z = z; this.expiresAt = expiresAt;
        }
    }
}
