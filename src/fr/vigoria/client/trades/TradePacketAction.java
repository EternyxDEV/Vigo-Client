package fr.vigoria.client.trades;

import lombok.Getter;

@Getter
public enum TradePacketAction {

	OPEN,
	CLOSE,
	UPDATE,
	READY,
	SELECT,
	MONEY,
	CREDITS

	;

}
