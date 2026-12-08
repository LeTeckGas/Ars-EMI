package dev.arsemi.compat.elemental;

import java.util.List;

import alexthw.ars_elemental.recipe.NetheriteUpgradeRecipe;
import alexthw.ars_elemental.recipe.SetHornRecipe;
import alexthw.ars_elemental.registry.ModItems;
import alexthw.ars_elemental.registry.ModRegistry;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;

import dev.arsemi.ArsEmi;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.InstrumentTags;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;

/** Ars Elemental: the spellbook protection upgrade and the spell horn sound recipe. */
public final class ArsElementalCompat {

	private ArsElementalCompat() {}

	public static EmiRecipeCategory SPELLBOOK_UPGRADE;

	public static void register(EmiRegistry registry) {
		EmiStack apparatus = EmiStack.of(BlockRegistry.ENCHANTING_APP_BLOCK);
		SPELLBOOK_UPGRADE = new EmiRecipeCategory(ArsEmi.id("spellbook_upgrade"), apparatus);
		registry.addCategory(SPELLBOOK_UPGRADE);
		registry.addWorkstation(SPELLBOOK_UPGRADE, apparatus);

		var manager = registry.getRecipeManager();
		for (RecipeHolder<NetheriteUpgradeRecipe> holder : manager.getAllRecipesFor(ModRegistry.NETHERITE_UP.get()))
			registry.addRecipe(new SpellbookUpgradeEmiRecipe(holder.id(), holder.value()));

		// EMI shows the horn recipe as plain "goat horn + spell horn = spell horn". Like Ars Elemental's
		// JEI view, show one recipe per goat horn sound instead, so the result carries that sound.
		for (RecipeHolder<?> holder : manager.getAllRecipesFor(RecipeType.CRAFTING)) {
			if (!(holder.value() instanceof SetHornRecipe recipe))
				continue;
			ItemStack result = recipe.getResultItem(net.minecraft.client.Minecraft.getInstance().level.registryAccess());
			if (!result.is(ModItems.SPELL_HORN.get()))
				continue;
			registry.removeRecipes(holder.id());
			for (Holder<Instrument> sound : BuiltInRegistries.INSTRUMENT.getTagOrEmpty(InstrumentTags.GOAT_HORNS)) {
				ItemStack horn = new ItemStack(Items.GOAT_HORN);
				horn.set(DataComponents.INSTRUMENT, sound);
				ItemStack output = result.copy();
				output.set(DataComponents.INSTRUMENT, sound);
				String soundPath = sound.unwrapKey().map(k -> k.location().getNamespace() + "/" + k.location().getPath())
					.orElse("unknown");
				var id = ArsEmi.id("/" + holder.id().getNamespace() + "/" + holder.id().getPath() + "/" + soundPath);
				registry.addRecipe(new EmiCraftingRecipe(
					List.<EmiIngredient>of(EmiStack.of(horn), EmiStack.of(ModItems.SPELL_HORN.get())),
					EmiStack.of(output), id, true));
			}
		}
	}
}
