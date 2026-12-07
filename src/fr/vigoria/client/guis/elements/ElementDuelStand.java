package fr.vigoria.client.guis.elements;

import fr.vigoria.client.duels.DuelMatch;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 19/08/2022
 */
public class ElementDuelStand extends Element {

    private final DuelMatch match;

    public ElementDuelStand(DuelMatch match, int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
        this.match = match;
    }

    @Override
    public void display() {
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.DUEL_STAND, this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight());
        String opponentNameValue = "&eDuel contre &7: &6&l" + this.match.getOpponentName();
        Utils.displayString(opponentNameValue, this.getPosX() + 15, this.getPosY() + 13);
    }
}
