package fr.vigoria.client.casino.types.coinflip;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import fr.vigoria.client.casino.types.coinflip.guis.GuiCoinFlip;
import fr.vigoria.client.casino.types.coinflip.guis.GuiCoinFlipMatchs;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @Author DreaMzy
 * @create 04/09/2023
 */
public class CoinFlipPacket extends Packet {

    private CoinFlipPacketAction action;
    private CoinFlipBet bet;

    public CoinFlipPacket() {}

    public CoinFlipPacket(CoinFlipPacketAction action) {
        this.action = action;
    }

    public CoinFlipPacket(CoinFlipBet bet) {
        this(CoinFlipPacketAction.SELECT_MATCH);
        this.bet = bet;
    }

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        CoinFlipPacketAction action = PacketUtils.readSafeEnum(CoinFlipPacketAction.class, reader);
        if(action == CoinFlipPacketAction.OPEN) {
            List<CoinFlipBet> bets = Lists.newArrayList();
            int betsCount = reader.readInt();
            for(int count = 0; count < betsCount; count++) {
                String uniqueId = PacketUtils.readString(reader);
                String creator = PacketUtils.readString(reader);
                CoinFlipFace face = PacketUtils.readSafeEnum(CoinFlipFace.class, reader);
                double money = reader.readDouble();
                bets.add(new CoinFlipBet(uniqueId, creator, face, money));
            }
            Utils.displayScreen(new GuiCoinFlipMatchs(bets));
        } else if(action == CoinFlipPacketAction.UPDATE_MATCH) {
            Map<CoinFlipFace, String> participants = Maps.newHashMap();
            int participantsCount = reader.readInt();
            for(int count = 0; count < participantsCount; count++) {
                CoinFlipFace face = PacketUtils.readSafeEnum(CoinFlipFace.class, reader);
                String name = PacketUtils.readString(reader);
                participants.put(face, name);
            }
            double money = reader.readDouble();
            CoinFlipFace lastFace = PacketUtils.readSafeEnum(CoinFlipFace.class, reader);
            if(Utils.minecraft.currentScreen instanceof GuiCoinFlip) {
                GuiCoinFlip gui = (GuiCoinFlip) Utils.minecraft.currentScreen;
                gui.getMatch().setLastFace(lastFace);
            } else {
                CoinFlipMatch match = new CoinFlipMatch(participants, money, lastFace);
                Utils.displayScreen(new GuiCoinFlip(match));
            }
        } else if(action == CoinFlipPacketAction.CANCEL_MATCH) {
            if(Utils.minecraft.currentScreen == null) {
                return;
            }
            if(!(Utils.minecraft.currentScreen instanceof GuiCoinFlip)) {
                return;
            }
            Utils.closeCurrentScreen();
        } else if(action == CoinFlipPacketAction.CANCEL_ANIMATION) {
            if(Utils.minecraft.currentScreen == null) {
                return;
            }
            if(!(Utils.minecraft.currentScreen instanceof GuiCoinFlip)) {
                return;
            }
            GuiCoinFlip gui = (GuiCoinFlip) Utils.minecraft.currentScreen;
            gui.cancelAnimation();
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        PacketUtils.writeSafeEnum(this.action, writer);
        if(this.action == CoinFlipPacketAction.SELECT_MATCH) {
            writer.writeStringToBuffer(this.bet.getUniqueId());
        }
    }

    @Override
    public void processPacket(INetHandler listener) {}
}
