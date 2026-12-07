package net.minecraft.client.renderer.entity;

import fr.vigoria.client.citizens.Citizen;
import fr.vigoria.client.citizens.CitizenManager;
import fr.vigoria.client.entities.maya.EntityMaya;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.icons.RankPrefixIcons;
import fr.vigoria.client.nameplates.NameplateInfo;
import fr.vigoria.client.relations.RelationManager;
import fr.vigoria.client.utils.ProfileInfo;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.utils.TabInfo;
import fr.vigoria.client.utils.Utils;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.src.Config;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.lwjgl.opengl.GL11;

import com.google.common.collect.Lists;

import shadersmod.client.Shaders;

public abstract class Render
{
    private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
    private static final ResourceLocation nametagHeartTexture = new ResourceLocation("minecraft", "textures/vigoria/guis/heart.png");
    protected RenderManager renderManager;
    protected RenderBlocks field_147909_c = new RenderBlocks();
    protected float shadowSize;

    /**
     * Determines the darkness of the object's shadow. Higher value makes a darker shadow.
     */
    protected float shadowOpaque = 1.0F;
    private boolean field_147908_f = false;
    private static final String __OBFID = "CL_00000992";

    /**
     * Actually renders the given argument. This is a synthetic bridge method, always casting down its argument and then
     * handing it off to a worker function which does the actual work. In all probabilty, the class Render is generic
     * (Render<T extends Entity) and this method has signature public void doRender(T entity, double d, double d1,
     * double d2, float f, float f1). But JAD is pre 1.5 so doesn't do that.
     */
    public abstract void doRender(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_);

    /**
     * Returns the location of an entity's texture. Doesn't seem to be called unless you call Render.bindEntityTexture.
     */
    protected abstract ResourceLocation getEntityTexture(Entity p_110775_1_);

    public boolean func_147905_a()
    {
        return this.field_147908_f;
    }

    protected void bindEntityTexture(Entity par1Entity)
    {
        this.bindTexture(this.getEntityTexture(par1Entity));
    }

    protected void bindTexture(ResourceLocation par1ResourceLocation)
    {
        this.renderManager.renderEngine.bindTexture(par1ResourceLocation);
    }

