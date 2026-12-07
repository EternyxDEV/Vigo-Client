package fr.vigoria.client.profiles;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter
public class ProfileManager {

	private static @Getter ProfileManager instance;
	private @Setter Profile profile;
	
	public ProfileManager() {
		instance = this;
		this.profile = new Profile();
	}
	
	public void sendUpdatePacket() {
		ProfilePacket packet = new ProfilePacket(ProfilePacketAction.UPDATE);
		PacketUtils.sendPacket(packet);	
	}
}
