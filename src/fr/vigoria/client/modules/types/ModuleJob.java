package fr.vigoria.client.modules.types;

import fr.vigoria.client.jobs.JobExperience;
import fr.vigoria.client.jobs.JobManager;
import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;

public class ModuleJob extends Module {

    private JobExperience lastProcessedExp = null;

    public ModuleJob(int posX, int posY) {
        super("Métier", posX, posY, 0, 10);
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnableJobExperience();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        JobExperience jobExperience = JobManager.getInstance().getLatestExperience();


        if (jobExperience != null && jobExperience != lastProcessedExp) {
            lastProcessedExp = jobExperience;
        }

        if (!edit && (jobExperience == null || jobExperience.hasExpired())) {
            return;
        }

        String title = edit
                ? "&c&lGuerrier &7- &a+5 EXP &7(&e120 &7/ &2240 &fEXP&7)"
                : jobExperience.getTitle();
        this.setWidth(6 + Utils.getStringWidth(title));
        this.setHeight(12);

        Utils.displayString(title, this.getPosX() + 4, this.getPosY() + 2);
    }

    @Override
    public boolean canMove() {
        return true;
    }

    @Override
    public void save() {
        this.getConfig().setJobExperiencePosX(this.getPosX());
        this.getConfig().setJobExperiencePosY(this.getPosY());
    }
}
