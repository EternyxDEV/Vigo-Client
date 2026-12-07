package fr.vigoria.client.citizens;

import java.util.List;

import lombok.Getter;

@Getter
public class Citizen {
	
	private String alias, name;
	private List<String> lines;
	
	public Citizen(String alias, String name, List<String> lines) {
		this.alias = alias;
		this.name = name;
		this.lines = lines;
	}

}
