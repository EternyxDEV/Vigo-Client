package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import org.lwjgl.opengl.GL11;

public class ModuleArmorAndPotions extends Module {

    private final RenderItem itemRenderer = new RenderItem();

    public ModuleArmorAndPotions(int posX, int posY) {
        super("Armure", posX, posY, 55, 70);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableArmorHud();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        EntityClientPlayerMP player = Utils.minecraft.thePlayer;
        if (player == null) return;

        int heightModifier = this.getPosY();

        // Affiche l’armure
        for (int slot = 3; slot >= 0; slot--) {
            ItemStack armorItem = player.inventory.armorItemInSlot(slot);
            if (armorItem != null) {
                this.renderArmorSlot(slot, this.getPosX() + 5, heightModifier);
                heightModifier += 15;
            }
        }

        // Affiche l’item à la main si c’est une arme ou outil
        ItemStack hand = player.inventory.getCurrentItem();
        if (hand != null && (hand.getItem() instanceof ItemSword || hand.getItem() instanceof ItemBow
                || hand.getItem() instanceof ItemTool || hand.getItem() instanceof ItemFlintAndSteel
                || hand.getItem() instanceof ItemShears || hand.getItem() instanceof ItemFishingRod)) {
            this.itemRenderer.renderItemAndEffectIntoGUI(Utils.minecraft.fontRenderer,
                    Utils.minecraft.getTextureManager(), hand, this.getPosX() + 5, heightModifier);
            this.itemRenderer.renderArmorHUD(Utils.minecraft.fontRenderer,
                    Utils.minecraft.getTextureManager(), hand, this.getPosX() + 25, heightModifier + 5, null);
        }

        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glColor4f(1F, 1F, 1F, 1F);
    }

    private void renderArmorSlot(int armorSlotValue, int posX, int posY) {
        ItemStack item = Utils.minecraft.thePlayer.inventory.armorItemInSlot(armorSlotValue);
        if (item != null) {
            this.itemRenderer.renderItemAndEffectIntoGUI(Utils.minecraft.fontRenderer,
                    Utils.minecraft.getTextureManager(), item, posX, posY);
            this.itemRenderer.renderArmorHUD(Utils.minecraft.fontRenderer,
                    Utils.minecraft.getTextureManager(), item, posX + 20, posY + 4, null);
        }
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public void save() {
        this.getConfig().setArmorPosX(this.getPosX());
        this.getConfig().setArmorPosY(this.getPosY());
    }
}
