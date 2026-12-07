package net.minecraft.client.gui;
 
import java.awt.Color;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.modules.ModuleManager;
import fr.vigoria.client.modules.types.ModuleJob;
import fr.vigoria.client.modules.types.pings.ModulePing;
import fr.vigoria.client.profiles.Profile;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.resources.Resource;

import net.minecraft.block.Block;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.Direction;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.chunk.Chunk;
 
public class GuiIngame extends Gui
{
    private static final ResourceLocation vignetteTexPath = new ResourceLocation("textures/misc/vignette.png");
    private static final ResourceLocation widgetsTexPath = new ResourceLocation("textures/gui/widgets.png");
    private static final ResourceLocation pumpkinBlurTexPath = new ResourceLocation("textures/misc/pumpkinblur.png");
    private static final RenderItem itemRenderer = new RenderItem();
    private final Random rand = new Random();
    private final Minecraft mc;
 
    /** ChatGUI instance that retains all previous chat data */
    private final GuiNewChat persistantChatGUI;
    private final GuiStreamIndicator field_152127_m;
    private int updateCounter;
 
    /** The string specifying which record music is playing */
    private String recordPlaying = "";
 
    /** How many ticks the record playing message will be displayed */
    private int recordPlayingUpFor;
    private boolean recordIsPlaying;
 
    /** Previous frame vignette brightness (slowly changes by 1% each frame) */
    public float prevVignetteBrightness = 1.0F;
 
    /** Remaining ticks the item highlight should be visible */
    private int remainingHighlightTicks;
 
    /** The ItemStack that is currently being highlighted */
    private ItemStack highlightingItemStack;
   
    private String boutiqueMessage;
    private int boutiqueMessageTimer;
   
    public static String ConnexionMessage [] = {"", "", ""};
    public static int ConnexionTimer [] = {0, 0, 0};
    public static int ConnexionDecale [] = {0, 0, 0};
    public static int ConnexionDecaleMax [] = {0, 0, 0};
 
    protected static final ResourceLocation inventory = new ResourceLocation("textures/gui/container/inventory.png");
    private long duelTimestamp;
    private String duelHudLeftName;
    private String duelHudRightName;
    private long duelHudEndTime;
   
    public GuiIngame(Minecraft p_i46379_1_)
    {
        this.mc = p_i46379_1_;
        this.persistantChatGUI = new GuiNewChat(p_i46379_1_);
        this.field_152127_m = new GuiStreamIndicator(this.mc);
    }
   
    private String displayedCenterMessage = null;
    private int centerMessageTimer = 0;
    private String territoryWarningMessage;
    private long territoryWarningUntil;
    private String actionBarMessage;
    private long actionBarMessageUntil;
    private String questProgressTitle;
    private int questProgressValue;
    private int questProgressGoal;
    private long questProgressUntil;
   
    public void showCenterMessage(String formattedText) {
        this.displayedCenterMessage = formattedText;
        this.centerMessageTimer = 60;
    }

    public void showTerritoryWarning(String formattedText) {
        this.territoryWarningMessage = formattedText;
        this.territoryWarningUntil = System.currentTimeMillis() + 5000L;
    }

    public void showQuestProgress(String title, int progress, int goal) {
        if (title == null || goal <= 0) return;
        this.questProgressTitle = title;
        this.questProgressValue = Math.max(0, Math.min(progress, goal));
        this.questProgressGoal = goal;
        this.questProgressUntil = System.currentTimeMillis() + 3500L;
    }

    private void drawQuestProgress(int screenWidth, int screenHeight, FontRenderer fontRenderer) {
        if (this.questProgressTitle == null || this.questProgressGoal <= 0
                || System.currentTimeMillis() >= this.questProgressUntil || this.mc.gameSettings.showDebugInfo) return;

        int width = Math.min(180, screenWidth - 16);
        if (width < 120) return;
        int height = 22;
        int left = (screenWidth - width) / 2;
        int top = screenHeight - 70;
        int barLeft = left;
        int barRight = left + width;
        int barTop = top + 20;
        int barHeight = 2;
        double ratio = Math.max(0.0D, Math.min(1.0D, (double)this.questProgressValue / (double)this.questProgressGoal));
        int filledRight = barLeft + (int)Math.round((barRight - barLeft) * ratio);

        // Fond sombre, fin liseré rouge et piste grise avec remplissage vert, comme sur le modèle.
        this.drawRect(left, top, left + width, top + height, 0xD91E1A18);
        this.drawRect(left, top, left + width, top + 1, 0xFFE04B3F);
        this.drawRect(barLeft, barTop, barRight, barTop + barHeight, 0xFF303030);
        if (filledRight > barLeft) {
            this.drawRect(barLeft, barTop, filledRight, barTop + barHeight, 0xFF35B84A);
            this.drawRect(barLeft, barTop, filledRight, barTop + 1, 0xFF75D66F);
        }

        String title = "§e" + fitQuestProgressTitle(this.questProgressTitle, width, fontRenderer)
                .replaceAll("(\\d+)", "§e$1§e");
        String progress = "§a" + this.questProgressValue + "/" + this.questProgressGoal
                + " §2(" + Math.round(ratio * 100.0D) + "%)";
        drawQuestProgressText(fontRenderer, title, screenWidth / 2, top + 3);
        drawQuestProgressText(fontRenderer, progress, screenWidth / 2, top + 10);
    }

    private String fitQuestProgressTitle(String value, int panelWidth, FontRenderer fontRenderer) {
        float scale = 0.75F;
        int maxTextWidth = (int)((panelWidth - 12) / scale);
        int tierStart = value.lastIndexOf(" (Palier ");
        if (tierStart < 0) return fontRenderer.trimStringToWidth(value, maxTextWidth);

        String questName = value.substring(0, tierStart);
        String tierSuffix = value.substring(tierStart);
        int questNameWidth = Math.max(0, maxTextWidth - fontRenderer.getStringWidth(tierSuffix));
        return fontRenderer.trimStringToWidth(questName, questNameWidth) + tierSuffix;
    }

