package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model;

import java.nio.FloatBuffer;

import javax.vecmath.Matrix4f;
import javax.vecmath.Vector4f;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import fr.vigoria.client.cosmetics.emoticons.common.EntityEquipmentSlot;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.Animation;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationManager;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationMesh;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJBone;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.src.GlStateManager;

public class AnimatorController
{
    /**
     * Matrix buffer. Used for copying bone's matrix to buffer for item 
     * rendering. 
     */
    public static final FloatBuffer matrix = BufferUtils.createFloatBuffer(16);

    /**
     * Matrix buffer for {@link Matrix4f}. 
     */
    public static final float[] buffer = new float[16];

    /**
     * Default animator factory 
     */
    public static final fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.IAnimatorFactory DEFAULT_FACTORY = (controller) -> new fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.Animator(controller);

    /* Animation */
    public fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.IAnimatorFactory factory = DEFAULT_FACTORY;
    public Animation animation;
    public fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.IAnimator animator;
    public fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionPlayback emote;
    public Emote e;

    /* Configuration */
    public fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig.AnimatorConfigEntry config;
    public fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig userConfig = new fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig();
    public long lastModified;
    public int checkConfig;

    /* NBT config */
    public String animationName;

    private Minecraft mc;
    private Vector4f result = new Vector4f();
    private Matrix4f rotate = new Matrix4f();

    public AnimatorController(String animationName) {
    	this.mc = Minecraft.getMinecraft();
        this.refresh(animationName);
    }

    public Vector4f calcPosition(EntityLivingBase entity, BOBJBone bone, float x, float y, float z, float partial) {
        final float pi = (float) Math.PI;

        this.result.set(x, y, z, 1);
        bone.mat.transform(this.result);

        this.rotate.setIdentity();
        this.rotate.rotY((180F - entity.renderYawOffset + 180F) / 180F * pi);
        this.rotate.transform(this.result);
        this.result.scale(0.9375F);

        float ex = (float) (entity.lastTickPosX + (entity.posX - entity.lastTickPosX) * partial);
        float ey = (float) (entity.lastTickPosY + (entity.posY - entity.lastTickPosY) * partial);
        float ez = (float) (entity.lastTickPosZ + (entity.posZ - entity.lastTickPosZ) * partial);

        this.result.x += ex;
        this.result.y += ey;
        this.result.z += ez;

        return this.result;
    }

    public void setEmote(fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionPlayback emote) {
        this.emote = emote;
        if (this.animator != null) {
            this.animator.setEmote(emote);
        }
    }

    public void refresh(String animationName) {
        this.animation = null;
        this.animator = null;
        this.animationName = animationName;
    }

    public void renderOnScreen(EntityPlayer player, int x, int y, float scale, float alpha) {
        this.fetchAnimation();

        if (this.animation != null && this.animation.meshes.size() > 0) {
            RenderHelper.enableGUIStandardItemLighting();
            GlStateManager.enableRescaleNormal();

            GlStateManager.enableAlpha();
            GlStateManager.enableDepth();
            GlStateManager.color(1, 1, 1, 1);

            float mult = this.userConfig.scaleGui;

            GL11.glPushMatrix();
            GL11.glTranslatef(x, y, 0);
            /* Because orthographic matrix's positive Y is leans toward bottom */
            GL11.glScalef(scale * mult, -scale * mult, scale * mult);
            GL11.glRotatef(45, 1, 0, 0);
            GL11.glRotatef(45, 0, 1, 0);

            /* Head looks ugly without resetting those fields */
            float yaw = player.rotationYawHead;
            float prevYaw = player.prevRotationYawHead;
            float pitch = player.rotationPitch;
            float prevPitch = player.prevRotationPitch;

            player.rotationYawHead = player.prevRotationYawHead = 0;
            player.rotationPitch = player.prevRotationPitch = 0;

            this.renderAnimation(player, this.animation.meshes.get(0), 0, 0);

            player.rotationYawHead = yaw;
            player.prevRotationYawHead = prevYaw;
            player.rotationPitch = pitch;
            player.prevRotationPitch = prevPitch;

            GL11.glPopMatrix();

            GlStateManager.disableDepth();
            GlStateManager.disableAlpha();

            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
        }
    }

    protected void renderOnScreen(EntityPlayer player, AnimationMesh mesh, int x, int y, float scale, float alpha) {
        this.animation.render(this.userConfig.meshes);
    }

