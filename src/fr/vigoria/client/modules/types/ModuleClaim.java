package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;

/** Shows the faction territory reported by the server when crossing a claim border. */
public class ModuleClaim extends Module {

    private static volatile String currentClaimName = "Aucun";
    private static volatile String currentClaimColor = "\u00a77";
    private static volatile boolean currentClaimEnemy;

    public ModuleClaim(int posX, int posY) {
        super("Claim", posX, posY, 54, 10);
    }

    public static void resetClaim() {
        currentClaimName = "Aucun";
        currentClaimColor = "\u00a77";
        currentClaimEnemy = false;
    }

    public static boolean isEnemyClaim() {
        return currentClaimEnemy;
    }

    /**
     * The VigoriaCore sends these messages when the player crosses a faction border.
     * Keep the name from the server's localized notification for the HUD.
     */
    public static void updateClaimFromMessage(String formattedMessage, String message) {
        if (message == null) {
            return;
        }

        String lower = message.toLowerCase(java.util.Locale.ROOT);
        if (lower.contains("maintenant en territoire") && lower.contains("neutre")) {
            currentClaimName = "Aucun";
            currentClaimColor = "\u00a77";
            currentClaimEnemy = false;
            return;
        }

        String name = null;
        String factionPrefix = "vous entrez dans la faction ";
        String zonePrefix = "vous entrez dans la ";
        if (lower.startsWith(factionPrefix)) {
            name = message.substring(factionPrefix.length());
        } else if (lower.startsWith(zonePrefix)) {
            name = message.substring(zonePrefix.length());
        } else if (message.startsWith(" ~ ")) {
            // Compatibility with the client's former claim notification marker.
            name = message.substring(3);
        }

        if (name != null) {
            name = name.trim();
            while (name.endsWith(".") || name.endsWith("!")) {
                name = name.substring(0, name.length() - 1).trim();
            }
            if (!name.isEmpty()) {
                currentClaimName = name;
                currentClaimColor = findTerritoryColor(formattedMessage, name);
                // The Core marks enemy faction territory in red. Other relations use
                // their own relation color, so the client can block rejected actions
                // before it starts the local block animation.
                currentClaimEnemy = lower.startsWith(factionPrefix)
                        && "\u00a7c".equalsIgnoreCase(currentClaimColor);
            }
        }
    }

    private static String findTerritoryColor(String formattedMessage, String territoryName) {
        if (formattedMessage == null || territoryName == null || territoryName.isEmpty()) {
            return "\u00a77";
        }

        int nameIndex = formattedMessage.indexOf(territoryName);
        if (nameIndex < 0) {
            return "\u00a77";
        }

        for (int index = nameIndex - 2; index >= 0; index--) {
            if (formattedMessage.charAt(index) == '\u00a7' && index + 1 < nameIndex) {
                char code = Character.toLowerCase(formattedMessage.charAt(index + 1));
                if ((code >= '0' && code <= '9') || (code >= 'a' && code <= 'f')) {
                    return "\u00a7" + code;
                }
                index--;
            }
        }
        return "\u00a77";
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableClaimNameHud();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        String value = edit ? "Faction" : currentClaimName;
        String color = edit ? "\u00a7a" : currentClaimColor;
        String text = ":claim: " + color + value;
        this.setWidth(Utils.getStringWidth(text.replace('&', '\u00a7')));
        Utils.displayString(text, this.getPosX(), this.getPosY());
    }

    @Override
    public void save() {
        this.getConfig().setClaimNamePosX(this.getPosX());
        this.getConfig().setClaimNamePosY(this.getPosY());
    }

    @Override
    public boolean canMove() {
        return true;
    }
}
