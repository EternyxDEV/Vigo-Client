package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.util.Iterator;

public class ModulePotions extends Module {

    private static final float HUD_SCALE = 0.6F;
    private final ResourceLocation inventoryPath = new ResourceLocation("textures/gui/container/inventory.png");

    public ModulePotions(int posX, int posY) {
        super("Potions", posX, posY, 56, 80);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnablePotionsHud();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        EntityClientPlayerMP player = Utils.minecraft.thePlayer;
        if (player == null) {
            return;
        }

        int heightModifier = 0;
        GL11.glPushMatrix();
        GL11.glTranslatef(this.getPosX(), this.getPosY(), 0.0F);
        GL11.glScalef(HUD_SCALE, HUD_SCALE, 1.0F);

        if (!player.getActivePotionEffects().isEmpty()) {
            for (Iterator<?> it = player.getActivePotionEffects().iterator(); it.hasNext(); ) {
                PotionEffect potionEffect = (PotionEffect) it.next();
                Potion potion = Potion.potionTypes[potionEffect.getPotionID()];

                GL11.glColor4f(1F, 1F, 1F, 1F);
                Utils.minecraft.getTextureManager().bindTexture(this.inventoryPath);

                if (potion.hasStatusIcon()) {
                    int iconIndex = potion.getStatusIconIndex();
                    Utils.minecraft.ingameGUI.drawTexturedModalRect(3, heightModifier,
                            iconIndex % 8 * 18, 198 + iconIndex / 8 * 18, 18, 18);
                }


                int amplifier = potionEffect.getAmplifier() + 1;
                Utils.displayString("&7Niv. &d" + amplifier, 25, heightModifier);


                String duration = Potion.getDurationString(potionEffect);
                Utils.displayString("&f" + duration, 25, heightModifier + 10);

                heightModifier += 25;
            }
        }
        GL11.glPopMatrix();
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public void save() {
        this.getConfig().setPotionsPosX(this.getPosX());
        this.getConfig().setPotionsPosY(this.getPosY());
    }
}
