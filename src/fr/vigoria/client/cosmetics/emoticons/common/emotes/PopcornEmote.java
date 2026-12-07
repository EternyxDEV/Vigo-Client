package fr.vigoria.client.cosmetics.emoticons.common.emotes;

import javax.vecmath.Vector4f;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorEmoticonsController;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJBone;
import net.minecraft.entity.EntityLivingBase;

public class PopcornEmote extends Emote {
   
	public PopcornEmote(String string, int n, boolean bl) {
        super(string, n, bl);
    }

    public void progressAnimation(EntityLivingBase entity, BOBJArmature armature, AnimatorEmoticonsController animator, int tick, float partial) {
        if (tick == 8 || tick == 32 || tick == 56 || tick == 86) {
            BOBJBone hand = armature.bones.get("low_right_arm.end");
            Vector4f result = animator.calcPosition(entity, hand, 0, 0.15F, 0, partial);
        }
    }

    public void startAnimation(AnimatorEmoticonsController animator) {
        animator.userConfig.meshes.get("popcorn").visible = true;
    }

    public void stopAnimation(AnimatorEmoticonsController animator)
    {
        animator.userConfig.meshes.get("popcorn").visible = false;
    }
}

