package fr.vigoria.client.items.tools;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;

import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemHammer extends ItemPickaxe {

	public static final List<Block> DISABLED_BLOCKS = Lists.newArrayList(
			Blocks.redstone_torch, Blocks.redstone_wire, Blocks.torch,
				Blocks.brown_mushroom, Blocks.red_mushroom, Blocks.stone_button, Blocks.wooden_button,
				Blocks.stone_pressure_plate, Blocks.wooden_pressure_plate, Blocks.tripwire, Blocks.tripwire_hook,
				Blocks.reeds, Blocks.powered_repeater, Blocks.unpowered_repeater, Blocks.rail, Blocks.activator_rail,
				Blocks.detector_rail, Blocks.golden_rail, Blocks.powered_comparator, Blocks.unpowered_comparator,
				Blocks.heavy_weighted_pressure_plate, Blocks.light_weighted_pressure_plate, Blocks.lever,
				Blocks.flower_pot, Blocks.red_flower, Blocks.yellow_flower, Blocks.potatoes, Blocks.wheat,
				Blocks.carrots, Blocks.snow_layer, Blocks.vine, Blocks.waterlily, Blocks.carpet, Blocks.deadbush,
				Blocks.tallgrass, Blocks.double_plant
	);

	public static final List<Block> EXTRA_DISABLED_BLOCKS = Lists.newArrayList(
				Blocks.obsidian, Blocks.bedrock, Blocks.lava, Blocks.flowing_lava, Blocks.water, Blocks.flowing_water
	);

	int breakRadius, breakDepth;

	public ItemHammer(ToolMaterial material, int breakRadius, int breakDepth) {
		super(material);
		this.breakRadius = breakRadius;
		this.breakDepth = breakDepth;
	}

	public boolean onBlockDestroyed(ItemStack item, World world, Block block, int posX, int posY, int posZ, EntityLivingBase entity) {
		if(DISABLED_BLOCKS.contains(block)) {
			return false;
		}
		if (!world.isClient) {
			if (entity instanceof EntityPlayer) {
				EntityPlayer player = (EntityPlayer) entity;
				MovingObjectPosition raytrace = this.raytraceFromEntity(world, player, false, 4.5D);
				if (raytrace == null) {
					return super.onBlockDestroyed(item, world, block, posX, posY, posZ, player);
				} else {
					boolean breaked = super.onBlockDestroyed(item, world, block, posX, posY, posZ, player);
					int sideHit = raytrace.sideHit;
					int xRange = this.breakRadius;
					int yRange = this.breakRadius;
					int zRange = this.breakDepth;

					switch (sideHit) {
						case 0:
						case 1:
							yRange = this.breakDepth;
							zRange = this.breakRadius;
							break;

						case 2:
						case 3:
							xRange = this.breakRadius;
							zRange = this.breakDepth;
							break;

						case 4:
						case 5:
							xRange = this.breakDepth;
							zRange = this.breakRadius;
					}
					for (int xPos = posX - xRange; xPos <= posX + xRange; ++xPos) {
						for (int yPos = posY - yRange; yPos <= posY + yRange; ++yPos) {
							for (int zPos = posZ - zRange; zPos <= posZ + zRange; ++zPos) {
								if (xPos != posX || yPos != posY || zPos != posZ) {
									this.breakExtraBlock(world, xPos, yPos, zPos, player, item);
								}
							}
						}
					}
					return breaked;
				}
			}
		}
		return super.onBlockDestroyed(item, world, block, posX, posY, posZ, entity);
	}

	private void breakExtraBlock(World world, int xPos, int yPos, int zPos, EntityPlayer player, ItemStack item) {
		if (!world.isAirBlock(xPos, yPos, zPos)) {
			Block block = world.getBlock(xPos, yPos, zPos);
			if(!EXTRA_DISABLED_BLOCKS.contains(block)){
				boolean breaked = player.canHarvestBlock(block);
				if(breaked) {
					int meta = world.getBlockMetadata(xPos, yPos, zPos);
					block.harvestBlock(world, player, xPos, yPos, zPos, meta);
					world.setBlockToAir(xPos, yPos, zPos);
					block.onBlockDestroyedByPlayer(world, xPos, yPos, zPos, meta);

				}
			}
		}
	}

	public static MovingObjectPosition raytraceFromEntity(World world, Entity player, boolean flag, double range) {
		float f = 1.0F;
		float f1 = player.prevRotationPitch + (player.rotationPitch - player.prevRotationPitch) * f;
		float f2 = player.prevRotationYaw + (player.rotationYaw - player.prevRotationYaw) * f;
		double d0 = player.prevPosX + (player.posX - player.prevPosX) * (double) f;
		double d1 = player.prevPosY + (player.posY - player.prevPosY) * (double) f;
		if (!world.isClient && player instanceof EntityPlayer) {
			++d1;
		}
		double d2 = player.prevPosZ + (player.posZ - player.prevPosZ) * (double) f;
		Vec3 vec3 = Vec3.createVectorHelper(d0, d1, d2);
		float f3 = MathHelper.cos(-f2 * 0.017453292F - (float) Math.PI);
		float f4 = MathHelper.sin(-f2 * 0.017453292F - (float) Math.PI);
		float f5 = -MathHelper.cos(-f1 * 0.017453292F);
		float f6 = MathHelper.sin(-f1 * 0.017453292F);
		float f7 = f4 * f5;
		float f8 = f3 * f5;
		double d3 = range;
		Vec3 vec31 = vec3.addVector((double) f7 * d3, (double) f6 * d3, (double) f8 * d3);
		return world.func_147447_a(vec3, vec31, flag, !flag, flag);
	}

	public int getItemEnchantability() {
		return 0;
	}
}
