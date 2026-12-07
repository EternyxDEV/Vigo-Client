package fr.vigoria.client.machines.worktable;

import fr.vigoria.client.guis.elements.actions.Action;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ActionSelectRecipe implements Action {

    private GuiWorkTable current;
    private WorkTableRecipe recipe;

    @Override
    public void execute() {
        this.current.setSelected(this.recipe);
    }
}
