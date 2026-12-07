package fr.vigoria.client.utils;

public class TabInfo {
	
	private static TabInfo instance;
	
	private String rank;
	private double money;
	
	public TabInfo() {
		instance = this;
	}
	
	public void setInformations( String rank, double money) {
		this.rank = rank;
		this.money = money;
	}
	
	public static TabInfo getInstance() {
		
		return instance;
	}

	public String getRank() {
		
		return this.rank;
	}

	public double getMoney() {
		
		return this.money;
	}

}