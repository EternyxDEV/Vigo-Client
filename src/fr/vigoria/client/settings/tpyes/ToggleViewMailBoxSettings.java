package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class ToggleViewMailBoxSettings extends Settings {

    @Override
    public String getName() {
        return  "" + (this.active() ? "&a&l" : "&c&l") + "ViewBox";
    }

     @Override
    public String getDescription() {
        return "&eAffiche votre nombre de récompense dans le &6/box !";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnableViewBox();
    }

    @Override
    public void execute() {
        this.getConfig().setEnableViewBox(!this.active());
    }
}
