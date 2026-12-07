package fr.vigoria.client.casino.types.dogfight;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class DogFightManager {

    private static @Getter DogFightManager instance;

    public DogFightManager() {
        instance = this;
    }

    public void sendUpdateBetPacket(double firstDogMoney, double secondDogMoney) {
        DogFightPacket packet = new DogFightPacket(firstDogMoney, secondDogMoney);
        PacketUtils.sendPacket(packet);
    }
}
