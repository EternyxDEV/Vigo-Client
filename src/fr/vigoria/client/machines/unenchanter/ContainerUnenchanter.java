package fr.vigoria.client.machines.unenchanter;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import java.util.Map;

public class ContainerUnenchanter extends Container {
	
	private IInventory inventory;
	private World theWorld;
	private int posX, posY, posZ;
	private final EntityPlayer thePlayer;
	public final int[] enchantLevels = new int[3];
	public final int[] resultLevels = new int[3];
	public final int[] optionEnchantments = {-1, -1, -1};
	public int optionSeed;

	public ContainerUnenchanter(InventoryPlayer inventoryPlayer, World world, int posX, int posY, int posZ, EntityPlayer player) {	
		this.theWorld = world;
		this.posX = posX;
		this.posY = posY;
		this.posZ = posZ;
		this.thePlayer = player;
		
		this.inventory = new InventoryUnenchanter(this);
		
		//Slots
		this.addSlotToContainer(new SlotUnenchanterEntry(this.inventory, 0, 25, 47));
		// Keep the legacy second machine slot hidden so the server's window layout stays compatible.
		this.addSlotToContainer(new Slot(this.inventory, 1, -1000, -1000) {
			@Override public boolean isItemValid(ItemStack stack) { return false; }
		});

		//Inventaire
		for (int lines = 0; lines < 3; ++lines) {
			for (int columns = 0; columns < 9; ++columns) {
				this.addSlotToContainer(new Slot(inventoryPlayer, columns + lines * 9 + 9, 8 + columns * 18, 84 + lines * 18));
			}
		}
		for (int bar = 0; bar < 9; ++bar) {
			this.addSlotToContainer(new Slot(inventoryPlayer, bar, 8 + bar * 18, 142));
		}
	}

	@Override
	public void addCraftingToCrafters(net.minecraft.inventory.ICrafting crafting) {
		super.addCraftingToCrafters(crafting);
		for (int i = 0; i < 3; i++) {
			crafting.sendProgressBarUpdate(this, i, enchantLevels[i]);
			crafting.sendProgressBarUpdate(this, i + 3, resultLevels[i]);
			crafting.sendProgressBarUpdate(this, i + 7, optionEnchantments[i]);
		}
		crafting.sendProgressBarUpdate(this, 6, optionSeed);
	}

	@Override
	public void detectAndSendChanges() {
		super.detectAndSendChanges();
		for (int i = 0; i < this.crafters.size(); i++) {
			net.minecraft.inventory.ICrafting crafting = (net.minecraft.inventory.ICrafting) this.crafters.get(i);
			for (int option = 0; option < 3; option++) {
				crafting.sendProgressBarUpdate(this, option, enchantLevels[option]);
				crafting.sendProgressBarUpdate(this, option + 3, resultLevels[option]);
				crafting.sendProgressBarUpdate(this, option + 7, optionEnchantments[option]);
			}
			crafting.sendProgressBarUpdate(this, 6, optionSeed);
		}
	}

	@Override
	public void updateProgressBar(int id, int value) {
		if (id >= 0 && id < 3) enchantLevels[id] = value;
		else if (id >= 3 && id < 6) resultLevels[id - 3] = value;
		else if (id == 6) optionSeed = value;
		else if (id >= 7 && id < 10) optionEnchantments[id - 7] = value;
		else super.updateProgressBar(id, value);
	}

	public void processDamageAdded(int option) {
		ItemStack item = this.inventory.getStackInSlot(0);
		if (option < 0 || option > 2 || enchantLevels[option] <= 0 || resultLevels[option] < 1
				|| item == null || !UnenchanterUtils.isValidItem(item)) return;
		int cost = enchantLevels[option];
		int level = resultLevels[option];
		if (this.thePlayer.experienceLevel < cost && !this.thePlayer.capabilities.isCreativeMode) return;
		int enchantmentId = optionEnchantments[option];
		Enchantment selected = enchantmentId >= 0 && enchantmentId < Enchantment.enchantmentsList.length
				? Enchantment.enchantmentsList[enchantmentId] : null;
		if (selected == null || level > selected.getMaxLevel()) return;
		Map<Integer, Integer> enchantments = EnchantmentHelper.getEnchantments(item);
		int existingLevel = enchantments.containsKey(selected.effectId)
				? enchantments.get(selected.effectId) : 0;
		if (existingLevel >= level) return;
		enchantments.put(selected.effectId, level);
		EnchantmentHelper.setEnchantments(enchantments, item);
		this.inventory.setInventorySlotContents(0, item);
		if (!this.thePlayer.capabilities.isCreativeMode) this.thePlayer.addExperienceLevel(-cost);
	}

	public void onContainerClosed(EntityPlayer player) {
		super.onContainerClosed(player);
		if (!this.theWorld.isClient) {
			for (int count = 0; count < this.inventory.getSizeInventory(); ++count) {
				ItemStack item = this.inventory.getStackInSlotOnClosing(count);
				if (item != null) {
					player.dropPlayerItemWithRandomChoice(item, false);
				}
			}
		}
	}

	public boolean canInteractWith(EntityPlayer player) {
		return this.theWorld.getBlock(this.posX, this.posY, this.posZ) != Blocks.unenchanter ? false : player.getDistanceSq((double) this.posX + 0.5D, (double) this.posY + 0.5D, (double) this.posZ + 0.5D) <= 64.0D;
	}

	public ItemStack transferStackInSlot(EntityPlayer player, int slot) {
		ItemStack item = null;
		Slot currentSlot = (Slot) this.inventorySlots.get(slot);
		if (currentSlot != null && currentSlot.getHasStack()) {
			ItemStack currentItem = currentSlot.getStack();
			item = currentItem.copy();
			if(slot <= 1) {
				if (!this.mergeItemStack(currentItem, 2, 38, true)) {
					return null;
				}
			} else {
				if(UnenchanterUtils.isValidItem(currentItem)) {
					if (!this.mergeItemStack(currentItem, 0, 1, true)) {
						return null;
					}
				}
			}
			if (currentItem.stackSize == 0) {
				currentSlot.putStack((ItemStack) null);
			} else {
				currentSlot.onSlotChanged();
			}
			if (currentItem.stackSize == item.stackSize) {
				return null;
			}
			currentSlot.onPickupFromSlot(player, currentItem);
		}

		return item;
	}

}
