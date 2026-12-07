package fr.vigoria.client.sickles;

import java.util.List;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

@Getter
public class SickleManager {

	private static @Getter SickleManager instance;
	private List<Sickle> sickles;
	
	public SickleManager() {
		instance = this;
	}
	
	public void updateInformations(List<Sickle> sickles) {
		this.sickles = sickles;
	}
	
	public void sendUnlockPacket(Sickle sickles) {
		SicklePacket packet = new SicklePacket(sickles.getType());
		PacketUtils.sendPacket(packet);
	}
}
