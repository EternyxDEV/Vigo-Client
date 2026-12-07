package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class PotionsHUDSettings extends Settings {

    @Override
    public String getName() {
        return "" + (this.active() ? "&a&l" : "&c&l") + "Potion HUD";
    }

    @Override
    public String getDescription() {
        return "&eVoir vos &6effets &ede &6potions !";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnablePotionsHud();
    }

    @Override
    public void execute() {
        this.getConfig().setEnablePotionsHud(!this.active());
    }
}
