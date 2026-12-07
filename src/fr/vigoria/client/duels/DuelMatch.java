package fr.vigoria.client.duels;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 18/08/2022
 */
@AllArgsConstructor @Getter
public class DuelMatch {
    private String uniqueId, opponentName;
    private ItemStack[] contents, armors;

    public boolean isOwner() {
        return Minecraft.getMinecraft().thePlayer.getCommandSenderName().equalsIgnoreCase(this.opponentName);
    }
}
