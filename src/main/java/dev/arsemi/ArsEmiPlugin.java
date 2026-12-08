package dev.arsemi;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import net.neoforged.fml.ModList;

/**
 * Entry point. Each addon integration lives in its own package and is only class-loaded when its
 * addon is installed.
 */
@EmiEntrypoint
public class ArsEmiPlugin implements EmiPlugin {

	private static final Logger LOGGER = LogUtils.getLogger();

	@Override
	public void register(EmiRegistry registry) {
		Set<String> loaded = new HashSet<>();
		load(registry, loaded, "ars_additions", r -> dev.arsemi.compat.additions.ArsAdditionsCompat.register(r));
		load(registry, loaded, "ars_elemental", r -> dev.arsemi.compat.elemental.ArsElementalCompat.register(r));

		// With JEI installed, EMI also imports the addons' own JEI categories. Ours replace them.
		if (ModList.get().isLoaded("jei") && !loaded.isEmpty()) {
			registry.removeRecipes(r -> r.getCategory() != null
				&& loaded.contains(r.getCategory().getId().getNamespace()));
		}
	}

	private static void load(EmiRegistry registry, Set<String> loaded, String modId, Consumer<EmiRegistry> integration) {
		if (!ModList.get().isLoaded(modId))
			return;
		try {
			integration.accept(registry);
			loaded.add(modId);
		} catch (Throwable t) {
			// An addon update may have changed its classes. Skip that integration instead of breaking EMI.
			LOGGER.error("[Ars EMI] Could not load the {} integration", modId, t);
		}
	}
}
