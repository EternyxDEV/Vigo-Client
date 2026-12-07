package fr.vigoria.client.trades;

import fr.vigoria.client.utils.DurationFormatter;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Getter
public class Trade {

	private final List<TradePlayer> participants;
	private long startTradeMillis;
	
	public Trade(List<TradePlayer> participants) {
		this.participants = participants;
	}
	
	/*
	 * Permet de vérifier si le trade est prêt au traitement
	 */
	public boolean isReady() {
		int readysCount = (int) this.participants.stream().filter(TradePlayer::isReady).count();
		return readysCount >= this.participants.size();
	}
	
	/*
	 * Permet de vérifier si il s'agit des données du joueur actuel  
	 */
	public boolean isCurrentData(TradePlayer participant) {
		return participant == this.getCurrentData();
	}
	
	/*
	 * Permet de récupérer les données du joueur actuel
	 */
    public TradePlayer getCurrentData() {
        return this.participants.stream().filter(participant -> participant.isAssociatedAt(this.getCurrentName())).findFirst().orElse(null);
    }
    
	/*
	 * Permet de récupérer les données du second joueur concerné par l'échange
	 */
    public TradePlayer getOtherData() {
    	  return this.participants.stream().filter(participant -> !participant.isAssociatedAt(this.getCurrentName())).findFirst().orElse(null);
    }
    
    /*
     * Permet de démarrer le timer de l'échange
     */
    public void startTimer() {
    	this.startTradeMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(5L);
    }
    
    /*
     * Permet de récupérer le temps restant avant l'échange
     */
    public String getRemaining() {
    	if(this.startTradeMillis <= 0L) {
    		return "Traitement";
    	}
		return DurationFormatter.getRemaining(this.startTradeMillis - System.currentTimeMillis(), true);
	}
    
    /*
     * Permet de récupérer le pseudonyme du joueur possédant cette instance du jeu
     */
    public String getCurrentName() {
    	return Utils.minecraft.thePlayer.getCommandSenderName();
    }
}
