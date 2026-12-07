package fr.vigoria.client.casino.types.rps;

import java.util.UUID;

import com.mojang.authlib.GameProfile;

import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.entity.EntityOtherPlayerMP;

@Getter
public class RpsParticipant {

	private final String name;
	private @Setter RpsPlayType playType;
	private int points;
	private final EntityOtherPlayerMP entity;
	
	public RpsParticipant(String name) {
		this.name = name;
		this.entity = new EntityOtherPlayerMP(Utils.minecraft.thePlayer.worldObj, new GameProfile(UUID.randomUUID(), name));
		this.entity.setInInventory(true);
	}
	
	public RpsParticipant(String name, RpsPlayType play, int points) {
		this(name);
		this.playType = play;
		this.points = points;
	}

	public boolean hasPlayed() {
		return this.playType != null;
	}
	
	public void update(RpsParticipant participant) {
		this.playType = participant.getPlayType();
		this.points = participant.getPoints();
	}
}
