package fr.vigoria.client.icons;

import net.minecraft.util.ResourceLocation;

/** An emoji cell stored in one of the Vigoria emoji atlases. */
public final class ChatEmoji {
    public static final int COLUMNS = 16;
    public static final int CELL_SIZE = 32;
    public static final int DISPLAY_SIZE = 10;
    private static final int[] COUNTS = {254, 200, 30};
    private static final ResourceLocation[] ATLASES = {
            new ResourceLocation("textures/vigoria/icons/emojis/emote1.png"),
            new ResourceLocation("textures/vigoria/icons/emojis/emote2.png"),
            new ResourceLocation("textures/vigoria/icons/emojis/emote3.png")
    };

    private final int atlasIndex;
    private final int cellIndex;

    private ChatEmoji(int atlasIndex, int cellIndex) {
        this.atlasIndex = atlasIndex;
        this.cellIndex = cellIndex;
    }

    public static int getCount(int atlasIndex) {
        return atlasIndex < 0 || atlasIndex >= COUNTS.length ? 0 : COUNTS[atlasIndex];
    }

    public static int getAtlasCount() {
        return ATLASES.length;
    }

    public static ChatEmoji at(int atlasIndex, int cellIndex) {
        return cellIndex >= 0 && cellIndex < getCount(atlasIndex) ? new ChatEmoji(atlasIndex, cellIndex) : null;
    }

    public static ChatEmoji fromCode(String code) {
        if (code == null || !code.matches(":emoji[1-3]_[0-9]{3}:")) return null;
        try {
            int atlas = code.charAt(6) - '1';
            int cell = Integer.parseInt(code.substring(8, 11));
            return at(atlas, cell);
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    public String getCode() {
        return ":emoji" + (atlasIndex + 1) + "_" + String.format(java.util.Locale.ROOT, "%03d", cellIndex) + ":";
    }

    public ResourceLocation getAtlas() {
        return ATLASES[atlasIndex];
    }

    public int getU() {
        return (cellIndex % COLUMNS) * CELL_SIZE;
    }

    public int getV() {
        return (cellIndex / COLUMNS) * CELL_SIZE;
    }
}
