package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.utils.Utils;

public class ActionOpenLink implements Action {

    private final String link;

    public ActionOpenLink(String link) {
        this.link = link;
    }

    @Override
    public void execute() {
        Utils.createBrowserConnection(this.link);
    }
}
