package fr.vigoria.client.scoreboards;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 26/02/2021
 */
@Getter @Setter
public class Scoreboard {

	private ScoreboardType type;
	private ScoreboardStatus status;
	private List<String> lines;
	private long startingMillis;
	private boolean forceExpired;
	
	public Scoreboard(ScoreboardType type, long startingMillis, List<String> lines) {
		this.type = type;
		this.lines = lines;
		this.startingMillis = startingMillis;
		this.status = ScoreboardStatus.PREPARING;
	}
	
	public void update(List<String> lines) {
		this.lines = lines;
		this.status = ScoreboardStatus.STARTED;
	}
	
	public long getRemaining() {
		return this.startingMillis - System.currentTimeMillis();
	}

	public boolean hasExpired() {
		return this.getRemaining() <= 0L;
	}
}
