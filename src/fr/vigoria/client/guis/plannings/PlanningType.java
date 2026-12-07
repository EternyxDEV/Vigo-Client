package fr.vigoria.client.guis.plannings;

import java.util.Arrays;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;

@Getter
public enum PlanningType {

    LUNDI("Lundi", Resource.MONDAY_OCCURRENCE),
    MARDI("Mardi", Resource.TUESDAY_OCCURRENCE),
    MERCREDI("Mercredi", Resource.WEDNESDAY_OCCURRENCE),
    JEUDI("Jeudi", Resource.THURSDAY_OCCURRENCE),
    VENDREDI("Vendredi", Resource.FRIDAY_OCCURRENCE),
    SAMEDI("Samedi", Resource.SATURDAY_OCCURRENCE),
    DIMANCHE("Dimanche", Resource.SUNDAY_OCCURRENCE);
	
	private String name;
	private Resource resource;
	
	
	PlanningType(String name, Resource resource) {
		this.name = name;
		this.resource = resource;
	}
	
	public static PlanningType getType(String name) {
		return Arrays.stream(PlanningType.values()).filter(type -> type.name().equalsIgnoreCase(name) || type.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
	}
	
}
