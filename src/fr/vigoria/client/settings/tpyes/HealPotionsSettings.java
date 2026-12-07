package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class HealPotionsSettings extends Settings {

    @Override
    public String getName() {
        return (this.active() ? "&a&l" : "&c&l") + "Potions Heal II";
    }

    @Override
    public String getDescription() {
        return "&eCompter les potions de soin II dans l'inventaire.";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnableHealPotionsHud();
    }

    @Override
    public void execute() {
        this.getConfig().setEnableHealPotionsHud(!this.active());
    }
}
