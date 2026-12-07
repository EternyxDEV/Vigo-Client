package fr.vigoria.client.crates;

import lombok.Getter;

import java.awt.*;

/**
 * @Author DreaMzy
 * @create 01/03/2024
 */
@Getter
public enum CrateItemRarity {

    COMMON("&fCommun", new Color(121, 134, 137, 60)),
    UNCOMMON("&9Peu Commun", new Color(69, 197, 225, 60)),
    RARE("&5Rare", new Color(178, 69, 225, 60)),
    VERY_RARE("&6Très rare", new Color(223, 167, 15, 60)),
    ULTRA_RARE("&c&lULTRA RARE", new Color(240, 27, 27, 60))
    ;

    private final String displayName;
    private final Color colorCode;

    CrateItemRarity(String displayName, Color colorCode) {
        this.displayName = displayName;
        this.colorCode = colorCode;
    }
}
