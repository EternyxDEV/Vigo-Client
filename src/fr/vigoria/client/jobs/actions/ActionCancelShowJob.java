package fr.vigoria.client.jobs.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.jobs.GuiJobs;

/**
 * @Author DreaMzy
 * @create 08/11/2021
 */
public class ActionCancelShowJob implements Action {

    private final GuiJobs current;

    public ActionCancelShowJob(GuiJobs current) {
        this.current = current;
    }

    @Override
    public void execute() {
        this.current.setCurrent(null);
        this.current.clearOld("selected");
        this.current.activeElements(true);
    }
}
