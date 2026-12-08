package dev.arsemi;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;

@Mod(ArsEmi.ID)
public class ArsEmi {
	public static final String ID = "arsemi";

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(ID, path);
	}
}
