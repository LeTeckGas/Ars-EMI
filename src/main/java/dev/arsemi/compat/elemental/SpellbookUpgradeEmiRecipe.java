package dev.arsemi.compat.elemental;

import java.util.ArrayList;
import java.util.List;

import alexthw.ars_elemental.common.components.ElementProtectionFlag;
import alexthw.ars_elemental.recipe.NetheriteUpgradeRecipe;
import alexthw.ars_elemental.registry.ModRegistry;

import dev.arsemi.util.Circle;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.phys.Vec2;

/**
 * Enchanting apparatus recipe that makes a spellbook indestructible. Ars Nouveau's EMI plugin
 * skips it because the recipe has no fixed result. Adapted from Ars Elemental's JEI
 * SpellBookUpgradeRecipeCategory (Alexthw46).
 */
public class SpellbookUpgradeEmiRecipe implements EmiRecipe {

	private final ResourceLocation id;
	private final NetheriteUpgradeRecipe recipe;
	private final EmiIngredient books;
	private final List<EmiIngredient> pedestals = new ArrayList<>();
	private final List<EmiIngredient> inputs = new ArrayList<>();
	private final EmiIngredient upgraded;
	private final List<EmiStack> outputs = new ArrayList<>();

	public SpellbookUpgradeEmiRecipe(ResourceLocation id, NetheriteUpgradeRecipe recipe) {
		this.id = id;
		this.recipe = recipe;
		List<EmiStack> in = new ArrayList<>();
		for (ItemStack book : recipe.reagent().getItems()) {
			in.add(EmiStack.of(book));
			ItemStack protectedBook = book.copy();
			protectedBook.set(ModRegistry.P4E, new ElementProtectionFlag(true));
			outputs.add(EmiStack.of(protectedBook));
		}
		this.books = EmiIngredient.of(in);
		this.upgraded = EmiIngredient.of(outputs);
		for (Ingredient ingredient : recipe.pedestalItems())
			pedestals.add(EmiIngredient.of(ingredient));
		inputs.add(books);
		inputs.addAll(pedestals);
	}

	@Override
	public EmiRecipeCategory getCategory() {
		return ArsElementalCompat.SPELLBOOK_UPGRADE;
	}

	@Override
	public ResourceLocation getId() {
		return id;
	}

	@Override
	public List<EmiIngredient> getInputs() {
		return inputs;
	}

	@Override
	public List<EmiStack> getOutputs() {
		return outputs;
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
		Vec2 center = new Vec2(52, 38);
		widgets.addSlot(books, (int) center.x, (int) center.y);
		Circle.place(widgets, pedestals, center);
		widgets.addSlot(upgraded, 100, 3).recipeContext(this)
			.appendTooltip(Component.translatable("arsemi.spellbook_upgrade.tooltip"));
		if (recipe.sourceCost() > 0)
			widgets.addText(Component.translatable("ars_nouveau.source", recipe.sourceCost()),
				0, widgets.getHeight() - 10, 0x404040, false);
	}
}
