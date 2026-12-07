package fr.vigoria.client.guis.plannings;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class GuiPlanning extends GuiPagination implements Unsized {
	
	private static final List<PlannedEvent> PLANNED_EVENTS = new ArrayList<PlannedEvent>();
	private List<PlanningType> types = Arrays.asList(PlanningType.values());

	/** Called by the network handler when the server sends its saved schedule. */
	public static synchronized void updateSchedules(String payload) {
		PLANNED_EVENTS.clear();
		if (payload == null || payload.isEmpty()) return;
		for (String row : payload.split("\\n")) {
			String[] values = row.split("\\|", -1);
			if (values.length != 5) continue;
			try {
				PLANNED_EVENTS.add(new PlannedEvent(Integer.parseInt(values[0]), values[1], values[2],
						Integer.parseInt(values[3]), Integer.parseInt(values[4])));
			} catch (NumberFormatException ignored) {
				// Ignore malformed rows without breaking the planning screen.
			}
		}
	}
	
	@Override
	public void initInterface() {
		this.initPagination("event", this.types, 3);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);

		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 190, this.getSplitHeight() + 104, 20, 25);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);

		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() - 120, this.getSplitHeight() + 104, 20, 25);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);
	}
	
	@Override
	public void updateInterface() {}
	
	@Override
	public void contentPage() {
		int widthModifier = getSplitWidth() - 118 + (this.getCurrentData() * 85);
		int heightModifier = getSplitHeight() - 33;
		PlanningType type = this.types.get(this.getCurrentObject());
		Utils.displayIcon(type.getResource(), widthModifier, heightModifier, 80, 110);
		String dayName = type.getName();
		this.fontRendererObj.drawStringWithShadow(dayName,
				widthModifier + (80 - this.fontRendererObj.getStringWidth(dayName)) / 2,
				heightModifier + 15, 0xFFFFD080);

		List<PlannedEvent> events = new ArrayList<PlannedEvent>();
		int calendarDayId = type.ordinal() == 6 ? 1 : type.ordinal() + 2;
		synchronized (PLANNED_EVENTS) {
			for (PlannedEvent event : PLANNED_EVENTS) {
				if (event.day == calendarDayId) events.add(event);
			}
		}
		Collections.sort(events, new Comparator<PlannedEvent>() {
			@Override public int compare(PlannedEvent first, PlannedEvent second) {
				int hourOrder = Integer.compare(first.hour, second.hour);
				return hourOrder != 0 ? hourOrder : Integer.compare(first.minute, second.minute);
			}
		});

		int maxRows = 6;
		for (int index = 0; index < Math.min(events.size(), maxRows); index++) {
			PlannedEvent event = events.get(index);
			String name = event.name.isEmpty() ? event.type : event.name;
			name = name.replace('_', ' ');
			String time = String.format("%02d:%02d", event.hour, event.minute);
			String line = this.fontRendererObj.trimStringToWidth(name, 62 - this.fontRendererObj.getStringWidth(time) - 4);
			this.fontRendererObj.drawStringWithShadow(line, widthModifier + 9, heightModifier + 36 + index * 9, 0xFFFFFFFF);
			this.fontRendererObj.drawStringWithShadow(time,
					widthModifier + 71 - this.fontRendererObj.getStringWidth(time),
					heightModifier + 36 + index * 9, 0xFFFFD080);
		}
		if (events.size() > maxRows) {
			String more = "+" + (events.size() - maxRows) + " autres";
			this.fontRendererObj.drawStringWithShadow(more, widthModifier + 9, heightModifier + 92, 0xFFFFD080);
		}
	}

	/** Fixes the pagination indices before drawing each day card. */
	@Override
	public void displayPage() {
		this.preDisplay();
		if (this.types.isEmpty()) return;
		if (this.getPage() > this.getTotalPages()) this.setPage(this.getTotalPages());
		this.clearOld();
		this.reset();
		int[] pageData = this.createPageData(this.types.size(), 3, this.getPage());
		this.setDatas(pageData);
		int visible = pageData[1] - pageData[0];
		for (int index = 0; index < visible; index++) {
			this.setCurrentData(index);
			this.setCurrentObject(pageData[0] + index);
			this.contentPage();
		}
		this.setMaximumData(visible);
	}

	private static final class PlannedEvent {
		private final int day;
		private final String type;
		private final String name;
		private final int hour;
		private final int minute;

		private PlannedEvent(int day, String type, String name, int hour, int minute) {
			this.day = day;
			this.type = type;
			this.name = name;
			this.hour = hour;
			this.minute = minute;
		}
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Resource.BACKGROUND_OCCURRENCE, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
		this.displayPage();
	}
	
}
