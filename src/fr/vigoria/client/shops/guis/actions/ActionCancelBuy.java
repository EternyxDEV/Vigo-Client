package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.shops.guis.GuiShop;

public class ActionCancelBuy implements Action {

    private final GuiShop current;

    public ActionCancelBuy(GuiShop current) {
        this.current = current;
    }

    @Override
    public void execute() {
        this.current.resetInformations();
        this.current.activeElements(true);
    }
}
