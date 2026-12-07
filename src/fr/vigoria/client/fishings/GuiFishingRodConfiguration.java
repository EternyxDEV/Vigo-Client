package fr.vigoria.client.fishings;

import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 01/09/2022
 */
public class GuiFishingRodConfiguration extends GuiContainer {

    public GuiFishingRodConfiguration(InventoryPlayer inventoryPlayer) {
        super(new ContainerFishingRodConfiguration(inventoryPlayer));
    }

    @Override
    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        int var4 = (this.width - this.field_146999_f) / 2;
        int var5 = (this.height - this.field_147000_g) / 2;
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_FISHING_ROD_CONFIGURATION, var4, var5 + 61, 176, 106);

        String informationsValue = "&eVous pouvez améliorer cette &fcanne à pêche &een placant dans le &61er slot &eun &avers de terre &eet un &ahameçon &edans le &62eme slot&f&e!";
        List<String> lines = Utils.truncateText(informationsValue, 55);
        for(int count = 0; count < lines.size(); count++) {
            String line = "&e" + lines.get(count);
            int heightModifier = this.getSplitHeight() - 70 + (count * 10);
            Utils.displayString(line, this.getSplitWidth() + 3 - (Utils.getStringWidth(line) / 2), heightModifier);
        }
    }
}
