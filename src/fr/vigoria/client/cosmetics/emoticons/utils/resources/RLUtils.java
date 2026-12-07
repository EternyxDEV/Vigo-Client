package fr.vigoria.client.cosmetics.emoticons.utils.resources;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;

public class RLUtils {

	public static ResourceLocation create(String string) {
		if (string.startsWith("blockbuster.actors:")) {
			string = "b.a" + string.substring(18);
		}
		return new ResourceLocation(string);
	}

	public static ResourceLocation create(String string, String string2) {
		if (string.equals("blockbuster.actors")) {
			string = "b.a";
		}
		return new ResourceLocation(string, string2);
	}

	public static ResourceLocation create() {
		return null;
	}

	public static ResourceLocation create(JsonElement jsonElement) {
		if (jsonElement.isJsonArray()) {
			JsonElement jsonElement2;
			JsonArray jsonArray = jsonElement.getAsJsonArray();
			int n = jsonArray.size();
			if (n > 0 && (jsonElement2 = jsonArray.get(0)).isJsonPrimitive()) {
				MultiResourceLocation multiResourceLocation = new MultiResourceLocation(jsonElement2.getAsString());
				for (int i = 1; i < n; ++i) {
					multiResourceLocation.children.add(RLUtils.create(jsonArray.get(i)));
				}
				return multiResourceLocation;
			}
		} else if (jsonElement.isJsonPrimitive()) {
			return RLUtils.create(jsonElement.getAsString());
		}
		return null;
	}

	public static JsonElement writeJson(ResourceLocation ResourceLocation) {
		if (ResourceLocation instanceof MultiResourceLocation) {
			MultiResourceLocation multiResourceLocation = (MultiResourceLocation)ResourceLocation;
			JsonArray jsonArray = new JsonArray();
			for (ResourceLocation ResourceLocation2 : multiResourceLocation.children) {
				jsonArray.add(new JsonPrimitive(ResourceLocation2.toString()));
			}
			return jsonArray;
		}
		if (ResourceLocation != null) {
			return new JsonPrimitive(ResourceLocation.toString());
		}
		return JsonNull.INSTANCE;
	}

	public static ResourceLocation clone(ResourceLocation ResourceLocation) {
		if (ResourceLocation instanceof MultiResourceLocation) {
			MultiResourceLocation multiResourceLocation = (MultiResourceLocation)ResourceLocation;
			MultiResourceLocation multiResourceLocation2 = new MultiResourceLocation(multiResourceLocation.toString());
			multiResourceLocation2.children.clear();
			multiResourceLocation2.children.addAll(multiResourceLocation.children);
			return multiResourceLocation2;
		}
		if (ResourceLocation != null) {
			return RLUtils.create(ResourceLocation.toString());
		}
		return null;
	}

	public static NBTBase writeNbt(ResourceLocation location) {
		if (location != null)
		{
			return new NBTTagString(location.toString());
		}
		return null;
	}

	public static ResourceLocation fromString(String string, String string2) {
		if (string.isEmpty()) {
			return null;
		}
		if (string.indexOf(":") == -1) {
			String string3 = string.indexOf("/") == -1 ? string2 + "/" : "";
			return RLUtils.create("b.a", string3 + string);
		}
		return RLUtils.create(string);
	}

	public static String fromResource(ResourceLocation ResourceLocation) {
		if (ResourceLocation == null) {
			return "";
		}
		if (ResourceLocation.getResourceDomain().equals("b.a")) {
			String[] arrstring = ResourceLocation.getResourceDomain().split("/");
			return arrstring[arrstring.length - 1];
		}
		return ResourceLocation.toString();
	}
}

