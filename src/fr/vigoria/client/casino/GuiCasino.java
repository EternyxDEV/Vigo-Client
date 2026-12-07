package fr.vigoria.client.casino;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionExecuteCommand;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 03/09/2023
 */
public class GuiCasino extends IGuiScreen implements Unsized {

    private final List<CasinoGame> casinoGames;

    public GuiCasino(List<CasinoGame> casinoGames) {
        this.casinoGames = casinoGames;
    }

    @Override
    public void initInterface() {
        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);

        for(int count = 0; count < this.casinoGames.size(); count++) {
            int widthModifier = this.getSplitWidth() - 100 + (count * 55);
            CasinoGame casinoGame = this.casinoGames.get(count);
            CasinoGameType casinoGameType = casinoGame.getType();
            ElementTexturedButton button = new ElementTexturedButton(new ActionExecuteCommand(casinoGameType.getCommand(), false), casinoGameType.getResource(), widthModifier, this.getSplitHeight() - 15, 50, 50);
            button.setHoverResource(casinoGameType.getHoverResource());
            button.addLines(
                    casinoGame.getDisplayName(),
                    "",
                    "&eCliquez-ici pour découvrir",
                    "&ece mode jeu!");
            this.addElement("game-" + casinoGameType.name(), button);
        }
    }

    @Override
    public void updateInterface() {}

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_CASINO, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
    }
}
