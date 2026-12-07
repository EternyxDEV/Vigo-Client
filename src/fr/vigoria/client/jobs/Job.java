package fr.vigoria.client.jobs;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@Getter @AllArgsConstructor
public class Job {

	private JobType type;
    private int currentLevel;
    private double experience, neededExperience;
    private Map<Integer, JobLevel> levels;

    public JobLevel getLevel(int level) {
        return levels.get(level);
    }

    public int getNextLevel() {
        return this.currentLevel + 1;
    }
}
