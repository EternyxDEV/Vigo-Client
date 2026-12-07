package fr.vigoria.client.items.tools;

import com.google.common.collect.Sets;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemTool;

import java.util.Set;

public class ItemSerpe extends ItemTool {

	private static final Set<Block> ALLOWED_BLOCKS = Sets.newHashSet(
			Blocks.raspberry_bush, Blocks.gooseberry_bush,
            Blocks.raspberry_ancestral_bush, Blocks.gooseberry_ancestral_bush
	);

	public ItemSerpe(ToolMaterial material) {
		super(3.0F, material, ALLOWED_BLOCKS);
	}
}
