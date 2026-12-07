package fr.vigoria.client.shops;

import com.google.common.collect.Lists;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;

import java.util.List;

@Getter
public class ShopManager {

	private static @Getter ShopManager instance;
	private List<Shop> shops;
	private Shop shop;
	private double balance;

	public ShopManager() {
		instance = this;
		this.shops = Lists.newArrayList();
		this.balance = 0.0D;
	}
	
	public void updateShopsInformations(List<Shop> shops, double balance) {
		this.shops = shops;
		this.balance = balance;
	}
	
	public void updateInformations(Shop shop, double balance) {
		this.shop = shop;
		this.balance = balance;
	}
	
	public void sendOpenShopPacket(Shop shop) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.CATEGORIES, shop);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendBuyPacket(ShopItem item, int quantity) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.BUY, this.shop, item, quantity);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSellPacket(ShopItem item, int quantity) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.SELL, this.shop, item, quantity);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSellAllPacket(ShopItem item) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.SELL_ALL, this.shop, item);
		PacketUtils.sendPacket(packet);
	}
}
