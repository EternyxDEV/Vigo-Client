package net.minecraft.item;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;

import fr.vigoria.client.SacBombe.ItemSacBombe;
import fr.vigoria.client.dynamite.ItemDynamite;
import fr.vigoria.client.enchantments.EnchantmentUtils;
import fr.vigoria.client.fishings.items.ItemFishHook;
import fr.vigoria.client.fishings.items.ItemWorm;
import fr.vigoria.client.items.*;
import fr.vigoria.client.items.foods.*;
import fr.vigoria.client.items.pearls.ItemPrenitePearl;
import fr.vigoria.client.items.tools.*;
import fr.vigoria.client.powder.ItemMayaPowder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWood;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionHelper;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.RegistryNamespaced;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public class Item
{
    public static final RegistryNamespaced itemRegistry = new RegistryNamespaced();
    protected static final UUID field_111210_e = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
    private CreativeTabs tabToDisplayOn;

    /** The RNG used by the Item subclasses. */
    protected static Random itemRand = new Random();

    /** Maximum size of the stack. */
    protected int maxStackSize = 64;

    /** Maximum damage an item can handle. */
    private int maxDamage;

    /** If true, render the object in full 3D, like weapons and tools. */
    protected boolean bFull3D;

    /**
     * Some items (like dyes) have multiple subtypes on same item, this is field define this behavior
     */
    protected boolean hasSubtypes;
    private Item containerItem;
    private String potionEffect;

    /** The unlocalized name of this item. */
    private String unlocalizedName;

    /** Icon index in the icons table. */
    protected IIcon itemIcon;

    /** The string associated with this Item's Icon. */
    protected String iconString;
    private static final String __OBFID = "CL_00000041";

    public static int getIdFromItem(Item p_150891_0_)
    {
        return p_150891_0_ == null ? 0 : itemRegistry.getIDForObject(p_150891_0_);
    }

    public static Item getItemById(int p_150899_0_)
    {
        return (Item)itemRegistry.getObjectForID(p_150899_0_);
    }

    public static Item getItemFromBlock(Block p_150898_0_)
    {
        return getItemById(Block.getIdFromBlock(p_150898_0_));
    }

    public static void registerItems()
    {
        itemRegistry.addObject(256, "iron_shovel", (new ItemSpade(Item.ToolMaterial.IRON)).setUnlocalizedName("shovelIron").setTextureName("iron_shovel"));
        itemRegistry.addObject(257, "iron_pickaxe", (new ItemPickaxe(Item.ToolMaterial.IRON)).setUnlocalizedName("pickaxeIron").setTextureName("iron_pickaxe"));
        itemRegistry.addObject(258, "iron_axe", (new ItemAxe(Item.ToolMaterial.IRON)).setUnlocalizedName("hatchetIron").setTextureName("iron_axe"));
        itemRegistry.addObject(259, "flint_and_steel", (new ItemFlintAndSteel()).setUnlocalizedName("flintAndSteel").setTextureName("flint_and_steel"));
        itemRegistry.addObject(260, "apple", (new ItemFood(4, 0.3F, false)).setUnlocalizedName("apple").setTextureName("apple"));
        itemRegistry.addObject(261, "bow", (new ItemBow() {
            @Override
            public IIcon getIcon(ItemStack stack, int renderPass, EntityPlayer player, ItemStack usingItem, int useRemaining) {
                return null;
            }
        }).setUnlocalizedName("bow").setTextureName("bow"));
        itemRegistry.addObject(262, "arrow", (new Item()).setUnlocalizedName("arrow").setCreativeTab(CreativeTabs.tabCombat).setTextureName("arrow"));
        itemRegistry.addObject(263, "coal", (new ItemCoal()).setUnlocalizedName("coal").setTextureName("coal"));
        itemRegistry.addObject(264, "diamond", (new Item()).setUnlocalizedName("diamond").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("diamond"));
        itemRegistry.addObject(265, "iron_ingot", (new Item()).setUnlocalizedName("ingotIron").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("iron_ingot"));
        itemRegistry.addObject(266, "gold_ingot", (new Item()).setUnlocalizedName("ingotGold").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gold_ingot"));
        itemRegistry.addObject(267, "iron_sword", (new ItemSword(Item.ToolMaterial.IRON)).setUnlocalizedName("swordIron").setTextureName("iron_sword"));
        itemRegistry.addObject(268, "wooden_sword", (new ItemSword(Item.ToolMaterial.WOOD)).setUnlocalizedName("swordWood").setTextureName("wood_sword"));
        itemRegistry.addObject(269, "wooden_shovel", (new ItemSpade(Item.ToolMaterial.WOOD)).setUnlocalizedName("shovelWood").setTextureName("wood_shovel"));
        itemRegistry.addObject(270, "wooden_pickaxe", (new ItemPickaxe(Item.ToolMaterial.WOOD)).setUnlocalizedName("pickaxeWood").setTextureName("wood_pickaxe"));
        itemRegistry.addObject(271, "wooden_axe", (new ItemAxe(Item.ToolMaterial.WOOD)).setUnlocalizedName("hatchetWood").setTextureName("wood_axe"));
        itemRegistry.addObject(272, "stone_sword", (new ItemSword(Item.ToolMaterial.STONE)).setUnlocalizedName("swordStone").setTextureName("stone_sword"));
        itemRegistry.addObject(273, "stone_shovel", (new ItemSpade(Item.ToolMaterial.STONE)).setUnlocalizedName("shovelStone").setTextureName("stone_shovel"));
        itemRegistry.addObject(274, "stone_pickaxe", (new ItemPickaxe(Item.ToolMaterial.STONE)).setUnlocalizedName("pickaxeStone").setTextureName("stone_pickaxe"));
        itemRegistry.addObject(275, "stone_axe", (new ItemAxe(Item.ToolMaterial.STONE)).setUnlocalizedName("hatchetStone").setTextureName("stone_axe"));
        itemRegistry.addObject(276, "diamond_sword", (new ItemSword(Item.ToolMaterial.DIAMOND)).setUnlocalizedName("swordDiamond").setTextureName("diamond_sword"));
        itemRegistry.addObject(277, "diamond_shovel", (new ItemSpade(Item.ToolMaterial.DIAMOND)).setUnlocalizedName("shovelDiamond").setTextureName("diamond_shovel"));
        itemRegistry.addObject(278, "diamond_pickaxe", (new ItemPickaxe(Item.ToolMaterial.DIAMOND)).setUnlocalizedName("pickaxeDiamond").setTextureName("diamond_pickaxe"));
        itemRegistry.addObject(279, "diamond_axe", (new ItemAxe(Item.ToolMaterial.DIAMOND)).setUnlocalizedName("hatchetDiamond").setTextureName("diamond_axe"));
        itemRegistry.addObject(280, "stick", (new Item()).setFull3D().setUnlocalizedName("stick").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("stick"));
        itemRegistry.addObject(281, "bowl", (new Item()).setUnlocalizedName("bowl").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("bowl"));
        itemRegistry.addObject(282, "mushroom_stew", (new ItemSoup(6)).setUnlocalizedName("mushroomStew").setTextureName("mushroom_stew"));
        itemRegistry.addObject(283, "golden_sword", (new ItemSword(Item.ToolMaterial.GOLD)).setUnlocalizedName("swordGold").setTextureName("gold_sword"));
        itemRegistry.addObject(284, "golden_shovel", (new ItemSpade(Item.ToolMaterial.GOLD)).setUnlocalizedName("shovelGold").setTextureName("gold_shovel"));
        itemRegistry.addObject(285, "golden_pickaxe", (new ItemPickaxe(Item.ToolMaterial.GOLD)).setUnlocalizedName("pickaxeGold").setTextureName("gold_pickaxe"));
        itemRegistry.addObject(286, "golden_axe", (new ItemAxe(Item.ToolMaterial.GOLD)).setUnlocalizedName("hatchetGold").setTextureName("gold_axe"));
        itemRegistry.addObject(287, "string", (new ItemReed(Blocks.tripwire)).setUnlocalizedName("string").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("string"));
        itemRegistry.addObject(288, "feather", (new Item()).setUnlocalizedName("feather").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("feather"));
        itemRegistry.addObject(289, "gunpowder", (new Item()).setUnlocalizedName("sulphur").setPotionEffect(PotionHelper.gunpowderEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gunpowder"));
        itemRegistry.addObject(290, "wooden_hoe", (new ItemHoe(Item.ToolMaterial.WOOD)).setUnlocalizedName("hoeWood").setTextureName("wood_hoe"));
        itemRegistry.addObject(291, "stone_hoe", (new ItemHoe(Item.ToolMaterial.STONE)).setUnlocalizedName("hoeStone").setTextureName("stone_hoe"));
        itemRegistry.addObject(292, "iron_hoe", (new ItemHoe(Item.ToolMaterial.IRON)).setUnlocalizedName("hoeIron").setTextureName("iron_hoe"));
        itemRegistry.addObject(293, "diamond_hoe", (new ItemHoe(Item.ToolMaterial.DIAMOND)).setUnlocalizedName("hoeDiamond").setTextureName("diamond_hoe"));
        itemRegistry.addObject(294, "golden_hoe", (new ItemHoe(Item.ToolMaterial.GOLD)).setUnlocalizedName("hoeGold").setTextureName("gold_hoe"));
        itemRegistry.addObject(295, "wheat_seeds", (new ItemSeeds(Blocks.wheat, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("seeds").setTextureName("seeds_wheat"));
        itemRegistry.addObject(296, "wheat", (new Item()).setUnlocalizedName("wheat").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("wheat"));
        itemRegistry.addObject(297, "bread", (new ItemFood(5, 0.6F, false)).setUnlocalizedName("bread").setTextureName("bread"));
        itemRegistry.addObject(298, "leather_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 0)).setUnlocalizedName("helmetCloth").setTextureName("leather_helmet"));
        itemRegistry.addObject(299, "leather_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 1)).setUnlocalizedName("chestplateCloth").setTextureName("leather_chestplate"));
        itemRegistry.addObject(300, "leather_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 2)).setUnlocalizedName("leggingsCloth").setTextureName("leather_leggings"));
        itemRegistry.addObject(301, "leather_boots", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 3)).setUnlocalizedName("bootsCloth").setTextureName("leather_boots"));
        itemRegistry.addObject(302, "chainmail_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 0)).setUnlocalizedName("helmetChain").setTextureName("chainmail_helmet"));
        itemRegistry.addObject(303, "chainmail_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 1)).setUnlocalizedName("chestplateChain").setTextureName("chainmail_chestplate"));
        itemRegistry.addObject(304, "chainmail_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 2)).setUnlocalizedName("leggingsChain").setTextureName("chainmail_leggings"));
        itemRegistry.addObject(305, "chainmail_boots", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 3)).setUnlocalizedName("bootsChain").setTextureName("chainmail_boots"));
        itemRegistry.addObject(306, "iron_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 0)).setUnlocalizedName("helmetIron").setTextureName("iron_helmet"));
        itemRegistry.addObject(307, "iron_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 1)).setUnlocalizedName("chestplateIron").setTextureName("iron_chestplate"));
        itemRegistry.addObject(308, "iron_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 2)).setUnlocalizedName("leggingsIron").setTextureName("iron_leggings"));
        itemRegistry.addObject(309, "iron_boots", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 3)).setUnlocalizedName("bootsIron").setTextureName("iron_boots"));
        itemRegistry.addObject(310, "diamond_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 0)).setUnlocalizedName("helmetDiamond").setTextureName("diamond_helmet"));
        itemRegistry.addObject(311, "diamond_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 1)).setUnlocalizedName("chestplateDiamond").setTextureName("diamond_chestplate"));
        itemRegistry.addObject(312, "diamond_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 2)).setUnlocalizedName("leggingsDiamond").setTextureName("diamond_leggings"));
        itemRegistry.addObject(313, "diamond_boots", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 3)).setUnlocalizedName("bootsDiamond").setTextureName("diamond_boots"));
        itemRegistry.addObject(314, "golden_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 0)).setUnlocalizedName("helmetGold").setTextureName("gold_helmet"));
        itemRegistry.addObject(315, "golden_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 1)).setUnlocalizedName("chestplateGold").setTextureName("gold_chestplate"));
        itemRegistry.addObject(316, "golden_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 2)).setUnlocalizedName("leggingsGold").setTextureName("gold_leggings"));
        itemRegistry.addObject(317, "golden_boots", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 3)).setUnlocalizedName("bootsGold").setTextureName("gold_boots"));
        itemRegistry.addObject(318, "flint", (new Item()).setUnlocalizedName("flint").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("flint"));
        itemRegistry.addObject(319, "porkchop", (new ItemFood(3, 0.3F, true)).setUnlocalizedName("porkchopRaw").setTextureName("porkchop_raw"));
        itemRegistry.addObject(320, "cooked_porkchop", (new ItemFood(8, 0.8F, true)).setUnlocalizedName("porkchopCooked").setTextureName("porkchop_cooked"));
        itemRegistry.addObject(321, "painting", (new ItemHangingEntity(EntityPainting.class)).setUnlocalizedName("painting").setTextureName("painting"));
        itemRegistry.addObject(322, "golden_apple", (new ItemAppleGold(4, 1.2F, false)).setAlwaysEdible().setPotionEffect(Potion.regeneration.id, 5, 1, 1.0F).setUnlocalizedName("appleGold").setTextureName("apple_golden"));
        itemRegistry.addObject(323, "sign", (new ItemSign()).setUnlocalizedName("sign").setTextureName("sign"));
        itemRegistry.addObject(324, "wooden_door", (new ItemDoor(Material.wood)).setUnlocalizedName("doorWood").setTextureName("door_wood"));
        Item var0 = (new ItemBucket(Blocks.air)).setUnlocalizedName("bucket").setMaxStackSize(16).setTextureName("bucket_empty");
        itemRegistry.addObject(325, "bucket", var0);
        itemRegistry.addObject(326, "water_bucket", (new ItemBucket(Blocks.flowing_water)).setUnlocalizedName("bucketWater").setContainerItem(var0).setTextureName("bucket_water"));
        itemRegistry.addObject(327, "lava_bucket", (new ItemBucket(Blocks.flowing_lava)).setUnlocalizedName("bucketLava").setContainerItem(var0).setTextureName("bucket_lava"));
        itemRegistry.addObject(328, "minecart", (new ItemMinecart(0)).setUnlocalizedName("minecart").setTextureName("minecart_normal"));
        itemRegistry.addObject(329, "saddle", (new ItemSaddle()).setUnlocalizedName("saddle").setTextureName("saddle"));
        itemRegistry.addObject(330, "iron_door", (new ItemDoor(Material.iron)).setUnlocalizedName("doorIron").setTextureName("door_iron"));
        itemRegistry.addObject(331, "redstone", (new ItemRedstone()).setUnlocalizedName("redstone").setPotionEffect(PotionHelper.redstoneEffect).setTextureName("redstone_dust"));
        itemRegistry.addObject(332, "snowball", (new ItemSnowball()).setUnlocalizedName("snowball").setTextureName("snowball"));
        itemRegistry.addObject(333, "boat", (new ItemBoat()).setUnlocalizedName("boat").setTextureName("boat"));
        itemRegistry.addObject(334, "leather", (new Item()).setUnlocalizedName("leather").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("leather"));
        itemRegistry.addObject(335, "milk_bucket", (new ItemBucketMilk()).setUnlocalizedName("milk").setContainerItem(var0).setTextureName("bucket_milk"));
        itemRegistry.addObject(336, "brick", (new Item()).setUnlocalizedName("brick").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("brick"));
        itemRegistry.addObject(337, "clay_ball", (new Item()).setUnlocalizedName("clay").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("clay_ball"));
        itemRegistry.addObject(338, "reeds", (new ItemReed(Blocks.reeds)).setUnlocalizedName("reeds").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("reeds"));
        itemRegistry.addObject(339, "paper", (new Item()).setUnlocalizedName("paper").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("paper"));
        itemRegistry.addObject(340, "book", (new ItemBook()).setUnlocalizedName("book").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("book_normal"));
        itemRegistry.addObject(341, "slime_ball", (new Item()).setUnlocalizedName("slimeball").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("slimeball"));
        itemRegistry.addObject(342, "chest_minecart", (new ItemMinecart(1)).setUnlocalizedName("minecartChest").setTextureName("minecart_chest"));
        itemRegistry.addObject(343, "furnace_minecart", (new ItemMinecart(2)).setUnlocalizedName("minecartFurnace").setTextureName("minecart_furnace"));
        itemRegistry.addObject(344, "egg", (new ItemEgg()).setUnlocalizedName("egg").setTextureName("egg"));
        itemRegistry.addObject(345, "compass", (new Item()).setUnlocalizedName("compass").setCreativeTab(CreativeTabs.tabTools).setTextureName("compass"));
        itemRegistry.addObject(346, "fishing_rod", (new ItemFishingRod()).setUnlocalizedName("fishingRod").setTextureName("fishing_rod"));
        itemRegistry.addObject(347, "clock", (new Item()).setUnlocalizedName("clock").setCreativeTab(CreativeTabs.tabTools).setTextureName("clock"));
        itemRegistry.addObject(348, "glowstone_dust", (new Item()).setUnlocalizedName("yellowDust").setPotionEffect(PotionHelper.glowstoneEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("glowstone_dust"));
        itemRegistry.addObject(349, "fish", (new ItemFishFood(false)).setUnlocalizedName("fish").setTextureName("fish_raw").setHasSubtypes(true));
        itemRegistry.addObject(350, "cooked_fished", (new ItemFishFood(true)).setUnlocalizedName("fish").setTextureName("fish_cooked").setHasSubtypes(true));
        itemRegistry.addObject(351, "dye", (new ItemDye()).setUnlocalizedName("dyePowder").setTextureName("dye_powder"));
        itemRegistry.addObject(352, "bone", (new Item()).setUnlocalizedName("bone").setFull3D().setCreativeTab(CreativeTabs.tabMaterials).setTextureName("bone"));
        itemRegistry.addObject(353, "sugar", (new Item()).setUnlocalizedName("sugar").setPotionEffect(PotionHelper.sugarEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("sugar"));
        itemRegistry.addObject(354, "cake", (new ItemReed(Blocks.cake)).setMaxStackSize(1).setUnlocalizedName("cake").setCreativeTab(CreativeTabs.tabFood).setTextureName("cake"));
        itemRegistry.addObject(355, "bed", (new ItemBed()).setMaxStackSize(1).setUnlocalizedName("bed").setTextureName("bed"));
        itemRegistry.addObject(356, "repeater", (new ItemReed(Blocks.unpowered_repeater)).setUnlocalizedName("diode").setCreativeTab(CreativeTabs.tabRedstone).setTextureName("repeater"));
        itemRegistry.addObject(357, "cookie", (new ItemFood(2, 0.1F, false)).setUnlocalizedName("cookie").setTextureName("cookie"));
        itemRegistry.addObject(358, "filled_map", (new ItemMap()).setUnlocalizedName("map").setTextureName("map_filled"));
        itemRegistry.addObject(359, "shears", (new ItemShears()).setUnlocalizedName("shears").setTextureName("shears"));
        itemRegistry.addObject(360, "melon", (new ItemFood(2, 0.3F, false)).setUnlocalizedName("melon").setTextureName("melon"));
        itemRegistry.addObject(361, "pumpkin_seeds", (new ItemSeeds(Blocks.pumpkin_stem, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("seeds_pumpkin").setTextureName("seeds_pumpkin"));
        itemRegistry.addObject(362, "melon_seeds", (new ItemSeeds(Blocks.melon_stem, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("seeds_melon").setTextureName("seeds_melon"));
        itemRegistry.addObject(363, "beef", (new ItemFood(3, 0.3F, true)).setUnlocalizedName("beefRaw").setTextureName("beef_raw"));
        itemRegistry.addObject(364, "cooked_beef", (new ItemFood(8, 0.8F, true)).setUnlocalizedName("beefCooked").setTextureName("beef_cooked"));
        itemRegistry.addObject(365, "chicken", (new ItemFood(2, 0.3F, true)).setPotionEffect(Potion.hunger.id, 30, 0, 0.3F).setUnlocalizedName("chickenRaw").setTextureName("chicken_raw"));
        itemRegistry.addObject(366, "cooked_chicken", (new ItemFood(6, 0.6F, true)).setUnlocalizedName("chickenCooked").setTextureName("chicken_cooked"));
        itemRegistry.addObject(367, "rotten_flesh", (new ItemFood(4, 0.1F, true)).setPotionEffect(Potion.hunger.id, 30, 0, 0.8F).setUnlocalizedName("rottenFlesh").setTextureName("rotten_flesh"));
        itemRegistry.addObject(368, "ender_pearl", (new ItemEnderPearl()).setUnlocalizedName("enderPearl").setTextureName("ender_pearl"));
        itemRegistry.addObject(369, "blaze_rod", (new Item()).setUnlocalizedName("blazeRod").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("blaze_rod"));
        itemRegistry.addObject(370, "ghast_tear", (new Item()).setUnlocalizedName("ghastTear").setPotionEffect(PotionHelper.ghastTearEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("ghast_tear"));
        itemRegistry.addObject(371, "gold_nugget", (new Item()).setUnlocalizedName("goldNugget").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gold_nugget"));
        itemRegistry.addObject(372, "nether_wart", (new ItemSeeds(Blocks.nether_wart, Blocks.soul_sand)).setUnlocalizedName("netherStalkSeeds").setPotionEffect("+4").setTextureName("nether_wart"));
        itemRegistry.addObject(373, "potion", (new ItemPotion()).setUnlocalizedName("potion").setTextureName("potion"));
        itemRegistry.addObject(374, "glass_bottle", (new ItemGlassBottle()).setUnlocalizedName("glassBottle").setTextureName("potion_bottle_empty"));
        itemRegistry.addObject(375, "spider_eye", (new ItemFood(2, 0.8F, false)).setPotionEffect(Potion.poison.id, 5, 0, 1.0F).setUnlocalizedName("spiderEye").setPotionEffect(PotionHelper.spiderEyeEffect).setTextureName("spider_eye"));
        itemRegistry.addObject(376, "fermented_spider_eye", (new Item()).setUnlocalizedName("fermentedSpiderEye").setPotionEffect(PotionHelper.fermentedSpiderEyeEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("spider_eye_fermented"));
        itemRegistry.addObject(377, "blaze_powder", (new Item()).setUnlocalizedName("blazePowder").setPotionEffect(PotionHelper.blazePowderEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("blaze_powder"));
        itemRegistry.addObject(378, "magma_cream", (new Item()).setUnlocalizedName("magmaCream").setPotionEffect(PotionHelper.magmaCreamEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("magma_cream"));
        itemRegistry.addObject(379, "brewing_stand", (new ItemReed(Blocks.brewing_stand)).setUnlocalizedName("brewingStand").setCreativeTab(CreativeTabs.tabBrewing).setTextureName("brewing_stand"));
        itemRegistry.addObject(380, "cauldron", (new ItemReed(Blocks.cauldron)).setUnlocalizedName("cauldron").setCreativeTab(CreativeTabs.tabBrewing).setTextureName("cauldron"));
        itemRegistry.addObject(381, "ender_eye", (new ItemEnderEye()).setUnlocalizedName("eyeOfEnder").setTextureName("ender_eye"));
        itemRegistry.addObject(382, "speckled_melon", (new Item()).setUnlocalizedName("speckledMelon").setPotionEffect(PotionHelper.speckledMelonEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("melon_speckled"));
        itemRegistry.addObject(383, "spawn_egg", (new ItemMonsterPlacer()).setUnlocalizedName("monsterPlacer").setTextureName("spawn_egg"));
        itemRegistry.addObject(384, "experience_bottle", (new ItemExpBottle()).setUnlocalizedName("expBottle").setTextureName("experience_bottle"));
        itemRegistry.addObject(385, "fire_charge", (new ItemFireball()).setUnlocalizedName("fireball").setTextureName("fireball"));
        itemRegistry.addObject(386, "writable_book", (new ItemWritableBook()).setUnlocalizedName("writingBook").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("book_writable"));
        itemRegistry.addObject(387, "written_book", (new ItemEditableBook()).setUnlocalizedName("writtenBook").setTextureName("book_written").setMaxStackSize(16));
        itemRegistry.addObject(388, "emerald", (new Item()).setUnlocalizedName("emerald").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("emerald"));
        itemRegistry.addObject(389, "item_frame", (new ItemHangingEntity(EntityItemFrame.class)).setUnlocalizedName("frame").setTextureName("item_frame"));
        itemRegistry.addObject(390, "flower_pot", (new ItemReed(Blocks.flower_pot)).setUnlocalizedName("flowerPot").setCreativeTab(CreativeTabs.tabDecorations).setTextureName("flower_pot"));
        itemRegistry.addObject(391, "carrot", (new ItemSeedFood(4, 0.6F, Blocks.carrots, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("carrots").setTextureName("carrot"));
        itemRegistry.addObject(392, "potato", (new ItemSeedFood(1, 0.3F, Blocks.potatoes, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("potato").setTextureName("potato"));
        itemRegistry.addObject(393, "baked_potato", (new ItemFood(6, 0.6F, false)).setUnlocalizedName("potatoBaked").setTextureName("potato_baked"));
        itemRegistry.addObject(394, "poisonous_potato", (new ItemFood(2, 0.3F, false)).setPotionEffect(Potion.poison.id, 5, 0, 0.6F).setUnlocalizedName("potatoPoisonous").setTextureName("potato_poisonous"));
        itemRegistry.addObject(395, "map", (new ItemEmptyMap()).setUnlocalizedName("emptyMap").setTextureName("map_empty"));
        itemRegistry.addObject(396, "golden_carrot", (new ItemFood(6, 1.2F, false)).setUnlocalizedName("carrotGolden").setPotionEffect(PotionHelper.goldenCarrotEffect).setTextureName("carrot_golden"));
        itemRegistry.addObject(397, "skull", (new ItemSkull()).setUnlocalizedName("skull").setTextureName("skull"));
        itemRegistry.addObject(398, "carrot_on_a_stick", (new ItemCarrotOnAStick()).setUnlocalizedName("carrotOnAStick").setTextureName("carrot_on_a_stick"));
        itemRegistry.addObject(399, "nether_star", (new ItemSimpleFoiled()).setUnlocalizedName("netherStar").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("nether_star"));
        itemRegistry.addObject(400, "pumpkin_pie", (new ItemFood(8, 0.3F, false)).setUnlocalizedName("pumpkinPie").setCreativeTab(CreativeTabs.tabFood).setTextureName("pumpkin_pie"));
        itemRegistry.addObject(401, "fireworks", (new ItemFirework()).setUnlocalizedName("fireworks").setTextureName("fireworks"));
        itemRegistry.addObject(402, "firework_charge", (new ItemFireworkCharge()).setUnlocalizedName("fireworksCharge").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("fireworks_charge"));
        itemRegistry.addObject(403, "enchanted_book", (new ItemEnchantedBook()).setMaxStackSize(1).setUnlocalizedName("enchantedBook").setTextureName("book_enchanted"));
        itemRegistry.addObject(404, "comparator", (new ItemReed(Blocks.unpowered_comparator)).setUnlocalizedName("comparator").setCreativeTab(CreativeTabs.tabRedstone).setTextureName("comparator"));
        itemRegistry.addObject(405, "netherbrick", (new Item()).setUnlocalizedName("netherbrick").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("netherbrick"));
        itemRegistry.addObject(406, "quartz", (new Item()).setUnlocalizedName("netherquartz").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("quartz"));
        itemRegistry.addObject(407, "tnt_minecart", (new ItemMinecart(3)).setUnlocalizedName("minecartTnt").setTextureName("minecart_tnt"));
        itemRegistry.addObject(408, "hopper_minecart", (new ItemMinecart(5)).setUnlocalizedName("minecartHopper").setTextureName("minecart_hopper"));
        itemRegistry.addObject(417, "iron_horse_armor", (new Item()).setUnlocalizedName("horsearmormetal").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("iron_horse_armor"));
        itemRegistry.addObject(418, "golden_horse_armor", (new Item()).setUnlocalizedName("horsearmorgold").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gold_horse_armor"));
        itemRegistry.addObject(419, "diamond_horse_armor", (new Item()).setUnlocalizedName("horsearmordiamond").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("diamond_horse_armor"));
        itemRegistry.addObject(420, "lead", (new ItemLead()).setUnlocalizedName("leash").setTextureName("lead"));
        itemRegistry.addObject(421, "name_tag", (new ItemNameTag()).setUnlocalizedName("nameTag").setTextureName("name_tag"));
        itemRegistry.addObject(422, "command_block_minecart", (new ItemMinecart(6)).setUnlocalizedName("minecartCommandBlock").setTextureName("minecart_command_block").setCreativeTab((CreativeTabs)null));
        itemRegistry.addObject(2256, "record_13", (new ItemRecord("13")).setUnlocalizedName("record").setTextureName("record_13"));
        itemRegistry.addObject(2257, "record_cat", (new ItemRecord("cat")).setUnlocalizedName("record").setTextureName("record_cat"));
        itemRegistry.addObject(2258, "record_blocks", (new ItemRecord("blocks")).setUnlocalizedName("record").setTextureName("record_blocks"));
        itemRegistry.addObject(2259, "record_chirp", (new ItemRecord("chirp")).setUnlocalizedName("record").setTextureName("record_chirp"));
        itemRegistry.addObject(2260, "record_far", (new ItemRecord("far")).setUnlocalizedName("record").setTextureName("record_far"));
        itemRegistry.addObject(2261, "record_mall", (new ItemRecord("mall")).setUnlocalizedName("record").setTextureName("record_mall"));
        itemRegistry.addObject(2262, "record_mellohi", (new ItemRecord("mellohi")).setUnlocalizedName("record").setTextureName("record_mellohi"));
        itemRegistry.addObject(2263, "record_stal", (new ItemRecord("stal")).setUnlocalizedName("record").setTextureName("record_stal"));
        itemRegistry.addObject(2264, "record_strad", (new ItemRecord("strad")).setUnlocalizedName("record").setTextureName("record_strad"));
        itemRegistry.addObject(2265, "record_ward", (new ItemRecord("ward")).setUnlocalizedName("record").setTextureName("record_ward"));
        itemRegistry.addObject(2266, "record_11", (new ItemRecord("11")).setUnlocalizedName("record").setTextureName("record_11"));
        itemRegistry.addObject(2267, "record_wait", (new ItemRecord("wait")).setUnlocalizedName("record").setTextureName("record_wait"));

        //Vigoria
		itemRegistry.addObject(2269, "prenite_ingot", (new Item()).setUnlocalizedName("prenite_ingot").setTextureName("prenite_ingot").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2270, "sylvanite_ingot", (new Item()).setUnlocalizedName("sylvanite_ingot").setTextureName("sylvanite_ingot").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2271, "bornite_ingot", (new Item()).setUnlocalizedName("bornite_ingot").setTextureName("topaze_ingot").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2272, "vigornite_ingot", (new Item()).setUnlocalizedName("vigornite_ingot").setTextureName("vigornite_ingot").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2273, "prenite_sword", (new ItemSword(Item.ToolMaterial.PRENITE)).setUnlocalizedName("prenite_sword").setTextureName("prenite_sword").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2274, "prenite_pickaxe", (new ItemPickaxe(Item.ToolMaterial.PRENITE)).setUnlocalizedName("prenite_pickaxe").setTextureName("prenite_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2275, "prenite_axe", (new ItemAxe(Item.ToolMaterial.PRENITE)).setUnlocalizedName("prenite_axe").setTextureName("prenite_axe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2276, "prenite_shovel", (new ItemSpade(Item.ToolMaterial.PRENITE)).setUnlocalizedName("prenite_shovel").setTextureName("prenite_shovel").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2277, "prenite_hoe", (new ItemHoe(Item.ToolMaterial.PRENITE)).setUnlocalizedName("prenite_hoe").setTextureName("prenite_hoe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2278, "prenite_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.PRENITE, 5, 0)).setUnlocalizedName("prenite_helmet").setTextureName("prenite_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2279, "prenite_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.PRENITE, 5, 1)).setUnlocalizedName("prenite_chestplate").setTextureName("prenite_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2280, "prenite_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.PRENITE, 5, 2)).setUnlocalizedName("prenite_leggings").setTextureName("prenite_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2281, "prenite_boots", (new ItemArmor(ItemArmor.ArmorMaterial.PRENITE, 5, 3)).setUnlocalizedName("prenite_boots").setTextureName("prenite_boots").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2282, "sylvanite_sword", (new ItemSword(Item.ToolMaterial.SYLVANITE)).setUnlocalizedName("sylvanite_sword").setTextureName("sylvanite_sword").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2283, "sylvanite_pickaxe", (new ItemPickaxe(Item.ToolMaterial.SYLVANITE)).setUnlocalizedName("sylvanite_pickaxe").setTextureName("sylvanite_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2284, "sylvanite_axe", (new ItemAxe(Item.ToolMaterial.SYLVANITE)).setUnlocalizedName("sylvanite_axe").setTextureName("sylvanite_axe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2285, "sylvanite_shovel", (new ItemSpade(Item.ToolMaterial.SYLVANITE)).setUnlocalizedName("sylvanite_shovel").setTextureName("sylvanite_shovel").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2286, "sylvanite_hoe", (new ItemHoe(Item.ToolMaterial.SYLVANITE)).setUnlocalizedName("sylvanite_hoe").setTextureName("sylvanite_hoe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2287, "sylvanite_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.SYLVANITE, 6, 0)).setUnlocalizedName("sylvanite_helmet").setTextureName("sylvanite_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2288, "sylvanite_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.SYLVANITE, 6, 1)).setUnlocalizedName("sylvanite_chestplate").setTextureName("sylvanite_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2289, "sylvanite_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.SYLVANITE, 6, 2)).setUnlocalizedName("sylvanite_leggings").setTextureName("sylvanite_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2290, "sylvanite_boots", (new ItemArmor(ItemArmor.ArmorMaterial.SYLVANITE, 6, 3)).setUnlocalizedName("sylvanite_boots").setTextureName("sylvanite_boots").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2291, "bornite_sword", (new ItemSword(Item.ToolMaterial.BORNITE)).setUnlocalizedName("bornite_sword").setTextureName("topaze_sword").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2292, "bornite_pickaxe", (new ItemPickaxe(Item.ToolMaterial.BORNITE)).setUnlocalizedName("bornite_pickaxe").setTextureName("topaze_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2293, "bornite_axe", (new ItemAxe(Item.ToolMaterial.BORNITE)).setUnlocalizedName("bornite_axe").setTextureName("topaze_axe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2294, "bornite_shovel", (new ItemSpade(Item.ToolMaterial.BORNITE)).setUnlocalizedName("bornite_shovel").setTextureName("topaze_shovel").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2295, "bornite_hoe", (new ItemHoe(Item.ToolMaterial.BORNITE)).setUnlocalizedName("bornite_hoe").setTextureName("topaze_hoe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2296, "bornite_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.BORNITE, 7, 0)).setUnlocalizedName("bornite_helmet").setTextureName("topaze_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2297, "bornite_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.BORNITE, 7, 1)).setUnlocalizedName("bornite_chestplate").setTextureName("topaze_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2298, "bornite_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.BORNITE, 7, 2)).setUnlocalizedName("bornite_leggings").setTextureName("topaze_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2299, "bornite_boots", (new ItemArmor(ItemArmor.ArmorMaterial.BORNITE, 7, 3)).setUnlocalizedName("bornite_boots").setTextureName("topaze_boots").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2300, "vigornite_sword", (new ItemSword(Item.ToolMaterial.VIGORNITE)).setUnlocalizedName("vigornite_sword").setTextureName("vigornite_sword").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2301, "vigornite_pickaxe", (new ItemPickaxe(Item.ToolMaterial.VIGORNITE)).setUnlocalizedName("vigornite_pickaxe").setTextureName("vigornite_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2302, "vigornite_axe", (new ItemAxe(Item.ToolMaterial.VIGORNITE)).setUnlocalizedName("vigornite_axe").setTextureName("vigornite_axe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2303, "vigornite_shovel", (new ItemSpade(Item.ToolMaterial.VIGORNITE)).setUnlocalizedName("vigornite_shovel").setTextureName("vigornite_shovel").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2304, "vigornite_hoe", (new ItemHoe(Item.ToolMaterial.VIGORNITE)).setUnlocalizedName("vigornite_hoe").setTextureName("vigornite_hoe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2305, "vigornite_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.VIGORNITE, 9, 0)).setUnlocalizedName("vigornite_helmet").setTextureName("vigornite_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2306, "vigornite_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.VIGORNITE, 9, 1)).setUnlocalizedName("vigornite_chestplate").setTextureName("vigornite_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2307, "vigornite_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.VIGORNITE, 9, 2)).setUnlocalizedName("vigornite_leggings").setTextureName("vigornite_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2308, "vigornite_boots", (new ItemArmor(ItemArmor.ArmorMaterial.VIGORNITE, 9, 3)).setUnlocalizedName("vigornite_boots").setTextureName("vigornite_boots").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2451, "platine_ingot", (new Item()).setUnlocalizedName("platine_ingot").setTextureName("platine_ingot").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2452, "platine_sword", (new ItemSword(Item.ToolMaterial.PLATINE)).setUnlocalizedName("platine_sword").setTextureName("platine_sword").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2453, "platine_pickaxe", (new ItemPickaxe(Item.ToolMaterial.PLATINE)).setUnlocalizedName("platine_pickaxe").setTextureName("platine_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2454, "platine_axe", (new ItemAxe(Item.ToolMaterial.PLATINE)).setUnlocalizedName("platine_axe").setTextureName("platine_axe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2455, "platine_shovel", (new ItemSpade(Item.ToolMaterial.PLATINE)).setUnlocalizedName("platine_shovel").setTextureName("platine_shovel").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2456, "platine_hoe", (new ItemHoe(Item.ToolMaterial.PLATINE)).setUnlocalizedName("platine_hoe").setTextureName("platine_hoe").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2457, "platine_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.PLATINE, 8, 0)).setUnlocalizedName("platine_helmet").setTextureName("platine_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2458, "platine_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.PLATINE, 8, 1)).setUnlocalizedName("platine_chestplate").setTextureName("platine_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2459, "platine_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.PLATINE, 8, 2)).setUnlocalizedName("platine_leggings").setTextureName("platine_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2460, "platine_boots", (new ItemArmor(ItemArmor.ArmorMaterial.PLATINE, 8, 3)).setUnlocalizedName("platine_boots").setTextureName("platine_boots").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2461, "platine_dust", (new Item()).setUnlocalizedName("platine_dust").setTextureName("platine_dust").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2311, "friofrio", new fr.vigoria.client.items.foods.ItemFriofrio().setUnlocalizedName("friofrio").setTextureName("friofrio").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2312, "vigornite_tools", new fr.vigoria.client.items.tools.ItemMultiTools(ToolMaterial.VIGORNITE).setUnlocalizedName("vigornite_tools").setTextureName("vigornite_tools").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2314, "farmeur_helmet", (new ItemArmor(ArmorMaterial.VIGORNITE, 10, 0)).setUnlocalizedName("farmeur_helmet").setTextureName("farmeur_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2315, "farmeur_boots", (new ItemArmor(ItemArmor.ArmorMaterial.VIGORNITE, 10, 3)).setUnlocalizedName("farmeur_boots").setTextureName("farmeur_boots").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2313, "vigornite_dust", (new Item()).setUnlocalizedName("vigornite_dust").setTextureName("vigornite_dust").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2316, "prenite_dust", (new Item()).setUnlocalizedName("prenite_dust").setTextureName("prenite_dust").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2317, "sylvanite_dust", (new Item()).setUnlocalizedName("sylvanite_dust").setTextureName("sylvanite_dust").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2318, "bornite_dust", (new Item()).setUnlocalizedName("bornite_dust").setTextureName("topaze_dust").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2319, "raisin_seeds", (new ItemSeeds(Blocks.raisinb, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("raisin_seeds").setTextureName("raisin_seeds").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2320, "orange_seeds", (new ItemSeeds(Blocks.orangeb, Blocks.farmland, Blocks.terre_fertile)).setUnlocalizedName("orange_seeds").setTextureName("orange_seeds").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2321, "raisin", (new Item()).setUnlocalizedName("raisin").setTextureName("raisin").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2322, "orange", (new Item()).setUnlocalizedName("orange").setTextureName("orange").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2323, "raisin_fermante", (new Item()).setUnlocalizedName("raisin_fermante").setTextureName("raisin_fermante").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2324, "bouteille", (new Item()).setUnlocalizedName("bouteille").setTextureName("bouteille").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2325, "bouteille_de_vin", (new fr.vigoria.client.items.foods.ItemBouteilleVin()).setUnlocalizedName("bouteille_de_vin").setTextureName("bouteille_de_vin"));
		itemRegistry.addObject(2326, "sabre", (new ItemSword(Item.ToolMaterial.SABRE)).setUnlocalizedName("sabre").setTextureName("sabre").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2327, "iron_stick", (new Item()).setUnlocalizedName("iron_stick").setTextureName("iron_stick").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2328, "farmtune", (new fr.vigoria.client.items.ItemFarmtune(Item.ToolMaterial.BORNITE)).setFull3D().setMaxStackSize(1).setUnlocalizedName("farmtune").setTextureName("farmtune").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2329, "sylvanite_key", (new Item()).setUnlocalizedName("sylvanite_key").setTextureName("sylvanite_key").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2330, "bornite_key", (new Item()).setUnlocalizedName("bornite_key").setTextureName("topaze_key").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2331, "vigornite_key", (new Item()).setUnlocalizedName("vigornite_key").setTextureName("vigornite_key").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2332, "fall_potion", new fr.vigoria.client.items.foods.ItemFallPotion().setUnlocalizedName("fall_potion").setTextureName("fall_potion").setCreativeTab(CreativeTabs.tabVigoria));
		
		//Marteau antiCrash co
		itemRegistry.addObject(2333, "marteau", (new Item()).setMaxStackSize(1).setUnlocalizedName("marteau").setTextureName("marteau").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2334, "aventurier_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 11, 0)).setUnlocalizedName("aventurier_helmet").setTextureName("aventurier_helmet").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2335, "aventurier_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 11, 1)).setUnlocalizedName("aventurier_chestplate").setTextureName("aventurier_chestplate").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2336, "aventurier_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 11, 2)).setUnlocalizedName("aventurier_leggings").setTextureName("aventurier_leggings").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2337, "aventurier_boots", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 11, 3)).setUnlocalizedName("aventurier_boots").setTextureName("aventurier_boots").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2338, "levure", (new Item()).setUnlocalizedName("levure").setTextureName("levure").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2340, "sac_aventurier", (new fr.vigoria.client.items.ItemBag()).setUnlocalizedName("sac_aventurier").setTextureName("sac_aventurier").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2351, "sac_pirate", (new fr.vigoria.client.items.ItemBagPirate()).setUnlocalizedName("sac_pirate").setTextureName("sac_pirate").setCreativeTab(CreativeTabs.tabVigoria));

		itemRegistry.addObject(2341, "fragment_or",  (new Item()).setUnlocalizedName("fragment_or").setTextureName("fragment_or").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2342, "piece_or", (new Item()).setUnlocalizedName("piece_or").setTextureName("piece_or").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2343, "dynamite",  new ItemDynamite().setUnlocalizedName("dynamite").setTextureName("dynamite").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2344, "desinfectant", new fr.vigoria.client.items.foods.ItemDesinfectant().setUnlocalizedName("desinfectant").setTextureName("desinfectant"));
		
		itemRegistry.addObject(2345, "picapollo", new fr.vigoria.client.items.foods.ItemPoulet().setAlwaysEdible().setUnlocalizedName("picapollo").setTextureName("picapollo"));
		
		itemRegistry.addObject(2346, "coco", new fr.vigoria.client.items.foods.ItemCoco().setAlwaysEdible().setUnlocalizedName("coco").setTextureName("coco"));
		
		itemRegistry.addObject(2347, "repair_seeds", (new ItemSeeds(Blocks.repair_plants, Blocks.farmland)).setUnlocalizedName("repair_seeds").setTextureName("repair_seeds").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2348, "repair", (new Item()).setUnlocalizedName("repair").setCreativeTab(CreativeTabs.tabVigoria).setTextureName("repair"));

		itemRegistry.addObject(2349, "hammer", (new fr.vigoria.client.items.tools.ItemHammer(Item.ToolMaterial.VIGORNITE, 1, 0)).setUnlocalizedName("hammer").setTextureName("hammer").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2450, "dague", (new ItemSword(ToolMaterial.SYLVANITE)).setUnlocalizedName("dague").setTextureName("dague").setCreativeTab(CreativeTabs.tabVigoria));
		
		itemRegistry.addObject(2352, "pot_confiture_vide", (new Item()).setUnlocalizedName("pot_confiture_vide").setTextureName("pot_confiture_vide").setCreativeTab(CreativeTabs.tabVigoria));
		itemRegistry.addObject(2353, "pot_confiture_plein", (new fr.vigoria.client.items.foods.ItemConfiture()).setUnlocalizedName("pot_confiture_plein").setTextureName("pot_confiture_plein"));

        // --> DreaMzy
        itemRegistry.addObject(2355, "prenite_fishing_rod", (new ItemFishingRod()).setUnlocalizedName("prenite_fishing_rod").setTextureName("prenite_fishing_rod").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2356, "sylvanite_fishing_rod", (new ItemFishingRod()).setUnlocalizedName("sylvanite_fishing_rod").setTextureName("sylvanite_fishing_rod").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2357, "bornite_fishing_rod", (new ItemFishingRod()).setUnlocalizedName("bornite_fishing_rod").setTextureName("topaze_fishing_rod").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2358, "vigornite_fishing_rod", (new ItemFishingRod()).setUnlocalizedName("vigornite_fishing_rod").setTextureName("vigornite_fishing_rod").setCreativeTab(CreativeTabs.tabVigoria));

        itemRegistry.addObject(2359, "small_worm", (new ItemWorm()).setUnlocalizedName("small_worm").setTextureName("small_worm").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2360, "big_worm", (new ItemWorm()).setUnlocalizedName("big_worm").setTextureName("big_worm").setCreativeTab(CreativeTabs.tabVigoria));

        itemRegistry.addObject(2361, "fish_hook", (new ItemFishHook()).setMaxDamage(50).setUnlocalizedName("fish_hook").setTextureName("fish_hook").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2362, "jig", (new ItemFishHook()).setMaxDamage(100).setUnlocalizedName("jig").setTextureName("jig").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2363, "rapala", (new ItemFishHook()).setMaxDamage(150).setUnlocalizedName("rapala").setTextureName("rapala").setCreativeTab(CreativeTabs.tabVigoria));

        itemRegistry.addObject(2364, "prenite_book", (new ItemBook()).setUnlocalizedName("prenite_book").setTextureName("prenite_book").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2365, "sylvanite_book", (new ItemBook()).setUnlocalizedName("sylvanite_book").setTextureName("sylvanite_book").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2366, "bornite_book", (new ItemBook()).setUnlocalizedName("bornite_book").setTextureName("topaze_book").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2367, "vigornite_book", (new ItemBook()).setUnlocalizedName("vigornite_book").setTextureName("vigornite_book").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2368, "prenite_pearl", (new ItemPrenitePearl()).setUnlocalizedName("prenite_pearl").setTextureName("prenite_pearl").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2369, "long_view", (new fr.vigoria.client.items.ItemLongView()).setUnlocalizedName("long_view").setTextureName("long_view").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2370, "mawlers", (new fr.vigoria.client.items.tools.ItemMawlers()).setUnlocalizedName("mawlers").setTextureName("mawlers").setCreativeTab(CreativeTabs.tabVigoria));
       // itemRegistry.addObject(2371, "ore_pickaxe", (new fr.vigoria.client.items.tools.ItemOrePickaxe()).setUnlocalizedName("ore_pickaxe").setTextureName("ore_pickaxe").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2372, "boarding_axe", (new ItemAxe(Item.ToolMaterial.BOARDING_AXE)).setUnlocalizedName("boarding_axe").setTextureName("boarding_axe").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2373, "improved_wine", (new fr.vigoria.client.items.foods.ItemImprovedWine()).setUnlocalizedName("improved_wine").setTextureName("improved_wine").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2374, "heal_stick", (new fr.vigoria.client.items.tools.ItemHealStick()).setUnlocalizedName("heal_stick").setTextureName("heal_stick").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2375, "raspberry", (new Item()).setUnlocalizedName("raspberry").setTextureName("raspberry").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2376, "raspberry_ancestral", (new Item()).setUnlocalizedName("raspberry_ancestral").setTextureName("raspberry_ancestral").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2377, "gooseberry", (new Item()).setUnlocalizedName("gooseberry").setTextureName("gooseberry").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2378, "gooseberry_ancestral", (new Item()).setUnlocalizedName("gooseberry_ancestral").setTextureName("gooseberry_ancestral").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2379, "serpe", (new fr.vigoria.client.items.tools.ItemSerpe(Item.ToolMaterial.SERPE)).setCreativeTab(CreativeTabs.tabVigoria).setUnlocalizedName("serpe").setTextureName("serpe"));
        itemRegistry.addObject(2380, "SacBombe", (new ItemSacBombe()).setUnlocalizedName("SacBombe").setCreativeTab(CreativeTabs.tabVigoria).setTextureName("SacBombe"));
        itemRegistry.addObject(2381, "maya_powder", (new ItemMayaPowder()).setUnlocalizedName("maya_powder").setCreativeTab(CreativeTabs.tabVigoria).setTextureName("maya_powder"));
        itemRegistry.addObject(2382, "harvesting_glove", (new Item()).setUnlocalizedName("harvesting_glove").setTextureName("harvesting_glove").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2383, "old_piece", (new Item()).setUnlocalizedName("old_piece").setTextureName("old_piece").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2384, "cursed_bone", (new Item()).setUnlocalizedName("cursed_bone").setTextureName("cursed_bone").setCreativeTab(CreativeTabs.tabVigoria));
        itemRegistry.addObject(2385, "punch_bow", (new ItemBow() {
            @Override
            public IIcon getIcon(ItemStack stack, int renderPass, EntityPlayer player, ItemStack usingItem, int useRemaining) {
                return null;
            }
        }).setUnlocalizedName("punch_bow").setTextureName("drakmar_bow").setCreativeTab(CreativeTabs.tabVigoria));
        //-------------------------------------------------------------------------------------

		HashSet var1 = Sets.newHashSet(new Block[] {Blocks.air, Blocks.brewing_stand, Blocks.bed, Blocks.nether_wart, Blocks.cauldron, Blocks.flower_pot, Blocks.wheat, Blocks.reeds, Blocks.cake, Blocks.skull, Blocks.piston_head, Blocks.piston_extension, Blocks.lit_redstone_ore, Blocks.powered_repeater, Blocks.pumpkin_stem, Blocks.standing_sign, Blocks.powered_comparator, Blocks.tripwire, Blocks.lit_redstone_lamp, Blocks.melon_stem, Blocks.unlit_redstone_torch, Blocks.unpowered_comparator, Blocks.redstone_wire, Blocks.wall_sign, Blocks.unpowered_repeater, Blocks.iron_door, Blocks.wooden_door});
        Iterator var2 = Block.blockRegistry.getKeys().iterator();

        while (var2.hasNext())
        {
            String var3 = (String)var2.next();
            Block var4 = (Block)Block.blockRegistry.getObject(var3);
            Object var5;

            if (var4 == Blocks.wool)
            {
                var5 = (new ItemCloth(Blocks.wool)).setUnlocalizedName("cloth");
            }
            else if (var4 == Blocks.stained_hardened_clay)
            {
                var5 = (new ItemCloth(Blocks.stained_hardened_clay)).setUnlocalizedName("clayHardenedStained");
            }
            else if (var4 == Blocks.stained_glass)
            {
                var5 = (new ItemCloth(Blocks.stained_glass)).setUnlocalizedName("stainedGlass");
            }
            else if (var4 == Blocks.stained_glass_pane)
            {
                var5 = (new ItemCloth(Blocks.stained_glass_pane)).setUnlocalizedName("stainedGlassPane");
            }
            else if (var4 == Blocks.carpet)
            {
                var5 = (new ItemCloth(Blocks.carpet)).setUnlocalizedName("woolCarpet");
            }
            else if (var4 == Blocks.dirt)
            {
                var5 = (new ItemMultiTexture(Blocks.dirt, Blocks.dirt, BlockDirt.field_150009_a)).setUnlocalizedName("dirt");
            }
            else if (var4 == Blocks.sand)
            {
                var5 = (new ItemMultiTexture(Blocks.sand, Blocks.sand, BlockSand.field_149838_a)).setUnlocalizedName("sand");
            }
            else if (var4 == Blocks.log)
            {
                var5 = (new ItemMultiTexture(Blocks.log, Blocks.log, BlockOldLog.field_150168_M)).setUnlocalizedName("log");
            }
            else if (var4 == Blocks.log2)
            {
                var5 = (new ItemMultiTexture(Blocks.log2, Blocks.log2, BlockNewLog.field_150169_M)).setUnlocalizedName("log");
            }
            else if (var4 == Blocks.planks)
            {
                var5 = (new ItemMultiTexture(Blocks.planks, Blocks.planks, BlockWood.field_150096_a)).setUnlocalizedName("wood");
            }
            else if (var4 == Blocks.monster_egg)
            {
                var5 = (new ItemMultiTexture(Blocks.monster_egg, Blocks.monster_egg, BlockSilverfish.field_150198_a)).setUnlocalizedName("monsterStoneEgg");
            }
            else if (var4 == Blocks.stonebrick)
            {
                var5 = (new ItemMultiTexture(Blocks.stonebrick, Blocks.stonebrick, BlockStoneBrick.field_150142_a)).setUnlocalizedName("stonebricksmooth");
            }
            else if (var4 == Blocks.sandstone)
            {
                var5 = (new ItemMultiTexture(Blocks.sandstone, Blocks.sandstone, BlockSandStone.field_150157_a)).setUnlocalizedName("sandStone");
            }
            else if (var4 == Blocks.quartz_block)
            {
                var5 = (new ItemMultiTexture(Blocks.quartz_block, Blocks.quartz_block, BlockQuartz.field_150191_a)).setUnlocalizedName("quartzBlock");
            }
            else if (var4 == Blocks.stone_slab)
            {
                var5 = (new ItemSlab(Blocks.stone_slab, Blocks.stone_slab, Blocks.double_stone_slab, false)).setUnlocalizedName("stoneSlab");
            }
            else if (var4 == Blocks.double_stone_slab)
            {
                var5 = (new ItemSlab(Blocks.double_stone_slab, Blocks.stone_slab, Blocks.double_stone_slab, true)).setUnlocalizedName("stoneSlab");
            }
            else if (var4 == Blocks.wooden_slab)
            {
                var5 = (new ItemSlab(Blocks.wooden_slab, Blocks.wooden_slab, Blocks.double_wooden_slab, false)).setUnlocalizedName("woodSlab");
            }
            else if (var4 == Blocks.double_wooden_slab)
            {
                var5 = (new ItemSlab(Blocks.double_wooden_slab, Blocks.wooden_slab, Blocks.double_wooden_slab, true)).setUnlocalizedName("woodSlab");
            }
            else if (var4 == Blocks.sapling)
            {
                var5 = (new ItemMultiTexture(Blocks.sapling, Blocks.sapling, BlockSapling.field_149882_a)).setUnlocalizedName("sapling");
            }
            else if (var4 == Blocks.leaves)
            {
                var5 = (new ItemLeaves(Blocks.leaves)).setUnlocalizedName("leaves");
            }
            else if (var4 == Blocks.leaves2)
            {
                var5 = (new ItemLeaves(Blocks.leaves2)).setUnlocalizedName("leaves");
            }
            else if (var4 == Blocks.vine)
            {
                var5 = new ItemColored(Blocks.vine, false);
            }
            else if (var4 == Blocks.tallgrass)
            {
                var5 = (new ItemColored(Blocks.tallgrass, true)).func_150943_a(new String[] {"shrub", "grass", "fern"});
            }
            else if (var4 == Blocks.yellow_flower)
            {
                var5 = (new ItemMultiTexture(Blocks.yellow_flower, Blocks.yellow_flower, BlockFlower.field_149858_b)).setUnlocalizedName("flower");
            }
            else if (var4 == Blocks.red_flower)
            {
                var5 = (new ItemMultiTexture(Blocks.red_flower, Blocks.red_flower, BlockFlower.field_149859_a)).setUnlocalizedName("rose");
            }
            else if (var4 == Blocks.snow_layer)
            {
                var5 = new ItemSnow(Blocks.snow_layer, Blocks.snow_layer);
            }
            else if (var4 == Blocks.waterlily)
            {
                var5 = new ItemLilyPad(Blocks.waterlily);
            }
            else if (var4 == Blocks.piston)
            {
                var5 = new ItemPiston(Blocks.piston);
            }
            else if (var4 == Blocks.sticky_piston)
            {
                var5 = new ItemPiston(Blocks.sticky_piston);
            }
            else if (var4 == Blocks.cobblestone_wall)
            {
                var5 = (new ItemMultiTexture(Blocks.cobblestone_wall, Blocks.cobblestone_wall, BlockWall.field_150092_a)).setUnlocalizedName("cobbleWall");
            }
            else if (var4 == Blocks.anvil)
            {
                var5 = (new ItemAnvilBlock(Blocks.anvil)).setUnlocalizedName("anvil");
            }
            else if (var4 == Blocks.double_plant)
            {
                var5 = (new ItemDoublePlant(Blocks.double_plant, Blocks.double_plant, BlockDoublePlant.field_149892_a)).setUnlocalizedName("doublePlant");
            }
            else
            {
                if (var1.contains(var4))
                {
                    continue;
                }

                var5 = new ItemBlock(var4);
            }

            itemRegistry.addObject(Block.getIdFromBlock(var4), var3, var5);
        }
    }

    public Item setMaxStackSize(int p_77625_1_)
    {
        this.maxStackSize = p_77625_1_;
        return this;
    }

    /**
     * Returns 0 for /terrain.png, 1 for /gui/items.png
     */
    public int getSpriteNumber()
    {
        return 1;
    }

    /**
     * Gets an icon index based on an item's damage value
     */
    public IIcon getIconFromDamage(int p_77617_1_)
    {
        return this.itemIcon;
    }

    /**
     * Returns the icon index of the stack given as argument.
     */
    public final IIcon getIconIndex(ItemStack p_77650_1_)
    {
        return this.getIconFromDamage(p_77650_1_.getItemDamage());
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public boolean onItemUse(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int p_77648_4_, int p_77648_5_, int p_77648_6_, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_)
    {
        return false;
    }

    public float func_150893_a(ItemStack p_150893_1_, Block p_150893_2_)
    {
        return 1.0F;
    }

    /**
     * Called whenever this item is equipped and the right mouse button is pressed. Args: itemStack, world, entityPlayer
     */
    public ItemStack onItemRightClick(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_)
    {
        return p_77659_1_;
    }

    public ItemStack onEaten(ItemStack p_77654_1_, World p_77654_2_, EntityPlayer p_77654_3_)
    {
        return p_77654_1_;
    }

    /**
     * Returns the maximum size of the stack for a specific item.
     */
    public int getItemStackLimit()
    {
        return this.maxStackSize;
    }

    /**
     * Returns the metadata of the block which this Item (ItemBlock) can place
     */
    public int getMetadata(int p_77647_1_)
    {
        return 0;
    }

    public boolean getHasSubtypes()
    {
        return this.hasSubtypes;
    }

    protected Item setHasSubtypes(boolean p_77627_1_)
    {
        this.hasSubtypes = p_77627_1_;
        return this;
    }

    /**
     * Returns the maximum damage an item can take.
     */
    public int getMaxDamage()
    {
        return this.maxDamage;
    }

    /**
     * set max damage of an Item
     */
    protected Item setMaxDamage(int p_77656_1_)
    {
        this.maxDamage = p_77656_1_;
        return this;
    }

    public boolean isDamageable()
    {
        return this.maxDamage > 0 && !this.hasSubtypes;
    }

    /**
     * Current implementations of this method in child classes do not use the entry argument beside ev. They just raise
     * the damage on the stack.
     */
    public boolean hitEntity(ItemStack p_77644_1_, EntityLivingBase p_77644_2_, EntityLivingBase p_77644_3_)
    {
        return false;
    }

    public boolean onBlockDestroyed(ItemStack p_150894_1_, World p_150894_2_, Block p_150894_3_, int p_150894_4_, int p_150894_5_, int p_150894_6_, EntityLivingBase p_150894_7_)
    {
        return false;
    }

    public boolean func_150897_b(Block p_150897_1_)
    {
        return false;
    }

    /**
     * Returns true if the item can be used on the given entity, e.g. shears on sheep.
     */
    public boolean itemInteractionForEntity(ItemStack p_111207_1_, EntityPlayer p_111207_2_, EntityLivingBase p_111207_3_)
    {
        return false;
    }

    /**
     * Sets bFull3D to True and return the object.
     */
    public Item setFull3D()
    {
        this.bFull3D = true;
        return this;
    }

    /**
     * Returns True is the item is renderer in full 3D when hold.
     */
    public boolean isFull3D()
    {
        return this.bFull3D;
    }

    /**
     * Returns true if this item should be rotated by 180 degrees around the Y axis when being held in an entities
     * hands.
     */
    public boolean shouldRotateAroundWhenRendering()
    {
        return false;
    }

    /**
     * Sets the unlocalized name of this item to the string passed as the parameter, prefixed by "item."
     */
    public Item setUnlocalizedName(String p_77655_1_)
    {
        this.unlocalizedName = p_77655_1_;
        return this;
    }

    /**
     * Translates the unlocalized name of this item, but without the .name suffix, so the translation fails and the
     * unlocalized name itself is returned.
     */
    public String getUnlocalizedNameInefficiently(ItemStack p_77657_1_)
    {
        String var2 = this.getUnlocalizedName(p_77657_1_);
        return var2 == null ? "" : StatCollector.translateToLocal(var2);
    }

    /**
     * Returns the unlocalized name of this item.
     */
    public String getUnlocalizedName()
    {
        return "item." + this.unlocalizedName;
    }

    /**
     * Returns the unlocalized name of this item. This version accepts an ItemStack so different stacks can have
     * different names based on their damage or NBT.
     */
    public String getUnlocalizedName(ItemStack p_77667_1_)
    {
        return "item." + this.unlocalizedName;
    }

    public Item setContainerItem(Item p_77642_1_)
    {
        this.containerItem = p_77642_1_;
        return this;
    }

    /**
     * If this returns true, after a recipe involving this item is crafted the container item will be added to the
     * player's inventory instead of remaining in the crafting grid.
     */
    public boolean doesContainerItemLeaveCraftingGrid(ItemStack p_77630_1_)
    {
        return true;
    }

    /**
     * If this function returns true (or the item is damageable), the ItemStack's NBT tag will be sent to the client.
     */
    public boolean getShareTag()
    {
        return true;
    }

    public Item getContainerItem()
    {
        return this.containerItem;
    }

    /**
     * True if this Item has a container item (a.k.a. crafting result)
     */
    public boolean hasContainerItem()
    {
        return this.containerItem != null;
    }

    public int getColorFromItemStack(ItemStack p_82790_1_, int p_82790_2_)
    {
        return 16777215;
    }

    /**
     * Called each tick as long the item is on a player inventory. Uses by maps to check if is on a player hand and
     * update it's contents.
     */
    public void onUpdate(ItemStack p_77663_1_, World p_77663_2_, Entity p_77663_3_, int p_77663_4_, boolean p_77663_5_) {}

    /**
     * Called when item is crafted/smelted. Used only by maps so far.
     */
    public void onCreated(ItemStack p_77622_1_, World p_77622_2_, EntityPlayer p_77622_3_) {}

    /**
     * false for all Items except sub-classes of ItemMapBase
     */
    public boolean isMap()
    {
        return false;
    }

    /**
     * returns the action that specifies what animation to play when the items is being used
     */
    public EnumAction getItemUseAction(ItemStack p_77661_1_)
    {
        return EnumAction.none;
    }

    /**
     * How long it takes to use or consume an item
     */
    public int getMaxItemUseDuration(ItemStack p_77626_1_)
    {
        return 0;
    }

    /**
     * called when the player releases the use item button. Args: itemstack, world, entityplayer, itemInUseCount
     */
    public void onPlayerStoppedUsing(ItemStack p_77615_1_, World p_77615_2_, EntityPlayer p_77615_3_, int p_77615_4_) {}

    /**
     * Sets the string representing this item's effect on a potion when used as an ingredient.
     */
    protected Item setPotionEffect(String p_77631_1_)
    {
        this.potionEffect = p_77631_1_;
        return this;
    }

    public String getPotionEffect(ItemStack p_150896_1_)
    {
        return this.potionEffect;
    }

    public boolean isPotionIngredient(ItemStack p_150892_1_)
    {
        return this.getPotionEffect(p_150892_1_) != null;
    }

    /**
     * allows items to add custom lines of information to the mouseover description
     */
    public void addInformation(ItemStack item, EntityPlayer player, List list, boolean bool) {

        String PREFIX = "&b> ";

		if(item.getItem() == getItemFromBlock(Blocks.fermanteur)) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&6Machine artisanale de fermentation");
                list.add("");
                list.add("&eTransforme le &draisin &een produits fermentés.");
                list.add("&7Indispensable pour les recettes avancées.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == getItemFromBlock(Blocks.bloc_crashco)) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&cBloc ultra-résistant");
                list.add("");
                list.add("&eNe peut être récupéré qu'avec un &bMarteau&e.");
                list.add("&7Protège efficacement vos constructions sensibles.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == getItemFromBlock(Blocks.obsidian_renforce)) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&cBloc ultra-résistant");
                list.add("");
                list.add("&eRésiste jusqu'à &c10 explosions de TNT&e.");
                list.add("&7Idéale pour sécuriser vos bases.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }
		if(item.getItem() == getItemFromBlock(Blocks.obsidian)) {
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&cBloc résistant");
                list.add("");
                list.add("&eRésiste jusqu'à &c5 explosions de TNT&e.");
                list.add("&7Idéale pour sécuriser vos bases.");
                list.add("");
                list.add("&fObtention: &7/Kits Defense");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == getItemFromBlock(Blocks.terre_fertile)) {
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&aSol Enrichi");
                list.add("");
                list.add("&eAccélère la croissance des cultures &a(x2)&e.");
                list.add("&7Idéal pour les fermes intensives.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == getItemFromBlock(Blocks.sylvanite_chest)) {
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&6Capacité");
                list.add("");
                list.add("&eContient autant qu'un &bdouble coffre&e.");
                list.add("&7Compact et extrêmement pratique.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == getItemFromBlock(Blocks.sylvanite_ladder)) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&6Equipements amélioré");
                list.add("");
                list.add("&eCette &aéchelle &eest &62x");
                list.add("&eplus rapide qu'une échelle classique.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

        if(item.getItem() == Items.fall_potion) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&bDivers");
                list.add("");
                list.add("&ePermet de ne pas prendre");
                list.add("&ede &bdégats de chute &ependant &63min&e.");
                list.add("&7Utilise-le stratégiquement dans des zones dangereuses !");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.friofrio) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&bDivers");
                list.add("");
                list.add("&eConfère &bHaste II &ependant &65 minutes&e.");
                list.add("&7Accélère considérablement vos actions.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }
        if(item.getItem() == Items.sabre) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&bArmement");
                list.add("");
                list.add("&eProdigue les effets :");
                list.add("&aNoDebuff &7&oIllimité");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.farmtune) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&eOutils");
                list.add("");
                list.add("&eRécolte et replante &bautomatiquement&e.");
                list.add("&7Optimise votre rendement agricole.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.levure) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&dComposants");
                list.add("");
                list.add("&ePermet la &bfermentation du raisin&e.");
                list.add("&7Utilisée dans les procédés artisanaux..");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.marteau) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&eOutils");
                list.add("");
                list.add("&ePermet de récupérer les blocs &bAnti-CrashCo&e.");
                list.add("&7Indispensable pour leur manipulation.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.desinfectant) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&bDivers");
                list.add("");
                list.add("&eSupprime les effets de &apoison&e.");
                list.add("&7Très utile en combat.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.coco) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&3Consommable");
                list.add("");
                list.add("&eConfère &6Fire Resistance&e pendant &68 minutes&e.");
                list.add("&7Parfait pour les environnements hostiles.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }
        if(item.getItem() == Items.picapollo) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&3Consommable");
                list.add("");
                list.add("&eConfère &cForce&e pendant &68 minutes&e.");
                list.add("&7Parfait pour les environnements hostiles.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() == Items.pot_confiture_plein) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&3Consommable");
                list.add("");
                list.add("&eDonne &6Fire Resistance&e, &5Force&e et &bSpeed II&e.");
                list.add("&eDurée : &62 minutes&e.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() instanceof ItemFishingRod) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&6Equipements amélioré");
                list.add("");
                list.add("&eAméliorable avec des composants spéciaux.");
                list.add("&7&lSneak + Clique-droit &epour l'améliorer.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() instanceof ItemWorm) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&3Consommable");
                list.add("");
                list.add("&ePermet de pêcher des &bpoissons&e.");
                list.add("&cIndispensable pour toute pêche.");
                list.add("");
                list.add("&fObtention: &7Craftable");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

		if(item.getItem() instanceof ItemFishHook) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&3Consommable");
                list.add("");
                list.add("&eAugmente la qualité des récompenses.");
                list.add("&7Idéal pour les pêcheurs expérimentés.");
                list.add("");
                list.add("&fObtention: &7Craftable > Wiki");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }
        if(item.getItem() == Items.boarding_axe) {
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
                list.add(PREFIX + "&4Armes Légendaire");
                list.add("");
                list.add("&eHache légendaire des abordages.");
                list.add("&7Brise les défenses ennemies.");
                list.add("");
                list.add("&fObtention: &7Echangeable au Villages");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }

        if(
                item.getItem() == Items.prenite_book ||
                item.getItem() == Items.sylvanite_book ||
                item.getItem() == Items.bornite_book ||
                item.getItem() == Items.vigornite_book
        ) {

            int percent = (int) EnchantmentUtils.getEnchantabilityBoost(item);
            list.add(""); // spacing
            if (Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)) {
            list.add("");
            list.add(PREFIX + "&ePermet d'augmenter de &a&l" + percent);
            list.add("&ela chance d'obtenir les enchantements&7:");
            list.add("&7- &6Frappe");
            list.add("&7- &6Protection");
            list.add("&7- &6Tranchant (Sharpness)");
            list.add("&7- &6Solidité (Unbreaking)");
            list.add("&7- &6Infinity");
            list.add("");
            } else {
                list.add("&b> &fAppuie sur '&eCTRL&f' pour plus d'infos.");
            }
        }
    }
    
    
    public String getItemStackDisplayName(ItemStack p_77653_1_)
    {
        return ("" + StatCollector.translateToLocal(this.getUnlocalizedNameInefficiently(p_77653_1_) + ".name")).trim();
    }

    public boolean hasEffect(ItemStack p_77636_1_)
    {
        return p_77636_1_.isItemEnchanted();
    }

    /**
     * Return an item rarity from EnumRarity
     */
    public EnumRarity getRarity(ItemStack p_77613_1_)
    {
        return p_77613_1_.isItemEnchanted() ? EnumRarity.rare : EnumRarity.common;
    }

    /**
     * Checks isDamagable and if it cannot be stacked
     */
    public boolean isItemTool(ItemStack p_77616_1_)
    {
        return this.getItemStackLimit() == 1 && this.isDamageable();
    }

    protected MovingObjectPosition getMovingObjectPositionFromPlayer(World p_77621_1_, EntityPlayer p_77621_2_, boolean p_77621_3_)
    {
        float var4 = 1.0F;
        float var5 = p_77621_2_.prevRotationPitch + (p_77621_2_.rotationPitch - p_77621_2_.prevRotationPitch) * var4;
        float var6 = p_77621_2_.prevRotationYaw + (p_77621_2_.rotationYaw - p_77621_2_.prevRotationYaw) * var4;
        double var7 = p_77621_2_.prevPosX + (p_77621_2_.posX - p_77621_2_.prevPosX) * (double)var4;
        double var9 = p_77621_2_.prevPosY + (p_77621_2_.posY - p_77621_2_.prevPosY) * (double)var4 + 1.62D - (double)p_77621_2_.yOffset;
        double var11 = p_77621_2_.prevPosZ + (p_77621_2_.posZ - p_77621_2_.prevPosZ) * (double)var4;
        Vec3 var13 = Vec3.createVectorHelper(var7, var9, var11);
        float var14 = MathHelper.cos(-var6 * 0.017453292F - (float)Math.PI);
        float var15 = MathHelper.sin(-var6 * 0.017453292F - (float)Math.PI);
        float var16 = -MathHelper.cos(-var5 * 0.017453292F);
        float var17 = MathHelper.sin(-var5 * 0.017453292F);
        float var18 = var15 * var16;
        float var20 = var14 * var16;
        double var21 = 5.0D;
        Vec3 var23 = var13.addVector((double)var18 * var21, (double)var17 * var21, (double)var20 * var21);
        return p_77621_1_.func_147447_a(var13, var23, p_77621_3_, !p_77621_3_, false);
    }

    /**
     * Return the enchantability factor of the item, most of the time is based on material.
     */
    public int getItemEnchantability()
    {
        return 0;
    }

    public boolean requiresMultipleRenderPasses()
    {
        return false;
    }

    /**
     * Gets an icon index based on an item's damage value and the given render pass
     */
    public IIcon getIconFromDamageForRenderPass(int p_77618_1_, int p_77618_2_)
    {
        return this.getIconFromDamage(p_77618_1_);
    }

    /**
     * This returns the sub items
     */
    public void getSubItems(Item p_150895_1_, CreativeTabs p_150895_2_, List p_150895_3_)
    {
        p_150895_3_.add(new ItemStack(p_150895_1_, 1, 0));
    }

    /**
     * gets the CreativeTab this item is displayed on
     */
    public CreativeTabs getCreativeTab()
    {
        return this.tabToDisplayOn;
    }

    /**
     * returns this;
     */
    public Item setCreativeTab(CreativeTabs p_77637_1_)
    {
        this.tabToDisplayOn = p_77637_1_;
        return this;
    }

    /**
     * Returns true if players can use this item to affect the world (e.g. placing blocks, placing ender eyes in portal)
     * when not in creative
     */
    public boolean canItemEditBlocks()
    {
        return true;
    }

    /**
     * Return whether this item is repairable in an anvil.
     */
    public boolean getIsRepairable(ItemStack p_82789_1_, ItemStack p_82789_2_)
    {
        return false;
    }

    public void registerIcons(IIconRegister p_94581_1_)
    {
        this.itemIcon = p_94581_1_.registerIcon(this.getIconString());
    }

    /**
     * Gets a map of item attribute modifiers, used by ItemSword to increase hit damage.
     */
    public Multimap getItemAttributeModifiers()
    {
        return HashMultimap.create();
    }

    protected Item setTextureName(String p_111206_1_)
    {
        this.iconString = p_111206_1_;
        return this;
    }

    /**
     * Returns the string associated with this Item's Icon.
     */
    public boolean canHarvestBlock(Block par1Block, ItemStack itemStack)
    {
        return func_150897_b(par1Block);
    }
    protected String getIconString()
    {
        return this.iconString == null ? "MISSING_ICON_ITEM_" + itemRegistry.getIDForObject(this) + "_" + this.unlocalizedName : this.iconString;
    }

    public static enum ToolMaterial{
        WOOD("WOOD", 0, 0, 59, 2.0F, 0.0F, 15),
        STONE("STONE", 1, 1, 131, 4.0F, 1.0F, 5),
        IRON("IRON", 2, 2, 250, 6.0F, 2.0F, 14),
        DIAMOND("DIAMOND", 3, 3, 1561, 8.0F, 3.0F, 10),
        GOLD("GOLD", 4, 0, 32, 12.0F, 0.0F, 22),

        //Vigoria
    	PRENITE("PRENITE", 5, 4, 2000, 7.5F, 4.0F, 10),
    	SYLVANITE("SYLVANITE", 6, 5, 2500, 8.0F, 4.5F, 10),
    	BORNITE("BORNITE", 7, 6, 3000, 8.5F, 5.0F, 10),
		PLATINE("PLATINE", 8, 6, 3250, 9.0F, 5.25F, 10),
		VIGORNITE("VIGORNITE", 9, 6, 3500, 9.5F, 5.5F, 10),
		FARMEUR("FARMEUR", 10, 8, 4000, 25.0f, 6f, 10),
		SABRE("SABRE", 11, 8, 4000, 27.0f, 7f, 10),
		ORE_PICKAXE("ORE_PICKAXE", 12, 2, 250, 6.0F, 2.0F, 14),
		BOARDING_AXE("BOARDING_AXE", 13, 2, 3000, 6.0F, 7.5F, 14),
		SERPE("SERPE", 14, 2, 1700, 12.0F, 0.0F, 0),
        ;

        private final int harvestLevel;
        private final int maxUses;
        private final float efficiencyOnProperMaterial;
        private final float damageVsEntity;
        private final int enchantability;

        private static final Item.ToolMaterial[] $VALUES = new Item.ToolMaterial[]{
                WOOD, STONE, IRON, DIAMOND, GOLD,
                //Vigoria
                PRENITE, SYLVANITE, BORNITE, PLATINE, VIGORNITE, FARMEUR, SABRE, ORE_PICKAXE, BOARDING_AXE, SERPE
        };

        private ToolMaterial(String p_i1874_1_, int p_i1874_2_, int p_i1874_3_, int p_i1874_4_, float p_i1874_5_, float p_i1874_6_, int p_i1874_7_)
        {
            this.harvestLevel = p_i1874_3_;
            this.maxUses = p_i1874_4_;
            this.efficiencyOnProperMaterial = p_i1874_5_;
            this.damageVsEntity = p_i1874_6_;
            this.enchantability = p_i1874_7_;
        }

        public int getMaxUses()
        {
            return this.maxUses;
        }

        public float getEfficiencyOnProperMaterial()
        {
            return this.efficiencyOnProperMaterial;
        }

        public float getDamageVsEntity()
        {
            return this.damageVsEntity;
        }

        public int getHarvestLevel()
        {
            return this.harvestLevel;
        }
      
        public int getEnchantability()
        {
            return this.enchantability;
        }

        public Item func_150995_f() {
            if (this == WOOD) return Item.getItemFromBlock(Blocks.planks);
            if (this == STONE) return Item.getItemFromBlock(Blocks.cobblestone);
            if (this == GOLD) return Items.gold_ingot;
            if (this == IRON) return Items.iron_ingot;
            if (this == PRENITE) return Items.prenite_ingot;
            if (this == SYLVANITE) return Items.sylvanite_ingot;
            if (this == BORNITE) return Items.bornite_ingot;
            if (this == PLATINE) return Items.platine_ingot;
            if (this == VIGORNITE) return Items.vigornite_ingot;
            if (this == DIAMOND) return Items.diamond;
            return null;
        }
    }
}
