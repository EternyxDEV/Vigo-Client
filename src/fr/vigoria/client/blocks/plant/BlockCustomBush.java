package fr.vigoria.client.blocks.plant;

import fr.vigoria.client.utils.Timeable;
import fr.vigoria.client.utils.Utils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import java.util.Random;

public abstract class BlockCustomBush extends BlockBush implements Timeable {

	private IIcon stageOne, stageTwo;
	
	public BlockCustomBush() {
		this.setHardness(0.3F);
		float f = 0.4F;
        this.setBlockBounds(0.5F - f, 0.0F, 0.5F - f, 0.5F + f, f * 2.0F, 0.5F + f);
	}

	public int getRenderType() {
		return 0;
	}
	
	public boolean renderAsNormalBlock() {
		return true;
	}

    protected boolean canPlaceBlockOn(Block block) {
        return block == Blocks.grass || block == Blocks.dirt;
    }

	@Override
    public int getGrowsTime(World world, int posX, int posY, int posZ, float divider) {
    	return world.rand.nextInt((int)(25.0F / divider) + 1);
    }
    
	public void updateTick(World world, int posX, int posY, int posZ, Random random) {
		super.updateTick(world, posX, posY, posZ, random);
		int meta = world.getBlockMetadata(posX, posY, posZ);
		if(meta == 0) {
			if(this.getGrowsTime(world, posX, posY, posZ, 4.0F) == 0) {
				world.setBlock(posX, posY, posZ, this, 1, 2);
			}	
		}	
	}
    
	public boolean canBlockStay(World world, int posX, int posY, int posZ) {
		Block soil = world.getBlock(posX, posY - 1, posZ); 
		if(world.getFullBlockLightValue(posX, posY, posZ) >= 4 && soil != null) {
			if(this.canPlaceBlockOn(soil)) {
				return true;
			}
		}
		return false;
	}
	
	public void onBlockDestroyedByPlayer(World world, int posX, int posY, int posZ, int meta) {
		super.onBlockDestroyedByPlayer(world, posX, posY, posZ, meta);
	}
	
	public void harvestBlock(World world, EntityPlayer player, int posX, int posY, int posZ, int meta) {
		if(meta == 1) {
			ItemStack loot = new ItemStack(this.getDroppedItem(), Utils.randomInt(1, 2));
			this.dropBlockAsItem_do(world, posX, posY, posZ, loot);
			world.setBlock(posX, posY, posZ, this, 0, 2);
		} else {
			world.setBlockToAir(posX, posY, posZ);
			ItemStack seeds = new ItemStack(this.getSeedItem(), 1, 0);
			this.dropBlockAsItem_do(world, posX, posY, posZ, seeds);
		}
	}
	
	public IIcon getIcon(int count, int meta) {
		switch (meta) {
		case 0:
			return this.stageOne;
		case 1:
			return this.stageTwo;
		default:
			return null;
		}
	}
   
	public void registerBlockIcons(IIconRegister registery) {
		this.stageOne = registery.registerIcon(this.getTextureName() + "_one");
		this.stageTwo = registery.registerIcon(this.getTextureName() + "_two");
	}
	
	public Item getItemDropped(int count, Random random, int value) {
		return this.getSeedItem();
	}
	
	public void onNeighborBlockChange(World world, int posX, int posY, int posZ, Block block) {
		super.onNeighborBlockChange(world, posX, posY, posZ, block);
	}
	
	public abstract Item getDroppedItem();
	public abstract Item getSeedItem();
}
