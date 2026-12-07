package fr.vigoria.client.guis.old.added;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionExecuteCommand;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class GuiPunish extends IGuiScreen {

	private String name;
	private String player;
	
	public GuiPunish(String name, String player) {
		this.name = name;
		this.player = player;
	}

	@Override
	public void initInterface() {
	    ElementButton close = new ElementButton(new ActionCloseInterface(), "&c&lX",  this.getSplitWidth() + 165, this.getSplitHeight() - 115, 20, 20, Colors.RED);
	    this.addElement("close", close);
		
	}
	
	@Override
	public void displayObjects() {
		
        ElementBlock background = new ElementBlock(this.getSplitWidth() - 190, this.getSplitHeight() - 120, 380, 230, Colors.BLACK, 0.8F);
        background.display();
               
        ElementBlock titleBackground = new ElementBlock(this.getSplitWidth() - 190, this.getSplitHeight() - 120, 380, 30, Colors.ORANGE, 1.0F);
        titleBackground.display();
        
        if(name == "mute") {
        ElementText sanctionTitle = new ElementText("&eSanctions Mute", this.getSplitWidth() - 20 - (Utils.getStringWidth("Sanctions Mute") / 2), this.getSplitHeight() - 110);
        sanctionTitle.setSize(TextSize.LARGE);
        sanctionTitle.display();
        
    	ElementButton insulteLegere = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 30min Insulte Légère"), "&e&lInsulte Légère",  this.getSplitWidth() - 175, this.getSplitHeight() - 70, 100, 20, Colors.RED);
    	this.addElement("insulteLegere", insulteLegere);
    	
    	ElementButton insulteGrave = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 4h Insulte Grave"), "&e&lInsulte Grave",  this.getSplitWidth() - 175, this.getSplitHeight() - 30, 100, 20, Colors.RED);
    	this.addElement("insulteGrave", insulteGrave);
    	
    	ElementButton provocation = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 1h Provocation"), "&e&lProvocation",  this.getSplitWidth() - 175, this.getSplitHeight() + 10, 100, 20, Colors.RED);
    	this.addElement("provocation", provocation);
    	
    	ElementButton publicite = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 1d Publicité"), "&e&lPublicité",  this.getSplitWidth() - 50, this.getSplitHeight() - 70, 100, 20, Colors.RED);
    	this.addElement("publicite", publicite);
    	
    	ElementButton insulteStaff = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 5h Insulte Staff"), "&e&lInsulte Staff",  this.getSplitWidth() - 50, this.getSplitHeight() - 30, 100, 20, Colors.RED);
    	this.addElement("insulteStaff", insulteStaff);
    	
    	ElementButton insulteServeur = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 5h Insulte Serveur"), "&e&lInsulte Serveur",  this.getSplitWidth() + 70, this.getSplitHeight() - 30, 100, 20, Colors.RED);
    	this.addElement("insulteServeur", insulteServeur);
    	
    	ElementButton spam = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 30min Flood"), "&e&lFlood",  this.getSplitWidth() - 50, this.getSplitHeight() + 10, 100, 20, Colors.RED);
    	this.addElement("spam", spam);
    	
    	ElementButton tpRequest = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 2h Incitation à la téléportation"), "&e&lIncitation TP",  this.getSplitWidth() + 70, this.getSplitHeight() - 70, 100, 20, Colors.RED);
    	this.addElement("tpRequest", tpRequest);
    	
    	ElementButton racisme = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 8h Racisme"), "&e&lRacisme",  this.getSplitWidth() + 70, this.getSplitHeight() + 10, 100, 20, Colors.RED);
    	this.addElement("racisme", racisme);
    	
    	ElementButton diffamation = new ElementButton(new ActionExecuteCommand("/mute " + this.player + " 12h Diffamation"), "&e&lDiffamation",  this.getSplitWidth() - 50, this.getSplitHeight() + 45, 100, 20, Colors.RED);
    	this.addElement("diffamation", diffamation);
    	
      }
        
        if(name == "ban") {
         ElementText sanctionTitle = new ElementText("§eSanctions Ban", this.getSplitWidth() - 20 - (Utils.getStringWidth("Sanctions Ban") / 2), this.getSplitHeight() - 110);
         sanctionTitle.setSize(TextSize.LARGE);
         sanctionTitle.display();
         
     	ElementButton pseudoNoConforme = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " Pseudo non conforme"), "&e&lPseudo incorrect",  this.getSplitWidth() - 175, this.getSplitHeight() - 70, 100, 20, Colors.RED);
     	this.addElement("pseudoNoConforme", pseudoNoConforme);
     	
     	ElementButton ddos = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " DDOS"), "&e&lDDOS",  this.getSplitWidth() - 175, this.getSplitHeight() - 30, 100, 20, Colors.RED);
     	this.addElement("ddos", ddos);
     	
     	ElementButton xRay = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 21d X-RAY"), "&e&lX-RAY",  this.getSplitWidth() - 175, this.getSplitHeight() + 10, 100, 20, Colors.RED);
     	this.addElement("xRay", xRay);
     	
     	ElementButton fly = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 90d Fly"), "&e&lFly",  this.getSplitWidth() - 50, this.getSplitHeight() - 70, 100, 20, Colors.RED);
     	this.addElement("fly", fly);
     	
     	ElementButton speedHack = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 90d Speed-Hack"), "&e&lSpeed-Hack",  this.getSplitWidth() - 50, this.getSplitHeight() - 30, 100, 20, Colors.RED);
     	this.addElement("speedHack", speedHack);
     	
     	ElementButton killAura = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 90d Kill-Aura"), "&e&lKill-Aura",  this.getSplitWidth() + 70, this.getSplitHeight() - 30, 100, 20, Colors.RED);
     	this.addElement("killAura", killAura);
     	
     	ElementButton antikb = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 30d Anti-KB"), "&e&lAnti-KB",  this.getSplitWidth() - 50, this.getSplitHeight() + 10, 100, 20, Colors.RED);
     	this.addElement("antikb", antikb);
     	
     	ElementButton trahison = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 15d Trahison Forum"), "&e&lTrahison Forum",  this.getSplitWidth() + 70, this.getSplitHeight() - 70, 100, 20, Colors.RED);
     	this.addElement("trahison", trahison);
     	
     	ElementButton trapNoHeal = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 4d Trap-No-Heal"), "&e&lTrap-No-Heal",  this.getSplitWidth() + 70, this.getSplitHeight() + 10, 100, 20, Colors.RED);
     	this.addElement("trapNoHeal", trapNoHeal);
     	
     	ElementButton verif = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 30d Refus de Vérification"), "&e&lRefus de Vérif",  this.getSplitWidth() - 50, this.getSplitHeight() + 45, 100, 20, Colors.RED);
     	this.addElement("verif", verif);
     	
     	ElementButton cheatAvoue = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " 2w Cheat Avoué"), "&e&lCheat Avoué",  this.getSplitWidth() - 175, this.getSplitHeight() + 45, 100, 20, Colors.RED);
     	this.addElement("cheatAvoue", cheatAvoue);
     	
     	ElementButton banEvading = new ElementButton(new ActionExecuteCommand("/ban " + this.player + " Contournement de sanction"), "&e&lBan-Evading",  this.getSplitWidth() + 70, this.getSplitHeight() + 45, 100, 20, Colors.RED);
     	this.addElement("banEvading", banEvading);
     	
     	ElementButton tpKill = new ElementButton(new ActionExecuteCommand("/tempban " + this.player + " 7d TP-Kill"), "&e&lTP-Kill",  this.getSplitWidth() - 50, this.getSplitHeight() + 78, 100, 20, Colors.RED);
     	this.addElement("tpKill", tpKill);
        }
        
        if(name == "kick") {
            ElementText sanctionTitle = new ElementText("§eSanctions Kick", this.getSplitWidth() - 20 - (Utils.getStringWidth("Sanctions Kick") / 2), this.getSplitHeight() - 110);
            sanctionTitle.setSize(TextSize.LARGE);
            sanctionTitle.display();
            
         	ElementButton antiAFK = new ElementButton(new ActionExecuteCommand("/kick " + this.player + " Anti-AFK"), "&e&lAnti-AFK",  this.getSplitWidth() - 175, this.getSplitHeight() - 70, 100, 20, Colors.RED);
         	this.addElement("antiAFK", antiAFK);
           }
	}
	

	@Override
	public void updateInterface() {}
}
