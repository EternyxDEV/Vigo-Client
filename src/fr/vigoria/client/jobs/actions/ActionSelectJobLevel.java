package fr.vigoria.client.jobs.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.jobs.GuiJobs;
import fr.vigoria.client.jobs.JobLevel;

/**
 * @Author DreaMzy
 * @create 08/11/2021
 */
public class ActionSelectJobLevel implements Action {

    private final JobLevel jobLevel;
    private final GuiJobs current;

    public ActionSelectJobLevel(GuiJobs current, JobLevel jobLevel) {
        this.current = current;
        this.jobLevel = jobLevel;
    }

    @Override
    public void execute() {
        this.current.setCurrentLevel(this.jobLevel);
    }
}
