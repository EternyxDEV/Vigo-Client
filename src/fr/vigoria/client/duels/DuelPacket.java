package fr.vigoria.client.duels;

import com.google.common.collect.Lists;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

/**
 * @Author DreaMzy
 * @create 17/08/2022
 */
public class DuelPacket extends Packet {

    private DuelPacketAction action;
    private DuelMatch match;

    public DuelPacket() {}

    public DuelPacket(DuelPacketAction action, DuelMatch match) {
        this.action = action;
        this.match = match;
    }

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        DuelPacketAction action = PacketUtils.readSafeEnum(DuelPacketAction.class, reader);
        if(action == DuelPacketAction.OPEN_DUELS) {
            int matchsCount = reader.readInt();
            List<DuelMatch> matchs = Lists.newArrayList();
            for(int count = 0; count < matchsCount; count++) {
                DuelMatch match = this.readDuelMatch(reader);
                matchs.add(match);
            }
            Utils.displayScreen(new GuiDuels(matchs));
        } else if(action == DuelPacketAction.SHOW_DUEL) {
            DuelMatch match = this.readDuelMatch(reader);
            Utils.displayScreen(new GuiShowDuel(match));
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        PacketUtils.writeSafeEnum(this.action, writer);
        if(
                this.action == DuelPacketAction.CHALLENGE_DUEL ||
                this.action == DuelPacketAction.ACCEPT_DUEL ||
                this.action == DuelPacketAction.CANCEL_DUEL
        ) {
            writer.writeStringToBuffer(this.match.getUniqueId());
        }
    }

    private DuelMatch readDuelMatch(PacketBuffer reader) throws IOException {
        String uniqueId = PacketUtils.readString(reader);
        String opponentName = PacketUtils.readString(reader);
        int contentsCount = reader.readInt();
        ItemStack[] contents = new ItemStack[contentsCount];
        for(int count = 0; count < contentsCount; count++) {
            boolean isNull = reader.readBoolean();
            if(!isNull) {
                ItemStack item = reader.readItemStackFromBuffer();
                contents[count] = item;
            }
        }
        int armorsCount = reader.readInt();
        ItemStack[] armors = new ItemStack[armorsCount];
        for(int count = 0; count < armorsCount; count++) {
            boolean isNull = reader.readBoolean();
            if(!isNull) {
                ItemStack item = reader.readItemStackFromBuffer();
                armors[count] = item;
            }
        }
        return new DuelMatch(uniqueId, opponentName, contents, armors);
    }

    @Override
    public void processPacket(INetHandler p_148833_1_) {}
}
