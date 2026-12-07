package fr.vigoria.client.casino.types.rps;

import java.util.List;
import java.util.concurrent.TimeUnit;

import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.item.ItemStack;

@Getter
public class RpsMatch {

	private final List<RpsParticipant> participants;
	private final ItemStack item;
	private long cooldownMillis;
	private @Setter String message;
	
	public RpsMatch(List<RpsParticipant> participants, ItemStack item) {
		this.participants = participants;
		this.item = item;
		this.resetCooldown();
	}
	
	public RpsParticipant getCurrentParticipant() {
		return this.foundParticipant(Utils.minecraft.thePlayer.getCommandSenderName());
	}
	
	public RpsParticipant foundParticipant(RpsParticipant participant) {
		return this.foundParticipant(participant.getName());
	}
	public RpsParticipant foundParticipant(String player) {
		return this.participants.stream().filter(participant -> participant.getName().equalsIgnoreCase(player)).findFirst().orElse(null);
	}
	
	public void resetCooldown() {
		this.cooldownMillis = -1L;
	}
	
	public boolean isOnCooldown() {
		return this.cooldownMillis != -1L && !this.cooldownHasExpired();
	}
	
	public boolean cooldownHasExpired() {
		return this.cooldownMillis != -1L && this.cooldownMillis - System.currentTimeMillis() <= 0L;
	}
	
	public void startCooldown() {
		this.cooldownMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(5L);
	}
	
	public void resetRound() {
		for(int count = 0; count < this.participants.size(); count++) {
			RpsParticipant current = this.participants.get(count);
			current.setPlayType(null);
			EntityOtherPlayerMP entity = current.getEntity();
			if(entity != null) {
				entity.setCurrentItemOrArmor(0, null);
			}
		}
		this.message = null;
		this.resetCooldown();
	}
	
	public String getPlayRound() {
		return "&a" + this.participants.get(0).getPlayType().getName() + " &7vs &a" + this.participants.get(1).getPlayType().getName();
	}

	public String getScore() {
		return "&a" + this.participants.get(0).getPoints() + " &7- &a" + this.participants.get(1).getPoints();
	}
}
