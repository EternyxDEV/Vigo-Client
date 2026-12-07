package fr.vigoria.client.guis.screens.paginations;

import fr.vigoria.client.guis.screens.IGuiScreen;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public abstract class GuiPagination extends IGuiScreen implements Pagination {

	private int[] datas;
	private int page, maxItemPerPage = 1, currentData, currentObject, maximumData;
	private String key;
	private static List content;

	public GuiPagination() {
		this.page = 1;
	}

	public void initPagination(String key, List content, int maxItemPerPage) {
		this.key = key;
		this.maxItemPerPage = maxItemPerPage;
		this.content = content;
	}

	public void reset() {
		int size = this.content.size();
		if(this.currentObject >= size && size > 0) {
			this.currentObject = (size - 1);
		}
	}

	public abstract void contentPage();

	public void preDisplay() {}

	public void displayPage() {
		this.preDisplay();
		if(this.content.isEmpty()) {
			return;
		}
		int totalPages = this.getTotalPages();
		if(this.page > totalPages) {
			this.page = totalPages;
		}
		this.clearOld();
		this.reset();
		int objects = 0;
		this.datas = this.createPageData(this.content.size(), this.maxItemPerPage, this.page);
		for(int count = this.datas[0]; count < this.datas[1]; count++) {
			this.contentPage();
			this.currentData = objects;
			objects++;
			this.currentObject = count;
		}
		//Correction de l'affichage des objets
		this.maximumData = this.maxItemPerPage;
		if(this.currentData != this.maxItemPerPage) {
			this.maximumData = this.currentData;
		}
	}

	public void clearOld() {
		if(this.getKey() != null) {
			this.clearOld(this.getKey());
		}
	}

	public int[] createPageData(int contentSize, int maxItemPerMage, int current) {
		int[] datas = new int[2];
		datas[0] = current == 1 ? 0 : maxItemPerMage * (current - 1);
		datas[1] = current == 1 ? maxItemPerMage : maxItemPerMage * current;
		if (datas[1] > contentSize) {
			datas[1] = contentSize;
		}
		return datas;
	}

	@Override
	public int getTotalPages() {
		if (content == null) {
			return 1;
		}
		int totalPage = (int) Math.ceil((float) content.size() / maxItemPerPage);
		return totalPage <= 0 ? 1 : totalPage;
	}

	@Override
	public void setPage(int page) {
		this.page = page;
	}
}
