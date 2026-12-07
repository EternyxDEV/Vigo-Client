package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;

public class ModuleFastChat extends Module {

    public ModuleFastChat(int posX, int posY) {
        super("FastChat", posX, posY, 100, 20);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableFastChat();
    }

    @Override
    public void display(int width, int height, boolean edit) {}

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public void save() {
        this.getConfig().setFastChatPosX(this.getPosX());
        this.getConfig().setFastChatPosY(this.getPosY());
    }

}
