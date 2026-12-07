package fr.vigoria.client.cosmetics.packets;

import lombok.Getter;

public enum CosmeticPacketAction {

	SEND(0), RESET(1), OPEN_GUI(2), START_EMOTE(3), STOP_EMOTE(4);

	@Getter private int id;

	private CosmeticPacketAction(int id) {
		this.id = id;
	}

	public static CosmeticPacketAction getCosmeticAction(int id) {
		for (CosmeticPacketAction action : CosmeticPacketAction.values()) {
			if (action.getId() != id)
				continue;
			return action;
		}
		return null;
	}
}
