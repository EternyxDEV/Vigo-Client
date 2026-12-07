package fr.vigoria.client.machines.unenchanter;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnchantmentNameParts;
import net.minecraft.world.World;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import org.lwjgl.opengl.GL11;

/** Enhanced enchanting screen for the Unenchanter block. */
public class GuiUnenchanter extends GuiContainer {

    private static final ResourceLocation ENCHANTING_TEXTURE =
            new ResourceLocation("textures/gui/container/enchanting_table.png");

    public GuiUnenchanter(InventoryPlayer inventoryPlayer, World world, int posX, int posY, int posZ) {
        super(new ContainerUnenchanter(inventoryPlayer, world, posX, posY, posZ, inventoryPlayer.player));
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    @Override
    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(ENCHANTING_TEXTURE);
        int left = (this.width - this.field_146999_f) / 2;
        int top = (this.height - this.field_147000_g) / 2;
        this.drawTexturedModalRect(left, top, 0, 0, this.field_146999_f, this.field_147000_g);

        ContainerUnenchanter container = (ContainerUnenchanter) this.field_147002_h;
        EnchantmentNameParts.instance.reseedRandomGenerator(container.optionSeed);
        for (int index = 0; index < 3; index++) {
            int rowY = top + 14 + 19 * index;
            int levelCost = container.enchantLevels[index];
            boolean available = levelCost > 0;
            boolean canAfford = this.mc.thePlayer.capabilities.isCreativeMode
                    || this.mc.thePlayer.experienceLevel >= levelCost;
            canAfford = available && canAfford;
            boolean hovered = mouseX >= left + 60 && mouseX < left + 168
                    && mouseY >= rowY && mouseY < rowY + 19 && canAfford;
            int textureY = !canAfford ? 185 : (hovered ? 204 : 166);
            this.drawTexturedModalRect(left + 60, rowY, 0, textureY, 108, 19);

            if (available) {
                String clue = EnchantmentNameParts.instance.generateNewRandomName();
                int color = canAfford ? (hovered ? 0xFFFFAA : 0x80A080) : 0x606060;
                this.mc.standardGalacticFontRenderer.drawSplitString(clue, left + 62, rowY + 5, 79, color);
                String cost = String.valueOf(levelCost);
                this.mc.fontRenderer.drawStringWithShadow(cost,
                        left + 164 - this.mc.fontRenderer.getStringWidth(cost), rowY + 5,
                        canAfford ? 0xA0A0A0 : 0x606060);
            }
        }
    }

    @Override
    protected void func_146979_b(int mouseX, int mouseY) {
        this.fontRendererObj.drawString("Enchantement amélioré", 12, 5, 0x404040);
        this.fontRendererObj.drawString("Inventaire", 8, this.field_147000_g - 96 + 2, 0x404040);

        ContainerUnenchanter container = (ContainerUnenchanter) this.field_147002_h;
        int left = (this.width - this.field_146999_f) / 2;
        int top = (this.height - this.field_147000_g) / 2;
        for (int option = 0; option < 3; option++) {
            int rowY = top + 14 + 19 * option;
            if (container.enchantLevels[option] <= 0 || container.optionEnchantments[option] < 0
                    || mouseX < left + 60 || mouseX >= left + 168
                    || mouseY < rowY || mouseY >= rowY + 19) continue;

            int id = container.optionEnchantments[option];
            Enchantment enchantment = id < Enchantment.enchantmentsList.length
                    ? Enchantment.enchantmentsList[id] : null;
            if (enchantment != null) {
                java.util.List<String> tooltip = java.util.Collections.singletonList(
                        enchantment.getTranslatedName(container.resultLevels[option]));
                Gui.drawHoveringText(tooltip, mouseX, mouseY, this.fontRendererObj, this.width, this.height);
            }
            break;
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) {
            int left = (this.width - this.field_146999_f) / 2;
            int top = (this.height - this.field_147000_g) / 2;
            for (int index = 0; index < 3; index++) {
                int rowY = top + 14 + 19 * index;
                ContainerUnenchanter container = (ContainerUnenchanter) this.field_147002_h;
                int cost = container.enchantLevels[index];
                if (cost > 0 && (this.mc.thePlayer.capabilities.isCreativeMode
                        || this.mc.thePlayer.experienceLevel >= cost)
                        && mouseX >= left + 60 && mouseX < left + 168
                        && mouseY >= rowY && mouseY < rowY + 19) {
                    byte[] data = new byte[] {(byte) index};
                    this.mc.getNetHandler().addToSendQueue(
                            new C17PacketCustomPayload("Vigoria|DamageAdded", data));
                    return;
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }
}
