package fr.vigoria.client.jobs.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.jobs.GuiJobs;

/**
 * @Author DreaMzy
 * @create 08/11/2021
 */
public class ActionCancelShowJobLevel implements Action {

    private final GuiJobs current;

    public ActionCancelShowJobLevel(GuiJobs current) {
        this.current = current;
    }

    @Override
    public void execute() {
        this.current.setCurrentLevel(null);
        this.current.clearOld("level");
        this.current.activeElements(true);
    }
}
