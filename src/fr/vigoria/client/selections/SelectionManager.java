package fr.vigoria.client.selections;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

/**
 * @author DreaMzy
 * @create 15/05/2024
 */
public class SelectionManager {

    private static @Getter SelectionManager instance;

    public SelectionManager() {
        instance = this;
    }

    /**
     * Permet de choisir un serveur
     */
    public void selectServer(String server) {
        SelectionPacket packet = new SelectionPacket(SelectionPacketAction.CONNECT, server);
        PacketUtils.sendPacket(packet);
    }
}
