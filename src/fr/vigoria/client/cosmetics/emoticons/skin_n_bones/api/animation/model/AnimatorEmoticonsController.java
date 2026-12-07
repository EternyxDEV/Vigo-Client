package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model;

import java.util.Map;

import com.google.common.collect.Maps;

import fr.vigoria.client.cosmetics.emoticons.common.EntityEquipmentSlot;
import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationMesh;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class AnimatorEmoticonsController extends fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorController {

	public static final Map<String, ResourceLocation> ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
	public float itemSlotScale = 0;

	public AnimatorEmoticonsController(String animationName) {
		super(animationName);
	}

	public void render(Emote emote, EntityLivingBase entity, double x, double y, double z, int i, float partialTicks) {
		this.e = emote;
		this.render(entity, x, y, z, i, partialTicks);
		this.e = null;
	}

	public void renderAnimation(EntityLivingBase entity, AnimationMesh mesh, float yaw, float partialTicks) {
		this.updateArmor(entity);

		super.renderAnimation(entity, mesh, yaw, partialTicks);

		if (this.e != null && this.emote != null)  {
			BOBJArmature original = mesh.getArmature();
			BOBJArmature armature = this.animator.useArmature(original);
			this.e.renderEmote(entity, armature, this, (int) this.emote.getTick(0), partialTicks);
		}
	}

	private void updateArmor(EntityLivingBase entity) {
		this.updateArmorSlot("armor_helmet", entity, EntityEquipmentSlot.HEAD);
		this.updateArmorSlot("armor_chest", entity, EntityEquipmentSlot.CHEST);
		this.updateArmorSlot("armor_leggings", entity, EntityEquipmentSlot.LEGS);
		this.updateArmorSlot("armor_feet", entity, EntityEquipmentSlot.FEET);
	}

	private void updateArmorSlot(String id, EntityLivingBase entity, EntityEquipmentSlot slot) {
		AnimationMeshConfig config = this.userConfig.meshes.get(id);

		if (config == null) {
			return;
		}

		ItemStack stack = entity.getEquipmentInSlot(slot.ordinal());

		if (stack != null && stack.getItem() instanceof ItemArmor) {
			ItemArmor item = (ItemArmor) stack.getItem();

			config.visible = true;
			config.texture = this.getArmorResource(entity, stack, slot, null);
			config.color = 0xffffffff;
			if (item.hasColor(stack)) {
				config.color = item.getColor(stack);
			}
		} else {
			config.visible = false;
			config.color = 0xffffffff;
		}
	}

	private ResourceLocation getArmorResource(net.minecraft.entity.Entity entity, ItemStack stack, EntityEquipmentSlot slot, String type) {
		ItemArmor item = (ItemArmor) stack.getItem();
		String texture = item.getArmorMaterial().name();
		if(item.getArmorMaterial().equals(ArmorMaterial.CLOTH)) texture = "LEATHER";
		else if(item.getArmorMaterial().equals(ArmorMaterial.CHAIN)) texture = "CHAINMAIL";

		int idx = texture.indexOf(':');
		if (idx != -1) {
			//domain = texture.substring(0, idx);
			texture = texture.substring(idx + 1);
		}

		String armorTexture = "textures/models/armor/" + texture.toLowerCase() + "_layer_" + (isLegSlot(slot) ? 2 : 1) + ".png";
		ResourceLocation resourcelocation = ARMOR_TEXTURE_RES_MAP.get(armorTexture);

		if (resourcelocation == null) {
			resourcelocation = new ResourceLocation(armorTexture);
			ARMOR_TEXTURE_RES_MAP.put(armorTexture, resourcelocation);
		}

		return resourcelocation;
	}

	private boolean isLegSlot(EntityEquipmentSlot slotIn) {
		return slotIn == EntityEquipmentSlot.LEGS;
	}
}

