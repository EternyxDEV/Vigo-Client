package fr.vigoria.client.casino.types.jackpot;

import fr.vigoria.client.casino.types.jackpot.guis.GuiJackpot;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

/**
 * @Author DreaMzy
 * @create 08/09/2023
 */
public class JackpotPacket extends Packet {

    private JackpotPacketAction action;
    private double newBet;

    public JackpotPacket() {}

    public JackpotPacket(JackpotPacketAction action) {
        this.action = action;
    }

    public JackpotPacket(double newBet) {
        this(JackpotPacketAction.UPDATE_BET);
        this.newBet = newBet;
    }


    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        this.action = PacketUtils.readSafeEnum(JackpotPacketAction.class, reader);
        if(this.action == JackpotPacketAction.OPEN) {
            double totalBet = reader.readDouble();
            double betLimit = reader.readDouble();
            double money = reader.readDouble();
            double currentBet = reader.readDouble();
            boolean launched = reader.readBoolean();
            JackpotBet bet = new JackpotBet(totalBet, betLimit, money, currentBet, launched);
            Utils.displayScreen(new GuiJackpot(bet));
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        PacketUtils.writeSafeEnum(this.action, writer);
        if(this.action == JackpotPacketAction.UPDATE_BET) {
            writer.writeDouble(this.newBet);
        }
    }

    @Override
    public void processPacket(INetHandler listener) {}
}
