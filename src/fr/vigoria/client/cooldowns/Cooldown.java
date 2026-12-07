package fr.vigoria.client.cooldowns;

import fr.vigoria.client.utils.DurationFormatter;
import lombok.Getter;
import net.minecraft.item.ItemStack;

import java.util.concurrent.TimeUnit;

@Getter
public class Cooldown {

	private final CooldownType type;
	private final String alias;
	private final long expirationMillis;
	
	public Cooldown(CooldownType type, String alias, long expirationMillis) {
		this.type = type;
		this.alias = alias;
		this.expirationMillis = expirationMillis;
	}
	
	private long getRemaining() {
		return this.expirationMillis - System.currentTimeMillis();
	}
	
	public boolean hasExpired() {
		return this.getRemaining() <= 0L;
	}
	
	public String getFormat() {
		if(this.expirationMillis == -1L) {
			return "&600&7:&600";
		}
		return "&e" + DurationFormatter.getRemaining(this.getRemaining(), true);
	}
}