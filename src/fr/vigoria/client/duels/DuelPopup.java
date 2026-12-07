package fr.vigoria.client.duels;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 19/08/2022
 */
public class DuelPopup {

    public static final String ELEMENTS_KEY = "duel-match-popup-items";

    /**
     * Permet d'afficher le sous menu d'un duel, permettant à l'utilisateur actuel
     * de voir le contenu de l'inventaire de son opposant avant de continuer le duel
     */
    public static void displayPopup(IGuiScreen screen, DuelMatch match) {
        screen.clearOld(ELEMENTS_KEY);
        screen.displayDefaultBackground();
        Utils.displayIcon(Resource.BACKGROUND_DUEL_SHOW, screen.getSplitWidth() - 126, screen.getSplitHeight() - 123, 252, 190);
        //Armure
        ItemStack[] armors = match.getArmors();
        for(int count = 0; count < armors.length; count++) {
            ItemStack item = armors[count];
            if(item != null) {
                int itemWidthModifier = screen.getSplitWidth() - 48 + (count * 26);
                ElementItem stand = new ElementItem(item, itemWidthModifier, screen.getSplitHeight() - 113);
                stand.setPriority(true);
                screen.addElement(ELEMENTS_KEY + "-armor-" + count, stand);
            }
        }
        //Inventaire
        ItemStack[] contents = match.getContents();
        for(int count = 0; count < contents.length; count++) {
            ItemStack item = contents[count];
            if(item != null) {
                int itemWidthModifier = screen.getSplitWidth() - 112 + (count * 26);
                int itemHeightModifier =  screen.getSplitHeight() - 85;
                if(count >= 9 && count <= 17) {
                    itemWidthModifier = screen.getSplitWidth() - 112 + ((count - 9) * 26);
                    itemHeightModifier = screen.getSplitHeight() - 58;
                } else if(count >= 18 && count <= 26) {
                    itemWidthModifier = screen.getSplitWidth() - 112 + ((count - 18) * 26);
                    itemHeightModifier = screen.getSplitHeight() - 30;
                } else if(count >= 27 && count <= 35) {
                    itemWidthModifier = screen.getSplitWidth() - 112 + ((count - 27) * 26);
                    itemHeightModifier = screen.getSplitHeight() + 5;
                }
                ElementItem stand = new ElementItem(item, itemWidthModifier, itemHeightModifier);
                stand.setPriority(true);
                screen.addElement(ELEMENTS_KEY + "-" + count, stand);
            }
        }
    }
}
