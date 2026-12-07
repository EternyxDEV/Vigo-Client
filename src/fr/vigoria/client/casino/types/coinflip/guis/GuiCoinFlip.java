package fr.vigoria.client.casino.types.coinflip.guis;

import fr.vigoria.client.casino.types.coinflip.CoinFlipFace;
import fr.vigoria.client.casino.types.coinflip.CoinFlipMatch;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import org.lwjgl.opengl.GL11;

/**
 * @Author DreaMzy
 * @create 05/09/2023
 */
@Getter
public class GuiCoinFlip extends IGuiScreen implements Unsized {

    private final CoinFlipMatch match;
    private float rotationAngle;
    private boolean animation;

    public GuiCoinFlip(CoinFlipMatch match) {
        this.match = match;
        this.rotationAngle = 0.0F;
        this.animation = true;
    }

    @Override
    public void initInterface() {
        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);
    }

    public void cancelAnimation() {
        this.rotationAngle = 0.0F;
        this.animation = false;
    }

    @Override
    public void updateInterface() {}

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Resource.BACKGROUND_COINFLIP, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);

        int pivotX = this.getSplitWidth();
        int pivotY = this.getSplitHeight();
        GL11.glPushMatrix();
        GL11.glTranslatef(pivotX, pivotY, 0);
        GL11.glRotatef(rotationAngle, 0, 1, 0);
        GL11.glTranslatef(-pivotX, -pivotY, 0);
        Utils.displayIcon(this.match.getLastFace().getResource(), pivotX - 25, pivotY - 35, 50, 50);
        GL11.glPopMatrix();

        if(this.animation) {
            this.rotationAngle += 0.8f;
            if (this.rotationAngle >= 360.0f) {
                this.rotationAngle -= 360.0f;
            }
        }

        String firstOpponentPlayValue = "&e" + this.match.getParticipants().get(CoinFlipFace.HEAD);
        Utils.displayString(firstOpponentPlayValue, this.getSplitWidth() - 42 - (Utils.getStringWidth(firstOpponentPlayValue) / 2), this.getSplitHeight() + 56);
        String secondOpponentPlayValue = "&e" + this.match.getParticipants().get(CoinFlipFace.TAIL);
        Utils.displayString(secondOpponentPlayValue, this.getSplitWidth() + 55 - (Utils.getStringWidth(secondOpponentPlayValue) / 2), this.getSplitHeight() + 56);

        String lastPlayValue = "&fFace &7: &6&l" + this.match.getLastFace().getDisplayName();
        Utils.displayString(lastPlayValue, this.getSplitWidth() + 5 - (Utils.getStringWidth(lastPlayValue) / 2), this.getSplitHeight() + 112);
    }
}
