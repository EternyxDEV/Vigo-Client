package net.minecraft.client.gui;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import fr.vigoria.client.guis.VigoriaMenuStyle;
import fr.vigoria.client.guis.old.added.GuiWiki;
import fr.vigoria.client.guis.plannings.GuiPlanning;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class GuiInventory extends InventoryEffectRenderer
{
    private float field_147048_u;
    private float field_147047_v;

    public GuiInventory(EntityPlayer p_i1094_1_)
    {
        super(p_i1094_1_.inventoryContainer);
        this.field_146291_p = true;
    }

    /**
     * Called from the main game loop to update the screen.
     */
    public void updateScreen()
    {
        if (this.mc.playerController.isInCreativeMode())
        {
            this.mc.displayGuiScreen(new GuiContainerCreative(this.mc.thePlayer));
        }
    }

    /**
     * Adds the buttons (and other controls) to the screen in question.
     */
    public void initGui()
    {
        this.buttonList.clear();
        if (this.mc.playerController.isInCreativeMode())
        {
            this.mc.displayGuiScreen(new GuiContainerCreative(this.mc.thePlayer));
        }
        else
        {
            super.initGui();
            boolean effects = !this.mc.thePlayer.getActivePotionEffects().isEmpty();
            int menuX = !effects && this.field_147003_i >= 34
                    ? this.field_147003_i - 29
                    : Math.min(this.width - 27, this.field_147003_i + this.field_146999_f + 5);
            int menuY = this.field_147009_r + 4;
            this.buttonList.add(new InventoryMenuButton(1, menuX, menuY,
                    "§6§lWiki", new ItemStack(Blocks.crafting_table)));
            this.buttonList.add(new InventoryMenuButton(2, menuX, menuY + 28,
                    "§6§lHDV", new ItemStack(Items.emerald)));
            this.buttonList.add(new InventoryMenuButton(3, menuX, menuY + 56,
                    "§6§lShop", new ItemStack(Items.gold_ingot)));
            this.buttonList.add(new InventoryMenuButton(4, menuX, menuY + 84,
                    "§6§lHoraires des events", new ItemStack(Items.compass)));
        }
    }

    protected void func_146979_b(int p_146979_1_, int p_146979_2_)
    {
        this.fontRendererObj.drawString(I18n.format("container.crafting", new Object[0]), 86, 16, 4210752);
    }

    /**
     * Draws the screen and all the components in it.
     */
    public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_)
    {
        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
        this.field_147048_u = (float)p_73863_1_;
        this.field_147047_v = (float)p_73863_2_;
        for (Object entry : this.buttonList) {
            InventoryMenuButton button = (InventoryMenuButton) entry;
            if (!VigoriaMenuStyle.inside(p_73863_1_, p_73863_2_, button.field_146128_h, button.field_146129_i,
                    button.field_146120_f, button.field_146121_g)) continue;
            int tooltipWidth = this.fontRendererObj.getStringWidth(button.displayString) + 16;
            int tooltipX = button.field_146128_h + button.field_146120_f + 6;
            if (tooltipX + tooltipWidth > this.width - 4) {
                tooltipX = button.field_146128_h - tooltipWidth - 6;
            }
            tooltipX = Math.max(4, tooltipX);
            int tooltipY = Math.max(4, Math.min(this.height - 23, p_73863_2_ - 8));
            GL11.glPushAttrib(GL11.GL_ENABLE_BIT);
            GL11.glDisable(GL11.GL_LIGHTING);
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            VigoriaMenuStyle.rounded(tooltipX, tooltipY, tooltipWidth, 20, 0xDFA66B2C);
            VigoriaMenuStyle.rounded(tooltipX + 1, tooltipY + 1, tooltipWidth - 2, 18, 0xF0171412);
            this.fontRendererObj.drawStringWithShadow(button.displayString, tooltipX + 8, tooltipY + 6, 0xFFFFFFFF);
            GL11.glPopAttrib();
            break;
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) {
        if (button == 0) {
            for (Object entry : this.buttonList) {
                GuiButton menuButton = (GuiButton) entry;
                if (!menuButton.mousePressed(this.mc, mouseX, mouseY)) continue;
                menuButton.func_146113_a(this.mc.getSoundHandler());
                this.actionPerformed(menuButton);
                return;
            }
        }
        super.mouseClicked(mouseX, mouseY, button);
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_)
    {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(field_147001_a);
        int var4 = this.field_147003_i;
        int var5 = this.field_147009_r;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.field_146999_f, this.field_147000_g);
        func_147046_a(var4 + 51, var5 + 75 - 3, 30, (float)(var4 + 51) - this.field_147048_u, (float)(var5 + 75 - 50) - this.field_147047_v, this.mc.thePlayer);
    }

    public static void func_147046_a(int p_147046_0_, int p_147046_1_, int p_147046_2_, float p_147046_3_, float p_147046_4_, EntityLivingBase p_147046_5_)
    {
        GL11.glEnable(GL11.GL_COLOR_MATERIAL);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_147046_0_, (float)p_147046_1_, 50.0F);
        GL11.glScalef((float)(-p_147046_2_), (float)p_147046_2_, (float)p_147046_2_);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        float var6 = p_147046_5_.renderYawOffset;
        float var7 = p_147046_5_.rotationYaw;
        float var8 = p_147046_5_.rotationPitch;
        float var9 = p_147046_5_.prevRotationYawHead;
        float var10 = p_147046_5_.rotationYawHead;
        GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
        RenderHelper.enableStandardItemLighting();
        GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(-((float)Math.atan((double)(p_147046_4_ / 40.0F))) * 20.0F, 1.0F, 0.0F, 0.0F);
        p_147046_5_.renderYawOffset = (float)Math.atan((double)(p_147046_3_ / 40.0F)) * 20.0F;
        p_147046_5_.rotationYaw = (float)Math.atan((double)(p_147046_3_ / 40.0F)) * 40.0F;
        p_147046_5_.rotationPitch = -((float)Math.atan((double)(p_147046_4_ / 40.0F))) * 20.0F;
        p_147046_5_.rotationYawHead = p_147046_5_.rotationYaw;
        p_147046_5_.prevRotationYawHead = p_147046_5_.rotationYaw;
        GL11.glTranslatef(0.0F, p_147046_5_.yOffset, 0.0F);
        RenderManager.instance.playerViewY = 180.0F;
        RenderManager.instance.func_147940_a(p_147046_5_, 0.0D, 0.0D, 0.0D, 0.0F, 1.0F);
        p_147046_5_.renderYawOffset = var6;
        p_147046_5_.rotationYaw = var7;
        p_147046_5_.rotationPitch = var8;
        p_147046_5_.prevRotationYawHead = var9;
        p_147046_5_.rotationYawHead = var10;
        GL11.glPopMatrix();
        RenderHelper.disableStandardItemLighting();
        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
        OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    protected void actionPerformed(GuiButton p_146284_1_)
    {        
    	
        if (p_146284_1_.id == 1)
        {
        	this.mc.displayGuiScreen(new GuiWiki(this.mc.thePlayer));
        }
        
        if (p_146284_1_.id == 2)
        {
        	this.mc.thePlayer.sendChatMessage("/hdv");
        }
        
        if (p_146284_1_.id == 3)
        {
        	this.mc.thePlayer.sendChatMessage("/shop");
        }
        
        if (p_146284_1_.id == 4)
        {
        	Utils.displayScreen(new GuiPlanning());
        }
        
    }

    private static final class InventoryMenuButton extends GuiButton {
        private static final int ICON_SIZE = 16;
        private static final int ICON_SHIFT_X = 1;
        private static final int ICON_SHIFT_Y = -1;
        private final ItemStack icon;

        private InventoryMenuButton(int id, int x, int y, String label, ItemStack icon) {
            super(id, x, y, 24, 24, label);
            this.icon = icon;
        }

        @Override
        public void drawButton(Minecraft mc, int mouseX, int mouseY) {
            if (!this.field_146125_m) return;
            boolean hovered = VigoriaMenuStyle.inside(mouseX, mouseY,
                    this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g);
            VigoriaMenuStyle.rounded(this.field_146128_h, this.field_146129_i,
                    this.field_146120_f, this.field_146121_g,
                    hovered ? 0xFFE5BC72 : 0xB0795A3D);
            VigoriaMenuStyle.rounded(this.field_146128_h + 1, this.field_146129_i + 1,
                    this.field_146120_f - 2, this.field_146121_g - 2,
                    hovered ? 0xE04B3422 : 0xD0201D1A);
            GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_CURRENT_BIT);
            RenderHelper.enableGUIStandardItemLighting();
            GL11.glEnable(GL11.GL_DEPTH_TEST);
            float oldDepth = GuiScreen.itemRender.zLevel;
            GuiScreen.itemRender.zLevel = 100.0F;
            int iconX = this.field_146128_h + (this.field_146120_f - ICON_SIZE) / 2 + ICON_SHIFT_X;
            int iconY = this.field_146129_i + (this.field_146121_g - ICON_SIZE) / 2 + ICON_SHIFT_Y;
            GuiScreen.itemRender.renderItemAndEffectIntoGUI(mc.fontRenderer, mc.getTextureManager(),
                    this.icon, iconX, iconY);
            GuiScreen.itemRender.zLevel = oldDepth;
            GL11.glPopAttrib();
        }
    }
}
