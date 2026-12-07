package fr.vigoria.client.cosmetics.emoticons.packet;

import java.io.IOException;

import fr.vigoria.client.battlepass.utils.ClientProfile;
import fr.vigoria.client.cosmetics.emoticons.AnimatedEntity;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emotes;
import fr.vigoria.client.cosmetics.packets.CosmeticPacketAction;
import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class EmotePacket extends Packet {

	private CosmeticPacketAction action;
	private String playerName;
	private String emoteName;

	public EmotePacket() {}

	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		this.action = CosmeticPacketAction.getCosmeticAction(reader.readInt());
		this.playerName = PacketUtils.readString(reader);
		this.emoteName = PacketUtils.readString(reader);
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler handler) {
		final CosmeticPacketAction packetAction = this.action;
		final String packetPlayer = this.playerName;
		final String packetEmote = this.emoteName;
		Minecraft.getMinecraft().func_152344_a(() -> {
			Minecraft mc = Minecraft.getMinecraft();
			if (mc.theWorld == null || mc.thePlayer == null || packetPlayer == null || packetEmote == null) return;
			if (packetAction == CosmeticPacketAction.START_EMOTE) {
				Emote emote = Emotes.get(packetEmote.toLowerCase(java.util.Locale.ROOT));
				EntityPlayer player = mc.theWorld.getPlayerEntityByName(packetPlayer);
				if (emote == null || player == null) return;
				if (ClientProfile.getInstance().getEntity(packetPlayer) != null) ClientProfile.getInstance().removeEntity(packetPlayer);
				AnimatedEntity entity = new AnimatedEntity(player.getCommandSenderName(), emote);
				entity.setEmote(emote, player);
				ClientProfile.getInstance().getEmoticonsPlayers().add(entity);
				if (entity.getPlayerName().equals(mc.thePlayer.getCommandSenderName())) mc.gameSettings.thirdPersonView = 2;
			} else if (packetAction == CosmeticPacketAction.STOP_EMOTE) {
				AnimatedEntity entity = ClientProfile.getInstance().getEntity(packetPlayer);
				if (entity != null && entity.getEmoticon().name.equalsIgnoreCase(packetEmote)) {
					ClientProfile.getInstance().removeEntity(packetPlayer);
					if (entity.getPlayerName().equals(mc.thePlayer.getCommandSenderName())) mc.gameSettings.thirdPersonView = 0;
				}
			}
		});
	}
}
