package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation;

import org.lwjgl.opengl.GL11;

import net.minecraft.util.ResourceLocation;

/**
 * Animation mesh config. This class is responsible for storing data for 
 * mesh configuration. 
 */
public class AnimationMeshConfig
{
    /**
     * Texture which should be used for given mesh 
     */
    public ResourceLocation texture;

    /**
     * GL texture filtering for both min and mag
     */
    public int filtering = GL11.GL_NEAREST;

    /**
     * Do normals affect the lighting
     */
    public boolean normals = false;

    /**
     * Is this mesh using smooth shading 
     */
    public boolean smooth = false;

    /**
     * Whether this mesh is visible 
     */
    public boolean visible = true;

    /**
     * Does light map getting applied on this mesh 
     */
    public boolean lighting = true;

    /**
     * Color filter
     */
    public int color = 0xffffff;

    /**
     * Clone this object 
     */
    @Override
    public AnimationMeshConfig clone() {
        AnimationMeshConfig config = new AnimationMeshConfig();

        config.texture = this.texture;
        config.filtering = this.filtering;
        config.normals = this.normals;
        config.smooth = this.smooth;
        config.visible = this.visible;
        config.lighting = this.lighting;
        config.color = this.color;

        return config;
    }
}