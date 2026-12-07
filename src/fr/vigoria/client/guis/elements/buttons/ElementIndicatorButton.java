package fr.vigoria.client.guis.elements.buttons;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.utils.Colors;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 18/11/2022
 */
public class ElementIndicatorButton extends ElementButton {

    public static final ItemStack HOW_TO_EXP_ITEM = new ItemStack(Items.nether_star);

    private final ElementItem stand;

    public ElementIndicatorButton(int posX, int posY, int width, int height, Colors color) {
        super(null, "", posX, posY, width, height, color);
        this.stand = new ElementItem(HOW_TO_EXP_ITEM, posX + 2, posY + 2);
        this.stand.setHoveredInformations(false);
    }

    public void modifiers() {
        if(this.stand != null) {
            this.stand.display();
        }
    }
}
