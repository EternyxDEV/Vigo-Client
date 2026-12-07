package fr.vigoria.client.guis;

import fr.vigoria.client.guis.elements.actions.ActionDisconnect;
import fr.vigoria.client.guis.elements.actions.ActionOpenInterface;
import fr.vigoria.client.guis.elements.actions.ActionOpenLink;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.settings.guis.GuiSettings;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiOptions;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
public class GuiEscape extends IGuiScreen implements Unsized {

    @Override
    public void initInterface() {
        ElementTexturedButton back = new ElementTexturedButton(new ActionOpenInterface(null), Resource.BUTTON_CLOSE, 10, this.getSplitHeight() - 232, 48, 49);
        back.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement(back);

        ElementTexturedButton quit = new ElementTexturedButton(new ActionDisconnect(), Resource.BUTTON_ESCAPE_QUIT, 12, this.getSplitHeight() + 160, 156, 90);
        quit.setHoverResource(Resource.BUTTON_ESCAPE_QUIT_HOVER);
        this.addElement(quit);

        ElementTexturedButton informations = new ElementTexturedButton(new ActionOpenLink("https://vigoria.fr"), Resource.BUTTON_ESCAPE_INFORMATIONS, 12, this.getSplitHeight() - 147, 156, 90);
        informations.setHoverResource(Resource.BUTTON_ESCAPE_INFORMATIONS_HOVER);
        this.addElement(informations);

        ElementTexturedButton options = new ElementTexturedButton(new ActionOpenInterface(new GuiOptions(this, this.mc.gameSettings)), Resource.BUTTON_ESCAPE_OPTIONS, 12, this.getSplitHeight() - 45, 156, 90);
        options.setHoverResource(Resource.BUTTON_ESCAPE_OPTIONS_HOVER);
        this.addElement(options);

        ElementTexturedButton optionsVigoria = new ElementTexturedButton(new ActionOpenInterface(new GuiSettings()), Resource.BUTTON_ESCAPE_VIGORIA_OPTIONS, 12, this.getSplitHeight() + 55, 156, 90);
        optionsVigoria.setHoverResource(Resource.BUTTON_ESCAPE_VIGORIA_OPTIONS_HOVER);
        this.addElement(optionsVigoria);
    }

    @Override
    public void updateInterface() {}

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Resource.BACKGROUND_ESCAPE, 0, 0, 460, this.height);
    }
}