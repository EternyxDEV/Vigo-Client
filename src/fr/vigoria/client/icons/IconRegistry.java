package fr.vigoria.client.icons;

import lombok.Getter;
import net.minecraft.util.ResourceLocation;

@Getter
public enum IconRegistry {

	// Ranks
    CREATEUR("createur", 40, 9),
    ADMIN("admin", 30, 9),
    RESPSTAFF("respstaff", 55, 9),
    MODERATEUR("moderateur", 45, 9),
    MODO_JOUEUR("modo-joueur", 55, 9),
    HELPEUR("helpeur", 33, 9),
    HELPEUR_TEST("helpeur-test", 40, 9),
    CAPITAINE("capitaine", 40, 9),
    AMIRAL("amiral", 30, 9),
    MOUSSAILLON("moussaillon", 45, 9),
    PARTENAIRE("partenaire", 40, 9),
    PARTENAIREPLUS("partenaireplus", 40, 9),
    PIRATE("pirate", 35, 9),
    YOUTUBER("youtubeur", 40, 9),
    YOUTUBERPLUS("youtubeurplus", 40, 9),

    // Compact rank badges used before rank names in chat and the Tab profile panel.
    PREFIX_CREATEUR("prefix-createur", 10, 10, ":pc:"),
    PREFIX_ADMIN("prefix-admin", 10, 10, ":pa:"),
    PREFIX_RESPSTAFF("prefix-respstaff", 14, 10, ":prs:"),
    PREFIX_MODERATEUR("prefix-moderateur", 10, 10, ":pm:"),
    PREFIX_MODO_JOUEUR("prefix-modo-joueur", 14, 10, ":pmj:"),
    PREFIX_HELPER("prefix-helpeur", 10, 10, ":ph:"),
    PREFIX_HELPER_TEST("prefix-helpeur-test", 14, 10, ":pht:"),
    PREFIX_CAPITAINE("prefix-capitaine", 18, 10, ":pcap:"),
    PREFIX_AMIRAL("prefix-amiral", 14, 10, ":pam:"),
    PREFIX_MOUSSAILLON("prefix-moussaillon", 14, 10, ":pms:"),
    PREFIX_PARTENAIRE("prefix-partenaire", 10, 10, ":pp:"),
    PREFIX_PARTENAIRE_PLUS("prefix-partenaireplus", 14, 10, ":ppp:"),
    PREFIX_PIRATE("prefix-pirate", 18, 10, ":ppi:"),
    PREFIX_YOUTUBER("prefix-youtubeur", 10, 10, ":py:"),
    PREFIX_YOUTUBER_PLUS("prefix-youtubeurplus", 14, 10, ":pyp:"),

    // Full rank badges used in the public chat and the custom Tab panel.
    GRADE_CREATEUR("grade-createur", 40, 10, ":gc:"),
    GRADE_ADMIN("grade-admin", 32, 10, ":ga:"),
    GRADE_RESPSTAFF("grade-respstaff", 55, 10, ":grs:"),
    GRADE_MODERATEUR("grade-moderateur", 45, 10, ":gm:"),
    GRADE_MODO_JOUEUR("grade-modo-joueur", 55, 10, ":gmj:"),
    GRADE_HELPER("grade-helpeur", 33, 10, ":gh:"),
    GRADE_HELPER_TEST("grade-helpeur-test", 50, 10, ":ght:"),
    GRADE_CAPITAINE("grade-capitaine", 40, 10, ":gcap:"),
    GRADE_AMIRAL("grade-amiral", 30, 10, ":gam:"),
    GRADE_MOUSSAILLON("grade-moussaillon", 45, 10, ":gms:"),
    GRADE_PARTENAIRE("grade-partenaire", 40, 10, ":gp:"),
    GRADE_PARTENAIRE_PLUS("grade-partenaireplus", 46, 10, ":gpp:"),
    GRADE_PIRATE("grade-pirate", 35, 10, ":gpi:"),
    GRADE_YOUTUBER("grade-youtubeur", 40, 10, ":gy:"),
    GRADE_YOUTUBER_PLUS("grade-youtubeurplus", 48, 10, ":gyp:"),

    // Small utility icons available in text, including hologram lines.
    ARROW_RIGHT("arrow_right", 10, 10),
    CLAIM("claim", 9, 9),
    HEAL("heal", 9, 9),
    SPRINT("sprint", 9, 9),
    MSS("mss", 9, 9),
    EXP("exp", 30, 11),
    CAISSEVIGORNITE("caissevigo", 30, 11),
    ;

    private final String name;
    private final int width;
    private final int height;
    private final String code;

    IconRegistry(String name, int width, int height) {
        this(name, width, height, IconRenderer.EMOTE_DELIMITER + name + IconRenderer.EMOTE_DELIMITER);
    }

    IconRegistry(String name, int width, int height, String code) {
        this.name = name;
        this.width = width;
        this.height = height;
        this.code = code;
    }

    public ResourceLocation getResourceLocation() {
        return  new ResourceLocation("textures/vigoria/icons/" + this.name + ".png");
    }
}


