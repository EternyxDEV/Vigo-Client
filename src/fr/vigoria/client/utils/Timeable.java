package fr.vigoria.client.utils;

import net.minecraft.world.World;

public interface Timeable {
	
	int getGrowsTime(World world, int posX, int posY, int posZ, float divider);
}
