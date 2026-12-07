package net.minecraft.enchantment;

import fr.vigoria.client.items.tools.ItemSerpe;
import net.minecraft.item.*;

public enum EnumEnchantmentType
{
    all,
    armor,
    armor_feet,
    armor_legs,
    armor_torso,
    armor_head,
    weapon,
    digger,
    fishing_rod,
    breakable,
    bow,

    //Vigoria
    sword_and_pickaxe,
    custom_axe,
    serpe,
    //-------------------------------------

    ;

    private static final String __OBFID = "CL_00000106";

    /**
     * Return true if the item passed can be enchanted by a enchantment of this type.
     */
    public boolean canEnchantItem(Item p_77557_1_)
    {

        //Vigoria
        if(this == sword_and_pickaxe) {
            return p_77557_1_ instanceof ItemSword || p_77557_1_ instanceof ItemPickaxe;
        } else if(this == custom_axe) {
            return p_77557_1_ instanceof ItemAxe;
        } else if(this == serpe) {
            return p_77557_1_ instanceof ItemSerpe;
        }
        //------------------------------------------------------

        if (this == all)
        {
            return true;
        }
        else if (this == breakable && p_77557_1_.isDamageable())
        {
            return true;
        }
        else if (p_77557_1_ instanceof ItemArmor)
        {
            if (this == armor)
            {
                return true;
            }
            else
            {
                ItemArmor var2 = (ItemArmor)p_77557_1_;
                return var2.armorType == 0 ? this == armor_head : (var2.armorType == 2 ? this == armor_legs : (var2.armorType == 1 ? this == armor_torso : (var2.armorType == 3 ? this == armor_feet : false)));
            }
        }
        else
        {
            return p_77557_1_ instanceof ItemSword ? this == weapon : (p_77557_1_ instanceof ItemTool ? this == digger : (p_77557_1_ instanceof ItemBow ? this == bow : (p_77557_1_ instanceof ItemFishingRod ? this == fishing_rod : false)));
        }
    }
}
