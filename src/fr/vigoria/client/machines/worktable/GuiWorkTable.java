package fr.vigoria.client.machines.worktable;

import lombok.Setter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementButtonInventory;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.screens.paginations.GuiContainerPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;

import java.util.List;

public class GuiWorkTable extends GuiContainerPagination {

	private WorkTableManager workTableManager = WorkTableManager.getInstance();
	private List<WorkTableRecipe> recipes = this.workTableManager.getRecipes();
	private @Setter WorkTableRecipe selected;

	public GuiWorkTable(InventoryPlayer inventoryPlayer, World world, int posX, int posY, int posZ) {
		super(new ContainerWorkTable(inventoryPlayer, world, posX, posY, posZ));
		this.field_147000_g = 198;
	}

	protected void func_146979_b(int p_146979_1_, int p_146979_2_) {
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_BLEND);
		String titleValue = "&e&lEtabli";
		this.fontRendererObj.drawStringWithShadow(Utils.color(titleValue), 12, 3, 4210752);
	}
		
	public void drawScreen(int par1, int par2, float par3) {
		super.drawScreen(par1, par2, par3);
	}
	
	@Override
	protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glEnable(GL11.GL_BLEND);
		this.mc.getTextureManager().bindTexture(Resource.BACKGROUND_WORK_TABLE.getResource());
		int var4 = (this.width - this.field_146999_f) / 2;
		int var5 = (this.height - this.field_147000_g) / 2;
		this.drawTexturedModalRect(var4, var5 - 2, 0, 0, this.field_146999_f, this.field_147000_g + 9);
		GL11.glDisable(GL11.GL_BLEND);
	}

	@Override
	public void initInterface() {
		this.initPagination("recipes", this.recipes, 12);

		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 203, this.getSplitHeight() + 55, 27, 25);
		this.addElement("page-back", back);

		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 128, this.getSplitHeight() + 55, 27, 25);
		this.addElement("page-next", next);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		Utils.displayIcon(Resource.BACKGROUND_RECIPES, this.getSplitWidth() - 217, this.getSplitHeight() - 99, 130, 193);
		
		this.displayPage();

		String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
        ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 153 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 64);
        page.display();

		if(this.selected != null) {
			for (int lines = 0; lines < 5; ++lines) {
				for (int rows = 0; rows < 5; ++rows) {
					int index = rows + lines * 5;
					if(this.selected.getRecipeItems().length > index) {
						ItemStack current = this.selected.getRecipeItems()[index];
						if(current != null) {
							ElementItem item = new ElementItem(current, this.getSplitWidth() - 71 + rows * 18, this.getSplitHeight() - 87 + lines * 18);
							item.setHoveredInformations(false);
							item.setAlpha(0.5F);
							item.display();
						}
					}
				}
			}
		}
	}

	@Override
	public void contentPage() {
		WorkTableRecipe recipe = this.recipes.get(this.getCurrentObject());
		if (recipe != null) {
			int widthModifier = this.getSplitWidth() - 204;
			int heightModifier = this.getSplitHeight() - 62 + (this.getCurrentData() * 28);
			
			if (this.getCurrentData() >= 4 && this.getCurrentData() <= 7) {
				widthModifier = this.getSplitWidth() - 164;
				heightModifier = this.getSplitHeight() - 62 + ((this.getCurrentData() - 4) * 28);
			}
			if (this.getCurrentData() >= 8 && this.getCurrentData() <= 11) {
				widthModifier = this.getSplitWidth() - 124;
				heightModifier = this.getSplitHeight() - 62 + ((this.getCurrentData() - 8) * 28);
			}
			
			ElementButtonInventory tab = new ElementButtonInventory(new ActionSelectRecipe(this, recipe), recipe.getRecipeOutput(), widthModifier, heightModifier, 23, 23, 4, 2);
			if (this.getCurrentData() == this.getMaximumData()) {
				tab.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), tab);
		}
	}
}
