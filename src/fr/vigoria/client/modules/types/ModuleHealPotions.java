package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

import java.util.List;

/** Counts Instant Health II potions in the player's inventory. */
public class ModuleHealPotions extends Module {

    public ModuleHealPotions(int posX, int posY) {
        super("Potions Heal II", posX, posY, 64, 10);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableHealPotionsHud();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        int count = edit ? 3 : this.countHealTwoPotions();
        String text = ":heal: &7Potions: &e" + count;
        this.setWidth(Utils.getStringWidth(text.replace('&', '\u00a7')));
        Utils.displayString(text, this.getPosX(), this.getPosY());
    }

    private int countHealTwoPotions() {
        if (Utils.minecraft.thePlayer == null) {
            return 0;
        }

        int total = 0;
        for (ItemStack stack : Utils.minecraft.thePlayer.inventory.mainInventory) {
            if (stack == null || !(stack.getItem() instanceof ItemPotion)) {
                continue;
            }

            List<?> effects = ((ItemPotion) stack.getItem()).getEffects(stack);
            if (effects == null) {
                continue;
            }

            boolean isHealTwo = false;
            for (Object effectObject : effects) {
                if (effectObject instanceof PotionEffect) {
                    PotionEffect effect = (PotionEffect) effectObject;
                    if (effect.getPotionID() == Potion.heal.id && effect.getAmplifier() == 1) {
                        isHealTwo = true;
                        break;
                    }
                }
            }

            if (isHealTwo) {
                total += stack.stackSize;
            }
        }
        return total;
    }

    @Override
    public void save() {
        this.getConfig().setHealPotionsPosX(this.getPosX());
        this.getConfig().setHealPotionsPosY(this.getPosY());
    }

    @Override
    public boolean canMove() {
        return true;
    }
}
