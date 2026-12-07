package fr.vigoria.client.items;

import java.util.Set;
import com.google.common.collect.Sets;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemTool;

public class ItemFarmtune extends ItemTool {

    private static final Set block = Sets.newHashSet(new Block[] {Blocks.carrots, Blocks.potatoes, Blocks.wheat, Blocks.nether_wart, Blocks.raisinb, Blocks.orangeb});
	
	private ToolMaterial material;

	private float blockHardness;
    
	public ItemFarmtune(ToolMaterial material) {
        super(1.0F, material, block);
		
		this.material = material;
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabTools);
        this.setMaxDamage(material.getMaxUses());
	}
}
