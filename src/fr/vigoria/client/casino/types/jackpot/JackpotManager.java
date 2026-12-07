package fr.vigoria.client.casino.types.jackpot;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 09/09/2023
 */
public class JackpotManager {

    private static @Getter JackpotManager instance;

    public JackpotManager() {
        instance = this;
    }

    public void sendUpdateBetPacket(double newBet) {
        JackpotPacket packet = new JackpotPacket(newBet);
        PacketUtils.sendPacket(packet);
    }
}
