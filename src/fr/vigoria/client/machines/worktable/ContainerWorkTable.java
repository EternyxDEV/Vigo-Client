package fr.vigoria.client.machines.worktable;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerWorkTable extends Container {
	
	private WorkTableManager workbenchManager = WorkTableManager.getInstance();
	private World world;
    public InventoryCrafting craftMatrix;
    public IInventory craftResult;
	private int posX, posY, posZ;
	private InventoryPlayer playerInventory;
	
	public ContainerWorkTable(InventoryPlayer playerInventory, World world, int posX, int posY, int posZ) {
		this.playerInventory = playerInventory;
		this.world = world;
		this.posX = posX;
		this.posY = posY;
		this.posZ = posZ;
		
		//Inventaires
		this.craftMatrix = new InventoryCrafting(this, 5, 5);
		this.craftResult = new InventoryCraftResult();
		
		//Slots
        this.addSlotToContainer(new SlotCrafting(playerInventory.player, this.craftMatrix, this.craftResult, 0, 138, 48));
        
		for (int lines = 0; lines < 5; ++lines) {
			for (int rows = 0; rows < 5; ++rows) {
				this.addSlotToContainer(new Slot(this.craftMatrix, rows + lines * 5, 17 + rows * 18, 12 + lines * 18));
			}
		}
        
		//Inventaire du joueur
		for (int lines = 0; lines < 3; ++lines) {
			for (int columns = 0; columns < 9; ++columns) {
				this.addSlotToContainer(new Slot(playerInventory, columns + lines * 9 + 9, 8 + columns * 18, 110 + lines * 18));
			}
		}
		for (int bar = 0; bar < 9; ++bar) {
			this.addSlotToContainer(new Slot(playerInventory, bar, 8 + bar * 18, 168));
		}
		
        this.onCraftMatrixChanged(this.craftMatrix);
	}
	
	public void onCraftMatrixChanged(IInventory inventory) {
		this.craftResult.setInventorySlotContents(0, this.workbenchManager.findMatchingRecipe(this.craftMatrix, this.world));
	}
	  
	public void onContainerClosed(EntityPlayer player) {
		super.onContainerClosed(player);
		if (!this.world.isClient) {
			for (int count = 0; count < this.craftMatrix.getSizeInventory(); ++count) {
				ItemStack item = this.craftMatrix.getStackInSlotOnClosing(count);
				if (item != null) {
					player.dropPlayerItemWithRandomChoice(item, false);
				}
			}
		}
	}
	
	public boolean canInteractWith(EntityPlayer player) {
		return this.world.getBlock(this.posX, this.posY, this.posZ) != Blocks.work_table ? false : player.getDistanceSq((double) this.posX + 0.5D, (double) this.posY + 0.5D, (double) this.posZ + 0.5D) <= 64.0D;
	}

	//Shift Inventaires
	public ItemStack transferStackInSlot(EntityPlayer player, int slot) {
		ItemStack item = null;
		Slot currentSlot = (Slot) this.inventorySlots.get(slot);
		if (currentSlot != null && currentSlot.getHasStack()) {
			
			ItemStack currentItem = currentSlot.getStack();
			item = currentItem.copy();
			
			if(slot == 0) {
				if (!this.mergeItemStack(currentItem, 26, 62, true)) {
					return null;
				}
				currentSlot.onSlotChange(currentItem, item);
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
