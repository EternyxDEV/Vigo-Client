package fr.vigoria.client.relations;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RelationManager {

	private static @Getter RelationManager instance;
	private final List<RelationData> datas;
	private final Map<String, Long> cooldowns;
	
	public RelationManager() {
		instance = this;
		this.datas = Lists.newArrayList();
		this.cooldowns = Maps.newHashMap();
	}

	/*
	 * Permet d'ajouter une relation
	 */
	public void addData(RelationData data) {
		this.datas.add(data);
	}

	/*
	 * Permet de récupérer les informations relatives à une relation
	 */
	public RelationData getData(String target) {
		if(this.datas.isEmpty()) {
			return null;
		}
		for(int count = 0; count < this.datas.size(); count++) {
			RelationData data = this.datas.get(count);
			if(data.getTarget().equalsIgnoreCase(target)) {
				return data;
			}
		}
		return null;
	}

	/*
	 * Permet de récupérer la relation avec un joueur
	 */
	public String getRelation(String target) {
		this.requestRelation(target);
		RelationData data = this.getData(target);
		if(data != null) {
			return data.getRelation();
		}
		return "&7Wilderness";
	}

	/*
	 * Permet de mettre à jour une relation avec un joueur
	 */
	public void updateRelation(String target, String factionName, String colorTag) {
		RelationData data = this.getData(target);
		if(data != null) {
			data.setRelation(factionName, colorTag);
		} else {
			RelationData createdData = new RelationData(target, factionName, colorTag);
			this.addData(createdData);
		}
	}

	/*
	 * Permet d'envoyer une demande afin de récupérer la relation avec un autre joueur
	 */
	public void requestRelation(String target) {
		Long cooldownMillis = this.cooldowns.get(target);
		if(cooldownMillis != null) {
			boolean hasExpired = cooldownMillis - System.currentTimeMillis() <= 0;
			if(hasExpired) {
				this.cooldowns.remove(target);
				this.sendRequestRelation(target);
			}
		} else {
			this.sendRequestRelation(target);
		}
	}

	/*
	 * Permet d'envoyer la demande de récupération de la relation avec un autre joueur
	 */
	public void sendRequestRelation(String target) {
		long cooldownMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(10L);
		this.cooldowns.put(target, cooldownMillis);
		RelationPacket packet = new RelationPacket(target);
		PacketUtils.sendPacket(packet);
	}
}
