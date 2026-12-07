package fr.vigoria.client.spawners;

import java.util.List;

import com.google.common.collect.Lists;

import lombok.Getter;
import lombok.Setter;

@Getter
public class SpawnerManager {
	
	private static @Getter SpawnerManager instance;
	private @Setter List<Spawner> spawners;
	
	public SpawnerManager() {
		instance = this;
		this.spawners = Lists.newArrayList();
	}
	
	public boolean isNotEmpty() {
		return !this.spawners.isEmpty();
	}

	public long spawnerImprovedCount() {
		return this.spawners.stream().filter(Spawner::isUpgraded).count();
	}
}
