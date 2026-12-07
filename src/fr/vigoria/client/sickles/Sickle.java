package fr.vigoria.client.sickles;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class Sickle {

	private SickleType type;
	private int level, maxLevel;
	private double money;
	private List<String> lines;
	
    public boolean isMaxLevel() {
        return this.level >= this.maxLevel;
    }
}
