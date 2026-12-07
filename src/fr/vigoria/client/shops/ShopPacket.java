package fr.vigoria.client.shops;

import com.google.common.collect.Lists;
import fr.vigoria.client.shops.guis.GuiShop;
import fr.vigoria.client.shops.guis.GuiShopCategories;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

@Getter
public class ShopPacket extends Packet {

	private final ShopManager shopManager = ShopManager.getInstance();
	private ShopPacketAction action;
	private Shop shop;
	private ShopItem item;
	private int quantity;
	
	public ShopPacket() {}

	public ShopPacket(ShopPacketAction action, Shop shop) {
		this.action = action;
		this.shop = shop;
	}
	
	public ShopPacket(ShopPacketAction action, Shop shop, ShopItem item, int quantity) {
		this.action = action;
		this.shop = shop;
		this.item = item;
		this.quantity = quantity;
	}
	
	public ShopPacket(ShopPacketAction action, Shop shop, ShopItem item) {
		this(action, shop, item, 1);
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		ShopPacketAction action = PacketUtils.readSafeEnum(ShopPacketAction.class, reader);
		if(action == ShopPacketAction.OPEN) {
			String name = PacketUtils.readString(reader);
			List<ShopItem> items = Lists.newArrayList();
			int itemsCount = reader.readInt();
			for(int count = 0; count < itemsCount; count++) {
				String uniqueId = PacketUtils.readString(reader);
				ItemStack item = reader.readItemStackFromBuffer();
				double price = reader.readDouble();
				double sellPrice = reader.readDouble();
				boolean buyable = reader.readBoolean();
				boolean sellable = reader.readBoolean();
				ShopItem shopItem = new ShopItem(uniqueId, item, price, sellPrice, buyable, sellable);
				items.add(shopItem);
			}
			double balance = reader.readDouble();
			Shop shop = new Shop(name, items);
			this.shopManager.updateInformations(shop, balance);
			Utils.displayScreen(new GuiShop());
		} else if(action == ShopPacketAction.CATEGORIES) {
			List<Shop> shops = Lists.newArrayList();
			int shopsCount = reader.readInt();
			for(int count = 0; count < shopsCount; count++) {
				ItemStack item = reader.readItemStackFromBuffer();
				String name = PacketUtils.readString(reader);
				Shop shop = new Shop(item, name);
				shops.add(shop);
			}
			double balance = reader.readDouble();
			this.shopManager.updateShopsInformations(shops, balance);
			Utils.displayScreen(new GuiShopCategories());
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(this.action != ShopPacketAction.OPEN) {
			writer.writeStringToBuffer(this.shop.getName());
			if(this.action != ShopPacketAction.CATEGORIES) {
				writer.writeStringToBuffer(this.item.getUniqueId());
				writer.writeInt(this.quantity);
			} 
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
