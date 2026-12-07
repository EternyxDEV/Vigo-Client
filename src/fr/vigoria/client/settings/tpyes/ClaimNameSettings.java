package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class ClaimNameSettings extends Settings {

    @Override
    public String getName() {
        return (this.active() ? "&a&l" : "&c&l") + "Claim";
    }

    @Override
    public String getDescription() {
        return "&eAfficher le nom du territoire où vous êtes.";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnableClaimNameHud();
    }

    @Override
    public void execute() {
        this.getConfig().setEnableClaimNameHud(!this.active());
    }
}
