package fr.vigoria.client.duels;

import com.google.common.collect.Lists;
import fr.vigoria.client.duels.actions.ActionChallengeDuel;
import fr.vigoria.client.duels.actions.ActionSelectDuel;
import fr.vigoria.client.duels.actions.ActionUnselectDuel;
import fr.vigoria.client.guis.elements.ElementDuelStand;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 17/08/2022
 */
public class GuiDuels extends GuiPagination implements Unsized {

    private final List<DuelMatch> matchs;
    private @Getter @Setter DuelMatch current;

    public GuiDuels(List<DuelMatch> matchs) {
        this.matchs = matchs;
    }

    @Override
    public void initInterface() {
        this.initPagination("matchs", this.matchs, 3);

        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 97, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);

        ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 190, this.getSplitHeight() + 88, 20, 25);
        back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
        this.addElement("page-back", back);

        ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 120, this.getSplitHeight() + 88, 20, 25);
        next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
        this.addElement("page-next", next);
    }

    @Override
    public void updateInterface() {}

    @Override
    public void contentPage() {
        DuelMatch match = this.matchs.get(this.getCurrentObject());
        if(match != null) {
            int heightModifier = this.getSplitHeight() - 45 + (this.getCurrentData() * 40);

            ElementDuelStand slot = new ElementDuelStand(match, this.getSplitWidth() - 100, heightModifier, 216, 35);
            this.addElement(this.getKey() + "-slot-" + this.getCurrentObject(), slot);

            boolean isOwner = match.isOwner();
            Resource resource = isOwner ? Resource.BUTTON_QUIT : Resource.BUTTON_ACCEPT;
            Resource resourceHover = isOwner ? Resource.BUTTON_QUIT_HOVER : Resource.BUTTON_ACCEPT_HOVER;
            ElementTexturedButton challengeButton = new ElementTexturedButton(new ActionSelectDuel(this, match), resource, this.getSplitWidth() + 90, heightModifier + 7, 20, 20);
            challengeButton.addLines(isOwner ? "&c&lCliquez-ici pour annuler votre &e&lDuel" : "&a&lDéfier ce joueur en &e&lDuel");
            challengeButton.setHoverResource(resourceHover);
            this.addElement(this.getKey() + "-" + this.getCurrentObject(), challengeButton);
        }
    }
    public void resetInformations() {
        this.current = null;
        this.clearOld("actions");
        this.clearOld(DuelPopup.ELEMENTS_KEY);
    }

    public void activeElements(boolean value) {
        this.setElementsStatus("close", value);
        this.setElementsStatus("matchs", value);
        this.setElementsStatus("page", value);
    }

    public void hoveredObjects() {
        if (this.current != null) {
            this.activeElements(false);
            this.clearOld("actions");
            DuelPopup.displayPopup(this, this.current);

            String informationsValue = "&eVous voulez &a&lDéfier &d&ele joueur &6" + this.current.getOpponentName() + " &evoici son inventaire&7:";
            List<String> lines = Utils.truncateText(informationsValue, 55);
            for(int count = 0; count < lines.size(); count++) {
                String line = "&e" + lines.get(count);
                int heightModifier = this.getSplitHeight() - 150 + (count * 10);
                ElementText information = new ElementText(line, this.getSplitWidth() + 2 - (Utils.getStringWidth(line) / 2), heightModifier);
                information.display();
            }

            ElementTexturedButton confirm = new ElementTexturedButton(new ActionChallengeDuel(this), Resource.BUTTON_DUEL_ACCEPT, this.getSplitWidth() - 100, this.getSplitHeight() + 40, 90, 21);
            confirm.setHoverResource(Resource.BUTTON_DUEL_ACCEPT_HOVER);
            confirm.setPriority(true);
            this.addElement("actions-confirm", confirm);

            ElementTexturedButton cancel = new ElementTexturedButton(new ActionUnselectDuel(this), Resource.BUTTON_DUEL_CANCEL, this.getSplitWidth() + 5, this.getSplitHeight() + 40, 90, 21);
            cancel.setHoverResource(Resource.BUTTON_DUEL_CANCEL_HOVER);
            cancel.setPriority(true);
            this.addElement("actions-cancel", cancel);
        }
    }

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_DUELS, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

        this.displayPage();

        if(this.matchs.isEmpty()) {
            String informationsValue = "&7Il n'y a aucuns &fDuels &7pour le &7moment!";
            List<String> lines = Utils.truncateText(informationsValue, 35);
            for(int count = 0; count < lines.size(); count++) {
                String line = "&e" + lines.get(count);
                int heightModifier = this.getSplitHeight() - 4 + (count * 10);
                ElementText information = new ElementText(line, this.getSplitWidth() + 7 - (Utils.getStringWidth(line) / 2), heightModifier);
                information.display();
            }
        }

        String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
        ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 145 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 97);
        page.display();
    }
}
