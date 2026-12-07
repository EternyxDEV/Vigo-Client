package fr.vigoria.client.rankings.datas;

import fr.vigoria.client.rankings.RankingBadge;
import lombok.Builder;
import lombok.Getter;

@Getter @Builder
public class RankingFarmer {
	
	private RankingBadge badge;
	private String tagName;
    private final int allPoints, powerPts, killsPts, deathsPts, kothWinPts, totemWinPts,
    boardingWinPts, mayasKilledPts, skeletonKilledPts, pirateKilledPts, scorpionKilledPts, mobsKilledPts, blockPlacedPts,
    carrotsBreakPts, potatoesBreakPts, pumpkinBreakPts, netherwartBreakPts, melonBreakPts, orangeBreakPts, grapeBreakPts,
    strawberryBreakPts, strawberryAncestralBreakPts, currantBreakPts, currantAncestralBreakPts, moneyPts;
    
	public String[] getLines() {
		return new String[] {
				"&eFaction &7: &a" + this.tagName + "&7- &ePoints &7: &a" + this.allPoints, "",
				"&eListes des points obtenus &7:",
				"&6Kills &7: &a" + this.killsPts + " &7- &eMorts &7: &c" + this.deathsPts,
				"&6Koths &7: &6" + this.kothWinPts + " &7- &eTotems &7: &6" + this.totemWinPts,
				"&6Village &7: &6" + this.boardingWinPts + " &7- &ePower &7: &6" + this.powerPts,
				"&6Mayas tués &7: &6" + this.mayasKilledPts,
				"&6Squelettes tués &7: &6" + this.skeletonKilledPts,
				"&6Pirates tués &7: &6" + this.pirateKilledPts,
				"&6Scorpion tués &7: &6" + this.scorpionKilledPts,
				"&6Monstres tués &7: &6" + this.mobsKilledPts,
				"&6Blocks placés &7: &6" + this.blockPlacedPts,
				"&6Carottes cassées &7: &6" + this.carrotsBreakPts,
				"&6Patates cassées &7: &6" + this.potatoesBreakPts,
				"&6Citrouilles cassées &7: &6" + this.pumpkinBreakPts,
				"&6NetherWarts cassées &7: &6" + this.netherwartBreakPts,
				"&6Melons cassées &7: &6" + this.melonBreakPts,
				"&6Oranges cassées &7: &6" + this.orangeBreakPts,
				"&6Raisins cassées &7: &6" + this.grapeBreakPts,
				"&6Fraises cassées &7: &6" + this.strawberryBreakPts,
				"&6Fraises ancestral cassées &7: &6" + this.strawberryAncestralBreakPts,
				"&6Groseilles cassées &7: &6" + this.currantBreakPts,
				"&6Groseilles ancestral cassées &7: &6" + this.currantAncestralBreakPts,
				"&6Money &7: &6" + this.moneyPts
		};
	}

}
