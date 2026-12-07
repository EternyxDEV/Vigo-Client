package fr.vigoria.client.cosmetics.emoticons.skin_n_bones.api.animation.model;

public class ActionConfig {

	public String name = "";
	public boolean clamp;
	public boolean reset;
	public float speed;
	public float fade;
	public int tick;

	public ActionConfig() {
		this.clamp = true;
		this.reset = true;
		this.speed = 1;
		this.fade = 5;
		this.tick = 0;
	}

	public ActionConfig(String name) {
		this.name = name;
		this.clamp = true;
		this.reset = true;
		this.speed = 1;
		this.fade = 5;
		this.tick = 0;
	}

	public ActionConfig clone() {
		ActionConfig config = new ActionConfig(this.name);

		config.clamp = this.clamp;
		config.reset = this.reset;
		config.speed = this.speed;
		config.fade = this.fade;
		config.tick = this.tick;

		return config;
	}

	public boolean isDefault() {
		return this.clamp && this.reset && this.speed == 1 && this.fade == 5 && this.tick == 0;
	}
}