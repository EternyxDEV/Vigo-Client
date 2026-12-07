package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation;

import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json.ActionConfigAdapter;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json.AnimationMeshConfigAdapter;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json.AnimatorActionsConfigAdapter;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json.AnimatorConfigAdapter;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json.AnimatorHeldItemConfigAdapter;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorHeldItemConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJLoader;

/**
 * Animation manager class
 * 
 * This class is responsible for managing 
 */
public class AnimationManager
{
	/**
	 * Cached animations 
	 */
	public Map<String, AnimationEntry> animations = new HashMap<String, AnimationEntry>();

	/**
	 * Morph configurations
	 */
	public Map<String, AnimatorConfig.AnimatorConfigEntry> configs = new HashMap<String, AnimatorConfig.AnimatorConfigEntry>();

	/**
	 * Default config 
	 */
	public AnimatorConfig.AnimatorConfigEntry defaultConfig;

	/**
	 * GSON that is used for reading {@link AnimatorConfig} from JSON. 
	 */
	public Gson gson;

	/**
	 * Static instance of the animation manager, please don't modify  
	 */
	public static final AnimationManager INSTANCE = new AnimationManager();

	private AnimationManager() {
		/* Default config */
		this.defaultConfig = new AnimatorConfig.AnimatorConfigEntry(new AnimatorConfig(), 0);
		this.defaultConfig.config.rightHands.put("right_hand", new AnimatorHeldItemConfig("right_hand"));
		this.defaultConfig.config.leftHands.put("left_hand", new AnimatorHeldItemConfig("left_hand"));

		/* Create GSON parser */
		GsonBuilder gson = new GsonBuilder();

		gson.registerTypeAdapter(AnimationMeshConfig.class, new AnimationMeshConfigAdapter());
		gson.registerTypeAdapter(AnimatorConfig.class, new AnimatorConfigAdapter());
		gson.registerTypeAdapter(AnimatorActionsConfig.class, new AnimatorActionsConfigAdapter());
		gson.registerTypeAdapter(AnimatorHeldItemConfig.class, new AnimatorHeldItemConfigAdapter());
		gson.registerTypeAdapter(ActionConfig.class, new ActionConfigAdapter());

		this.gson = gson.create();
	}

	/**
	 * Get animation much easily 
	 */
	public Animation getAnimation(String name) {
		AnimationEntry entry = this.animations.get(name);
		return entry == null ? null : entry.animation;
	}

	/**
	 * Get config much easily 
	 */
	public AnimatorConfig.AnimatorConfigEntry getConfig(String name) {
		AnimatorConfig.AnimatorConfigEntry entry = this.configs.get(name);

		return entry == null ? this.defaultConfig : entry;
	}

	/**
	 * Animation entry class
	 * 
	 * This class is responsible for storing information about the 
	 * animation, and 
	 */
	public static class AnimationEntry {
		
		public Animation animation;
		public long lastModified;

		public AnimationEntry(Animation animation, long lastModified) {
			this.animation = animation;
			this.lastModified = lastModified;
		}

		public void reloadAnimation(BOBJLoader.BOBJData data, long lastModified) {
			this.animation.reload(data);
			this.lastModified = lastModified;
		}
	}
}