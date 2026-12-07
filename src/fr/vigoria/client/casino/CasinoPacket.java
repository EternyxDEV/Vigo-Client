package fr.vigoria.client.casino;

import com.google.common.collect.Lists;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

/**
 * @Author DreaMzy
 * @create 03/09/2023
 */
public class CasinoPacket extends Packet {

    public CasinoPacket() {}

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        CasinoPacketAction action = PacketUtils.readSafeEnum(CasinoPacketAction.class, reader);
        if(action == CasinoPacketAction.OPEN) {
            List<CasinoGame> casinoGames = Lists.newArrayList();
            int casinoGamesCount = reader.readInt();
            for(int count = 0; count < casinoGamesCount; count++) {
                CasinoGameType casinoGameType = PacketUtils.readSafeEnum(CasinoGameType.class, reader);
                String displayName = PacketUtils.readString(reader);
                casinoGames.add(new CasinoGame(casinoGameType, displayName));
            }
            Utils.displayScreen(new GuiCasino(casinoGames));
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {}

    @Override
    public void processPacket(INetHandler listener) {}
}
