package fr.vigoria.client.battlepass.packets;

import java.io.IOException;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.battlepass.gui.GuiChallenge;
import fr.vigoria.client.battlepass.gui.GuiReward;
import fr.vigoria.client.battlepass.gui.reward.GuiAddReward;
import fr.vigoria.client.battlepass.gui.reward.GuiEditReward;
import fr.vigoria.client.battlepass.reward.RewardAction;
import fr.vigoria.client.battlepass.reward.RewardFree;
import fr.vigoria.client.battlepass.reward.RewardHelper;
import fr.vigoria.client.battlepass.reward.RewardManager;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

@Getter
public class PacketReward extends Packet {
	
	private RewardAction action;
	private String palier;
	private RewardFree item;

	//FIELDS FOR EDIT
	private int id, palierInt, rarity, type;
	private String name, image, command, table;
	private Double money;
	private boolean premium, isPremium;
	
	//FIELDS FOR CHALLENGES
	private String weeksChallenge, paliersChallenge, starsChallenge;
	
	public PacketReward() {}
	
	public PacketReward(RewardAction action) {
		this.action = action;
	}

	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		this.action = RewardHelper.getAction(reader.readInt());
		if (this.action.equals(RewardAction.REGISTER_FREE) || this.action.equals(RewardAction.REGISTER_PREMIUM) || this.action.equals(RewardAction.REGISTER_PREMIUM_2)){
			String str = reader.readStringFromBuffer(32767);
			JsonParser parser = new JsonParser();
			Object obj = parser.parse(str);
			JsonObject jsonObject = (JsonObject) obj;

			int id = jsonObject.get("id").getAsInt();
			int palier = jsonObject.get("palier").getAsInt();
			String name = jsonObject.get("name").getAsString();
			String image = jsonObject.get("image").getAsString();
			Double money = jsonObject.get("money").getAsDouble();
			String command = jsonObject.get("command").getAsString();
			int rarity = jsonObject.get("rarity").getAsInt();
			int type = jsonObject.get("type").getAsInt();

			this.item = new RewardFree(id, palier, name, image, money, command, rarity, type);
		}
		if (this.action.equals(RewardAction.OPEN)){
			String str = reader.readStringFromBuffer(32767);
			JsonParser parser = new JsonParser();
			Object obj = parser.parse(str);
			JsonObject jsonObject = (JsonObject) obj;
			this.palier = jsonObject.get("palier").getAsString();
			this.isPremium = jsonObject.get("isPremium").getAsBoolean();
		}
		if (this.action.equals(RewardAction.OPEN_CHALLENGE)){
			String str = reader.readStringFromBuffer(32767);
			JsonParser parser = new JsonParser();
			Object obj = parser.parse(str);
			JsonObject jsonObject = (JsonObject) obj;
			this.weeksChallenge = jsonObject.get("weeks").getAsString();
			this.paliersChallenge = jsonObject.get("palier").getAsString();
			this.starsChallenge = jsonObject.get("stars").getAsString();
			this.isPremium = jsonObject.get("isPremium").getAsBoolean();
		}
		if (this.action.equals(RewardAction.OPEN_INVENTORY)) {
			String str = reader.readStringFromBuffer(32767);
			JsonParser parser = new JsonParser();
			Object obj = parser.parse(str);
			JsonObject jsonObject = (JsonObject) obj;
			this.isPremium = jsonObject.get("isPremium").getAsBoolean();
			this.paliersChallenge = jsonObject.get("palier").getAsString();
			this.starsChallenge = jsonObject.get("stars").getAsString();
		}
		if (this.action.equals(RewardAction.OPEN_EDIT)){
			String str = reader.readStringFromBuffer(32767);
			JsonParser parser = new JsonParser();
			Object obj = parser.parse(str);
			JsonObject jsonObject = (JsonObject) obj;
			this.id = jsonObject.get("id").getAsInt();
			this.palierInt = jsonObject.get("palier").getAsInt();
			this.name = jsonObject.get("name").getAsString();
			this.image = jsonObject.get("image").getAsString();
			this.money = jsonObject.get("money").getAsDouble();
			this.command = jsonObject.get("command").getAsString();
			this.rarity = jsonObject.get("rarity").getAsInt();
			this.type = jsonObject.get("type").getAsInt();
			this.table = jsonObject.get("table").getAsString();
			this.premium = jsonObject.get("premium").getAsBoolean();
		}
	}

	@Override
	public void writePacketData(PacketBuffer reader) throws IOException {
	}

	@Override
	public void processPacket(INetHandler reader) {
		switch (this.action){
		case OPEN:
			Minecraft.getMinecraft().displayGuiScreen(new GuiReward(1, this.palier, RewardManager.rewardFree, RewardManager.rewardPremium, RewardManager.rewardPremium2, isPremium));
			break;
		case CLEAR:
			RewardManager.clear();
			break;
		case REGISTER_FREE:
			RewardManager.addToFree(this.item);
			break;
		case REGISTER_PREMIUM:
			RewardManager.addToPremium(this.item);
			break;
		case REGISTER_PREMIUM_2:
			RewardManager.addToPremium2(this.item);
			break;
		case OPEN_ADD:
			Minecraft.getMinecraft().displayGuiScreen(new GuiAddReward());
			break;
		case OPEN_EDIT:
			Minecraft.getMinecraft().displayGuiScreen(new GuiEditReward(this.palierInt, this.name, this.image, this.money, this.command, this.premium, this.rarity, this.type, this.table, this.id));
			break;
		case OPEN_CHALLENGE:
			Minecraft.getMinecraft().displayGuiScreen(new GuiChallenge(weeksChallenge, paliersChallenge, starsChallenge, isPremium));
			break;
		case OPEN_INVENTORY:
			Vigoria.getInstance().getClientProfile().setStars(starsChallenge);
			Vigoria.getInstance().getClientProfile().setPalier(paliersChallenge);
			Vigoria.getInstance().getClientProfile().setPremium(isPremium);
			break;
		default:
			break;
		}
	}
}
