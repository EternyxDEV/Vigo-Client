package fr.vigoria.client.battlepass.reward;

public enum RewardAction {
	OPEN(0),
	CLEAR(1),
	REGISTER_FREE(2),
	REGISTER_PREMIUM(3),
	REGISTER_PREMIUM_2(4),
	OPEN_ADD(5),
	OPEN_EDIT(6),
	OPEN_CHALLENGE(7),
	OPEN_INVENTORY(8),
	;

	private int id;

	RewardAction(int id){
		this.id = id;
	}

	public int getId(){
		return this.id;
	}
}
