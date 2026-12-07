package fr.vigoria.client.modules.types.pings;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.util.EnumChatFormatting;

@Getter @Setter
public class ModulePing extends Module {

    private static @Getter ModulePing instance;
    public int ping;

    public ModulePing(int posX, int posY) {
        super("Ping", posX, posY, 0, 10);
        instance = this;
        this.ping = 0;
        new Thread(new PingTask()).start();
    }

    @Override
    public boolean canDisplay() {
        return this.getConfig().isEnablePing();
    }

    @Override
    public void display(int width, int height, boolean edit) {
        String pingMessage = ":mss: " + (this.ping <= 30 ? "§2" : this.ping <= 59 ? "§a" : this.ping <= 80 ? "§e" : "§c") + this.ping + " &7ms";
        this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(pingMessage)));
        Utils.displayString(pingMessage, this.getPosX(), this.getPosY());
    }
    
	@Override
	public boolean canMove() {
		return true;
	}
	
	@Override
	public void save() {
		this.config.setPingPosX(this.getPosX());
		this.config.setPingPosY(this.getPosY());
	}
}
