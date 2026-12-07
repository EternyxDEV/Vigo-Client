package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model;

import java.util.HashMap;
import java.util.Map;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;

/**
 * Animated morph config. This class represents configuration class for 
 * a model to be customized by user either via JSON in 
 * user's animations folder or via NBT and /morph command.
 */
public class AnimatorConfig
{
	/**
	 * The display name of the this morph
	 */
	public String name = "";

	/**
	 * The primary mesh of this player-model (used currently by 
	 * Metamorph only)
	 */
	public String primaryMesh = "";

	/**
	 * Animated model's scale 
	 */
	public float scale = 1;

	/**
	 * Animated model's scale within GUI 
	 */
	public float scaleGui = 1;

	/**
	 * Held items' scale 
	 */
	public float scaleItems = 0.5F;

	/**
	 * Should held items be rendered
	 */
	public boolean renderHeldItems = true;

	/**
	 * Names of bones that should be used to render off hand item
	 */
	public Map<String, AnimatorHeldItemConfig> leftHands = new HashMap<String, AnimatorHeldItemConfig>();

	/**
	 * Names of bones that should be used to render main hand item 
	 */
	public Map<String, AnimatorHeldItemConfig> rightHands = new HashMap<String, AnimatorHeldItemConfig>();

	/**
	 * Name of the bone that should be used as a head (i.e. look into 
	 * direction of player's sight) 
	 */
	public String head = "head";

	/**
	 * Configuration for actions 
	 */
	public AnimatorActionsConfig actions = new AnimatorActionsConfig();

	/**
	 * Per mesh configuration
	 */
	public Map<String, AnimationMeshConfig> meshes = new HashMap<String, AnimationMeshConfig>();

	public AnimatorConfig()
	{}

	/**
	 * Overwrite all properties from given config 
	 */
	public void copy(AnimatorConfig config)
	{
		this.name = config.name;
		this.primaryMesh = config.primaryMesh;

		this.scale = config.scale;
		this.scaleGui = config.scaleGui;
		this.scaleItems = config.scaleItems;

		this.renderHeldItems = config.renderHeldItems;
		this.head = config.head;

		this.actions.copy(config.actions);
		this.leftHands.clear();
		this.rightHands.clear();
		this.meshes.clear();

		for (Map.Entry<String, AnimatorHeldItemConfig> entry : config.leftHands.entrySet())
		{
			this.leftHands.put(entry.getKey(), entry.getValue().clone());
		}

		for (Map.Entry<String, AnimatorHeldItemConfig> entry : config.rightHands.entrySet())
		{
			this.rightHands.put(entry.getKey(), entry.getValue().clone());
		}

		for (Map.Entry<String, AnimationMeshConfig> entry : config.meshes.entrySet())
		{
			this.meshes.put(entry.getKey(), entry.getValue().clone());
		}
	}

	public static class AnimatorConfigEntry
	{
		public AnimatorConfig config;
		public long lastModified;

		public AnimatorConfigEntry(AnimatorConfig config, long lastModified)
		{
			this.config = config;
			this.lastModified = lastModified;
		}
	}

	@Override
	public String toString() {
		return "AnimatorConfig [name=" + name + ", primaryMesh=" + primaryMesh + ", scale=" + scale + ", scaleGui="
				+ scaleGui + ", scaleItems=" + scaleItems + ", renderHeldItems=" + renderHeldItems + ", leftHands="
				+ leftHands + ", rightHands=" + rightHands + ", head=" + head + ", actions=" + actions + ", meshes="
				+ meshes + "]";
	}
}
