package fr.vigoria.client.cooldowns;

import com.google.common.collect.Lists;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
public class CooldownManager {

	private static @Getter CooldownManager instance;
	private final List<Cooldown> cooldowns;
	
	public CooldownManager() {
		instance = this;
		this.cooldowns = Lists.newArrayList();
	}
	
	public Cooldown getCooldown(Cooldown cooldown) {
		if(this.cooldowns.isEmpty()) {
			return null;
		}
		for(Cooldown current : this.cooldowns) {
			if(current.getAlias().equalsIgnoreCase(cooldown.getAlias())) {
				return current;
			}
		}
		return null;
	}
	
	public void addCooldown(Cooldown cooldown) {
		Cooldown existingCooldown = this.getCooldown(cooldown);
		if(existingCooldown != null) {
			this.cooldowns.remove(existingCooldown);
		}
		this.cooldowns.add(cooldown);
	}

	public List<Cooldown> getCooldowns() {
		return this.cooldowns.stream().filter(current -> !current.hasExpired()).collect(Collectors.toList());
	}
}
