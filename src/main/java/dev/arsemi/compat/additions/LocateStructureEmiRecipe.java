package dev.arsemi.compat.additions;

import java.util.ArrayList;
import java.util.List;

import com.github.jarva.arsadditions.common.item.data.WayfinderData;
import com.github.jarva.arsadditions.common.recipe.LocateStructureRecipe;
import com.github.jarva.arsadditions.setup.registry.AddonDataComponentRegistry;
import com.github.jarva.arsadditions.setup.registry.AddonItemRegistry;

import dev.arsemi.util.Circle;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.phys.Vec2;

/**
 * Locate Structure ritual: the augment items around the ritual tablet decide which structure the
 * resulting wayfinder points to. Adapted from Ars Additions' JEI LocateStructureRecipeCategory
 * (LGPL-3.0, Jarva).
 */
public class LocateStructureEmiRecipe implements EmiRecipe {

	private final ResourceLocation id;
	private final LocateStructureRecipe recipe;
	private final EmiStack tablet;
	private final List<EmiIngredient> augments = new ArrayList<>();
	private final EmiStack wayfinder;

	public LocateStructureEmiRecipe(ResourceLocation id, LocateStructureRecipe recipe, EmiStack tablet) {
		this.id = id;
		this.recipe = recipe;
		this.tablet = tablet;
		for (Ingredient ingredient : recipe.getIngredients())
			augments.add(EmiIngredient.of(ingredient));
		ItemStack stack = new ItemStack(AddonItemRegistry.WAYFINDER.get());
		stack.set(AddonDataComponentRegistry.WAYFINDER_DATA, new WayfinderData(recipe.getName()));
		this.wayfinder = EmiStack.of(stack);
	}

	@Override
	public EmiRecipeCategory getCategory() {
		return ArsAdditionsCompat.LOCATE_STRUCTURE;
	}

	@Override
	public ResourceLocation getId() {
		return id;
	}

	@Override
	public List<EmiIngredient> getInputs() {
		return augments;
	}

	@Override
	public List<EmiIngredient> getCatalysts() {
		return List.of(tablet);
	}

	@Override
	public List<EmiStack> getOutputs() {
		return List.of(wayfinder);
	}

	@Override
	public int getDisplayWidth() {
		return 120;
	}

	@Override
	public int getDisplayHeight() {
		return 100;
	}

	@Override
	public void addWidgets(WidgetHolder widgets) {
		Vec2 center = new Vec2(48, 40);
		widgets.addSlot(tablet, (int) center.x, (int) center.y).catalyst(true);
		Circle.place(widgets, augments, center);
		widgets.addSlot(wayfinder, 100, 3).recipeContext(this);
		widgets.addText(recipe.getName(), 0, widgets.getHeight() - 10, 0x404040, false);
	}
}
