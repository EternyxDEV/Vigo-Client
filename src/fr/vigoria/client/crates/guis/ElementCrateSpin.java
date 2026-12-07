package fr.vigoria.client.crates.guis;

import com.google.common.collect.Lists;
import fr.vigoria.client.crates.CrateItem;
import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import java.util.List;

@Getter
public class ElementCrateSpin extends Element {

    private float currentSpinSpeed;
    private int currentX;
    private boolean spinFinished;
    private final ItemStack result;
    private final List<ElementCrateItem> elements;

    public ElementCrateSpin(int posX, int posY, int width, int height, List<CrateItem> items, ItemStack result, float initialSpeed) {
        super(posX, posY, width, height);
        this.currentSpinSpeed = initialSpeed;
        this.result = result;
        this.elements = Lists.newArrayList();
        items.forEach(item -> this.elements.add(new ElementCrateItem(item, 0, this.getPosY() + 37, 20, 18)));
    }

    public void updateSpin() {
        if (this.currentSpinSpeed > 1.0F) {
            this.currentX = ((int) (this.currentX + this.currentSpinSpeed));
            this.currentSpinSpeed -= this.currentSpinSpeed / 40.0F;
        } else {
            this.spinFinished = true;
        }
    }

    @Override
    public void display() {
        GL11.glPushMatrix();
        GL11.glEnable(3089);
        ScaledResolution resolution = new ScaledResolution(Utils.minecraft, Utils.minecraft.displayWidth, Utils.minecraft.displayHeight);
        int scaleFactor = resolution.getScaleFactor();
        int clipHeight = 28;
        int clipY = (resolution.getScaledHeight() - this.getPosY() - 59) * scaleFactor;
        GL11.glScissor((this.getPosX() + 15) * scaleFactor, clipY, (this.getWidth() - 6) * scaleFactor, clipHeight * scaleFactor);
        int localX = -this.currentX;
        for(ElementCrateItem element : this.elements) {
            element.setPosX(this.getPosX() + 14 + localX);
            element.display();
            localX += element.getWidth();
        }
        GL11.glDisable(3089);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        Utils.displayIcon(Resource.CRATE_REWARD, this.getPosX() + 140, this.getPosY() + 31, 36, 28);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glPopMatrix();
    }
}
