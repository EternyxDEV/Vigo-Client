package fr.vigoria.client.modules.types;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.modules.Module;
import fr.vigoria.client.scoreboards.Scoreboard;
import fr.vigoria.client.scoreboards.ScoreboardManager;
import fr.vigoria.client.scoreboards.ScoreboardStatus;
import fr.vigoria.client.scoreboards.ScoreboardType;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.DurationFormatter;
import fr.vigoria.client.utils.Utils;

import java.util.List;

import com.google.common.collect.Lists;

public class ModuleScoreboard extends Module {

	public static Integer FRAME_WIDTH = 80;

	public ModuleScoreboard(int posX, int posY) {
		super("Scoreboard", posX, posY, FRAME_WIDTH, 150);
	}

	@Override
	public boolean canDisplay() {
		return !Utils.minecraft.gameSettings.showDebugInfo;
	}

	private List<Scoreboard> getFakeScoreboards() {
		List<Scoreboard> scoreboards = Lists.newArrayList();
		scoreboards.add(new Scoreboard(ScoreboardType.KOTH, -1L, Lists.newArrayList("§7§lKOTH", "§fDébut dans §7§l10 minutes")));
		scoreboards.add(new Scoreboard(ScoreboardType.TOTEM, -1L, Lists.newArrayList("§7§lTOTEM", "§fDébut dans §7§l10 minutes")));
		return scoreboards;
	}

	@Override
	public void display(int width, int height, boolean edit) {
		List<Scoreboard> scoreboards = edit ? this.getFakeScoreboards() : ScoreboardManager.getInstance().getScoreboards();

		int heightModifier = this.getPosY() + 12;
		for(int popupCount = 0; popupCount < scoreboards.size(); popupCount++) {
			Scoreboard scoreboard = scoreboards.get(popupCount);
			ScoreboardType type = scoreboard.getType();
			List<String> lines = Utils.truncateText(scoreboard.getLines(), 50);
			int heightSize = 30 + lines.size() * 6;
			ScoreboardStatus status = scoreboard.getStatus();

			Colors color = Colors.ORANGE;
			ElementBlock title = new ElementBlock(this.getPosX() - 1, heightModifier, FRAME_WIDTH, 18, color, 1.0F, false);
			title.setBackground(false);
			title.display();

			ElementBlock background = new ElementBlock(this.getPosX() - 1, heightModifier + 18, FRAME_WIDTH, heightSize, Colors.BLACK, 0.5F, false);
			background.setBackground(false);
			background.display();

			String nameValue = "&e&l" + type.getName();
			ElementText name = new ElementText(nameValue, this.getPosX() - 1 + (FRAME_WIDTH / 2) - (Utils.getStringWidth(nameValue) / 2), heightModifier + 4);
			name.setSize(TextSize.DEFAULT);
			name.display();

			String startingValue = "&7Évènement en cours...";
			if(status == ScoreboardStatus.PREPARING && !scoreboard.hasExpired()) {
				startingValue = "&fDébut dans &7&l" + DurationFormatter.getRemaining(scoreboard.getRemaining(), true);
			}
			ElementText starting = new ElementText(startingValue, this.getPosX() + 2, heightModifier + heightSize + 8);
			starting.setSize(TextSize.EXTRA_SMALL);
			starting.display();

			for(int count = 0; count < lines.size(); count++) {
				String lineValue = "&e" + lines.get(count);
				int heightLineModifier = heightModifier + 30 + (count * 6);
				ElementText line = new ElementText(lineValue, this.getPosX() - 4 + (FRAME_WIDTH / 2) - (Utils.getStringWidth(lineValue) / 4), heightLineModifier);
				line.setSize(TextSize.EXTRA_SMALL);
				line.display();
			}
			heightModifier += heightSize + 25;
		}
	}

	@Override
	public boolean canMove() {
		return true;
	}

	@Override
	public void save() {
		this.getConfig().setScoreboardPosX(this.getPosX());
		this.getConfig().setScoreboardPosY(this.getPosY());
	}
}
