package fr.vigoria.client.entities.merchant;

import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.world.World;

public class EntityMerchant extends EntityAmbientCreature {
	   
    public EntityMerchant(World par1World) {
        super(par1World);
        this.setSize(0.8F, 2.4F);
    }

    protected void entityInit() {
        super.entityInit();
    }

    public boolean canPickUpLoot() {
        return false;
    }

    protected boolean isMovementCeased() {
        return false;
    }
 
    public boolean isAIEnabled() {
        return false;
    }
    
    protected boolean func_146066_aG() {
        return false;
    }
}

