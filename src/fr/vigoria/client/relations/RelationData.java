package fr.vigoria.client.relations;

import lombok.Getter;

@Getter
public class RelationData {

	private String target, relation;
	
	public RelationData(String target, String factionName, String colorTag) {
		this.target = target;
		this.setRelation(colorTag, factionName);
	}
	
	public void setRelation(String factionName, String colorTag) {
		this.relation = colorTag + factionName;
	}
}
