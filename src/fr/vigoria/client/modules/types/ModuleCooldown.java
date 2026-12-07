package fr.vigoria.client.modules.types;

import fr.vigoria.client.cooldowns.Cooldown;
import fr.vigoria.client.cooldowns.CooldownManager;
import fr.vigoria.client.cooldowns.CooldownType;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;

import java.util.Arrays;
import java.util.List;

import com.google.common.collect.Lists;

public class ModuleCooldown extends Module {

    private static final Integer SPACING = 18;

    public ModuleCooldown(int posX, int posY) {
        super("Cooldown", posX, posY, 0, 24);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableCooldowns();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        List<Cooldown> cooldowns = edit ? this.getFakeCooldowns() : CooldownManager.getInstance().getCooldowns();
        //On corrige la taille des elements
        int newWidth = cooldowns.size() * SPACING;
        this.setWidth(newWidth);

        //On affiche les cooldowns
        for(int count = 0; count < cooldowns.size(); count++) {
            Cooldown cooldown = cooldowns.get(count);
            CooldownType type = cooldown.getType();
            int widthModifier = this.getPosX() + (count * SPACING);
            ElementItem item = new ElementItem(type.getIcon(), widthModifier, this.getPosY());
            item.setHoveredInformations(false);
            item.display();

            String timeFormat = cooldown.getFormat();
            ElementText time = new ElementText(timeFormat,  widthModifier + 8 - (Utils.getStringWidth(timeFormat) / 4), this.getPosY() + 18);
            time.setSize(TextSize.EXTRA_SMALL);
            time.display();
        }
    }
    
    private List<Cooldown> getFakeCooldowns() {
        List<Cooldown> fakes = Lists.newArrayList();
        Arrays.stream(CooldownType.values()).forEach(type -> fakes.add(new Cooldown(type, "", -1L)));
        return fakes;
    }

    @Override
    public void save() {
        this.getConfig().setCooldownPosX(this.getPosX());
        this.getConfig().setCooldownPosY(this.getPosY());
    }
    
    @Override
    public boolean canMove() {
    	return true;
    }
    
}
