package fr.vigoria.client.rankings;

import fr.vigoria.client.guis.elements.actions.Action;

public class RankingRequestAction implements Action {
	
	private final RankingManager rankingManager = RankingManager.getInstance();
	private RankingPacketAction action;
	
	public RankingRequestAction(RankingPacketAction action) {
		this.action = action;
	}
	
	@Override
	public void execute() {
		this.rankingManager.sendInformation(this.action);
	}
}
