package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.guis.screens.paginations.Pagination;

public class ActionNextPage implements Action {

	private final Pagination current;
	
	public ActionNextPage(Pagination current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		int page = this.current.getPage();
		if (page == this.current.getTotalPages()) return;
		page += 1;
		this.current.setPage(page);
	}
}
