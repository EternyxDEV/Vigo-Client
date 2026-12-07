package fr.vigoria.client.casino.types.rps;

import lombok.Getter;
@Getter
public enum RpsPacketAction {

	OPEN,
	DELETE_BET,
	SELECT_MATCH,
	PLAY_MATCH,
	CANCEL_MATCH
	;
}
