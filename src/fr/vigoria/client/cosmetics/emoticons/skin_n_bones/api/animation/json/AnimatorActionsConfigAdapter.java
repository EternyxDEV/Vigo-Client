package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.json;

import java.lang.reflect.Type;
import java.util.Map;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;

public class AnimatorActionsConfigAdapter implements JsonDeserializer<AnimatorActionsConfig>
{
	@Override
	public AnimatorActionsConfig deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException
	{
		if (!json.isJsonObject())
		{
			return null;
		}

		JsonObject object = json.getAsJsonObject();
		AnimatorActionsConfig config = new AnimatorActionsConfig();

		for (Map.Entry<String, JsonElement> entry : object.entrySet())
		{
			JsonElement element = entry.getValue();
			String key = config.toKey(entry.getKey());

			if (element.isJsonObject())
			{
				((JsonObject) element).addProperty("name", key);
			}

			config.actions.put(key, (ActionConfig) context.deserialize(element, ActionConfig.class));
		}

		return config;
	}
}