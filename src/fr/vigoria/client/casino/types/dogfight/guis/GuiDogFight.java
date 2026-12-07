package fr.vigoria.client.casino.types.dogfight.guis;

import com.google.common.primitives.Doubles;
import fr.vigoria.client.casino.types.dogfight.DogFightBet;
import fr.vigoria.client.casino.types.dogfight.guis.actions.ActionSetFirstDogMoney;
import fr.vigoria.client.casino.types.dogfight.guis.actions.ActionSetSecondDogMoney;
import fr.vigoria.client.casino.types.dogfight.guis.actions.ActionUpdateBet;
import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class GuiDogFight extends IGuiScreen implements Unsized {

    private final DogFightBet bet;
    private @Getter
    ElementTextBox firstDogMoneyField, secondDogMoneyField;
    private ElementTexturedButton betButton;

    public GuiDogFight(DogFightBet bet) {
        this.bet = bet;
    }

    @Override
    public void initInterface() {
        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);

        this.betButton = new ElementTexturedButton(null, Resource.BUTTON_DOGFIGHT_BET, this.getSplitWidth() - 34, this.getSplitHeight() + 104, 86, 25);
        this.betButton.setHoverResource(Resource.BUTTON_DOGFIGHT_BET_HOVER);
        this.addElement("bet-button", this.betButton);

        this.firstDogMoneyField = new ElementTextBox("" + this.bet.getFirstDogMoney(), this.getSplitWidth() - 80, this.getSplitHeight() + 57, 60, 12, null);
        this.firstDogMoneyField.setOnTextUpdate(new ActionSetFirstDogMoney(this.bet, this.firstDogMoneyField));
        this.firstDogMoneyField.setDigitOnly(true);
        this.addElement("first-dog-money", this.firstDogMoneyField);

        this.secondDogMoneyField = new ElementTextBox("" + this.bet.getSecondDogMoney(), this.getSplitWidth() + 34, this.getSplitHeight() + 57, 60, 12, null);
        this.secondDogMoneyField.setOnTextUpdate(new ActionSetSecondDogMoney(this.bet, this.secondDogMoneyField));
        this.secondDogMoneyField.setDigitOnly(true);
        this.addElement("second-dog-money", this.secondDogMoneyField);
    }

    @Override
    public void updateInterface() {
        double firstDogMoney = 0.0D;
        Double parsedFirstDogMoney = Doubles.tryParse(this.firstDogMoneyField.getTextField().getText());
        if (parsedFirstDogMoney != null && parsedFirstDogMoney >= 0.0D) {
            firstDogMoney = parsedFirstDogMoney;
        }
        double secondDogMoney = 0.0D;
        Double parsedSecondDogMoney = Doubles.tryParse(this.secondDogMoneyField.getTextField().getText());
        if (parsedSecondDogMoney != null && parsedSecondDogMoney >= 0.0D) {
            secondDogMoney = parsedSecondDogMoney;
        }
        double totalMoney = firstDogMoney + secondDogMoney;
        boolean isDefined = firstDogMoney > 0.0D || secondDogMoney > 0.0D;
        this.betButton.setActive(isDefined);

        if (this.bet.isLaunched()) {
            this.betButton.setAction(null);
            this.betButton.setLines("&a&lLe combat est déjà lancé, vous ne pouvez plus miser!");
        } else {
            if (isDefined) {
                this.betButton.setAction(new ActionUpdateBet(firstDogMoney, secondDogMoney));
                this.betButton.setLines(
                        "&eVous pouvez valider votre mise",
                        "&ed'un total de &f" + Utils.formatValue(totalMoney) + "$&e!"
                );
            } else {
                this.betButton.setAction(null);
                this.betButton.setLines(
                        "&7Vous devez miser sur &fau moins",
                        "&7un des deux chiens! &c&lATTENTION! &7Une fois votre",
                        "&7mise &avalidée&7, vous ne pouvez plus la modifier",
                        "&7avant le prochain combat!"
                );
            }
        }
    }

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Resource.BACKGROUND_DOGFIGHT, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

    }
}
