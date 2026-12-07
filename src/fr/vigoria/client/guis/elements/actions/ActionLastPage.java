package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.guis.screens.paginations.Pagination;

public class ActionLastPage implements Action {

	private final Pagination current;
	
	public ActionLastPage(Pagination current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		int page = this.current.getPage();
		if (page <= 1) return;
		page -= 1;
		this.current.setPage(page);
	}
}
