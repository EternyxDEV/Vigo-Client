package fr.vigoria.client.elements;

import java.util.List;

import fr.vigoria.client.guis.old.added.HScreen;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public abstract class HPagination extends HScreen {

	private int[] datas;
	private int page, maxItemPerPage = 1, currentData, currentObject, maximumData;
	private static List content;

	public HPagination() {
		this.page = 1;
	}

	public void initPagination(List content, int maxItemPerPage) {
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
		if(this.content.isEmpty()) {
			return;
		}
		this.preDisplay();
		int maxPages = this.getMaxPages();
		if(this.page > maxPages) {
			this.page = maxPages;
		}
		this.clearOld();
		this.reset();
		int objects = 0;
		this.datas = this.createPageData(this.content.size(), this.maxItemPerPage, this.page);
		for(int count = this.datas[0]; count < this.datas[1]; count++) {
			this.currentData = objects;
			objects++;
			this.currentObject = count;
			this.contentPage();
		}
		this.maximumData = this.maxItemPerPage;
		if(this.currentData != this.maxItemPerPage) {
			this.maximumData = this.currentData;
		}
	}

	public abstract void clearOld();

	public int getMaxPages() {
		if (content == null) {
			return 1;
		}
		int maxPage = (int) Math.ceil((float) content.size() / maxItemPerPage);
		return maxPage <= 0 ? 1 : maxPage;	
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
}