    public void render(EntityLivingBase entity, double x, double y, double z, float entityYaw, float partialTicks) {
    	if (this.animation != null && this.animation.meshes.size() > 0) {
    		//System.err.println("Render animation for " + entity.getCommandSenderName() + " (" + this.animation.meshes.size() + ") ");
            GlStateManager.disableCull();
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.enableRescaleNormal();
            GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);

            float yaw = this.interpolate(entity.prevRenderYawOffset, entity.renderYawOffset, entityYaw);
            
            /* Fix the yaw when riding */
            if (entity.isRiding()) {
                Entity vehicle = (EntityPlayer)entity.ridingEntity;

                /* For some reason, Minecart's always look to the left
                 * instead of forward, so we must rotate 90 degrees in 
                 * order to orient character forward */
                if (vehicle instanceof EntityMinecart) {
                    yaw = this.interpolate(vehicle.prevRotationYaw, vehicle.rotationYaw, entityYaw);
                    yaw += 90;
                }
            }

            float scale = this.userConfig.scale;

            GL11.glPushMatrix();
            
            // PATCH (PLAYER - OTHER PLAYERS Y)
            boolean needResize = entity.getCommandSenderName().equals(this.mc.getSession().getUsername());
            float modifier = needResize ? - 1.63F : 0.0F;
            GL11.glTranslated(x, y + modifier, z);

            GL11.glScalef(scale, scale, scale);

            if (entity.isPlayerSleeping()) {
                EntityPlayer player = (EntityPlayer) entity;

                GlStateManager.rotate(player.getBedOrientationInDegrees(), 0.0F, 1.0F, 0.0F);
                GlStateManager.rotate(270.0F, 0.0F, 1.0F, 0.0F);
            } else {
                GL11.glRotatef(180 - (yaw - 180), 0.0F, 1.0F, 0.0F);
            }

            //
            this.renderAnimation(entity, this.animation.meshes.get(0), yaw, partialTicks);

            GL11.glPopMatrix();
            GlStateManager.enableCull();
            GlStateManager.disableRescaleNormal();
        }
    }

    public float interpolate(float prev, float yaw, float partialTicks) {
        float result;

        for (result = yaw - prev; result < -180.0F; result += 360.0F) {}

        while (result >= 180.0F) {
            result -= 360.0F;
        }
        return prev + partialTicks * result;
    }

    /**
     * Render current animation
     */
    public void renderAnimation(EntityLivingBase entity, AnimationMesh mesh, float yaw, float partialTicks) {
    	BOBJArmature original = mesh.getArmature();
        BOBJArmature armature = this.animator.useArmature(original);
        float alpha = 1;

        if (entity.isInvisible()) {
            alpha = !entity.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer) ? 0.15F : 0;
        }

        this.setupBoneMatrices(entity, armature, yaw, partialTicks);

        for (AnimationMesh part : this.animation.meshes) {
            part.setCurrentArmature(armature);
            part.alpha = alpha;
            part.updateMesh();
        }

        /* Hurt colors */
        GlStateManager.enableRescaleNormal();
        //boolean flag = RenderLightmap.set(entity, partialTicks);
        
        this.animation.render(this.userConfig.meshes);

        //if (flag) RenderLightmap.unset();
        GlStateManager.disableRescaleNormal();

        this.renderItems(entity, armature);
        this.renderHead(entity, armature.bones.get(this.userConfig.head));
    }

    public void setupBoneMatrices(EntityLivingBase entity, BOBJArmature armature, float yaw, float partialTicks) {
        for (BOBJBone bone : armature.orderedBones) {
            bone.reset();
        }

        this.setupBoneTransformations(entity, armature, yaw, partialTicks);

        for (BOBJBone bone : armature.orderedBones) {
            armature.matrices[bone.index] = bone.compute();
        }
    }

    protected void setupBoneTransformations(EntityLivingBase entity, BOBJArmature armature, float yaw, float partialTicks) {
        BOBJBone head = armature.bones.get(this.userConfig.head);

        if (head != null) {
            float yawHead = entity.prevRotationYawHead + (entity.rotationYawHead - entity.prevRotationYawHead) * partialTicks;
            float pitch = entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks;

            yawHead = (yaw - yawHead) / 180F * (float) Math.PI;
            pitch = pitch / 180F * (float) Math.PI;

            head.rotateX = pitch;
            head.rotateY = yawHead;
        }

        if (this.animator != null) {
            this.animator.applyActions(armature, partialTicks);
        }
    }

    /**
     * Render head block thing
     */
    protected void renderHead(EntityLivingBase entity, BOBJBone head) {
        ItemStack stack = entity.getEquipmentInSlot(EntityEquipmentSlot.HEAD.ordinal());

        if (stack != null && head != null) {
            Item item = stack.getItem();

            if (!(item instanceof ItemArmor)) {
                GlStateManager.pushMatrix();
                this.setupMatrix(head);

                GlStateManager.translate(0.0F, 0.25F, 0.0F);
                GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
                GlStateManager.scale(0.625F, 0.625F, 0.625F);

                ItemRenderer itemRenderer = new ItemRenderer(this.mc);
                itemRenderer.renderItem(entity, stack, 0);
                GlStateManager.popMatrix();
            }
        }
    }

    /**
     * Render hand held items and skin layer
     */
    protected void renderItems(EntityLivingBase entity, BOBJArmature armature) {
        if (!this.userConfig.renderHeldItems) return;

        float scale = 0.5F;
        ItemStack mainItem = entity.getHeldItem();

        if (mainItem != null && this.userConfig.rightHands != null && mainItem.getItem() instanceof ItemSword)  {
            for (fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorHeldItemConfig itemConfig : this.userConfig.rightHands.values())  {
                this.renderItem(entity, mainItem, armature, itemConfig, scale);
            }
        }
    }

    /**
     * Render an item in the hand bone 
     */
    public void renderItem(EntityLivingBase entity, ItemStack stack, BOBJArmature armature,fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorHeldItemConfig itemConfig, float scale) {
        BOBJBone bone = armature.bones.get(itemConfig.boneName);

        if (bone != null) {
            GlStateManager.pushMatrix();

            this.setupMatrix(bone);
            GlStateManager.translate(itemConfig.x, itemConfig.y, itemConfig.z);
            GlStateManager.scale((scale) * itemConfig.scaleX, scale * itemConfig.scaleY, scale * itemConfig.scaleZ);
            GlStateManager.rotate(itemConfig.rotateX, 1, 0, 0);
            GlStateManager.rotate(itemConfig.rotateY, 0, 1, 0);
            GlStateManager.rotate(itemConfig.rotateZ, 0, 0, 1);

            ItemRenderer itemRenderer = new ItemRenderer(this.mc);
            itemRenderer.renderItem(entity, stack, 0);
            GlStateManager.popMatrix();
        }
    }

    /**
     * Setup bone matrix 
     */
    public void setupMatrix(BOBJBone bone) {
        this.setupMatrix(bone.mat);
    }

    /**
     * Setup matrix 
     */
    public void setupMatrix(Matrix4f m) {
        buffer[0] = m.m00;
        buffer[1] = m.m10;
        buffer[2] = m.m20;
        buffer[3] = m.m30;
        buffer[4] = m.m01;
        buffer[5] = m.m11;
        buffer[6] = m.m21;
        buffer[7] = m.m31;
        buffer[8] = m.m02;
        buffer[9] = m.m12;
        buffer[10] = m.m22;
        buffer[11] = m.m32;
        buffer[12] = m.m03;
        buffer[13] = m.m13;
        buffer[14] = m.m23;
        buffer[15] = m.m33;

        matrix.clear();
        matrix.put(buffer);
        matrix.flip();

        GL11.glMultMatrix(matrix);
    }

    /**
     * Update this controller 
     */
    public void update(EntityLivingBase target) {
        this.fetchAnimation();

        if (this.animator != null) {
            this.watchConfig();
            this.animator.update(target);
        }
    }

    /**
     * This method is responsible for checking whether the config 
     * changed, and if it did changed, reload animator.
     */
    protected void watchConfig() {
        this.checkConfig++;

        if (this.checkConfig > 10) {
            this.checkConfig = 0;

            if (this.lastModified < this.config.lastModified) {
                this.animation = null;
                this.fetchAnimation();
            }
        }
    }

    public void fetchAnimation() {
        if (this.animation != null) {
            return;
        }

        Animation animation = AnimationManager.INSTANCE.getAnimation(this.animationName);
        if (animation != null) {
            this.animation = animation;
            this.config = AnimationManager.INSTANCE.getConfig(animation.name);

            this.userConfig.copy(this.config.config);

            this.animator = this.factory.createAnimator(this);
            this.animator.setEmote(this.emote);
            this.lastModified = this.config.lastModified;
        }
    }
}