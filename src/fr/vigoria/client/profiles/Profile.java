package fr.vigoria.client.profiles;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Profile {

	private String rank, faction, currentServer;
	private double money;
	private int online;
	private int mailboxItems;
	
	public Profile() {
		this("&fRecherche..", "Aucune", "Faction", 0.0D, 0, 0);
	}
	
	public Profile(String rank, String faction, String currentServer, double money, int online, int mailboxItems) {
		this.rank = rank;
		this.faction = faction;
		this.currentServer = currentServer;
		this.money = money;
		this.mailboxItems = mailboxItems;
		this.setOnlineInformations(currentServer, online);
	}
	
	public void setOnlineInformations(String currentServer, int online) {
		this.currentServer = currentServer;
		this.online = online;
	}
	
}
