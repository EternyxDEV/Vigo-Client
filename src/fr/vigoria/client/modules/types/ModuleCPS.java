package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import org.lwjgl.input.Mouse;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/** Displays the number of left mouse clicks during the last second. */
public class ModuleCPS extends Module {

    private final Deque<Long> clicks = new ArrayDeque<Long>();
    private boolean wasLeftMouseDown;

    public ModuleCPS(int posX, int posY) {
        super("CPS", posX, posY, 35, 10);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableCPS();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        long now = System.currentTimeMillis();
        boolean inGame = Utils.minecraft.thePlayer != null
                && Utils.minecraft.theWorld != null
                && Utils.minecraft.currentScreen == null;
        boolean leftMouseDown = inGame && Mouse.isButtonDown(0);

        // Count the press edge, so holding the mouse button does not inflate CPS.
        if (leftMouseDown && !this.wasLeftMouseDown) {
            this.clicks.addLast(now);
        }
        this.wasLeftMouseDown = leftMouseDown;

        while (!this.clicks.isEmpty() && now - this.clicks.peekFirst() >= 1000L) {
            this.clicks.removeFirst();
        }

        String text = "&7CPS: &e" + (edit ? 4 : this.clicks.size());
        this.setWidth(Utils.getStringWidth(text.replace('&', '\u00a7')));
        Utils.displayString(text, this.getPosX(), this.getPosY());
    }

    @Override
    public void save() {
        this.getConfig().setCpsPosX(this.getPosX());
        this.getConfig().setCpsPosY(this.getPosY());
    }

    @Override
    public boolean canMove() {
        return true;
    }
}
