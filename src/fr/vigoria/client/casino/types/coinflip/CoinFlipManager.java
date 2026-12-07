package fr.vigoria.client.casino.types.coinflip;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class CoinFlipManager {

    private static @Getter CoinFlipManager instance;

    public CoinFlipManager() {
        instance = this;
    }

    public void sendDeleteBetPacket() {
        CoinFlipPacket packet = new CoinFlipPacket(CoinFlipPacketAction.DELETE_BET);
        PacketUtils.sendPacket(packet);
    }

    public void sendSelectMatchPacket(CoinFlipBet bet) {
        CoinFlipPacket packet = new CoinFlipPacket(bet);
        PacketUtils.sendPacket(packet);
    }
}
