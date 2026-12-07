package fr.vigoria.client.jobs;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.concurrent.TimeUnit;

/**
 * @Author DreaMzy
 * @create 18/11/2022
 */
@Getter
public class JobExperience {

    private final JobType jobType;
    private final int experience;
    private final int currentLevel;
    private final int currentExperience;
    private final int neededExperience;
    private final long expirationMillis;

    public JobExperience(JobType jobType, int experience, int currentLevel, int currentExperience, int neededExperience) {
        this.jobType = jobType;
        this.experience = experience;
        this.currentLevel = currentLevel;
        this.currentExperience = currentExperience;
        this.neededExperience = neededExperience;
        this.expirationMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L);
    }

    public boolean hasExpired() {
        return this.expirationMillis - System.currentTimeMillis() <= 0L;
    }

    public String getTitle() {
        String jobName;
        String jobColor;
        switch (this.jobType) {
            case WARRIOR:
                jobName = "Guerrier";
                jobColor = "&c&l";
                break;
            case FARMER:
                jobName = "Fermier";
                jobColor = "&a&l";
                break;
            case FISHER:
                jobName = "Pêcheur";
                jobColor = "&b&l";
                break;
            case MINER:
                jobName = "Mineur";
                jobColor = "&3&l";
                break;
            default:
                jobName = this.jobType.getName();
                jobColor = "&f&l";
        }

        String progress = this.neededExperience > 0
                ? "&e" + this.currentExperience + " &7/ &2" + this.neededExperience
                : "&e" + this.currentExperience + " &7/ &2MAX";
        return jobColor + jobName + " &7- &a+" + this.experience + " EXP &7(" + progress + " &fEXP&7)";
    }
}
