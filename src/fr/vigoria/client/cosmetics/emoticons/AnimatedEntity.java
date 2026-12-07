package fr.vigoria.client.cosmetics.emoticons;

import fr.vigoria.client.cosmetics.emoticons.common.emotes.Emote;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model.AnimatorEmoticonsController;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.entity.EntityLivingBase;

@Getter @Setter
public class AnimatedEntity {

	public String playerName;
	public Emote emoticon;
	public AnimatorEmoticonsController animator;
	public ActionPlayback emoteAction;
	public int emoteTimer;
	public boolean hasSendedPacket;

	public AnimatedEntity(String playerName, Emote emoticon) {
		this.playerName = playerName;
		this.emoticon = emoticon;
		this.emoteTimer = 0;
		this.hasSendedPacket = false;
		setupAnimator();
		setActionEmote(emoticon);
	}

	public void setupAnimator() {
		String animationType = "default";
		this.animator = new AnimatorEmoticonsController(animationType);
		this.animator.fetchAnimation();
	}
	
	public void setActionEmote(Emote emote) {
		if (emote == null) {
			this.emoteAction = null;
			this.animator.setEmote(null);
			return;
		}

		if (this.animator == null) {
			this.setupAnimator();
		}
		
		ActionConfig config = this.animator.config.config.actions.getConfig("emote_" + emote.name);
		this.emoteAction = this.animator.animation.createAction(null, config, emote.looping, 1);

		if(this.emoteAction == null) return;

		this.animator.setEmote(emoteAction);
		emote.startAnimation(this.animator);
	}
	
	public void setEmote(Emote emote, EntityLivingBase entity) {
		if (entity.worldObj.isClient) {
			this.stopAction();
		}

		if (entity.isSneaking() || entity.isRiding()) {
			this.stopAction();
			return;
		}

		this.emoteTimer = 0;
		if (entity.worldObj.isClient) {
			this.setActionEmote(emote);
		}
	}
	
	private void stopAction() {
		if (this.emoticon != null) this.emoticon.stopAnimation(this.animator);
	}
}