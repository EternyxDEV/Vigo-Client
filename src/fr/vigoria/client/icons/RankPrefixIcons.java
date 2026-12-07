package fr.vigoria.client.icons;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Resolves formatted grade prefixes to the matching short or full badge. */
public final class RankPrefixIcons {

    private static final Pattern CHAT_RANK = Pattern.compile(
            "(?i)(youtubeur\\s*\\+|partenaire\\s*\\+|helpeur[\\s_-]*test|responsable[\\s_-]*staff|resp[\\s_-]*staff|modo[\\s_-]*joueur|modérateur|moderateur|créateur|createur|capitaine|amiral|moussaillon|partenaire|helpeur|pirate|admin)");

    private RankPrefixIcons() {}

    public static String getCode(String rank) {
        String grade = getGradeKey(rank);
        if (grade == null) return "";
        switch (grade) {
            case "createur": return ":gc:";
            case "admin": return ":ga:";
            case "respstaff": return ":grs:";
            case "moderateur": return ":gm:";
            case "modo-joueur": return ":gmj:";
            case "helpeur": return ":gh:";
            case "helpeur-test": return ":ght:";
            case "capitaine": return ":gcap:";
            case "amiral": return ":gam:";
            case "moussaillon": return ":gms:";
            case "partenaire": return ":gp:";
            case "partenaireplus": return ":gpp:";
            case "pirate": return ":gpi:";
            case "youtubeur": return ":gy:";
            case "youtubeurplus": return ":gyp:";
            default: return "";
        }
    }

    public static String getPrefixCode(String rank) {
        String grade = getGradeKey(rank);
        if (grade == null) return "";
        switch (grade) {
            case "createur": return ":pc:";
            case "admin": return ":pa:";
            case "respstaff": return ":prs:";
            case "moderateur": return ":pm:";
            case "modo-joueur": return ":pmj:";
            case "helpeur": return ":ph:";
            case "helpeur-test": return ":pht:";
            case "capitaine": return ":pcap:";
            case "amiral": return ":pam:";
            case "moussaillon": return ":pms:";
            case "partenaire": return ":pp:";
            case "partenaireplus": return ":ppp:";
            case "pirate": return ":ppi:";
            case "youtubeur": return ":py:";
            case "youtubeurplus": return ":pyp:";
            default: return "";
        }
    }

    public static String getPrefixTextureName(String rank) {
        String code = getPrefixCode(rank);
        if (code.isEmpty()) return "";
        return "prefix-" + getGradeKey(rank);
    }

    /** Replaces the textual grade in a formatted public-chat line with its full badge. */
    public static String decorateChat(String formattedLine) {
        if (formattedLine == null || formattedLine.isEmpty()) return formattedLine;
        int lineEnd = formattedLine.indexOf('»');
        if (lineEnd < 0) return formattedLine;

        int rankStart = formattedLine.lastIndexOf(']', lineEnd);
        rankStart = rankStart < 0 ? 0 : rankStart + 1;
        StringBuilder plain = new StringBuilder();
        int[] sourceIndex = new int[lineEnd - rankStart];
        int sourceCount = 0;
        for (int i = rankStart; i < lineEnd; i++) {
            char current = formattedLine.charAt(i);
            if (current == '§' && i + 1 < lineEnd) {
                i++;
                continue;
            }
            plain.append(current);
            sourceIndex[sourceCount++] = i;
        }

        Matcher matcher = CHAT_RANK.matcher(plain);
        if (!matcher.find()) return formattedLine;
        String code = getCode(matcher.group());
        if (code.isEmpty()) return formattedLine;

        int start = sourceIndex[matcher.start()];
        int end = sourceIndex[matcher.end() - 1] + 1;
        return formattedLine.substring(0, start) + code + formattedLine.substring(end);
    }

    private static String getGradeKey(String rank) {
        if (rank == null || rank.trim().isEmpty()) return null;
        String normalized = Normalizer.normalize(rank, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .replaceAll("(?i)[§&][0-9A-FK-OR]", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "");

        if (normalized.contains("youtubeurplus")) return "youtubeurplus";
        if (normalized.contains("youtubeur")) return "youtubeur";
        if (normalized.contains("partenaireplus")) return "partenaireplus";
        if (normalized.contains("partenaire")) return "partenaire";
        if (normalized.contains("helpeurtest")) return "helpeur-test";
        if (normalized.contains("helpeur")) return "helpeur";
        if (normalized.contains("responsablestaff") || normalized.contains("respstaff")) return "respstaff";
        if (normalized.contains("modojoueur")) return "modo-joueur";
        if (normalized.contains("moderateur")) return "moderateur";
        if (normalized.contains("createur")) return "createur";
        if (normalized.contains("capitaine")) return "capitaine";
        if (normalized.contains("amiral")) return "amiral";
        if (normalized.contains("moussaillon")) return "moussaillon";
        if (normalized.contains("pirate")) return "pirate";
        if (normalized.contains("admin")) return "admin";
        return null;
    }
}
