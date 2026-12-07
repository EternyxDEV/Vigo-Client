package fr.vigoria.client.auctions;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum AuctionPacketAction {

	OPEN,
	SELL,
	BUY,
	COLLECT
	;
}
