package fr.vigoria.client.guis;

import fr.vigoria.client.guis.elements.actions.ActionConnect;
import fr.vigoria.client.guis.elements.actions.ActionOpenInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiSelectWorld;

public class GuiHome extends IGuiScreen implements Unsized {

    @Override
    public void initInterface() {
        ElementTexturedButton quit = new ElementTexturedButton(
                () -> this.mc.shutdown(),
                Resource.BUTTON_QUIT,
                this.width - 60,
                20,
                40,
                40
        );
        quit.setHoverResource(Resource.BUTTON_QUIT_HOVER);
        this.addElement(quit);

        ElementTexturedButton settings = new ElementTexturedButton(
                new ActionOpenInterface(new GuiOptions(this, this.mc.gameSettings)),
                Resource.BUTTON_SETTINGS,
                this.width - 110,
                20,
                40,
                40
        );
        settings.setHoverResource(Resource.BUTTON_SETTINGS_HOVER);
        this.addElement(settings);

        ElementTexturedButton solo = new ElementTexturedButton(
                new ActionOpenInterface(new GuiSelectWorld(this)),
                Resource.BUTTON_SOLO,
                this.getSplitWidth() - 75,
                this.getSplitHeight() + 40,
                150,
                34
        );
        solo.setHoverResource(Resource.BUTTON_SOLO_HOVER);
        this.addElement(solo);

        ElementTexturedButton join = new ElementTexturedButton(
                new ActionConnect(this,"198.244.151.160", 25567),
                Resource.BUTTON_JOIN,
                this.getSplitWidth() - 75,
                this.getSplitHeight() - 10,
                150,
                34
        );
        join.setHoverResource(Resource.BUTTON_JOIN_HOVER);
        this.addElement(join);
    }

    @Override
    public void updateInterface() {}

    @Override
    public void displayObjects() {
        this.drawDefaultBackground();
        Utils.displayIcon(Resource.MAIN_BACKGROUND, 0, 0, this.width, this.height);

        String version = "&6&lVigoria &7- (&e" + Utils.minecraft.getSession().getUsername() + "&7) - &fV2";
        Utils.displayString(version, 4, this.height - 11);
    }
}