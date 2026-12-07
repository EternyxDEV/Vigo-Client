package fr.vigoria.client.entities.pirate.boss;

import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.world.World;

public class EntityPirateBoss extends EntityAmbientCreature {
	   
    public EntityPirateBoss(World par1World) {
        super(par1World);
        this.setSize(2.5F, 4.0F);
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

