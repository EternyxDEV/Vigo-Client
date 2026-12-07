package net.minecraft.util;

import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.settings.GameSettings;

public class MovementInputFromOptions extends MovementInput
{
    private GameSettings gameSettings;
    
    private Minecraft minecraft = Minecraft.getMinecraft();
    private Config config = ConfigManager.getInstance().getConfig();
    public boolean sneakToggle = false;
    public boolean hasToggledSneak = false;
   

    public MovementInputFromOptions(GameSettings p_i1237_1_)
    {
        this.gameSettings = p_i1237_1_;
    }

    public void updatePlayerMoveState()
    {
        this.moveStrafe = 0.0F;
        this.moveForward = 0.0F;

        if (this.gameSettings.keyBindForward.getIsKeyPressed())
        {
            ++this.moveForward;
        }

        if (this.gameSettings.keyBindBack.getIsKeyPressed())
        {
            --this.moveForward;
        }

        if (this.gameSettings.keyBindLeft.getIsKeyPressed())
        {
            ++this.moveStrafe;
        }

        if (this.gameSettings.keyBindRight.getIsKeyPressed())
        {
            --this.moveStrafe;
        }

        this.jump = this.gameSettings.keyBindJump.getIsKeyPressed();
        this.sneak = this.gameSettings.keyBindSneak.getIsKeyPressed();
        
        if(config.isEnableToggleSneak()) {
        	this.sneak = true;
        }
        
        if (this.sneak)
        {
            this.moveStrafe = (float)((double)this.moveStrafe * 0.3D);
            this.moveForward = (float)((double)this.moveForward * 0.3D);
        }
        
        EntityClientPlayerMP player = this.minecraft.thePlayer;
        if(config.isEnableToggleSprint()) {
        		player.setSprinting(true);
        }
    }
}
