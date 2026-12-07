package fr.vigoria.client.guis.old.added;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.ProfileInfo;
import fr.vigoria.client.utils.Utils;

public class GuiProfile extends IGuiScreen {
	
	private ProfileInfo info = ProfileInfo.getInstance();

	@Override
	public void initInterface() {
        ElementButton close = new ElementButton(new ActionCloseInterface(), "&c&lX", this.getSplitWidth() + 75, this.getSplitHeight() - 115, 20, 20, Colors.RED);
        this.addElement("close", close);
    }

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		
        ElementBlock background = new ElementBlock(this.getSplitWidth() - 100, this.getSplitHeight() - 120, 200, 240, Colors.BLACK, 0.8F);
        background.display();
        
        ElementBlock titleBackground = new ElementBlock(this.getSplitWidth() - 100, this.getSplitHeight() - 120, 200, 30, Colors.ORANGE, 1.0F);
        titleBackground.display();
        
        ElementText forgeron = new ElementText("&eStatistiques &c&l" + info.getPlayer(), this.getSplitWidth() - 55 - (Utils.getStringWidth("Statistiques") / 2), this.getSplitHeight() - 110);
        forgeron.setSize(TextSize.LARGE);
        forgeron.display();
		
        ElementText kills = new ElementText("&eTu&(s) : &c&l" + info.getKills(), this.getSplitWidth() - 20 - (Utils.getStringWidth("Tués :") / 2), this.getSplitHeight() - 15);
        kills.setSize(TextSize.LARGE);
        kills.display();
        
        ElementText deaths = new ElementText("&eMort(s) : &c&l" + info.getDeaths(), this.getSplitWidth() - 20 - (Utils.getStringWidth("Tués :") / 2), this.getSplitHeight() + 2);
        deaths.setSize(TextSize.LARGE);
        deaths.display();
        
        ElementText money = new ElementText("&eArgent : &c&l" + info.getMoney() + "$", this.getSplitWidth() - 40 - (Utils.getStringWidth("Monnaie :") / 2), this.getSplitHeight() + 20);
        money.setSize(TextSize.LARGE);
        money.display();
        
        ElementText rank = new ElementText("&eGrade : &c" + info.getRank(), this.getSplitWidth() - 55 - (Utils.getStringWidth("Rank :") / 2), this.getSplitHeight() - 35);
        rank.setSize(TextSize.LARGE);
        rank.display();
        
        ElementText faction = new ElementText("&eFaction : &c&l" + info.getFaction(), this.getSplitWidth() - 40 - (Utils.getStringWidth("Faction :") / 2), this.getSplitHeight() + 35);
        faction.setSize(TextSize.LARGE);
        faction.display();
        
        ElementText ratio = new ElementText("&eRatio : &c&l" + info.getRatio(), this.getSplitWidth() - 20 - (Utils.getStringWidth("Ratio :") / 2), this.getSplitHeight() + 50);
        ratio.setSize(TextSize.LARGE);
        ratio.display();
        
        ElementText name = new ElementText("&ePseudo : &c&l" + info.getPlayer(), this.getSplitWidth() - 40 - (Utils.getStringWidth("Pseudo :") / 2), this.getSplitHeight() - 54);
        name.setSize(TextSize.LARGE);
        name.display();

	}

}

