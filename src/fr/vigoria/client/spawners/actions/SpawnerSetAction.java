package fr.vigoria.client.spawners.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.spawners.Spawner;
import fr.vigoria.client.spawners.packets.SpawnerPacket;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;

public class SpawnerSetAction implements Action {
	
	private final Spawner spawner;
	
	public SpawnerSetAction(Spawner spawner) {
		this.spawner = spawner;
	}
	
	@Override
	public void execute() {
		SpawnerPacket packet = new SpawnerPacket(spawner);
		PacketUtils.sendPacket(packet);
		Utils.closeCurrentScreen();
	}

}
