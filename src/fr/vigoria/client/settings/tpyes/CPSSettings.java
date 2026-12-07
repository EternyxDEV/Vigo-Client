package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class CPSSettings extends Settings {

    @Override
    public String getName() {
        return (this.active() ? "&a&l" : "&c&l") + "CPS";
    }

    @Override
    public String getDescription() {
        return "&eAfficher les clics par seconde à l'écran.";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnableCPS();
    }

    @Override
    public void execute() {
        this.getConfig().setEnableCPS(!this.active());
    }
}
