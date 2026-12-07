package fr.vigoria.client.cosmetics.emoticons;

import java.io.File;
import java.io.FileReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.apache.commons.io.IOUtils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emotes;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.Animation;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationManager;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationManager.AnimationEntry;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorConfig.AnimatorConfigEntry;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJAction;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJLoader.BOBJData;
import lombok.Getter;

@Getter
public final class Emoticons {

	public static Emoticons instance;
	public static File configFolder;

	/**
	 * Last time actions were reloaded
	 */
	public static long lastUpdate;

	/**
	 * Action map
	 */
	public static Map<String, BOBJAction> actionMap = new HashMap<String, BOBJAction>();

	public Emoticons() {
		instance = this;
		//this.initConfig();
		Emotes.register();
		this.init();
	}

	public void init() {
		try {
			System.out.println("START LOAD EMOTICONS");
			Class loader = this.getClass();
			AnimationManager manager = AnimationManager.INSTANCE;

			// INIT MODELS
			BOBJData propData = BOBJLoader.readData(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/props.bobj"));
			BOBJData propSimpleData = BOBJLoader.readData(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/props_simple.bobj"));

			BOBJData steveData = BOBJLoader.readData(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/default_1_7.bobj"));
			BOBJData steveSimpleData = BOBJLoader.readData(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/default_simple.bobj"));

			reloadActions();
			
            steveData.actions = actionMap;
            steveSimpleData.actions = actionMap;

			// MERGE
			BOBJLoader.merge(steveData, propData);
			BOBJLoader.merge(steveSimpleData, propSimpleData);

			// ANIMATIONS
			Animation steve = new Animation("default", steveData);
			Animation steveSimple = new Animation("default_simple", steveSimpleData);

			// INIT ANIMATIONS
			steve.init();
			steveSimple.init();

			manager.animations.put("default", new AnimationEntry(steve, 1L));
			manager.animations.put("default_simple", new AnimationEntry(steveSimple, 1L));

			// CONFIGS
			AnimatorConfig steveConfig = manager.gson.fromJson(IOUtils.toString(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/default.json"), Charset.defaultCharset()), AnimatorConfig.class);
			AnimatorConfig steveSimpleConfig = manager.gson.fromJson(IOUtils.toString(loader.getResourceAsStream("/assets/minecraft/emoticons/models/entity/default_simple.json"), Charset.defaultCharset()), AnimatorConfig.class);

			manager.configs.put("default", new AnimatorConfigEntry(steveConfig, 1L));
			manager.configs.put("default_simple", new AnimatorConfigEntry(steveSimpleConfig, 1L));

			System.out.println("EMOTICONS LOAD END");
		} catch (Exception exception) {
			exception.printStackTrace();
		}
	}

	// CONFIG
	/*public void initConfig() {
		File path = Minecraft.getMinecraft().mcDataDir;
		configFolder = new File(path, "emoticons");
		configFolder.mkdir();

	}

	public static void registerEmotes() {
		File[] folder = new File(configFolder, "emotes").listFiles();

		if (folder != null) {
			for (File file : folder) {
				if (file.isFile() && file.getName().endsWith(".json")) {
					Emoticons.registerEmotes(file, (key) -> 100);
				}
			}
		}
	}*/

	/**
	 * Register emotes for given JSON file
	 */
	public static void registerEmotes(File file, Function<String, Integer> callback) {
		try {
			JsonObject element = new JsonParser().parse(new FileReader(file)).getAsJsonObject();

			for (Map.Entry<String, JsonElement> entry : element.entrySet()) {
				String key = entry.getKey();
				JsonElement value = entry.getValue();
				int length = callback.apply(key);

				if (length <= 0 || !value.isJsonObject()) {
					continue;
				}

				Emotes.register(createEmote(key, length, value.getAsJsonObject()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static Emote createEmote(String key, int length, JsonObject object) {
		boolean looping = object.has("looping") && object.get("looping").getAsBoolean();
		Emote emote = new Emote(key, length, looping);
		return emote;
	}

	public static void reloadActions() {
		try {
			BOBJData actions = BOBJLoader.readData(Emoticons.class.getResourceAsStream("/assets/minecraft/emoticons/models/entity/actions.bobj"));

			/*try {
				//Try loading user animations and emote data
				loadUserEmotes(actions);
			} catch (Exception e) {
				System.err.println("Failed to load user animation or emote data...");
			}*/

			actionMap.clear();
			actionMap.putAll(actions.actions);

			lastUpdate = System.currentTimeMillis();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*private static void loadUserEmotes(BOBJData actions) throws Exception {
		File user = new File(configFolder, "emotes");

		user.mkdirs();

		File[] files = user.listFiles();

		if (files == null) {
			return;
		}

		for (File file : files) {
			if (!file.getName().endsWith(".bobj")) {
				continue;
			}

			File json = new File(file.getParentFile(), FilenameUtils.getBaseName(file.getName()) + ".json");
			BOBJData data = BOBJLoader.readData(new FileInputStream(file));

			actions.actions.putAll(data.actions);

			if (json.exists()) {
				Emoticons.registerEmotes(json, (key) -> {
					BOBJAction action = data.actions.get("emote_" + key);
					return action == null ? -1 : action.getDuration();
				});
			}
		}
	}*/
}

