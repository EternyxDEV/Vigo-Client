package fr.vigoria.client.casino.types.jackpot.guis;

import com.google.common.collect.Lists;
import fr.vigoria.client.casino.types.jackpot.guis.actions.ActionSelectBet;
import fr.vigoria.client.casino.types.jackpot.JackpotBet;
import fr.vigoria.client.casino.types.jackpot.guis.actions.ActionUpdateBet;
import fr.vigoria.client.casino.types.rps.guis.actions.ActionCancelMatch;
import fr.vigoria.client.guis.elements.buttons.ElementButtonQuantity;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Setter;

/**
 * @Author DreaMzy
 * @create 08/09/2023
 */
public class GuiJackpot extends IGuiScreen implements Unsized {

    private final JackpotBet bet;
    private ElementTexturedButton betButton;
    private ElementButtonQuantity amount;
    private @Setter double newBet;

    public GuiJackpot(JackpotBet bet) {
        this.bet = bet;
        this.newBet = 5.0D;
    }

    @Override
    public void initInterface() {
        ElementTexturedButton close = new ElementTexturedButton(new ActionCancelMatch(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);

        this.betButton = new ElementTexturedButton(null, Resource.BUTTON_DOGFIGHT_BET, this.getSplitWidth() - 34, this.getSplitHeight() + 104, 86, 25);
        this.betButton.setHoverResource(Resource.BUTTON_DOGFIGHT_BET_HOVER);
        this.addElement("bet-button", this.betButton);

        this.amount = new ElementButtonQuantity(null, "+", this.getSplitWidth() - 25, this.getSplitHeight() + 60, 50, 15);
        this.amount.setQuantity((int) this.newBet);
        this.amount.setAmounts(Lists.newArrayList(5, 50, 100, 500, 1000));
        this.amount.setAction(new ActionSelectBet(this, this.amount));
        this.addElement(this.amount);
    }

    @Override
    public void updateInterface() {
        if (this.bet.isLaunched()) {
            this.betButton.setAction(null);
            this.betButton.setLines("&a&lLe Jackpot est déjà lancé, vous ne pouvez plus miser!");
        } else {
            if (this.newBet > 0.0D) {
                this.betButton.setAction(new ActionUpdateBet(this.newBet));
                this.betButton.setLines(
                        "&eVous pouvez valider votre mise",
                        "&ed'un total de &f" + Utils.formatValue(this.newBet) + "$&e!"
                );
            }
        }
    }

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_JACKPOT, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

        String totalBetValue = "&f" + Utils.formatValue(this.bet.getTotalBet()) + "&7$";
        ElementText totalBet = new ElementText(totalBetValue, this.getSplitWidth() + 9 - (Utils.getStringWidth(totalBetValue) / 2), this.getSplitHeight() - 25);
        totalBet.setSize(TextSize.LARGE);
        totalBet.display();

        String yourBetValue = "&eVous avez déjà misé&7:";
        Utils.displayString(yourBetValue, this.getSplitWidth() + 8 - (Utils.getStringWidth(yourBetValue) / 2), this.getSplitHeight() + 20);

        String currentBetValue = "&f" + Utils.formatValue(this.bet.getCurrentBet()) + "&7$";
        Utils.displayString(currentBetValue, this.getSplitWidth() + 10 - (Utils.getStringWidth(currentBetValue) / 2), this.getSplitHeight() + 35);
    }
}
