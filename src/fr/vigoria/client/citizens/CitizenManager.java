package fr.vigoria.client.citizens;

import java.util.List;

import com.google.common.collect.Lists;

import lombok.Getter;

@Getter
public class CitizenManager {

	private static @Getter CitizenManager instance;
	private List<Citizen> citizens;
	
	public CitizenManager() {
		instance = this;
		this.citizens = Lists.newArrayList();
	}

	public static CitizenManager getInstance() {
		return instance;
	}
	
	public void clearCitizens() {
		this.citizens.clear();
	}

	public void addCitizen(Citizen citizen) {
		this.citizens.add(citizen);
	}
	
	public Citizen getCitizenByAlias(String alias) {
		if(this.citizens.isEmpty()) {
			return null;
		}
		for(Citizen citizen : this.citizens) {
			if(citizen.getAlias().equalsIgnoreCase(alias)) {
				return citizen;
			}
		}
		return null;
	}
	
	public Citizen getCitizenByName(String name) {
		if(this.citizens.isEmpty()) {
			return null;
		}
		for(Citizen citizen : this.citizens) {
			name = name.replace("§", "&");
			String citizenName = citizen.getName();
			if(citizenName.equalsIgnoreCase(name)) {
				return citizen;
			} 
		}
		return null;
	}
}
