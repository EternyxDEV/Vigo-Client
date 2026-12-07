package fr.vigoria.client.scoreboards;

import com.google.common.collect.Lists;
import lombok.Getter;
import java.util.List;

@Getter
public class ScoreboardManager {

	private static @Getter ScoreboardManager instance;
	private final List<Scoreboard> scoreboards;
	
	public ScoreboardManager() {
		instance = this;
		this.scoreboards = Lists.newArrayList();
	}

	/*
	 * Permet d'ajouter un scoreboard
	 */
	public void addScoreboard(Scoreboard scoreboard) {
		this.scoreboards.add(scoreboard);
	}

	/*
	 * Permet de supprimer un scoreboard
	 */
	public void removeScoreboard(Scoreboard scoreboard) {
		this.scoreboards.remove(scoreboard);
	}

	/*
	 * Permet de récupérer un scoreboard
	 */
	public Scoreboard getScoreboard(ScoreboardType type) {
		return this.scoreboards.stream().filter(scoreboard -> scoreboard.getType() == type).findFirst().orElse(null);
	}

	public void clearScoreboards(ScoreboardType type) {
		for(Scoreboard scoreboard : this.scoreboards) {
			if(scoreboard.getType().name().equalsIgnoreCase(type.name())) {
				scoreboard.setForceExpired(true);
			}
		}
	}

	public List<Scoreboard> getScoreboards() {
		boolean removed = this.scoreboards.removeIf(Scoreboard::isForceExpired);
		if(removed) {
			return Lists.newArrayList(this.scoreboards);
		}
		return this.scoreboards;
	}
}
