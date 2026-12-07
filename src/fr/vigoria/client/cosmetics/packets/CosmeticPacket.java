package fr.vigoria.client.cosmetics.packets;

import java.io.IOException;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import fr.vigoria.client.cosmetics.gui.GuiCosmetics;
import fr.vigoria.client.cosmetics.profile.CosmeticProfile;
import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class CosmeticPacket extends Packet {

	private CosmeticProfile profile;
	private CosmeticPacketAction action;
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		this.action = CosmeticPacketAction.getCosmeticAction(reader.readInt());
		
		if(this.action == CosmeticPacketAction.SEND) {
			String playerName = PacketUtils.readString(reader);
			
			this.profile = new CosmeticProfile(playerName);
			
			this.profile.setHead(CosmeticType.getCosmeticByName(PacketUtils.readString(reader)));
			this.profile.setWings(CosmeticType.getCosmeticByName(PacketUtils.readString(reader)));
			String packetEmote = PacketUtils.readString(reader); // USELESS

			int size = reader.readInt();

			for(int i = 0; i < size; i++) {
				this.profile.getCosmetics().add(CosmeticType.getCosmeticByName(PacketUtils.readString(reader)));
			}
		}
	}

	@Override
	public void writePacketData(PacketBuffer reader) throws IOException {
	}

	@Override
	public void processPacket(INetHandler handler) {
		final CosmeticPacketAction packetAction = this.action;
		final CosmeticProfile packetProfile = this.profile;
		Minecraft.getMinecraft().func_152344_a(() -> {
			if (packetAction == CosmeticPacketAction.SEND && packetProfile != null) {
				fr.vigoria.client.cosmetics.profile.CosmeticsManager manager = Vigoria.getInstance().getCosmeticsManager();
				CosmeticProfile previous = manager.getProfileByName(packetProfile.getName());
				if (previous != null) manager.getProfiles().remove(previous);
				manager.getProfiles().add(packetProfile);
			} else if (packetAction == CosmeticPacketAction.RESET) {
				Vigoria.getInstance().getCosmeticsManager().getProfiles().clear();
			} else if (packetAction == CosmeticPacketAction.OPEN_GUI) {
				Minecraft.getMinecraft().displayGuiScreen(new GuiCosmetics(1));
			}
		});
	}	
}
