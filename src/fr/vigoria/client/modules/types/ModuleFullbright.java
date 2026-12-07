package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.Minecraft;

public class ModuleFullbright extends Module {

    private float oldGamma = -1.0F;
    private boolean enabledState = false;

    public ModuleFullbright(int posX, int posY) {
        super("Fullbright", posX, posY, 85, 10);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableFullbright();
    }

    @Override
    public void display(int width, int height, boolean edit) {

        Minecraft mc = Minecraft.getMinecraft();

        // activation une seule fois
        if (!enabledState) {
            oldGamma = mc.gameSettings.gammaSetting;
            mc.gameSettings.gammaSetting = 1000.0F;
            enabledState = true;
        }

        String text = "";

        this.setWidth(Utils.getStringWidth("Fullbright : ON"));
        Utils.displayString(text, this.getPosX(), this.getPosY());
    }

    @Override
    public void save() {
        this.getConfig().setFullbrightPosX(this.getPosX());
        this.getConfig().setFullbrightPosY(this.getPosY());
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public boolean canResize() {
        return false;
    }

    /**
     * IMPORTANT: à appeler quand le module est désactivé
     */
    public void onDisable() {
        Minecraft mc = Minecraft.getMinecraft();

        if (oldGamma != -1.0F) {
            mc.gameSettings.gammaSetting = oldGamma;
        }

        oldGamma = -1.0F;
        enabledState = false;
    }
}