package fr.vigoria.client.jobs.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.jobs.GuiJobs;
import fr.vigoria.client.jobs.Job;

/**
 * @Author DreaMzy
 * @create 08/11/2021
 */
public class ActionSelectJob implements Action {

    private final Job job;
    private final GuiJobs current;

    public ActionSelectJob(GuiJobs current, Job job) {
        this.current = current;
        this.job = job;
    }

    @Override
    public void execute() {
        this.current.setCurrent(this.job);
    }
}
