package dev.arsemi.util;

import java.util.List;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.world.phys.Vec2;

/** Places slots on a circle around a center slot, like Ars Nouveau's pedestal layouts. */
public final class Circle {

	private Circle() {}

	public static final float RADIUS = 32;

	public static void place(WidgetHolder widgets, List<EmiIngredient> ingredients, Vec2 center) {
		if (ingredients.isEmpty())
			return;
		double step = 2 * Math.PI / ingredients.size();
		for (int i = 0; i < ingredients.size(); i++) {
			double angle = i * step;
			int x = Math.round((float) (center.x + Math.sin(angle) * RADIUS));
			int y = Math.round((float) (center.y - Math.cos(angle) * RADIUS));
			widgets.addSlot(ingredients.get(i), x, y);
		}
	}
}
