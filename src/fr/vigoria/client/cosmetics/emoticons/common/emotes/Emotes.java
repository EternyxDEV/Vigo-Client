package fr.vigoria.client.cosmetics.emoticons.common.emotes;

import java.util.HashMap;
import java.util.Map;

import fr.vigoria.client.cosmetics.emoticons.utils.Time;

public class Emotes {
	
    public static final Map<String, Emote> EMOTES = new HashMap<String, Emote>();

	public static boolean has(String emote) {
		if (emote.contains(":")) {
			emote = emote.split(":")[0];
		}

		return EMOTES.containsKey(emote);
	}

	public static Emote get(String emote) {
		Emote meme = EMOTES.get(emote);
		return meme == null ? null : meme;
	}

	public static void register() {
		EMOTES.clear();
		
		/* Dance emotes */
		register(new Emote("best_mates", 11, true));
		register(new Emote("boneless", 40, true));
		register(new Emote("default", 139, true));
		register(new Emote("disco_fever", 175, true));
		register(new Emote("electro_shuffle", 169, true));
		register(new Emote("floss", 32, true));
		register(new Emote("fresh", 101, true));
		register(new Emote("gangnam_style", 18, true));
		register(new Emote("hype", 68, true));
		register(new Emote("infinite_dab", 19, true)); 
		register(new Emote("orange_justice", 130, true));
		register(new Emote("skibidi", 16, true));
		register(new Emote("squat_kick", 232, true));
		register(new Emote("free_flow", 158, true));
		register(new Emote("shimmer", 156, true));
		register(new Emote("get_funky", 172, true));

		/* Just emotes */
		register(new Emote("boy", 29, false));
		register(new Emote("bow", 43, false));
		register(new Emote("calculated", 33, false));
		register(new Emote("chicken", 19, true));
		register(new Emote("clapping", 15, true));
		register(new Emote("club", 20, true));
		register(new Emote("confused", 140, false));
		register(new Emote("crying", 27, true));
		register(new Emote("dab", 23, false)); 
		register(new Emote("facepalm", 104, false));
		register(new Emote("fist", 53, false));
		register(new Emote("laughing", 15, true));
		register(new Emote("no", 30, false));
		register(new Emote("pointing", 33, false));
		register(new PopcornEmote("popcorn", 102, true));
		register(new Emote("pure_salt", 104, false));
		register(new Emote("salute", 50, false));
		register(new Emote("shrug", 50, false));
		register(new Emote("t_pose", 80, true));
		register(new Emote("thinking", 100, true));
		register(new Emote("twerk", 14, true));
		register(new Emote("wave", 40, false));
		register(new Emote("yes", 23, false));

		/* Emotes 2020 */
		register(new Emote("bitchslap", Time.toTicks(100), false));
		register(new Emote("bongo_cat", Time.toTicks(238), false));
		register(new Emote("breathtaking", Time.toTicks(154), false));
		register(new Emote("disgusted", Time.toTicks(200), false));
		register(new Emote("exhausted", Time.toTicks(330), true));
		register(new Emote("punch", Time.toTicks(58), false));
		register(new SneezeEmote("sneeze", Time.toTicks(200), false));
		register(new Emote("threatening", Time.toTicks(70), false));
		register(new Emote("woah", Time.toTicks(66), false));
		register(new Emote("naruto_run", Time.toTicks(100), true));
		
		// EPHESIA CUSTOM EMOTES
		register(new Emote("head", Time.toTicks(80), false));
		register(new Emote("kick", Time.toTicks(80), false));
		register(new Emote("brownie", Time.toTicks(245), true, "brownie.mp3"));
		register(new Emote("galerie", Time.toTicks(200), true, "galerie.mp3"));
		
		// 51 / 49
	}

    public static void register(Emote emote) {
        EMOTES.put(emote.name, emote);
    }
}