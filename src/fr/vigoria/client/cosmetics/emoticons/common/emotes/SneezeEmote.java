package fr.vigoria.client.cosmetics.emoticons.common.emotes;

import javax.vecmath.Vector4f;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorEmoticonsController;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import fr.vigoria.client.cosmetics.emoticons.utils.Time;
import net.minecraft.entity.EntityLivingBase;

public class SneezeEmote
    extends Emote {
    public SneezeEmote(String string, int n, boolean bl) {
        super(string, n, bl);
    }

    @Override
    public void progressAnimation(EntityLivingBase entity, BOBJArmature armature, AnimatorEmoticonsController animator, int tick, float partial)
    {
        super.progressAnimation(entity, armature, animator, tick, partial);

        if (tick == Time.toTicks(121) - 1)
        {
            for (int i = 0; i < 10; i ++)
            {
                Vector4f result = animator.calcPosition(entity, armature.bones.get("head"), 0, 0.125F, 0.25F, partial);

                entity.worldObj.spawnParticle("cloud", result.x, result.y, result.z, this.rand(0.05F), -0.025F, this.rand(0.05F));
            }
        }
    }
}

