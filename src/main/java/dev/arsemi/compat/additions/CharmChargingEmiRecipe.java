package dev.arsemi.compat.additions;

import java.util.List;

import com.github.jarva.arsadditions.common.recipe.imbuement.CharmChargingRecipe;
import com.github.jarva.arsadditions.setup.registry.CharmRegistry;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 * An empty charm placed in the imbuement chamber is refilled with source.
 * Adapted from Ars Additions' JEI CharmChargingRecipeCategory (LGPL-3.0, Jarva).
 */
public class CharmChargingEmiRecipe implements EmiRecipe {

	private final ResourceLocation id;
	private final CharmChargingRecipe recipe;
	private final EmiStack empty;
	private final EmiStack full;

	public CharmChargingEmiRecipe(ResourceLocation id, CharmChargingRecipe recipe) {
		this.id = id;
		this.recipe = recipe;
		ItemStack emptyStack = recipe.input().getDefaultInstance();
		CharmRegistry.setCharges(emptyStack, 0);
		ItemStack fullStack = recipe.input().getDefaultInstance();
		CharmRegistry.setCharges(fullStack, fullStack.getMaxDamage());
		this.empty = EmiStack.of(emptyStack);
		this.full = EmiStack.of(fullStack);
	}

	@Override
	public EmiRecipeCategory getCategory() {
		return ArsAdditionsCompat.CHARM_CHARGING;
	}

	@Override
	public ResourceLocation getId() {
		return id;
	}

	@Override
	public List<EmiIngredient> getInputs() {
		return List.of(empty);
	}

	@Override
	public List<EmiStack> getOutputs() {
		return List.of(full);
	}

	@Override
	public int getDisplayWidth() {
		return 140;
	}

	@Override
	public int getDisplayHeight() {
		return 40;
	}

	@Override
	public void addWidgets(WidgetHolder widgets) {
		widgets.addSlot(empty, 30, 2);
		widgets.addTexture(EmiTexture.EMPTY_ARROW, 58, 3);
		widgets.addSlot(full, 92, 2).recipeContext(this);
		Component cost = Component.translatable("ars_additions.source_per_charge", recipe.costPerCharge());
		int x = (getDisplayWidth() - Minecraft.getInstance().font.width(cost)) / 2;
		widgets.addText(cost, Math.max(0, x), 30, 0x404040, false);
	}
}
