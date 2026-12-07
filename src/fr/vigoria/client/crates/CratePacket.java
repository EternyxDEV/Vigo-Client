package fr.vigoria.client.crates;

import com.google.common.collect.Lists;
import fr.vigoria.client.crates.guis.GuiCrate;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

/**
 * @Author DreaMzy
 * @create 01/03/2024
 */
public class CratePacket extends Packet {

    private CratePacketAction action;

    public CratePacket() {}

    public CratePacket(CratePacketAction action) {
        this.action = action;
    }

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        CratePacketAction action = PacketUtils.readSafeEnum(CratePacketAction.class, reader);
        if(action == CratePacketAction.OPEN) {
            String crateDisplayName = PacketUtils.readString(reader);
            int index = reader.readInt();
            int itemsCount = reader.readInt();
            List<CrateItem> items = Lists.newArrayList();
            for(int count = 0; count < itemsCount; count++) {
                CrateItem crateItem = CrateItem.readBuffer(reader);
                items.add(crateItem);
            }
            int selectedItemsCount = reader.readInt();
            List<CrateItem> selectedItems = Lists.newArrayList();
            for(int count = 0; count < selectedItemsCount; count++) {
                CrateItem crateItem = CrateItem.readBuffer(reader);
                selectedItems.add(crateItem);
            }
            Utils.displayScreen(new GuiCrate(crateDisplayName, items, selectedItems, index));
        } else if(action == CratePacketAction.CLOSE) {
            Utils.closeCurrentScreen();
        }
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        PacketUtils.writeSafeEnum(this.action, writer);
    }

    @Override
    public void processPacket(INetHandler handler) {}
}
