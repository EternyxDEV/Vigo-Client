package fr.vigoria.client;

import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.battlepass.packets.achievements.CustomAchievement;
import fr.vigoria.client.battlepass.utils.ClientProfile;
import fr.vigoria.client.casino.types.coinflip.CoinFlipManager;
import fr.vigoria.client.casino.types.dogfight.DogFightManager;
import fr.vigoria.client.casino.types.jackpot.JackpotManager;
import fr.vigoria.client.casino.types.rps.RpsManager;
import fr.vigoria.client.citizens.CitizenManager;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.cooldowns.CooldownManager;
import fr.vigoria.client.cosmetics.emoticons.Emoticons;
import fr.vigoria.client.cosmetics.profile.CosmeticsManager;
import fr.vigoria.client.duels.DuelManager;
import fr.vigoria.client.jobs.JobManager;
import fr.vigoria.client.machines.worktable.WorkTableManager;
import fr.vigoria.client.modules.ModuleManager;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.rankings.RankingManager;
import fr.vigoria.client.relations.RelationManager;
import fr.vigoria.client.rewards.RewardManager;
import fr.vigoria.client.reserve.ReserveManager;
import fr.vigoria.client.scoreboards.ScoreboardManager;
import fr.vigoria.client.selections.SelectionManager;
import fr.vigoria.client.settings.SettingsManager;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.sickles.SickleManager;
import fr.vigoria.client.spawners.SpawnerManager;
import fr.vigoria.client.trades.TradeManager;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;

@Getter
public class Vigoria {
	
	private static @Getter Vigoria instance;

	// HAIZEN
	public ReserveManager reserveManager;
	public ClientProfile clientProfile;
	public CustomAchievement customAchievement;
	public CosmeticsManager cosmeticsManager;
	public Emoticons emoticons;
	public @Setter boolean minage;

	public Vigoria() {
		instance = this;

		//Managers
		new ConfigManager();
		new ProfileManager();
		new SelectionManager();
		new AuctionManager();
		new ShopManager();
		new TradeManager();
		new DuelManager();
		new RelationManager();
		new JobManager();
		new CooldownManager();
		new RankingManager();
		new ModuleManager();
		new ScoreboardManager();
		new RpsManager();
		new CoinFlipManager();
		new DogFightManager();
		new JackpotManager();
		new SpawnerManager();
		new SickleManager();
		new CitizenManager();
		new SettingsManager();
		new WorkTableManager();
		new RewardManager();

		// HAIZEN
		this.clientProfile = new ClientProfile();
		this.customAchievement = new CustomAchievement();
		this.cosmeticsManager = new CosmeticsManager();
		this.emoticons = new Emoticons();
		this.reserveManager = new ReserveManager();
		this.minage = false;
	}

	public void displayAchievement(String achievementTitle, String achievementDescription, Integer item) {
		if (Minecraft.getMinecraft().guiAchievement != null) Minecraft.getMinecraft().guiAchievement.displayCustomAchievement(achievementTitle, achievementDescription, new ItemStack(Item.getItemById(item.intValue())));
	}
	
	public void sendChatMessage(String message) {
		try {
			Minecraft.getMinecraft().ingameGUI.getChatGUI().func_146227_a(new ChatComponentText(message));
		} catch (Throwable localThrowable) {
			localThrowable.printStackTrace();
		}
	}

}
