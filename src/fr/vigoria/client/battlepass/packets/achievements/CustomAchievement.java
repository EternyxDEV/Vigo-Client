package fr.vigoria.client.battlepass.packets.achievements;

import lombok.Getter;

public class CustomAchievement {

	private @Getter static CustomAchievement instance;
	private @Getter String prefix;
	private @Getter String challengeName;
	private @Getter int min;
	private @Getter int max;
	private @Getter int item;
	
	public CustomAchievement() {
		instance = this;
	}
	
	public void setPacket(String prefix, String challengeName, int min, int max, int item) {
		this.prefix = prefix;
		this.challengeName = challengeName;
		this.min = min;
		this.max = max;
		this.item = item;
	}
}