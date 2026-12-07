package fr.vigoria.client.utils;

import net.arikia.dev.drpc.DiscordEventHandlers;
import net.arikia.dev.drpc.DiscordRPC;
import net.arikia.dev.drpc.DiscordRichPresence;
import net.minecraft.client.Minecraft;

public class DiscordResp {

	public DiscordResp() {
		String applicationId = "1492859964325105664";

		DiscordEventHandlers handlers = new DiscordEventHandlers.Builder()
				.setReadyEventHandler((user) -> {
					System.out.println("[DiscordRPC] -> [ON]");
				})
				.build();

		DiscordRPC.discordInitialize(applicationId, handlers, true);

		new Thread(() -> {
			while (!Thread.currentThread().isInterrupted()) {
				DiscordRPC.discordRunCallbacks();

				try {
					updatePresence();
					Thread.sleep(2000L);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		}, "RPC-Callback-Handler").start();
	}

	private void updatePresence() {
		DiscordRichPresence presence = new DiscordRichPresence();

		presence.startTimestamp = System.currentTimeMillis() / 1000;
		presence.details = "PvP Faction";
		presence.largeImageKey = "logo";
		presence.largeImageText = "vigoria.fr";
		presence.smallImageKey = "logo";
		presence.smallImageText = Minecraft.getMinecraft().getSession().getUsername();

		if (Minecraft.getMinecraft().isSingleplayer()) {
			presence.state = "En Solo";
			presence.partySize = 0;
			presence.partyMax = 0;
		} else if (Minecraft.getMinecraft().theWorld != null && Minecraft.getMinecraft().getNetHandler() != null) {
			presence.state = "En jeu";
			presence.partySize = Minecraft.getMinecraft().getNetHandler().playerInfoList.size();
			presence.partyMax = 500;
		} else {
			presence.state = "Dans les menus";
			presence.partySize = 0;
			presence.partyMax = 0;
		}

		DiscordRPC.discordUpdatePresence(presence);
	}

	public void shutdown() {
		DiscordRPC.discordShutdown();
	}
}