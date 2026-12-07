package fr.vigoria.client.relations;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class RelationPacket extends Packet {

	private final RelationManager relationManager = RelationManager.getInstance();
	private RelationPacketAction action;
	private String target;
	
	public RelationPacket() {}
	
	public RelationPacket(String target) {
		this.action = RelationPacketAction.REQUEST;
		this.target = target;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		RelationPacketAction action = PacketUtils.readSafeEnum(RelationPacketAction.class, reader);
		String target = PacketUtils.readString(reader);
		String factionName = PacketUtils.readString(reader);
		String colorTag = "&7";
		if(action == RelationPacketAction.SET) {
			String relationValue = PacketUtils.readString(reader);
			Relation relation = Relation.getRelation(relationValue);
			colorTag = relation.getColor();
		}
		this.relationManager.updateRelation(target, factionName, colorTag);
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		writer.writeStringToBuffer(this.target);
	}

	@Override
	public void processPacket(INetHandler listener) {}

}
