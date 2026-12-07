package fr.vigoria.client.utils;

public class ProfileInfo {
	
	private static ProfileInfo instance;
	
	private String player;
	private double money;
	private int kills;
	private int deaths;
	private String rank;
	private String faction;
	private double ratio;
	
	public ProfileInfo() {
		instance = this;
	}
	
	public void setInformations(String player, double money, int kills, int deaths, String rank, String faction, double ratio) {
		
		this.player = player;
		this.money = money;
		this.kills = kills;
		this.deaths = deaths;
		this.rank = rank;
		this.faction = faction;
		this.ratio = ratio;
	}
	
	public static ProfileInfo getInstance() {
		
		return instance;
	}

	public String getRank() {
		
		return this.rank;
	}

	public double getMoney() {
		
		return this.money;
	}

	public int getKills() {
		
		return this.kills;
	}
	
	public double getRatio() {
		
		return this.ratio;
	}

	public int getDeaths() {
		
		return this.deaths;
	}

	public String getFaction() {
		
		return this.faction;
	}
	
	public String getPlayer() {
		
		return this.player;
	}

}
