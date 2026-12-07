package fr.vigoria.client.modules.types;

import java.util.concurrent.TimeUnit;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.utils.Utils;
import net.minecraft.util.EnumChatFormatting;

public class ModuleViewBox extends Module {

    private final ProfileManager profileManager = ProfileManager.getInstance();
    private long nextPacketRequestMillis;
    private String value = "";
    private String commands = " objets à récupérer: §6/mailbox";

    public ModuleViewBox(int posX, int posY) {
        super("box", posX, posY, 15, 10);
        this.value = value;
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableViewBox();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        this.requestUpdate();
        int recompense = this.profileManager.getProfile().getMailboxItems();
        if (recompense < 1) {
            this.setWidth(0);
            return;
        }
        String displayValue = this.value + "&6" + recompense + "&e"+ this.commands;
        this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(displayValue)));
        Utils.displayString(displayValue, this.getPosX(), this.getPosY());
    }

    private void requestUpdate() {
        boolean update = (this.nextPacketRequestMillis - System.currentTimeMillis()) <= 0L;
        if (update) {
            this.nextPacketRequestMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(15);
            this.profileManager.sendUpdatePacket();
        }
    }

    @Override
    public void save() {
        this.getConfig().setViewBoxPosX(this.getPosX());
        this.getConfig().setViewBoxPosY(this.getPosY());
    }

    @Override
    public boolean canMove() {
        return true;
    }
}
