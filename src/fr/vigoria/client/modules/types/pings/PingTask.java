package fr.vigoria.client.modules.types.pings;

import net.minecraft.client.Minecraft;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

public class PingTask implements Runnable {

    private final static Long PING_DELAY = 4000L;
    private final static Long PAUSE_DELAY = 2000L;

    private final SocketAddress address;

    public PingTask() {
        this.address = new InetSocketAddress("google.fr", 80);
    }

    @Override
    public void run() {
        while (Minecraft.getMinecraft().running) {
            try {
                if(!Minecraft.getMinecraft().inGameHasFocus) { //Inutile de faire un ping si le joueur n'est pas concentré sur le jeu
                    Thread.sleep(PAUSE_DELAY);
                    continue;
                }
                Socket socket = new Socket();
                long time = System.currentTimeMillis();

                socket.connect(this.address);
                socket.close();
                Long diff = System.currentTimeMillis() - time;
                int ping = diff.intValue();
                ModulePing.getInstance().setPing(ping);
                Thread.sleep(PING_DELAY);

            } catch (Exception ignored) {}
        }
    }
}