    private void drawQuestProgressText(FontRenderer fontRenderer, String text, int centerX, int y) {
        float scale = 0.75F;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)centerX, (float)y, 0.0F);
        GL11.glScalef(scale, scale, 1.0F);
        fontRenderer.drawStringWithShadow(text, -fontRenderer.getStringWidth(text) / 2, 0, 0xFFFFFF);
        GL11.glPopMatrix();
    }
    public void showBoutiqueMessage(String message) {
        this.boutiqueMessage = message;
        this.boutiqueMessageTimer = 8 * 20;
    }
   
    public void showConnexionMessage(String message) {
        if (message.startsWith("[+]")){
            message = message.replace("[+]", "§r§7[§r§a+§r§7] §2");
        }
        else {
            message = message.replace("[-]", "§r§7[§r§c-§r§7] §4");
        }

        if (ConnexionTimer[0] != 0 && ConnexionTimer[1] != 0 && ConnexionTimer[2] != 0){
            int max = 1000;
            int ou = 0;
            for(int i = 0; i < 3; ++i){

                if (ConnexionTimer[i] < max){
                    max = ConnexionTimer[i];
                    ou = i;
                }
            }
            ConnexionDecale[ou] = 0;
            ConnexionMessage[ou] = message;
            ConnexionTimer[ou] = 8 * 20;
        }
        else {
            for(int i = 0; i < 3; ++i){
                if (ConnexionMessage[i].equalsIgnoreCase("")){
                    ConnexionMessage[i] = message;
                    ConnexionTimer[i] = 8 * 20;
                    ConnexionDecale[i] = 0;
                    break;
                }
            }
        }
        for(int i = 0; i < 3; ++i){
            if (!ConnexionMessage[i].equalsIgnoreCase("")){
                ConnexionDecaleMax[i] = this.mc.fontRenderer.getStringWidth(ConnexionMessage[i]) + 5;
            }
        }
    }
   
    public void drawItemInToScreen(ItemStack is, int x, int y, float par3, boolean overlay)
    {
        if (is != null)
        {
            float an = (float)is.animationsToGo - par3;
            if (an > 0.0F)
            {
                GL11.glPushMatrix();
                float dec = 1.0F + an / 5.0F;
                GL11.glTranslatef((float)(x + 8), (float)(y + 12), 0.0F);
                GL11.glScalef(1.0F / dec, (dec + 1.0F) / 2.0F, 1.0F);
                GL11.glTranslatef((float)(-(x + 8)), (float)(-(y + 12)), 0.0F);
            }
            itemRenderer.renderItemAndEffectIntoGUI(this.mc.fontRenderer, this.mc.getTextureManager(), is, x, y);
            if (an > 0.0F)
                GL11.glPopMatrix();
        }
    }
 
    /**
     * Render the ingame overlay with quick icon bar, ...
     */
    public int getNumberOfItem() {
        int numberItem = 0;
        for (int i = 0; i < mc.thePlayer.inventory.getSizeInventory(); i++) {
            //System.out.println(i);
 
            if (mc.thePlayer.getHeldItem() != null && mc.thePlayer.inventory.getStackInSlot(i) != null
                    && mc.thePlayer.inventory.getStackInSlot(i).getItem() == mc.thePlayer.getHeldItem().getItem()) {
                numberItem += mc.thePlayer.inventory.getStackInSlot(i).stackSize;
 
            }
 
        }
        return numberItem;
    }
   
    public void renderGameOverlay(float p_73830_1_, boolean p_73830_2_, int p_73830_3_, int p_73830_4_)
    {
        ScaledResolution var5 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
        int var6 = var5.getScaledWidth();
        int var7 = var5.getScaledHeight();
        FontRenderer var8 = this.mc.fontRenderer;
        this.mc.entityRenderer.setupOverlayRendering();
        GL11.glEnable(GL11.GL_BLEND);
 
        if (Minecraft.isFancyGraphicsEnabled())
        {
            this.renderVignette(this.mc.thePlayer.getBrightness(p_73830_1_), var6, var7);
        }
        else
        {
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        }
 
        ItemStack var9 = this.mc.thePlayer.inventory.armorItemInSlot(3);
 
        if (this.mc.gameSettings.thirdPersonView == 0 && var9 != null && var9.getItem() == Item.getItemFromBlock(Blocks.pumpkin))
        {
            this.renderPumpkinBlur(var6, var7);
        }
 
        if (!this.mc.thePlayer.isPotionActive(Potion.confusion))
        {
            float var10 = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * p_73830_1_;
 
            if (var10 > 0.0F)
            {
                this.func_130015_b(var10, var6, var7);
            }
        }


        //Vigoria
        if (!this.mc.gameSettings.showDebugInfo) {
            ModuleManager moduleManager = ModuleManager.getInstance();
            for(Module module : moduleManager.getModules()) {
                if(module.canDisplay()) {
                	module.display(var6, var7, false);
                }
            }
        }

        this.drawQuestProgress(var6, var7, var8);
        this.drawDuelHud(var6);

        if (this.actionBarMessage != null) {
            if (System.currentTimeMillis() >= this.actionBarMessageUntil) {
                this.actionBarMessage = null;
            } else {
                int textWidth = var8.getStringWidth(this.actionBarMessage);
                var8.drawStringWithShadow(this.actionBarMessage, (var6 - textWidth) / 2, var7 - 68, 0xFFFFFF);
            }
        }
        //------------------------------------------------------
       
        int var11;
        int var12;
        int var13;
 
        if (!this.mc.playerController.enableEverythingIsScrewedUpMode())
        {
            if(duelTimestamp > System.currentTimeMillis()) {
                drawRect((var6 - this.mc.fontRenderer.getStringWidth(displayedCenterMessage)) / 2 - 100, var7 / 2 - 150 - 10, (var6 - this.mc.fontRenderer.getStringWidth(displayedCenterMessage)) / 2 + 100, var7 / 2 - 150 + 10, Color.ORANGE.getRGB());
 
                drawRect((var6 - this.mc.fontRenderer.getStringWidth(displayedCenterMessage)) / 2 - 100 + 1, var7 / 2 - 150 - 10 + 1, (int) ((var6 - this.mc.fontRenderer.getStringWidth(displayedCenterMessage)) / 2 - 98 + ((duelTimestamp == 0 ? 0 : (Math.round(((double) duelTimestamp - (double) System.currentTimeMillis()) / TimeUnit.SECONDS.toMillis(20) * 198)))) - 1), var7 / 2 - 150 + 10 - 1, Color.YELLOW.getRGB());
            }
 
            if (displayedCenterMessage != null) {
                GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                int alpha = centerMessageTimer < 10 ? ((int) (centerMessageTimer * 25)) : 255;
                int color = 0xffffff | ((alpha & 255) << 24);
 
                this.mc.fontRenderer.drawString(displayedCenterMessage, (var6 - this.mc.fontRenderer.getStringWidth(displayedCenterMessage)) / 2, var7 / 2 - 150, color);
               
            }
           
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(widgetsTexPath);
            InventoryPlayer var31 = this.mc.thePlayer.inventory;
            this.zLevel = -90.0F;
            this.drawTexturedModalRect(var6 / 2 - 91, var7 - 22, 0, 0, 182, 22);
            this.drawTexturedModalRect(var6 / 2 - 91 - 1 + var31.currentItem * 20, var7 - 22 - 1, 0, 22, 24, 22);
            this.mc.getTextureManager().bindTexture(icons);
            GL11.glEnable(GL11.GL_BLEND);
            OpenGlHelper.glBlendFunc(775, 769, 1, 0);
            this.drawTexturedModalRect(var6 / 2 - 7, var7 / 2 - 7, 0, 0, 16, 16);
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);
            this.mc.mcProfiler.startSection("bossHealth");
            this.renderBossHealth();
            this.mc.mcProfiler.endSection();
 
            if (this.mc.playerController.shouldDrawHUD())
            {
                this.func_110327_a(var6, var7);
            }
 
            this.mc.mcProfiler.startSection("actionBar");
            GL11.glEnable(GL12.GL_RESCALE_NORMAL);
            RenderHelper.enableGUIStandardItemLighting();
           
            for (var11 = 0; var11 < 9; ++var11)
            {
                var12 = var6 / 2 - 90 + var11 * 20 + 2;
                var13 = var7 - 16 - 3;
                this.renderInventorySlot(var11, var12, var13, p_73830_1_);
            }
           
            RenderHelper.disableStandardItemLighting();
           
            if (!this.mc.gameSettings.showDebugInfo){

               
                 int var1 = 0;
                 int var2 = 0;
                 int ph2 = 22;
 
//                  Collection ph1 = this.mc.thePlayer.getActivePotionEffects();
//
//                     if (ph1.size() > 15)
//                     {
//                         ph2 = 132 / (ph1.size() - 1);
//                     }
//                     for (Iterator ph3 = this.mc.thePlayer.getActivePotionEffects().iterator(); ph3.hasNext(); var2 += ph2)
//                     {
//                         PotionEffect ph4 = (PotionEffect)ph3.next();
//                         Potion ph5 = Potion.potionTypes[ph4.getPotionID()];
//                         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
//                         this.mc.getTextureManager().bindTexture(inventory);
//                         if (ph5.hasStatusIcon())
//                         {
//                             int ph6 = ph5.getStatusIconIndex();
//                             this.drawTexturedModalRect(var1 + var6 - 30, var2 + 75, 0 + ph6 % 8 * 18, 198 + ph6 / 8 * 18, 18, 18);
//                         }
//                         String ph7 = I18n.format(ph5.getName(), new Object[0]);
//
//                         this.mc.fontRenderer.drawStringWithShadow(Potion.getDurationString(ph4), var1 + var6 - 25 - 10 - 18, var2 + 75 + 5, 8355711);
//                 }
 
            }    
               
            RenderHelper.disableStandardItemLighting();
            this.mc.fontRenderer.drawString(ConnexionMessage[0], var6 - ConnexionDecale[0], var7 - 54, 16777215);
            this.mc.fontRenderer.drawString(ConnexionMessage[1], var6 - ConnexionDecale[1], var7 - 66, 16777215);
            this.mc.fontRenderer.drawString(ConnexionMessage[2], var6 - ConnexionDecale[2], var7 - 78, 16777215);
            GL11.glDisable(GL12.GL_RESCALE_NORMAL);
            this.mc.mcProfiler.endSection();
            GL11.glDisable(GL11.GL_BLEND);
        }
 
        int var32;
 
        if (this.mc.thePlayer.getSleepTimer() > 0)
        {
            this.mc.mcProfiler.startSection("sleep");
            GL11.glDisable(GL11.GL_DEPTH_TEST);
            GL11.glDisable(GL11.GL_ALPHA_TEST);
            var32 = this.mc.thePlayer.getSleepTimer();
            float var33 = (float)var32 / 100.0F;
 
            if (var33 > 1.0F)
            {
                var33 = 1.0F - (float)(var32 - 100) / 10.0F;
            }
 
            var12 = (int)(220.0F * var33) << 24 | 1052704;
            drawRect(0, 0, var6, var7, var12);
            GL11.glEnable(GL11.GL_ALPHA_TEST);
            GL11.glEnable(GL11.GL_DEPTH_TEST);
            this.mc.mcProfiler.endSection();
        }
 
        var32 = 16777215;
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        var11 = var6 / 2 - 91;
        int var14;
        int var15;
        int var16;
        int var17;
        float var34;
        short var38;
 
        if (this.mc.thePlayer.isRidingHorse())
        {
            this.mc.mcProfiler.startSection("jumpBar");
            this.mc.getTextureManager().bindTexture(Gui.icons);
            var34 = this.mc.thePlayer.getHorseJumpPower();
            var38 = 182;
            var14 = (int)(var34 * (float)(var38 + 1));
            var15 = var7 - 32 + 3;
            this.drawTexturedModalRect(var11, var15, 0, 84, var38, 5);
 
            if (var14 > 0)
            {
                this.drawTexturedModalRect(var11, var15, 0, 89, var14, 5);
            }
 
            this.mc.mcProfiler.endSection();
        }
        
        else if (this.mc.playerController.isInCreativeMode())
        {
            this.mc.mcProfiler.startSection("expBar");

            var12 = this.mc.thePlayer.xpBarCap();


            this.mc.mcProfiler.endSection();

            if (this.mc.thePlayer.experienceLevel > 0)
            {
                this.mc.mcProfiler.startSection("expLevel");
                boolean var39 = false;
                var14 = var39 ? 16777215 : 8453920;
                String var43 = "" + this.mc.thePlayer.experienceLevel;
                var16 = (var6 - var8.getStringWidth(var43)) / 2;
                var17 = var7 - 31 - 4;
                boolean var18 = false;
                var8.drawString(var43, var16 + 1, var17, 0);
                var8.drawString(var43, var16 - 1, var17, 0);
                var8.drawString(var43, var16, var17 + 1, 0);
                var8.drawString(var43, var16, var17 - 1, 0);
                var8.drawString(var43, var16, var17, var14);
                this.mc.mcProfiler.endSection();
            }
        }
        else if (this.mc.playerController.gameIsSurvivalOrAdventure())
        {
            this.mc.mcProfiler.startSection("expBar");
            this.mc.getTextureManager().bindTexture(Gui.icons);
            var12 = this.mc.thePlayer.xpBarCap();
 
            if (var12 > 0)
            {
                var38 = 182;
                var14 = (int)(this.mc.thePlayer.experience * (float)(var38 + 1));
                var15 = var7 - 32 + 3;
                this.drawTexturedModalRect(var11, var15, 0, 64, var38, 5);
 
                if (var14 > 0)
                {
                    this.drawTexturedModalRect(var11, var15, 0, 69, var14, 5);
                }
            }
 
            this.mc.mcProfiler.endSection();
 
            if (this.mc.thePlayer.experienceLevel > 0)
            {
                this.mc.mcProfiler.startSection("expLevel");
                boolean var39 = false;
                var14 = var39 ? 16777215 : 8453920;
                String var43 = "" + this.mc.thePlayer.experienceLevel;
                var16 = (var6 - var8.getStringWidth(var43)) / 2;
                var17 = var7 - 31 - 4;
                boolean var18 = false;
                var8.drawString(var43, var16 + 1, var17, 0);
                var8.drawString(var43, var16 - 1, var17, 0);
                var8.drawString(var43, var16, var17 + 1, 0);
                var8.drawString(var43, var16, var17 - 1, 0);
                var8.drawString(var43, var16, var17, var14);
                this.mc.mcProfiler.endSection();
            }
        }
        
 
 
        String var35;
 
        if (this.mc.gameSettings.heldItemTooltips)
        {
            this.mc.mcProfiler.startSection("toolHighlight");
 
            if (this.remainingHighlightTicks > 0 && this.highlightingItemStack != null)
            {
                var35 = this.highlightingItemStack.getDisplayName();
                var13 = (var6 - var8.getStringWidth(var35)) / 2;
                var14 = var7 - 59;
 
                if (!this.mc.playerController.shouldDrawHUD())
                {
                    var14 += 14;
                }
 
                var15 = (int)((float)this.remainingHighlightTicks * 256.0F / 10.0F);
 
                if (var15 > 255)
                {
                    var15 = 255;
                }
 
                if (var15 > 0)
                {
                    GL11.glPushMatrix();
                    GL11.glEnable(GL11.GL_BLEND);
                    OpenGlHelper.glBlendFunc(770, 771, 1, 0);
                    var8.drawStringWithShadow(var35, var13, var14, 16777215 + (var15 << 24));
                    GL11.glDisable(GL11.GL_BLEND);
                    GL11.glPopMatrix();
                }
            }
 
            this.mc.mcProfiler.endSection();
        }
 
        if (this.mc.isDemo())
        {
            this.mc.mcProfiler.startSection("demo");
            var35 = "";
 
            if (this.mc.theWorld.getTotalWorldTime() >= 120500L)
            {
                var35 = I18n.format("demo.demoExpired", new Object[0]);
            }
            else
            {
                var35 = I18n.format("demo.remainingTime", new Object[] {StringUtils.ticksToElapsedTime((int)(120500L - this.mc.theWorld.getTotalWorldTime()))});
            }
 
            var13 = var8.getStringWidth(var35);
            var8.drawStringWithShadow(var35, var6 - var13 - 10, 5, 16777215);
            this.mc.mcProfiler.endSection();
        }
 
       
        int var21;
        int var22;
        int var23;
 
        if (this.mc.gameSettings.showDebugInfo) {
            int locX = MathHelper.floor_double(this.mc.thePlayer.posX);
            int locY = MathHelper.floor_double(this.mc.thePlayer.boundingBox.minY);
            int locZ = MathHelper.floor_double(this.mc.thePlayer.posZ);
           
            this.mc.mcProfiler.startSection("debug");
            GL11.glPushMatrix();
           
            final Chunk chunk = Utils.minecraft.theWorld.getChunkFromBlockCoords(locX, locZ);
            final String biomeValue = chunk.getBiomeGenForWorldCoords(locX & 0xF, locZ & 0xF, Utils.minecraft.theWorld.getWorldChunkManager()).biomeName;
            final String directionValue = Direction.directions[MathHelper.floor_double(Utils.minecraft.thePlayer.rotationYaw * 4.0f / 360.0f + 0.5) & 0x3];
            var22 = MathHelper.floor_double(this.mc.thePlayer.posX);
            var23 = MathHelper.floor_double(this.mc.thePlayer.posY);
            int var24 = MathHelper.floor_double(this.mc.thePlayer.posZ);
            final int fpsCount = Minecraft.debugFPS;
            String FPS = "";
           
            if (fpsCount <= 50) {
                FPS = String.valueOf(FPS) + "&c";
            } else if (fpsCount > 50 && fpsCount <= 100) {
                FPS = String.valueOf(FPS) + "&6";
            } else {
                FPS = String.valueOf(FPS) + "&a";
            }
            FPS = String.valueOf(FPS) + fpsCount;
 
            final ElementText title = new ElementText("&7 &6&lVigoria &7- &a" + FPS + " FPS &7", 17, 5);
            title.setSize(TextSize.EXTRA_LARGE);
            title.display();
           
            final ElementText direction = new ElementText("&e&lDirection: &b&l" + directionValue, 15, 85);
            direction.setSize(TextSize.LARGE);
            direction.display();
            final ElementText biome = new ElementText(Utils.ellipsis("&e&lBiome: &b&l" + biomeValue, 30), 15, 100);
            biome.setSize(TextSize.LARGE);
            biome.display();
            if (locY < 16) {

                int startY = 130; // espace sous biome
                int iconX = 15;
                int textX = 36;
                int size = 16;
                int spacing = 20;

                Block[] ores = new Block[]{
                        Blocks.prenite_ore,
                        Blocks.sylvanite_ore,
                        Blocks.bornite_ore,
                        Blocks.platine_ore,
                        Blocks.xp_ore,
                        Blocks.random_ore
                };

                String[] messages = new String[] {
                        "&bMinerais d'Opale",
                        "&aMinerais de Jade",
                        "&6Minerais de Topaze",
                        "&fMinerais de Platine",
                        "&eMinerais d'XP",
                        "&eRandom Ore"
                };

                for (int i = 0; i < ores.length; i++) {

                    int yPos = startY + (i * spacing);

                    GL11.glColor4f(1F, 1F, 1F, 1F);
                    this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);

                    IIcon icon = ores[i].getIcon(1, 0);

                    float minU = icon.getMinU();
                    float maxU = icon.getMaxU();
                    float minV = icon.getMinV();
                    float maxV = icon.getMaxV();

                    Tessellator tess = Tessellator.instance;
                    tess.startDrawingQuads();

                    tess.addVertexWithUV(iconX, yPos + size, 0, minU, maxV);
                    tess.addVertexWithUV(iconX + size, yPos + size, 0, maxU, maxV);
                    tess.addVertexWithUV(iconX + size, yPos, 0, maxU, minV);
                    tess.addVertexWithUV(iconX, yPos, 0, minU, minV);

                    tess.draw();

                    ElementText txt = new ElementText(messages[i], textX, yPos + 4);
                    txt.setSize(TextSize.DEMI_LARGE);
                    txt.display();
                }
            }
                final ElementText directionX = new ElementText("&7&l[&e&lX&7&l]: &b&l" + locX, 30, 30);
                directionX.setSize(TextSize.LARGE);
                directionX.display();
               
                final ElementText directionY = new ElementText("&7&l[&e&lY&7&l]: &b&l" + locY, 30, 45);
                directionY.setSize(TextSize.LARGE);
                directionY.display();
               
                final ElementText directionZ = new ElementText("&7&l[&e&lZ&7&l]: &b&l" + locZ, 30, 60);
                directionZ.setSize(TextSize.LARGE);
                directionZ.display();
 
            int var25 = MathHelper.floor_double((double) (this.mc.thePlayer.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
 
            if (this.mc.theWorld != null && this.mc.theWorld.blockExists(var22, var23, var24)) {
                Chunk var26 = this.mc.theWorld.getChunkFromBlockCoords(var22, var24);
            }
 
            if (this.mc.entityRenderer != null && this.mc.entityRenderer.isShaderActive()) {
                this.drawString(var8, String.format("shader: %s", new Object[] { this.mc.entityRenderer.getShaderGroup().getShaderGroupName() }), 2, 112, 14737632);
            }
 
            GL11.glPopMatrix();
            this.mc.mcProfiler.endSection();
        }
 
        if (this.recordPlayingUpFor > 0)
        {
            this.mc.mcProfiler.startSection("overlayMessage");
            var34 = (float)this.recordPlayingUpFor - p_73830_1_;
            var13 = (int)(var34 * 255.0F / 20.0F);
 
            if (var13 > 255)
            {
                var13 = 255;
            }
 
            if (var13 > 8)
            {
                GL11.glPushMatrix();
                GL11.glTranslatef((float)(var6 / 2), (float)(var7 - 68), 0.0F);
                GL11.glEnable(GL11.GL_BLEND);
                OpenGlHelper.glBlendFunc(770, 771, 1, 0);
                var14 = 16777215;
 
                if (this.recordIsPlaying)
                {
                    var14 = Color.HSBtoRGB(var34 / 50.0F, 0.7F, 0.6F) & 16777215;
                }
 
                var8.drawString(this.recordPlaying, -var8.getStringWidth(this.recordPlaying) / 2, -4, var14 + (var13 << 24 & -16777216));
                GL11.glDisable(GL11.GL_BLEND);
                GL11.glPopMatrix();
            }
 
            this.mc.mcProfiler.endSection();
        }
 
        ScoreObjective var37 = this.mc.theWorld.getScoreboard().func_96539_a(1);
 
        if (var37 != null)
        {
            this.func_96136_a(var37, var7, var6, var8);
        }
 
        GL11.glEnable(GL11.GL_BLEND);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glDisable(GL11.GL_ALPHA_TEST);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, (float)(var7 - 48), 0.0F);
        this.mc.mcProfiler.startSection("chat");
        this.persistantChatGUI.func_146230_a(this.updateCounter);
        this.mc.mcProfiler.endSection();
        GL11.glPopMatrix();
        var37 = this.mc.theWorld.getScoreboard().func_96539_a(0);
        
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glEnable(GL11.GL_ALPHA_TEST);

        if (this.territoryWarningMessage != null && System.currentTimeMillis() < this.territoryWarningUntil) {
            int textX = (var6 - var8.getStringWidth(this.territoryWarningMessage)) / 2;
            var8.drawStringWithShadow(this.territoryWarningMessage, textX, 30, 0xFFFFFF);
        } else {
            this.territoryWarningMessage = null;
        }
    }

    public void showActionBarMessage(String message, int durationTicks) {
        this.actionBarMessage = message;
        this.actionBarMessageUntil = System.currentTimeMillis() + Math.max(1, durationTicks) * 50L;
    }
 
    public void func_152126_a(float p_152126_1_, float p_152126_2_)
    {
        this.field_152127_m.func_152437_a((int)(p_152126_1_ - 10.0F), 10);
    }
 
    private void func_96136_a(ScoreObjective p_96136_1_, int p_96136_2_, int p_96136_3_, FontRenderer p_96136_4_)
    {
        Scoreboard var5 = p_96136_1_.getScoreboard();
        Collection var6 = var5.func_96534_i(p_96136_1_);
 
        if (var6.size() <= 15)
        {
            int var7 = p_96136_4_.getStringWidth(p_96136_1_.getDisplayName());
            String var11;
 
            for (Iterator var8 = var6.iterator(); var8.hasNext(); var7 = Math.max(var7, p_96136_4_.getStringWidth(var11)))
            {
                Score var9 = (Score)var8.next();
                ScorePlayerTeam var10 = var5.getPlayersTeam(var9.getPlayerName());
                var11 = ScorePlayerTeam.formatPlayerName(var10, var9.getPlayerName()) + ": " + EnumChatFormatting.RED + var9.getScorePoints();
            }
 
            int var22 = var6.size() * p_96136_4_.FONT_HEIGHT;
            int var23 = p_96136_2_ / 2 + var22 / 3;
            byte var24 = 3;
            int var25 = p_96136_3_ - var7 - var24;
            int var12 = 0;
            Iterator var13 = var6.iterator();
            
            while (var13.hasNext())
            {
                Score var14 = (Score)var13.next();
                ++var12;
                ScorePlayerTeam var15 = var5.getPlayersTeam(var14.getPlayerName());
                String var16 = ScorePlayerTeam.formatPlayerName(var15, var14.getPlayerName());
                String var17 = EnumChatFormatting.RED + "" + var14.getScorePoints();
                int var19 = var23 - var12 * p_96136_4_.FONT_HEIGHT;
                int var20 = p_96136_3_ - var24 + 2;
                drawRect(var25 - 2, var19, var20, var19 + p_96136_4_.FONT_HEIGHT, getBlackCustomColor(200));
                
                
                int width = p_96136_3_ - 46 - p_96136_4_.getStringWidth(var16) / 2;
                p_96136_4_.drawStringWithShadow(var16, width, var19, 553648127);
                //p_96136_4_.drawString(var16, var25, var19, 553648127); // OLD
                //p_96136_4_.drawString(var17, var20 - p_96136_4_.getStringWidth(var17), var19, 553648127); // NUMBER OF LINES
 
                if (var12 == var6.size())
                {
                    String var21 = p_96136_1_.getDisplayName();
                    drawVerticalRect(var25/* - 2*/ + 5, var19 - p_96136_4_.FONT_HEIGHT - 7, var20, var19 - 3, Colors.BLUE.getDarkValue());
                    drawRect(var25 - 2, var19, var20, var19 - 3, getBlackCustomColor(200));
                    p_96136_4_.drawStringWithShadow(var21, var25 + var7 / 2 - p_96136_4_.getStringWidth(var21) / 2, var19 - p_96136_4_.FONT_HEIGHT - 4, 553648127);
                }
            }
        }
    }
    
    // HAIZEN
	public static void drawVerticalRect(int p_73734_0_, int p_73734_1_, int p_73734_2_, int p_73734_3_, int p_73734_4_) {
		int var5;

		if (p_73734_0_ < p_73734_2_) {
			var5 = p_73734_0_;
			p_73734_0_ = p_73734_2_;
			p_73734_2_ = var5;
		}

		if (p_73734_1_ < p_73734_3_) {
			var5 = p_73734_1_;
			p_73734_1_ = p_73734_3_;
			p_73734_3_ = var5;
		}

		float var10 = (float)(p_73734_4_ >> 24 & 255) / 255.0F;
		float var6 = (float)(p_73734_4_ >> 16 & 255) / 255.0F;
		float var7 = (float)(p_73734_4_ >> 8 & 255) / 255.0F;
		float var8 = (float)(p_73734_4_ & 255) / 255.0F;
		Tessellator var9 = Tessellator.instance;
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		GL11.glColor4f(var6, var7, var8, var10);
		var9.startDrawingQuads();
		var9.addVertex((double)p_73734_0_, (double)p_73734_3_, 0.0D);
		var9.addVertex((double)p_73734_2_, (double)p_73734_3_, 0.0D);
		var9.addVertex((double)p_73734_2_ - 7.0D, (double)p_73734_1_, 0.0D);
		var9.addVertex((double)p_73734_0_, (double)p_73734_1_, 0.0D);
		var9.draw();
		GL11.glEnable(GL11.GL_TEXTURE_2D);
		GL11.glDisable(GL11.GL_BLEND);
	}
    
	public static int getBlackCustomColor(int transparency) {
		if(transparency > 200) {
			transparency = 200;
		}
		return new Color(40, 40, 40, transparency).getRGB();
	}
 
    private void func_110327_a(int p_110327_1_, int p_110327_2_)
    {
        boolean var3 = this.mc.thePlayer.hurtResistantTime / 3 % 2 == 1;
 
        if (this.mc.thePlayer.hurtResistantTime < 10)
        {
            var3 = false;
        }
 
        int var4 = MathHelper.ceiling_float_int(this.mc.thePlayer.getHealth());
        int var5 = MathHelper.ceiling_float_int(this.mc.thePlayer.prevHealth);
        this.rand.setSeed((long)(this.updateCounter * 312871));
        boolean var6 = false;
        FoodStats var7 = this.mc.thePlayer.getFoodStats();
        int var8 = var7.getFoodLevel();
        int var9 = var7.getPrevFoodLevel();
        IAttributeInstance var10 = this.mc.thePlayer.getEntityAttribute(SharedMonsterAttributes.maxHealth);
        int var11 = p_110327_1_ / 2 - 91;
        int var12 = p_110327_1_ / 2 + 91;
        int var13 = p_110327_2_ - 39;
        float var14 = (float)var10.getAttributeValue();
        float var15 = this.mc.thePlayer.getAbsorptionAmount();
        int var16 = MathHelper.ceiling_float_int((var14 + var15) / 2.0F / 10.0F);
        int var17 = Math.max(10 - (var16 - 2), 3);
        int var18 = var13 - (var16 - 1) * var17 - 10;
        float var19 = var15;
        int var20 = this.mc.thePlayer.getTotalArmorValue();
        int var21 = -1;
 
        if (this.mc.thePlayer.isPotionActive(Potion.regeneration))
        {
            var21 = this.updateCounter % MathHelper.ceiling_float_int(var14 + 5.0F);
        }
 
        this.mc.mcProfiler.startSection("armor");
        int var22;
        int var23;
 
        for (var22 = 0; var22 < 10; ++var22)
        {
            if (var20 > 0)
            {
                var23 = var11 + var22 * 8;
 
                if (var22 * 2 + 1 < var20)
                {
                    this.drawTexturedModalRect(var23, var18, 34, 9, 9, 9);
                }
 
                if (var22 * 2 + 1 == var20)
                {
                    this.drawTexturedModalRect(var23, var18, 25, 9, 9, 9);
                }
 
                if (var22 * 2 + 1 > var20)
                {
                    this.drawTexturedModalRect(var23, var18, 16, 9, 9, 9);
                }
            }
        }
 
        this.mc.mcProfiler.endStartSection("health");
        int var25;
        int var26;
        int var27;
 
        for (var22 = MathHelper.ceiling_float_int((var14 + var15) / 2.0F) - 1; var22 >= 0; --var22)
        {
            var23 = 16;
 
            if (this.mc.thePlayer.isPotionActive(Potion.poison))
            {
                var23 += 36;
            }
            else if (this.mc.thePlayer.isPotionActive(Potion.wither))
            {
                var23 += 72;
            }
 
            byte var24 = 0;
 
            if (var3)
            {
                var24 = 1;
            }
 
            var25 = MathHelper.ceiling_float_int((float)(var22 + 1) / 10.0F) - 1;
            var26 = var11 + var22 % 10 * 8;
            var27 = var13 - var25 * var17;
 
            if (var4 <= 4)
            {
                var27 += this.rand.nextInt(2);
            }
 
            if (var22 == var21)
            {
                var27 -= 2;
            }
 
            byte var28 = 0;
 
            if (this.mc.theWorld.getWorldInfo().isHardcoreModeEnabled())
            {
                var28 = 5;
            }
 
            this.drawTexturedModalRect(var26, var27, 16 + var24 * 9, 9 * var28, 9, 9);
 
            if (var3)
            {
                if (var22 * 2 + 1 < var5)
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 54, 9 * var28, 9, 9);
                }
 
                if (var22 * 2 + 1 == var5)
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 63, 9 * var28, 9, 9);
                }
            }
 
            if (var19 > 0.0F)
            {
                if (var19 == var15 && var15 % 2.0F == 1.0F)
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 153, 9 * var28, 9, 9);
                }
                else
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 144, 9 * var28, 9, 9);
                }
 
                var19 -= 2.0F;
            }
            else
            {
                if (var22 * 2 + 1 < var4)
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 36, 9 * var28, 9, 9);
                }
 
                if (var22 * 2 + 1 == var4)
                {
                    this.drawTexturedModalRect(var26, var27, var23 + 45, 9 * var28, 9, 9);
                }
            }
        }
 
        Entity var34 = this.mc.thePlayer.ridingEntity;
        int var36;
 
        if (var34 == null)
        {
            this.mc.mcProfiler.endStartSection("foods");
 
            for (var23 = 0; var23 < 10; ++var23)
            {
                var36 = var13;
                var25 = 16;
                byte var38 = 0;
 
                if (this.mc.thePlayer.isPotionActive(Potion.hunger))
                {
                    var25 += 36;
                    var38 = 13;
                }
 
                if (this.mc.thePlayer.getFoodStats().getSaturationLevel() <= 0.0F && this.updateCounter % (var8 * 3 + 1) == 0)
                {
                    var36 = var13 + (this.rand.nextInt(3) - 1);
                }
 
                if (var6)
                {
                    var38 = 1;
                }
 
                var27 = var12 - var23 * 8 - 9;
                this.drawTexturedModalRect(var27, var36, 16 + var38 * 9, 27, 9, 9);
 
                if (var6)
                {
                    if (var23 * 2 + 1 < var9)
                    {
                        this.drawTexturedModalRect(var27, var36, var25 + 54, 27, 9, 9);
                    }
 
                    if (var23 * 2 + 1 == var9)
                    {
                        this.drawTexturedModalRect(var27, var36, var25 + 63, 27, 9, 9);
                    }
                }
 
                if (var23 * 2 + 1 < var8)
                {
                    this.drawTexturedModalRect(var27, var36, var25 + 36, 27, 9, 9);
                }
 
                if (var23 * 2 + 1 == var8)
                {
                    this.drawTexturedModalRect(var27, var36, var25 + 45, 27, 9, 9);
                }
            }
        }
        else if (var34 instanceof EntityLivingBase)
        {
            this.mc.mcProfiler.endStartSection("mountHealth");
            EntityLivingBase var35 = (EntityLivingBase)var34;
            var36 = (int)Math.ceil((double)var35.getHealth());
            float var37 = var35.getMaxHealth();
            var26 = (int)(var37 + 0.5F) / 2;
 
            if (var26 > 30)
            {
                var26 = 30;
            }
 
            var27 = var13;
 
            for (int var39 = 0; var26 > 0; var39 += 20)
            {
                int var29 = Math.min(var26, 10);
                var26 -= var29;
 
                for (int var30 = 0; var30 < var29; ++var30)
                {
                    byte var31 = 52;
                    byte var32 = 0;
 
                    if (var6)
                    {
                        var32 = 1;
                    }
 
                    int var33 = var12 - var30 * 8 - 9;
                    this.drawTexturedModalRect(var33, var27, var31 + var32 * 9, 9, 9, 9);
 
                    if (var30 * 2 + 1 + var39 < var36)
                    {
                        this.drawTexturedModalRect(var33, var27, var31 + 36, 9, 9, 9);
                    }
 
                    if (var30 * 2 + 1 + var39 == var36)
                    {
                        this.drawTexturedModalRect(var33, var27, var31 + 45, 9, 9, 9);
                    }
                }
 
                var27 -= 10;
            }
        }
 
        this.mc.mcProfiler.endStartSection("air");
 
        if (this.mc.thePlayer.isInsideOfMaterial(Material.water))
        {
            var23 = this.mc.thePlayer.getAir();
            var36 = MathHelper.ceiling_double_int((double)(var23 - 2) * 10.0D / 300.0D);
            var25 = MathHelper.ceiling_double_int((double)var23 * 10.0D / 300.0D) - var36;
 
            for (var26 = 0; var26 < var36 + var25; ++var26)
            {
                if (var26 < var36)
                {
                    this.drawTexturedModalRect(var12 - var26 * 8 - 9, var18, 16, 18, 9, 9);
                }
                else
                {
                    this.drawTexturedModalRect(var12 - var26 * 8 - 9, var18, 25, 18, 9, 9);
                }
            }
        }
 
        this.mc.mcProfiler.endSection();
    }
 
    /**
     * Renders dragon's (boss) health on the HUD
     */
    private void renderBossHealth()
    {
        if (BossStatus.bossName != null && BossStatus.statusBarTime > 0)
        {
            --BossStatus.statusBarTime;
            FontRenderer var1 = this.mc.fontRenderer;
            ScaledResolution var2 = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
            int var3 = var2.getScaledWidth();
            short var4 = 182;
            int var5 = var3 / 2 - var4 / 2;
            int var6 = (int)(BossStatus.healthScale * (float)(var4 + 1));
            byte var7 = 12;
            this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
            this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
 
            if (var6 > 0)
            {
                this.drawTexturedModalRect(var5, var7, 0, 79, var6, 5);
            }
 
            String var8 = BossStatus.bossName;
            var1.drawStringWithShadow(var8, var3 / 2 - var1.getStringWidth(var8) / 2, var7 - 10, 16777215);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(icons);
        }
    }
 
    private void renderPumpkinBlur(int p_73836_1_, int p_73836_2_)
    {
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(false);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(GL11.GL_ALPHA_TEST);
        this.mc.getTextureManager().bindTexture(pumpkinBlurTexPath);
        Tessellator var3 = Tessellator.instance;
        var3.startDrawingQuads();
        var3.addVertexWithUV(0.0D, (double)p_73836_2_, -90.0D, 0.0D, 1.0D);
        var3.addVertexWithUV((double)p_73836_1_, (double)p_73836_2_, -90.0D, 1.0D, 1.0D);
        var3.addVertexWithUV((double)p_73836_1_, 0.0D, -90.0D, 1.0D, 0.0D);
        var3.addVertexWithUV(0.0D, 0.0D, -90.0D, 0.0D, 0.0D);
        var3.draw();
        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    }
 
    /**
     * Renders the vignette. Args: vignetteBrightness, width, height
     */
    private void renderVignette(float p_73829_1_, int p_73829_2_, int p_73829_3_)
    {
        p_73829_1_ = 1.0F - p_73829_1_;
 
        if (p_73829_1_ < 0.0F)
        {
            p_73829_1_ = 0.0F;
        }
 
        if (p_73829_1_ > 1.0F)
        {
            p_73829_1_ = 1.0F;
        }
 
        this.prevVignetteBrightness = (float)((double)this.prevVignetteBrightness + (double)(p_73829_1_ - this.prevVignetteBrightness) * 0.01D);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(false);
        OpenGlHelper.glBlendFunc(0, 769, 1, 0);
        GL11.glColor4f(this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0F);
        this.mc.getTextureManager().bindTexture(vignetteTexPath);
        Tessellator var4 = Tessellator.instance;
        var4.startDrawingQuads();
        var4.addVertexWithUV(0.0D, (double)p_73829_3_, -90.0D, 0.0D, 1.0D);
        var4.addVertexWithUV((double)p_73829_2_, (double)p_73829_3_, -90.0D, 1.0D, 1.0D);
        var4.addVertexWithUV((double)p_73829_2_, 0.0D, -90.0D, 1.0D, 0.0D);
        var4.addVertexWithUV(0.0D, 0.0D, -90.0D, 0.0D, 0.0D);
        var4.draw();
        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
    }
 
    private void func_130015_b(float p_130015_1_, int p_130015_2_, int p_130015_3_)
    {
        if (p_130015_1_ < 1.0F)
        {
            p_130015_1_ *= p_130015_1_;
            p_130015_1_ *= p_130015_1_;
            p_130015_1_ = p_130015_1_ * 0.8F + 0.2F;
        }
 
        GL11.glDisable(GL11.GL_ALPHA_TEST);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(false);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, p_130015_1_);
        IIcon var4 = Blocks.portal.getBlockTextureFromSide(1);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        float var5 = var4.getMinU();
        float var6 = var4.getMinV();
        float var7 = var4.getMaxU();
        float var8 = var4.getMaxV();
        Tessellator var9 = Tessellator.instance;
        var9.startDrawingQuads();
        var9.addVertexWithUV(0.0D, (double)p_130015_3_, -90.0D, (double)var5, (double)var8);
        var9.addVertexWithUV((double)p_130015_2_, (double)p_130015_3_, -90.0D, (double)var7, (double)var8);
        var9.addVertexWithUV((double)p_130015_2_, 0.0D, -90.0D, (double)var7, (double)var6);
        var9.addVertexWithUV(0.0D, 0.0D, -90.0D, (double)var5, (double)var6);
        var9.draw();
        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    }
 
    /**
     * Renders the specified item of the inventory slot at the specified location. Args: slot, x, y, partialTick
     */
    private void renderInventorySlot(int p_73832_1_, int p_73832_2_, int p_73832_3_, float p_73832_4_)
    {
        ItemStack var5 = this.mc.thePlayer.inventory.mainInventory[p_73832_1_];
 
        if (var5 != null)
        {
            float var6 = (float)var5.animationsToGo - p_73832_4_;
 
            if (var6 > 0.0F)
            {
                GL11.glPushMatrix();
                float var7 = 1.0F + var6 / 5.0F;
                GL11.glTranslatef((float)(p_73832_2_ + 8), (float)(p_73832_3_ + 12), 0.0F);
                GL11.glScalef(1.0F / var7, (var7 + 1.0F) / 2.0F, 1.0F);
                GL11.glTranslatef((float)(-(p_73832_2_ + 8)), (float)(-(p_73832_3_ + 12)), 0.0F);
            }
 
            itemRenderer.renderItemAndEffectIntoGUI(this.mc.fontRenderer, this.mc.getTextureManager(), var5, p_73832_2_, p_73832_3_);
 
            if (var6 > 0.0F)
            {
                GL11.glPopMatrix();
            }
 
            itemRenderer.renderItemOverlayIntoGUI(this.mc.fontRenderer, this.mc.getTextureManager(), var5, p_73832_2_, p_73832_3_);
        }
    }
 
    /**
     * The update tick for the ingame UI
     */
    public void updateTick()
    {
    	for(int i = 0; i < 3; ++i){
            if (ConnexionTimer[i] == 0)
            {
                ConnexionMessage[i] = "";
            }
            if (ConnexionTimer[i] > 0)
            {
                ConnexionTimer[i]--;
            }
        }

        for(int i = 0; i < 3; ++i){
            if (ConnexionDecale[i] != ConnexionDecaleMax[i]) {
                ++ConnexionDecale[i];
            }
        }
         
        if (this.centerMessageTimer > 0) {
            this.centerMessageTimer--;
 
            if (this.centerMessageTimer == 0) {
                displayedCenterMessage = null;
            }
        }
       
        if (this.recordPlayingUpFor > 0)
        {
            --this.recordPlayingUpFor;
        }
 
        ++this.updateCounter;
        this.field_152127_m.func_152439_a();
 
        if (this.mc.thePlayer != null)
        {
            ItemStack var1 = this.mc.thePlayer.inventory.getCurrentItem();
 
            if (var1 == null)
            {
                this.remainingHighlightTicks = 0;
            }
            else if (this.highlightingItemStack != null && var1.getItem() == this.highlightingItemStack.getItem() && ItemStack.areItemStackTagsEqual(var1, this.highlightingItemStack) && (var1.isItemStackDamageable() || var1.getItemDamage() == this.highlightingItemStack.getItemDamage()))
            {
                if (this.remainingHighlightTicks > 0)
                {
                    --this.remainingHighlightTicks;
                }
            }
            else
            {
                this.remainingHighlightTicks = 40;
            }
 
            this.highlightingItemStack = var1;
        }
    }
 
    public void setRecordPlayingMessage(String p_73833_1_)
    {
        this.func_110326_a(I18n.format("record.nowPlaying", new Object[] {p_73833_1_}), true);
    }
 
    public void func_110326_a(String p_110326_1_, boolean p_110326_2_)
    {
        this.recordPlaying = p_110326_1_;
        this.recordPlayingUpFor = 60;
        this.recordIsPlaying = p_110326_2_;
    }
 
    public GuiNewChat getChatGUI()
    {
        return this.persistantChatGUI;
    }
 
    public int getUpdateCounter()
    {
        return this.updateCounter;
    }
 
    public void setDuelTimestamp(long timestamp) {
        this.duelTimestamp = timestamp;
    }

    public void showDuelHud(String leftName, String rightName, long endTime) {
        this.duelHudLeftName = leftName;
        this.duelHudRightName = rightName;
        this.duelHudEndTime = endTime;
    }

    public void clearDuelHud() {
        this.duelHudLeftName = null;
        this.duelHudRightName = null;
        this.duelHudEndTime = 0L;
    }

    private void drawDuelHud(int screenWidth) {
        if (this.duelHudLeftName == null || this.duelHudRightName == null || this.duelHudEndTime <= 0L) {
            return;
        }
        if (this.mc.thePlayer == null || this.mc.theWorld == null) {
            this.clearDuelHud();
            return;
        }

        long remainingMillis = this.duelHudEndTime - System.currentTimeMillis();
        if (remainingMillis <= 0L) {
            this.clearDuelHud();
            return;
        }

        final int textureWidth = 994;
        final int textureHeight = 261;
        final int pvpTextureWidth = 164;
        final int pvpTextureHeight = 90;
        float scale = Math.min(0.125F, (screenWidth - 24.0F) / (2.0F * textureWidth + pvpTextureWidth + 30.0F));
        if (scale <= 0.0F) {
            return;
        }

        int panelWidth = Math.round(textureWidth * scale);
        int panelHeight = Math.round(textureHeight * scale);
        int gap = Math.round(30.0F * scale);
        int centerX = screenWidth / 2;
        int top = 8;
        int leftX = centerX - gap / 2 - panelWidth;
        int rightX = centerX + gap / 2;
        int pvpWidth = Math.round(pvpTextureWidth * scale);
        int pvpHeight = Math.round(pvpTextureHeight * scale);

        boolean blendWasEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_BLEND);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

        this.drawDuelTexture(Resource.LEFT_DUEL.getResource(), leftX, top, panelWidth, panelHeight);
        this.drawDuelTexture(Resource.RIGHT_DUEL.getResource(), rightX, top, panelWidth, panelHeight);
        this.drawDuelHead(this.duelHudLeftName,
                leftX + Math.round(33.5F * scale), top + Math.round(33.5F * scale), Math.round(176.0F * scale));
        this.drawDuelHead(this.duelHudRightName,
                rightX + Math.round(784.5F * scale), top + Math.round(33.5F * scale), Math.round(176.0F * scale));
        this.drawDuelTexture(Resource.PVP_DUEL.getResource(), centerX - pvpWidth / 2,
                top + (panelHeight - pvpHeight) / 2, pvpWidth, pvpHeight);

        this.drawCenteredDuelText(this.duelHudLeftName,
                leftX + Math.round(618.5F * scale), top + panelHeight / 2 - 5, 0.4F);
        this.drawCenteredDuelText(this.duelHudRightName,
                rightX + Math.round(375.5F * scale), top + panelHeight / 2 - 5, 0.4F);

        long remainingSeconds = (remainingMillis + 999L) / 1000L;
        long minutes = remainingSeconds / 60L;
        long seconds = remainingSeconds % 60L;
        String time = "§fTemps restant: §c" + minutes + "m " + (seconds < 10L ? "0" : "") + seconds + "s";
        this.drawCenteredDuelText(time, centerX, top + panelHeight + 5, 0.375F);

        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        if (!blendWasEnabled) {
            GL11.glDisable(GL11.GL_BLEND);
        }
    }

    private void drawDuelTexture(ResourceLocation texture, int x, int y, int width, int height) {
        this.mc.getTextureManager().bindTexture(texture);
        this.drawDuelQuad(x, y, width, height, 0.0F, 0.0F, 1.0F, 1.0F);
    }

    private void drawDuelHead(String playerName, int x, int y, int size) {
        net.minecraft.entity.player.EntityPlayer entity = this.mc.theWorld.getPlayerEntityByName(playerName);
        if (!(entity instanceof net.minecraft.client.entity.AbstractClientPlayer)) {
            return;
        }

        net.minecraft.client.entity.AbstractClientPlayer player =
                (net.minecraft.client.entity.AbstractClientPlayer) entity;
        ResourceLocation headTexture = player.getLocationHead();
        if (headTexture != null && !net.minecraft.client.entity.AbstractClientPlayer.locationStevePng.equals(headTexture)) {
            this.mc.getTextureManager().bindTexture(headTexture);
            this.drawDuelQuad(x, y, size, size, 0.0F, 0.0F, 1.0F, 1.0F);
        } else {
            this.mc.getTextureManager().bindTexture(player.getLocationSkin());
            this.drawDuelQuad(x, y, size, size, 8.0F / 64.0F, 8.0F / 64.0F, 16.0F / 64.0F, 16.0F / 64.0F);
            this.drawDuelQuad(x, y, size, size, 40.0F / 64.0F, 8.0F / 64.0F, 48.0F / 64.0F, 16.0F / 64.0F);
        }
    }

    private void drawDuelQuad(int x, int y, int width, int height,
                              float minU, float minV, float maxU, float maxV) {
        Tessellator tessellator = Tessellator.instance;
        tessellator.startDrawingQuads();
        tessellator.addVertexWithUV(x, y + height, this.zLevel, minU, maxV);
        tessellator.addVertexWithUV(x + width, y + height, this.zLevel, maxU, maxV);
        tessellator.addVertexWithUV(x + width, y, this.zLevel, maxU, minV);
        tessellator.addVertexWithUV(x, y, this.zLevel, minU, minV);
        tessellator.draw();
    }

    private void drawCenteredDuelText(String text, int centerX, int y, float scale) {
        GL11.glPushMatrix();
        GL11.glTranslatef(centerX, y, 0.0F);
        GL11.glScalef(scale, scale, 1.0F);
        int width = this.mc.fontRenderer.getStringWidth(text);
        this.mc.fontRenderer.drawStringWithShadow(text, -width / 2, 0, 0xFFFFFF);
        GL11.glPopMatrix();
    }
}
