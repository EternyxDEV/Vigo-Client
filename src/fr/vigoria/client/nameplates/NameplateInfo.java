package fr.vigoria.client.nameplates;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Per-viewer name, faction and rank values supplied by VigoriaCore. */
public final class NameplateInfo {

    private static final Map<String, NameplateInfo> ENTRIES = new ConcurrentHashMap<String, NameplateInfo>();

    private final String displayName;
    private final String faction;
    private final String rank;
    private final boolean anonymous;

    private NameplateInfo(String displayName, String faction, String rank, boolean anonymous) {
        this.displayName = displayName;
        this.faction = faction;
        this.rank = rank;
        this.anonymous = anonymous;
    }

    public static void update(String playerName, String displayName, String faction, String rank, boolean anonymous) {
        if (playerName == null || playerName.isEmpty()) return;
        ENTRIES.put(playerName.toLowerCase(java.util.Locale.ROOT),
                new NameplateInfo(value(displayName), value(faction), value(rank), anonymous));
    }

    public static NameplateInfo get(String playerName) {
        if (playerName == null) return null;
        return ENTRIES.get(playerName.toLowerCase(java.util.Locale.ROOT));
    }

    public static void clear() {
        ENTRIES.clear();
    }

    private static String value(String value) {
        return value == null ? "" : value;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getFaction() {
        return faction;
    }

    public String getRank() {
        return rank;
    }

    public boolean isAnonymous() {
        return anonymous;
    }
}
