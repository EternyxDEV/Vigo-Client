package fr.vigoria.client.duels;

import fr.vigoria.client.duels.actions.ActionAcceptDuel;
import fr.vigoria.client.duels.actions.ActionCancelDuel;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class GuiShowDuel extends IGuiScreen implements Unsized {

    private final @Getter DuelMatch match;

    public GuiShowDuel(DuelMatch match) {
        this.match = match;
    }

    @Override
    public void initInterface() {
        this.setCanClose(false);

        ElementTexturedButton accept = new ElementTexturedButton(new ActionAcceptDuel(this), Resource.BUTTON_DUEL_ACCEPT, this.getSplitWidth() - 100, this.getSplitHeight() + 40, 90, 21);
        accept.setHoverResource(Resource.BUTTON_DUEL_ACCEPT_HOVER);
        this.addElement("accept", accept);

        ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelDuel(this), Resource.BUTTON_DUEL_CANCEL, this.getSplitWidth() + 5, this.getSplitHeight() + 40, 90, 21);
        cancel.setHoverResource(Resource.BUTTON_DUEL_CANCEL_HOVER);
        this.addElement("cancel", cancel);
    }

    @Override
    public void updateInterface() {}

    @Override
    public void displayObjects() {
        DuelPopup.displayPopup(this, this.match);

        String informationsValue = "&eLe joueur &6" + this.match.getOpponentName() + " &eveut accepter votre combat et se présente avec l'inventaire suivant&7:";
        List<String> lines = Utils.truncateText(informationsValue, 55);
        for(int count = 0; count < lines.size(); count++) {
            String line = "&e" + lines.get(count);
            int heightModifier = this.getSplitHeight() - 150 + (count * 10);
            ElementText information = new ElementText(line, this.getSplitWidth() + 2 - (Utils.getStringWidth(line) / 2), heightModifier);
            information.display();
        }
    }
}
