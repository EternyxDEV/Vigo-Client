package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.lwjgl.opengl.GL15;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJAction;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJLoader.BOBJData;
import fr.vigoria.client.cosmetics.emoticons.utils.resources.RLUtils;
import net.minecraft.client.Minecraft;

public class Animation {
	
	/**
	 * This animation's name 
	 */
	public String name;

	/**
	 * Blockbuster OBJ data
	 */
	public BOBJData data;

	/**
	 * List of animated meshes that were constructed from given 
	 */
	public List<AnimationMesh> meshes;

	/**
	 * Local Minecraft reference 
	 */
	public Minecraft mc = Minecraft.getMinecraft();

	public Animation(String name, BOBJData data) {
		this.name = name;
		this.data = data;
		this.meshes = new ArrayList<AnimationMesh>();
	}

	/**
	 * Reload this animation 
	 */
	public void reload(BOBJData data) {
		this.data = data;
		this.delete();
		this.init();
	}

	public ActionPlayback createAction(ActionPlayback old, ActionConfig config, boolean looping) {
		return this.createAction(old, config, looping, 1);
	}

	public ActionPlayback createAction(ActionPlayback old, ActionConfig config, boolean looping, int priority) {
		BOBJAction action = this.data.actions.get(config.name);
		/* If given action is missing, then omit creation of ActionPlayback */
		if (action == null) {
			return null;
		}

		/* If old is the same, then there is no point creating a new one */
		if (old != null && old.action == action) {
			old.config = config;
			old.setSpeed(1);
			return old;
		}

		ActionPlayback playback = new ActionPlayback(action, config, looping, priority);
		return playback;
	}

    /**
     * Initialize the animation 
     */
    public void init() {
        Map<String, BOBJLoader.CompiledData> compiled = BOBJLoader.loadMeshes(this.data);

        for (Map.Entry<String, BOBJLoader.CompiledData> entry : compiled.entrySet()) {
            String name = entry.getKey();
            BOBJLoader.CompiledData data = entry.getValue();
            AnimationMesh mesh = new AnimationMesh(this, entry.getKey(), data);

            mesh.texture = RLUtils.create("s_b", this.name + "/textures/" + name + "/default.png");
            this.meshes.add(mesh);
        }

        this.data.dispose();
    }

    /**
     * Delete resources
     */
    public void delete() {
        for (AnimationMesh mesh : this.meshes) {
            mesh.delete();
        }
        this.meshes.clear();
    }

    /**
     * Render the animation 
     */
    public void render(Map<String, AnimationMeshConfig> configs) {
        for (AnimationMesh mesh : this.meshes) {
            mesh.render(this.mc, configs == null ? null : configs.get(mesh.name));
        }

        /* Unbind the buffer. REQUIRED to avoid OpenGL crash */
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, 0);
    }
}

