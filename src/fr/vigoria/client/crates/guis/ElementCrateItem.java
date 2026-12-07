package fr.vigoria.client.crates.guis;

import fr.vigoria.client.crates.CrateItem;
import fr.vigoria.client.guis.elements.Element;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.utils.Utils;

/**
 * @Author DreaMzy
 * @create 08/03/2024
 */
public class ElementCrateItem extends Element {

    private final CrateItem item;
    private final ElementItem stand;

    public ElementCrateItem(CrateItem item, int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
        this.item = item;
        this.stand = new ElementItem(item.getItem(), posX, posY);
        this.stand.setHoveredInformations(false);
    }

    @Override
    public void display() {
        int color = this.item.getRarity().getColorCode().getRGB();
        Utils.displayGradientColor(this.getPosX(), this.getPosY() - 3, this.getPosX() + this.getWidth(), this.getPosY() + this.getHeight(), color, color);
        if(this.stand != null) {
            this.stand.setPosX(this.getPosX() + 2);
            this.stand.display();
        }
    }
}
