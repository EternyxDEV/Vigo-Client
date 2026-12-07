package fr.vigoria.client.cosmetics.cosmetics;

import fr.vigoria.client.battlepass.types.BattleRarety;
import fr.vigoria.client.resources.Resource;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public enum CosmeticType {

	NULL(0, "", "", new String[] {""}, CosmeticModel.HEAD, BattleRarety.NULL, Resource.EMPTY),
	
	/* SAISON 1 */
	//TODO Cosmetics
	BEARD(1, "Barbe", "Barbe", new String[] {""}, CosmeticModel.HEAD, BattleRarety.EPIC, Resource.EMPTY),
	DEMON_WINGS(2, "Aile de Démon", "Aile de Démon", new String[] {""}, CosmeticModel.WINGS, BattleRarety.RARE, Resource.EMPTY),
	FARMER_HAT(3, "Chapeau de paille", "Chapeau de paille", new String[] {""}, CosmeticModel.HEAD, BattleRarety.LEGENDARY, Resource.EMPTY),
	PIPE(4, "Pipe", "Pipe", new String[] {""}, CosmeticModel.HEAD, BattleRarety.LEGENDARY, Resource.EMPTY),
	SAC(5, "Sac de camping", "Sac de camping", new String[] {""}, CosmeticModel.WINGS, BattleRarety.RARE, Resource.EMPTY),
	ANGEL_WINGS(6, "Aile d'ange", "aile d'ange", new String[] {""}, CosmeticModel.WINGS, BattleRarety.RARE, Resource.EMPTY),

	//TODO Emoticons
	DEFAULT(6, "Basique", "Basique", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.DEFAULT),
	WOAH(2, "Woah", "Woah", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.WOAH),
	FREE_FLOW(15, "Free Flow", "Free Flow", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.FREE_FLOW),
	SHIMMER(16, "Shimmer", "Shimmer", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.SHIMMER),
	CALCULATED(21, "Calculé", "Calculé", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.CALCULATED),
	CLAPPING(23, "Applaudissement", "Applaudissement", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.CLAPPING),
	SALUTE(35, "Salut militaire", "Salut militaire", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.SALUTE),
	SHRUG(36, "Bizarre", "Bizarre", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.SHRUG),
	T_POSE(37, "Pose en T", "Pose en T", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.T_POSE),
	THINKING(38, "Penseur", "Penseur", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.DEFAULT, Resource.THINKING),
	
	BEST_MATES(4, "Meilleurs amis", "Meilleurs amis", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.BEST_MATES),
	FRESH(9, "Fresh", "Fresh", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.FRESH),
	HYPE(11, "Hype", "Hype", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.HYPE),
	ORANGE_JUSTICE(12, "Bas les masques", "Bas les masques", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.ORANGE_JUSTICE),
	SKIBIDI(13, "Skibidi", "Skibidi", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.SKIBIDI),
	SQUAT_KICK(14, "Squat Kick", "Squat Kick", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.SQUAT_KICK),
	GET_FUNKY(18, "Get Funky", "Get Funky", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.GET_FUNKY),
	CHICKEN(22, "Poule mouillé", "Poule mouillé", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.CHICKEN),
	CLUB(24, "Club", "Club", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.CLUB),
	CONFUSED(25, "Confus", "Confus", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.CONFUSED),
	DAB(27, "Dab", "Dab", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.DAB),
	FACEPALM(28, "Facepalm", "Facepalm", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.FACEPALM),
	LAUGHING(30, "Mouahaha", "Mouahaha", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.LAUGHING),
	PURE_SALT(34, "Salée", "Salée", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.PURE_SALT),
	BITCHSLAP(42, "Mais arréte", "Mais arréte", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.BITCHSLAP),
	THREATENING(49, "Menaéant", "Menaéant", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.RARE, Resource.THREATENING),
	
	INFINITE_DAB(3, "Dab Infinis", "Dab Infinis", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.INFINITE_DAB),
	BONELESS(5, "Sans os", "Sans os", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.BONELESS),
	GANGNAM_STYLE(10, "Gangnam Style", "Gangnam Style", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.GANGNAM_STYLE),
	BONGO_CAT(43, "TamTam", "TamTam", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.BONGO_CAT),
	EXHAUSTED(46, "Epuisé", "Epuisé", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.EXHAUSTED),
	NARUTO_RUN(50, "Naruto Run", "Naruto Run", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.NARUTO_RUN),
	KICK(51, "Coup de pied", "Coup de pied", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.EMPTY),
	CRYING(26, "Pleurs", "Pleurs", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.EPIC, Resource.CRYING),
	
	ELECTRO_SHUFFLE(7, "Electro Shuffle", "Electro Shuffle", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.ELECTRO_SHUFFLE),
	FLOSS(8, "Floss", "Floss", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.FLOSS),
	POPCORN(33, "Popcorn", "Popcorn", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.POPCORN),
	TWERK(39, "Twerk", "Twerk", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.TWERK),
	HEAD(1, "Tete volante", "Tete volante", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.HEAD),
	SNEEZE(48, "Eternuer", "Eternuer", new String[] {""}, CosmeticModel.EMOTE, BattleRarety.LEGENDARY, Resource.SNEEZE),
	;

	@Getter private int id;
	@Getter private String name, casierName;
	@Getter private String[] desc;
	@Getter private CosmeticModel model;
	@Getter private BattleRarety rarety;
	@Getter private Resource resource;

	public static CosmeticType getCosmeticByName(String name) {
		for(CosmeticType cosmeticType : CosmeticType.values()) {
			if(String.valueOf(cosmeticType).equalsIgnoreCase(name)) {
				return cosmeticType;
			}
		}
		return null;
	}
}