    /**
     * Renders fire on top of the entity. Args: entity, x, y, z, partialTickTime
     */
    private void renderEntityOnFire(Entity par1Entity, double par2, double par4, double par6, float par8)
    {
        GL11.glDisable(GL11.GL_LIGHTING);
        IIcon var9 = Blocks.fire.func_149840_c(0);
        IIcon var10 = Blocks.fire.func_149840_c(1);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)par2, (float)par4, (float)par6);
        float var11 = par1Entity.width * 1.4F;
        GL11.glScalef(var11, var11, var11);
        Tessellator var12 = Tessellator.instance;
        float var13 = 0.5F;
        float var14 = 0.0F;
        float var15 = par1Entity.height / var11;
        float var16 = (float)(par1Entity.posY - par1Entity.boundingBox.minY);
        GL11.glRotatef(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GL11.glTranslatef(0.0F, 0.0F, -0.3F + (float)((int)var15) * 0.02F);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        float var17 = 0.0F;
        int var18 = 0;
        var12.startDrawingQuads();

        while (var15 > 0.0F)
        {
            IIcon var19 = var18 % 2 == 0 ? var9 : var10;
            this.bindTexture(TextureMap.locationBlocksTexture);
            float var20 = var19.getMinU();
            float var21 = var19.getMinV();
            float var22 = var19.getMaxU();
            float var23 = var19.getMaxV();

            if (var18 / 2 % 2 == 0)
            {
                float var24 = var22;
                var22 = var20;
                var20 = var24;
            }

            var12.addVertexWithUV((double)(var13 - var14), (double)(0.0F - var16), (double)var17, (double)var22, (double)var23);
            var12.addVertexWithUV((double)(-var13 - var14), (double)(0.0F - var16), (double)var17, (double)var20, (double)var23);
            var12.addVertexWithUV((double)(-var13 - var14), (double)(1.4F - var16), (double)var17, (double)var20, (double)var21);
            var12.addVertexWithUV((double)(var13 - var14), (double)(1.4F - var16), (double)var17, (double)var22, (double)var21);
            var15 -= 0.45F;
            var16 -= 0.45F;
            var13 *= 0.9F;
            var17 += 0.03F;
            ++var18;
        }

        var12.draw();
        GL11.glPopMatrix();
        GL11.glEnable(GL11.GL_LIGHTING);
    }

    /**
     * Renders the entity shadows at the position, shadow alpha and partialTickTime. Args: entity, x, y, z, shadowAlpha,
     * partialTickTime
     */
    private void renderShadow(Entity par1Entity, double par2, double par4, double par6, float par8, float par9)
    {
        if (!Config.isShaders() || !Shaders.shouldSkipDefaultShadow)
        {
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
            this.renderManager.renderEngine.bindTexture(shadowTextures);
            World var10 = this.getWorldFromRenderManager();
            GL11.glDepthMask(false);
            float var11 = this.shadowSize;

            if (par1Entity instanceof EntityLiving)
            {
                EntityLiving var35 = (EntityLiving)par1Entity;
                var11 *= var35.getRenderSizeModifier();

                if (var35.isChild())
                {
                    var11 *= 0.5F;
                }
            }

            double var351 = par1Entity.lastTickPosX + (par1Entity.posX - par1Entity.lastTickPosX) * (double)par9;
            double var14 = par1Entity.lastTickPosY + (par1Entity.posY - par1Entity.lastTickPosY) * (double)par9 + (double)par1Entity.getShadowSize();
            double var16 = par1Entity.lastTickPosZ + (par1Entity.posZ - par1Entity.lastTickPosZ) * (double)par9;
            int var18 = MathHelper.floor_double(var351 - (double)var11);
            int var19 = MathHelper.floor_double(var351 + (double)var11);
            int var20 = MathHelper.floor_double(var14 - (double)var11);
            int var21 = MathHelper.floor_double(var14);
            int var22 = MathHelper.floor_double(var16 - (double)var11);
            int var23 = MathHelper.floor_double(var16 + (double)var11);
            double var24 = par2 - var351;
            double var26 = par4 - var14;
            double var28 = par6 - var16;
            Tessellator var30 = Tessellator.instance;
            var30.startDrawingQuads();

            for (int var31 = var18; var31 <= var19; ++var31)
            {
                for (int var32 = var20; var32 <= var21; ++var32)
                {
                    for (int var33 = var22; var33 <= var23; ++var33)
                    {
                        Block var34 = var10.getBlock(var31, var32 - 1, var33);

                        if (var34.getMaterial() != Material.air && var10.getBlockLightValue(var31, var32, var33) > 3)
                        {
                            this.func_147907_a(var34, par2, par4 + (double)par1Entity.getShadowSize(), par6, var31, var32, var33, par8, var11, var24, var26 + (double)par1Entity.getShadowSize(), var28);
                        }
                    }
                }
            }

            var30.draw();
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glDisable(GL11.GL_BLEND);
            GL11.glDepthMask(true);
        }
    }

    /**
     * Returns the render manager's world object
     */
    private World getWorldFromRenderManager()
    {
        return this.renderManager.worldObj;
    }

    private void func_147907_a(Block p_147907_1_, double p_147907_2_, double p_147907_4_, double p_147907_6_, int p_147907_8_, int p_147907_9_, int p_147907_10_, float p_147907_11_, float p_147907_12_, double p_147907_13_, double p_147907_15_, double p_147907_17_)
    {
        Tessellator var19 = Tessellator.instance;

        if (p_147907_1_.renderAsNormalBlock())
        {
            double var20 = ((double)p_147907_11_ - (p_147907_4_ - ((double)p_147907_9_ + p_147907_15_)) / 2.0D) * 0.5D * (double)this.getWorldFromRenderManager().getLightBrightness(p_147907_8_, p_147907_9_, p_147907_10_);

            if (var20 >= 0.0D)
            {
                if (var20 > 1.0D)
                {
                    var20 = 1.0D;
                }

                var19.setColorRGBA_F(1.0F, 1.0F, 1.0F, (float)var20);
                double var22 = (double)p_147907_8_ + p_147907_1_.getBlockBoundsMinX() + p_147907_13_;
                double var24 = (double)p_147907_8_ + p_147907_1_.getBlockBoundsMaxX() + p_147907_13_;
                double var26 = (double)p_147907_9_ + p_147907_1_.getBlockBoundsMinY() + p_147907_15_ + 0.015625D;
                double var28 = (double)p_147907_10_ + p_147907_1_.getBlockBoundsMinZ() + p_147907_17_;
                double var30 = (double)p_147907_10_ + p_147907_1_.getBlockBoundsMaxZ() + p_147907_17_;
                float var32 = (float)((p_147907_2_ - var22) / 2.0D / (double)p_147907_12_ + 0.5D);
                float var33 = (float)((p_147907_2_ - var24) / 2.0D / (double)p_147907_12_ + 0.5D);
                float var34 = (float)((p_147907_6_ - var28) / 2.0D / (double)p_147907_12_ + 0.5D);
                float var35 = (float)((p_147907_6_ - var30) / 2.0D / (double)p_147907_12_ + 0.5D);
                var19.addVertexWithUV(var22, var26, var28, (double)var32, (double)var34);
                var19.addVertexWithUV(var22, var26, var30, (double)var32, (double)var35);
                var19.addVertexWithUV(var24, var26, var30, (double)var33, (double)var35);
                var19.addVertexWithUV(var24, var26, var28, (double)var33, (double)var34);
            }
        }
    }

    /**
     * Renders a white box with the bounds of the AABB translated by the offset. Args: aabb, x, y, z
     */
    public static void renderOffsetAABB(AxisAlignedBB par0AxisAlignedBB, double par1, double par3, double par5)
    {
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        Tessellator var7 = Tessellator.instance;
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        var7.startDrawingQuads();
        var7.setTranslation(par1, par3, par5);
        var7.setNormal(0.0F, 0.0F, -1.0F);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.setNormal(0.0F, 0.0F, 1.0F);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.setNormal(0.0F, -1.0F, 0.0F);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.setNormal(0.0F, 1.0F, 0.0F);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.setNormal(-1.0F, 0.0F, 0.0F);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.setNormal(1.0F, 0.0F, 0.0F);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var7.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var7.setTranslation(0.0D, 0.0D, 0.0D);
        var7.draw();
        GL11.glEnable(GL11.GL_TEXTURE_2D);
    }

    /**
     * Adds to the tesselator a box using the aabb for the bounds. Args: aabb
     */
    public static void renderAABB(AxisAlignedBB par0AxisAlignedBB)
    {
        Tessellator var1 = Tessellator.instance;
        var1.startDrawingQuads();
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.minX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.minZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.maxY, par0AxisAlignedBB.maxZ);
        var1.addVertex(par0AxisAlignedBB.maxX, par0AxisAlignedBB.minY, par0AxisAlignedBB.maxZ);
        var1.draw();
    }

    /**
     * Sets the RenderManager.
     */
    public void setRenderManager(RenderManager par1RenderManager)
    {
        this.renderManager = par1RenderManager;
    }

    /**
     * Renders the entity's shadow and fire (if its on fire). Args: entity, x, y, z, yaw, partialTickTime
     */
    public void doRenderShadowAndFire(Entity par1Entity, double par2, double par4, double par6, float par8, float par9)
    {
        if (this.renderManager.options.fancyGraphics && this.shadowSize > 0.0F && !par1Entity.isInvisible())
        {
            double var10 = this.renderManager.getDistanceToCamera(par1Entity.posX, par1Entity.posY, par1Entity.posZ);
            float var12 = (float)((1.0D - var10 / 256.0D) * (double)this.shadowOpaque);

            if (var12 > 0.0F)
            {
                this.renderShadow(par1Entity, par2, par4, par6, var12, par9);
            }
        }

        if (par1Entity.canRenderOnFire())
        {
            this.renderEntityOnFire(par1Entity, par2, par4, par6, par9);
        }
    }

    /**
     * Returns the font renderer from the set render manager
     */
    public FontRenderer getFontRendererFromRenderManager()
    {
        return this.renderManager.getFontRenderer();
    }

    public void updateIcons(IIconRegister par1IconRegister) {}

	public void func_147906_a(Entity p_147906_1_, String p_147906_2_, double p_147906_3_, double p_147906_5_, double p_147906_7_, int p_147906_9_) {
		double var10 = p_147906_1_.getDistanceSqToEntity(this.renderManager.livingPlayer);
		HologramTextStyle hologramStyle = readHologramTextStyle(p_147906_2_);

		if(p_147906_1_ instanceof EntityPlayer) {
           EntityPlayer player = (EntityPlayer) p_147906_1_;
           if(player.isInInventory()) {
               return;
           }
        }

		if (var10 <= (double) (p_147906_9_ * p_147906_9_)) {
			FontRenderer var12 = this.getFontRendererFromRenderManager();
			float var13 = 1.3F;
			float var14 = 0.016666668F * var13;
			GL11.glPushMatrix();
			GL11.glTranslatef((float) p_147906_3_ + 0.0F, (float) p_147906_5_ + p_147906_1_.height + 0.3F, (float) p_147906_7_);
			GL11.glNormal3f(0.0F, 1.0F, 0.0F);
			if (hologramStyle.enabled && !hologramStyle.billboard) {
				GL11.glRotatef(-p_147906_1_.rotationYaw, 0.0F, 1.0F, 0.0F);
				GL11.glRotatef(p_147906_1_.rotationPitch, 1.0F, 0.0F, 0.0F);
			} else {
				GL11.glRotatef(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
				GL11.glRotatef(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
			}
			GL11.glScalef(-var14, -var14, var14);
			GL11.glDisable(GL11.GL_LIGHTING);
			GL11.glDepthMask(false);
			GL11.glDisable(GL11.GL_DEPTH_TEST);
			GL11.glEnable(GL11.GL_BLEND);
			OpenGlHelper.glBlendFunc(770, 771, 1, 0);
			byte var16 = -2;

			String toDisplay;
		String rankBadgeTexture = null;
		EntityPlayer nameplatePlayer = null;
		boolean showHealthHeart = false;
		String factionLabel = null;

			if (this instanceof RenderPlayer && p_147906_1_ instanceof EntityPlayer && !p_147906_2_.contains("❤")) {
				EntityPlayer player = (EntityPlayer) p_147906_1_;
				NameplateInfo nameplateInfo = NameplateInfo.get(player.getCommandSenderName());
				float health = player.getHealth();
				String healthColor = health > 15.0F ? "§2" : (health > 10.0F ? "§e" : "§c");
				String shownRank = nameplateInfo == null ? getPlayerRank(player) : nameplateInfo.getRank();
				String gradeColor = nameplateInfo != null && nameplateInfo.isAnonymous() ? "§c§l" : getGradeColor(player, shownRank);
				String shownName = nameplateInfo == null ? player.getCommandSenderName()
						: Utils.color(nameplateInfo.getDisplayName());
				nameplatePlayer = player;
				rankBadgeTexture = RankPrefixIcons.getPrefixTextureName(shownRank);
				toDisplay = gradeColor + shownName + " §7- " + healthColor + String.format(Locale.ROOT, "%.1f", health);
				showHealthHeart = true;

				if (nameplateInfo != null) {
					factionLabel = nameplateInfo.getFaction();
				} else {
					try {
						String relation = RelationManager.getInstance().getRelation(player.getCommandSenderName());
						String plainRelation = relation == null ? "" : relation.replaceAll("(?i)[§&][0-9A-FK-OR]", "").trim();
						factionLabel = plainRelation.isEmpty() || plainRelation.equalsIgnoreCase("Wilderness")
								|| plainRelation.equalsIgnoreCase("Aucune") || plainRelation.equalsIgnoreCase("Aucune faction")
								? "&cAucun" : relation;
					} catch (Exception ignored) {
						factionLabel = "&cAucun";
					}
				}
			} else {
                toDisplay = hologramStyle.enabled ? hologramStyle.text : "§c§o" + p_147906_2_;
            }

            //Loups
            if(p_147906_1_ instanceof EntityWolf) {
                EntityWolf wolf = (EntityWolf) p_147906_1_;
                toDisplay = Utils.color(wolf.getCustomNameTag() + " &7/ &f" + (int) wolf.getHealth() + " §c❤");
            }

            // Maya (vie)
            if(p_147906_1_ instanceof EntityMaya) {
                EntityMaya maya = (EntityMaya) p_147906_1_;
                toDisplay = Utils.color(maya.getCustomNameTag() + " &7/ &f" + (int) maya.getHealth() + " §c❤");
            }
            
            if(!(p_147906_1_ instanceof EntityPlayer)) {
                int heightModifier = -5;
                if(var10 <= 75) {
                   	CitizenManager citizenManager = CitizenManager.getInstance();
                	Citizen citizen = citizenManager.getCitizenByName(p_147906_1_.getCommandSenderName());
                	if(citizen != null) {
                		List<String> lines = citizen.getLines();
                		for(int count = 0; count < lines.size(); count++) {
                			String currentLine = "&7&o" + lines.get(count);
                			heightModifier = count * -6;
                			this.patchEntityRender();
                			ElementText line = new ElementText(currentLine, -Utils.getStringWidth(currentLine) / 4 - 1, heightModifier);
                			line.setSize(TextSize.EXTRA_SMALL);
            				line.display();
                		}
                		heightModifier -= 12;
                	}
                }
            }

			if (factionLabel != null) {
				GL11.glPushMatrix();
				Utils.displayStringScaled(factionLabel, -var12.getStringWidth(Utils.color(factionLabel)) / 2, var16 - 11);
				GL11.glPopMatrix();
			}

			int textWidth = var12.getStringWidth(toDisplay);
			int badgeWidth = rankBadgeTexture == null || rankBadgeTexture.isEmpty() ? 0 : 10;
			int badgeGap = badgeWidth > 0 ? 2 : 0;
			int heartWidth = showHealthHeart ? 7 : 0;
			int heartGap = showHealthHeart ? 1 : 0;
			int contentWidth = badgeWidth + badgeGap + textWidth + heartWidth + heartGap;
			int contentLeft = -contentWidth / 2;
			int textLeft = contentLeft + badgeWidth + badgeGap;
			if (hologramStyle.enabled && hologramStyle.hasBackground && !(p_147906_1_ instanceof EntityPlayer)) {
				drawHologramTextBackground(textLeft - 2, var16 - 2, textWidth + 4, 11, hologramStyle.argb);
			}

			if (badgeWidth > 0 && nameplatePlayer != null) {
				drawRankBadge(rankBadgeTexture, contentLeft, var16 - 1, badgeWidth, badgeWidth);
			}
			var12.drawString(toDisplay, textLeft, var16, 553648127);
			GL11.glEnable(GL11.GL_DEPTH_TEST);
            GL11.glDepthMask(true);
			var12.drawStringWithShadow(toDisplay, textLeft, var16, -1);
			if (showHealthHeart) {
				drawNametagHeart(textLeft + textWidth + heartGap, var16 + 1, heartWidth, 6.0F);
			}

			GL11.glEnable(GL11.GL_DEPTH_TEST);
			GL11.glEnable(GL11.GL_LIGHTING);
			GL11.glDisable(GL11.GL_BLEND);
			GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
			GL11.glPopMatrix();
		}
	}

	private static HologramTextStyle readHologramTextStyle(String formattedText) {
		final String marker = "\u00a7z\u00a7z";
		if (formattedText == null || !formattedText.startsWith(marker) || formattedText.length() < 8) {
			return HologramTextStyle.DEFAULT;
		}
		int index = marker.length();
		char billboard = hologramStyleCode(formattedText, index);
		char background = hologramStyleCode(formattedText, index + 2);
		if ((billboard != 'g' && billboard != 'h') || (background != 'i' && background != 'j')) {
			return HologramTextStyle.DEFAULT;
		}
		boolean hasBackground = background == 'i';
		int markerLength = index + 4;
		int argb = 0;
		if (hasBackground) {
			if (formattedText.length() < markerLength + 16) return HologramTextStyle.DEFAULT;
			long decoded = 0L;
			for (int digitIndex = 0; digitIndex < 8; digitIndex++) {
				char digit = hologramStyleCode(formattedText, markerLength + digitIndex * 2);
				int value = "ghijklmnopqrstuvwx".indexOf(digit);
				if (value < 0) return HologramTextStyle.DEFAULT;
				decoded = decoded * 20L + value;
			}
			argb = (int) decoded;
			markerLength += 16;
		}
		return new HologramTextStyle(true, billboard == 'g', hasBackground, argb,
				formattedText.substring(markerLength));
	}

	private static char hologramStyleCode(String text, int index) {
		return index + 1 < text.length() && text.charAt(index) == '\u00a7'
				? Character.toLowerCase(text.charAt(index + 1)) : '\0';
	}

	private static void drawHologramTextBackground(int x, int y, int width, int height, int argb) {
		float red = (argb >> 16 & 255) / 255.0F;
		float green = (argb >> 8 & 255) / 255.0F;
		float blue = (argb & 255) / 255.0F;
		float alpha = (argb >>> 24) / 255.0F;
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorRGBA_F(red, green, blue, alpha);
		tessellator.addVertex(x, y + height, 0.0D);
		tessellator.addVertex(x + width, y + height, 0.0D);
		tessellator.addVertex(x + width, y, 0.0D);
		tessellator.addVertex(x, y, 0.0D);
		tessellator.draw();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}

	private static final class HologramTextStyle {
		private static final HologramTextStyle DEFAULT = new HologramTextStyle(false, true, false, 0, "");
		private final boolean enabled;
		private final boolean billboard;
		private final boolean hasBackground;
		private final int argb;
		private final String text;

		private HologramTextStyle(boolean enabled, boolean billboard, boolean hasBackground, int argb, String text) {
			this.enabled = enabled;
			this.billboard = billboard;
			this.hasBackground = hasBackground;
			this.argb = argb;
			this.text = text;
		}
	}

	private String getGradeColor(EntityPlayer player, String formattedName) {
		String localName = Minecraft.getMinecraft().thePlayer == null ? ""
				: Minecraft.getMinecraft().thePlayer.getCommandSenderName();
		String[] sources = new String[5];
		int sourceCount = 0;
		if (player.getCommandSenderName().equalsIgnoreCase(localName)) {
			TabInfo tabInfo = TabInfo.getInstance();
			if (tabInfo != null) {
				sources[sourceCount++] = tabInfo.getRank();
			}
			ProfileInfo profileInfo = ProfileInfo.getInstance();
			if (profileInfo != null) {
				sources[sourceCount++] = profileInfo.getRank();
			}
			ProfileManager profileManager = ProfileManager.getInstance();
			if (profileManager != null && profileManager.getProfile() != null) {
				sources[sourceCount++] = profileManager.getProfile().getRank();
			}
		}
		Team team = player.getTeam();
		if (team instanceof ScorePlayerTeam) {
			sources[sourceCount++] = ((ScorePlayerTeam) team).getColorPrefix();
		}
		sources[sourceCount] = formattedName;

		Pattern colorPattern = Pattern.compile("(?i)[§&]([0-9a-f])");
		String fallback = null;
		for (String source : sources) {
			if (source == null) {
				continue;
			}
			Matcher matcher = colorPattern.matcher(source);
			while (matcher.find()) {
				String color = matcher.group(1).toLowerCase(Locale.ROOT);
				if (fallback == null) {
					fallback = color;
				}
				if (!color.equals("7") && !color.equals("f")) {
					return "§" + color;
				}
			}
		}
		return fallback == null ? "§f" : "§" + fallback;
	}

	private void drawNametagHeart(float x, float y, float width, float height) {
		Minecraft.getMinecraft().getTextureManager().bindTexture(nametagHeartTexture);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorOpaque_F(1.0F, 1.0F, 1.0F);
		tessellator.addVertexWithUV(x, y, 0.0D, 0.0D, 0.0D);
		tessellator.addVertexWithUV(x, y + height, 0.0D, 0.0D, 1.0D);
		tessellator.addVertexWithUV(x + width, y + height, 0.0D, 1.0D, 1.0D);
		tessellator.addVertexWithUV(x + width, y, 0.0D, 1.0D, 0.0D);
		tessellator.draw();
	}

	private String getPlayerRank(EntityPlayer player) {
		NameplateInfo nameplateInfo = NameplateInfo.get(player.getCommandSenderName());
		if (nameplateInfo != null) return nameplateInfo.getRank();
		String rank = "";
		Minecraft minecraft = Minecraft.getMinecraft();

		if (minecraft.thePlayer != null && player.getCommandSenderName().equalsIgnoreCase(minecraft.thePlayer.getCommandSenderName())) {
			ProfileManager profileManager = ProfileManager.getInstance();
			if (profileManager != null && profileManager.getProfile() != null) {
				rank = profileManager.getProfile().getRank();
			}
			TabInfo tabInfo = TabInfo.getInstance();
			if ((rank == null || rank.isEmpty()) && tabInfo != null && tabInfo.getRank() != null) {
				rank = tabInfo.getRank();
			}
		}

		Team team = player.getTeam();
		if (team instanceof ScorePlayerTeam) {
			String prefix = ((ScorePlayerTeam) team).getColorPrefix();
			if (prefix != null && !prefix.trim().isEmpty()) {
				rank = prefix + " " + rank;
			}
		}
		return rank;
	}

	private void drawRankBadge(String icon, float x, float y, float width, float height) {
		if (icon == null || icon.isEmpty()) return;
		Minecraft minecraft = Minecraft.getMinecraft();
		minecraft.getTextureManager().bindTexture(new ResourceLocation("minecraft", "textures/vigoria/icons/" + icon + ".png"));
		GL11.glEnable(GL11.GL_TEXTURE_2D);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorOpaque_F(1.0F, 1.0F, 1.0F);
		tessellator.addVertexWithUV(x, y, 0.0D, 0.0D, 0.0D);
		tessellator.addVertexWithUV(x, y + height, 0.0D, 0.0D, 1.0D);
		tessellator.addVertexWithUV(x + width, y + height, 0.0D, 1.0D, 1.0D);
		tessellator.addVertexWithUV(x + width, y, 0.0D, 1.0D, 0.0D);
		tessellator.draw();
	}
	
	public static void patchEntityRender() {
		GL11.glEnable(GL11.GL_DEPTH_TEST);
	    GL11.glDepthMask(true);
	}

}
