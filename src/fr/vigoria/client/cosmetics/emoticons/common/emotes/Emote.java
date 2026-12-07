package fr.vigoria.client.cosmetics.emoticons.common.emotes;

import java.util.Random;

import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorEmoticonsController;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import lombok.Getter;
import net.minecraft.entity.EntityLivingBase;

@Getter
public class Emote {
	
    public final String name, sound;
    public int duration;
    public boolean looping;

    public Emote(String string, int duration, boolean looping) {
    	this(string, duration, looping, null);
    }
    
    public Emote(String string, int duration, boolean looping, String sound) {
        this.name = string;
        this.duration = duration;
        this.looping = looping;
        this.sound = sound;
    }
    
    public boolean hasSound() {
    	if(this.sound != null) return true;
    	return false;
    }

    public boolean stopOnMove() {
        return looping ? false : true;
    }

    public boolean renderCape() {
        return true;
    }

    public void updateEmote(EntityLivingBase entity, AnimatorEmoticonsController animator, int tick) {}

    public void renderEmote(EntityLivingBase entity, BOBJArmature armature, AnimatorEmoticonsController animator, int tick, float partial) {}

    public void progressAnimation(EntityLivingBase entity, BOBJArmature armature, AnimatorEmoticonsController animator, int tick, float partial) {}

    public void startAnimation(AnimatorEmoticonsController animator) {}

    public void stopAnimation(AnimatorEmoticonsController animator) {}

    public float rand(float factor) {
    	Random random = new Random();
        return random.nextFloat() * factor - factor / 2.0F;
    }
}

