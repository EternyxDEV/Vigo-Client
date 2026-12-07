package fr.vigoria.client.relations;

import lombok.Getter;

@Getter
public enum Relation {

	MEMBER("&a"), 
	ALLY("&5"), 
	NEUTRAL("&9"), 
	ENEMY("&c");
	
	private final String color;
	
	Relation(String color) {
		this.color = color;
	}
	
	public static Relation getRelation(String name) {
		for(Relation relation : Relation.values()) {
			if(relation.name().equalsIgnoreCase(name)) {
				return relation;
			}
		}
		return null;
	}
}
