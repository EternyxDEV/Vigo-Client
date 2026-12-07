package fr.vigoria.client.randomteleports;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;

public class ActionRandomTeleport implements Action {
	
	@Override
	public void execute() {
		Utils.closeCurrentScreen();
		
		RandomTeleportPacket packet = new RandomTeleportPacket(RandomTeleportPacketAction.PROCESS);
		PacketUtils.sendPacket(packet);
	}

}
