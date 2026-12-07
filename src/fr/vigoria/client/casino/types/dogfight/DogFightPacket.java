package fr.vigoria.client.casino.types.dogfight;

import fr.vigoria.client.casino.types.dogfight.guis.GuiDogFight;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

/**
 * @Author DreaMzy
 * @create 06/09/2023
 */
public class DogFightPacket extends Packet {

    private DogFightPacketAction action;
    private double firstDogMoney, secondDogMoney;

    public DogFightPacket() {}

    public DogFightPacket(DogFightPacketAction action) {
        this.action = action;
    }

    public DogFightPacket(double firstDogMoney, double secondDogMoney) {
        this(DogFightPacketAction.UPDATE_BET);
        this.firstDogMoney = firstDogMoney;
        this.secondDogMoney = secondDogMoney;
    }

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        DogFightPacketAction action = PacketUtils.readSafeEnum(DogFightPacketAction.class, reader);
        if(action == DogFightPacketAction.OPEN) {
            double betLimit = reader.readDouble();
            double money = reader.readDouble();
            double firstDogMoney = reader.readDouble();
            double secondDogMoney = reader.readDouble();
            boolean launched = reader.readBoolean();
            DogFightBet bet = new DogFightBet(betLimit, money, firstDogMoney, secondDogMoney, launched);
            Utils.displayScreen(new GuiDogFight(bet));
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        PacketUtils.writeSafeEnum(this.action, writer);
        if(this.action == DogFightPacketAction.UPDATE_BET) {
            writer.writeDouble(this.firstDogMoney);
            writer.writeDouble(this.secondDogMoney);
        }
    }

    @Override
    public void processPacket(INetHandler listener) {}
}
