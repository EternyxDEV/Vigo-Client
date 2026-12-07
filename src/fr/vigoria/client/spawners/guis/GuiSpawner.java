package fr.vigoria.client.spawners.guis;

import java.util.List;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.actions.ActionOpenLink;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.spawners.ElementSpawnerItem;
import fr.vigoria.client.spawners.Spawner;
import fr.vigoria.client.spawners.SpawnerManager;
import fr.vigoria.client.spawners.actions.SpawnerSetAction;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class GuiSpawner extends GuiPagination {

	private final List<Spawner> spawners = SpawnerManager.getInstance().getSpawners();
	private final boolean isNotEmpty = SpawnerManager.getInstance().isNotEmpty();
	
	@Override
	public void initInterface() {
		this.initPagination("spawner", this.spawners, 8);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 110, this.getSplitHeight() - 81, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
		
		if(this.isNotEmpty) {
			ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 20, this.getSplitHeight() + 53, 15, 20);
			back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
			this.addElement("page-back", back);

			ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() + 0, this.getSplitHeight() + 53, 15, 20);
			next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
			this.addElement("page-next", next);
		}
		
		if(!this.isNotEmpty) {
			ElementTexturedButton website = new ElementTexturedButton(new ActionOpenLink("https://vigoria.fr/shop/categories/grades"), Resource.BUTTON_WEBSITE, this.getSplitWidth() - 39, this.getSplitHeight() + 30, 90, 18);
			website.setHoverResource(Resource.BUTTON_WEBSITE_HOVER);
			this.addElement("website", website);
		}
	}
	
	@Override
	public void contentPage() {
		Spawner spawner = this.spawners.get(this.getCurrentObject());
		if(spawner != null) {
			int widthModifier = this.getSplitWidth() - 65 + (this.getCurrentData() * 34);
			int heightModifier = this.getSplitHeight() - 13;
			if(this.getCurrentData() >= 4) {
				widthModifier = this.getSplitWidth() - 65 + ((this.getCurrentData() - 4) * 34);
				heightModifier = this.getSplitHeight() + 17;
			}
			ElementSpawnerItem button = new ElementSpawnerItem(new SpawnerSetAction(spawner), spawner, widthModifier, heightModifier, 25, 25);
			if(this.getCurrentData() == this.getMaximumData()) {
				button.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), button);
		}
	}
	
	@Override
	public void updateInterface() {}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Resource resource = this.isNotEmpty ? Resource.BACKGROUND_SPAWNERS : Resource.BACKGROUND_SPAWNERS_EMPTY;
		Utils.displayIcon(Colors.WHITE.getLightValue(), resource, this.getSplitWidth() - 167, this.getSplitHeight() - 130, 325, 250);
		this.displayPage();
		
		if(this.isNotEmpty) {
			String countSpawner = "&a" + this.spawners.size();
			ElementText countText = new ElementText(countSpawner, this.getSplitWidth() - 53 + (Utils.getStringWidth(countSpawner) / 2), this.getSplitHeight() - 31);
			countText.display();
			
			String countImprovedSpawner = "&a" + SpawnerManager.getInstance().spawnerImprovedCount();
			ElementText countImprovedText = new ElementText(countImprovedSpawner, this.getSplitWidth() + 19 + (Utils.getStringWidth(countImprovedSpawner) / 2), this.getSplitHeight() - 31);
			countImprovedText.display();
		}
	}
}
