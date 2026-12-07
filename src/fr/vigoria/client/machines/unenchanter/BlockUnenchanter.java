package fr.vigoria.client.machines.unenchanter;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockUnenchanter extends BlockContainer {

	public BlockUnenchanter() {
		super(Material.rock);
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int getRenderType() {
		return 105;
	}

	public void onBlockPlacedBy(World world, int posX, int posY, int posZ, EntityLivingBase entity, ItemStack item) {
		byte meta = 0;
		int rotation = MathHelper.floor_double((double) (entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
		if (rotation == 0) {
			meta = 2;
		}
		if (rotation == 1) {
			meta = 5;
		}
		if (rotation == 2) {
			meta = 3;
		}
		if (rotation == 3) {
			meta = 4;
		}
		world.setBlockMetadataWithNotify(posX, posY, posZ, meta, 3);
	}
	
	public boolean onBlockActivated(World world, int posX, int posY, int posZ, EntityPlayer player, int i, float j, float k, float l) {
		if (world.isClient) {
			return true;
		} else {
			player.displayUnenchanter(posX, posY, posZ);
			return true;
		}
	}

	@Override
	public TileEntity createNewTileEntity(World world, int meta) {
		return new TileEntityUnenchanter();
	}

	public void registerBlockIcons(IIconRegister p_149651_1_) {
		this.blockIcon = p_149651_1_.registerIcon("stone");
	}
}
