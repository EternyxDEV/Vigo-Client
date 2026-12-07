package fr.vigoria.client.casino.types.coinflip;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.Minecraft;

/**
 * @Author DreaMzy
 * @create 05/09/2023
 */
@Getter @AllArgsConstructor
public class CoinFlipBet {
    private String uniqueId;
    private String creator;
    private CoinFlipFace face;
    private double money;

    public boolean isOwner() {
        return Minecraft.getMinecraft().thePlayer.getCommandSenderName().equalsIgnoreCase(this.creator);
    }
}
