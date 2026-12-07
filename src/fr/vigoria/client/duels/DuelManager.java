package fr.vigoria.client.duels;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 17/08/2022
 */
public class DuelManager {

    private static @Getter DuelManager instance;

    public DuelManager() {
        instance = this;
    }

    public void sendChallengeDuelPacket(DuelMatch match) {
        DuelPacket packet = new DuelPacket(DuelPacketAction.CHALLENGE_DUEL, match);
        PacketUtils.sendPacket(packet);
    }

    public void sendAcceptDuelPacket(DuelMatch match) {
        DuelPacket packet = new DuelPacket(DuelPacketAction.ACCEPT_DUEL, match);
        PacketUtils.sendPacket(packet);
    }

    public void sendCancelDuelPacket(DuelMatch match) {
        DuelPacket packet = new DuelPacket(DuelPacketAction.CANCEL_DUEL, match);
        PacketUtils.sendPacket(packet);
    }
}
