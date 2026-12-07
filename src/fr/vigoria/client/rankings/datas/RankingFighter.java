package fr.vigoria.client.rankings.datas;

import fr.vigoria.client.rankings.RankingBadge;
import lombok.Builder;
import lombok.Getter;

@Getter @Builder
public class RankingFighter {
	
	private RankingBadge badge;
	private String tagName;
	private int allPoints, duelPtsWin, duelPtsLost, powerPts, killsPts, 
		deathsPts, kothWinPts, totemWinPts, boardingWinPts, mayasKilledPts, skeletonKilledPts, pirateKilledPts, scorpionKilledPts, mobsKilledPts, moneyPts;
	
	public String[] getLines() {
		return new String[] {
				"&eFaction &7: &a" + this.tagName,
				"&ePoints &7: &a" + this.allPoints, "",
				"&eListes des points obtenus &7:",
				"&6Duels gagnés &7: &a" + this.duelPtsWin,
				"&6Duels perdus &7: &c" + this.duelPtsLost,
				"&6Power &7: &6" + this.powerPts,
				"&6Kills &7: &a" + this.killsPts,
				"&6Morts &7: &c" + this.deathsPts,
				"&6Koths &7: &6" + this.kothWinPts,
				"&6Totems &7: &6" + this.totemWinPts,
				"&6Village &7: &6" + this.boardingWinPts,
				"&6Mayas tués &7: &6" + this.mayasKilledPts,
				"&6Squelettes tués &7: &6" + this.skeletonKilledPts,
				"&6Pirates tués &7: &6" + this.pirateKilledPts,
				"&6Scorpion tués &7: &6" + this.scorpionKilledPts,
				"&6Monstres tués &7: &6" + this.mobsKilledPts,
				"&6Money &7: &6" + this.moneyPts
		};
	}

}
