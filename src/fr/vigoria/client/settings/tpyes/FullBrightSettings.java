package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class FullBrightSettings extends Settings {

    @Override
    public String getName() {
        return "" + (this.active() ? "&a&l" : "&c&l") + "FullBright";
    }

    @Override
    public String getDescription() {
        return "&ePermet de &6voir &edans la &6nuit &e!";
    }

    @Override
    public boolean active() {
        return this.getConfig().isEnableFullbright();
    }

    @Override
    public void execute() {
        this.getConfig().setEnableFullbright(!this.active());
    }
}
