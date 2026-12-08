package dev.arsemi.compat.additions;

import com.github.jarva.arsadditions.common.recipe.LocateStructureRecipe;
import com.github.jarva.arsadditions.common.recipe.imbuement.CharmChargingRecipe;
import com.github.jarva.arsadditions.common.ritual.RitualLocateStructure;
import com.github.jarva.arsadditions.setup.registry.AddonRecipeRegistry;
import com.hollingsworth.arsnouveau.api.registry.RitualRegistry;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;

import dev.arsemi.ArsEmi;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.world.item.crafting.RecipeHolder;

/** Ars Additions: Charm Recharging (imbuement chamber) and the Locate Structure ritual. */
public final class ArsAdditionsCompat {

	private ArsAdditionsCompat() {}

	public static EmiRecipeCategory CHARM_CHARGING;
	public static EmiRecipeCategory LOCATE_STRUCTURE;

	public static void register(EmiRegistry registry) {
		EmiStack imbuementChamber = EmiStack.of(BlockRegistry.IMBUEMENT_BLOCK);
		EmiStack ritualBrazier = EmiStack.of(BlockRegistry.RITUAL_BLOCK);
		EmiStack locateTablet = EmiStack.of(RitualRegistry.getRitualItemMap().get(RitualLocateStructure.RESOURCE_LOCATION));

		CHARM_CHARGING = new EmiRecipeCategory(ArsEmi.id("charm_charging"), imbuementChamber);
		LOCATE_STRUCTURE = new EmiRecipeCategory(ArsEmi.id("locate_structure"), locateTablet);

		registry.addCategory(CHARM_CHARGING);
		registry.addWorkstation(CHARM_CHARGING, imbuementChamber);
		registry.addCategory(LOCATE_STRUCTURE);
		registry.addWorkstation(LOCATE_STRUCTURE, ritualBrazier);
		registry.addWorkstation(LOCATE_STRUCTURE, locateTablet);

		var manager = registry.getRecipeManager();
		for (RecipeHolder<CharmChargingRecipe> holder : manager.getAllRecipesFor(AddonRecipeRegistry.CHARM_CHARGING_TYPE.get()))
			registry.addRecipe(new CharmChargingEmiRecipe(holder.id(), holder.value()));
		for (RecipeHolder<LocateStructureRecipe> holder : manager.getAllRecipesFor(AddonRecipeRegistry.LOCATE_STRUCTURE_TYPE.get()))
			registry.addRecipe(new LocateStructureEmiRecipe(holder.id(), holder.value(), locateTablet));
	}
}
