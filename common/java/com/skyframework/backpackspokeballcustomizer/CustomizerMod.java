package com.skyframework.backpackspokeballcustomizer;

import com.skyframework.backpackspokeballcustomizer.upgrade.CustomizerUpgradeContainer;
import com.skyframework.backpackspokeballcustomizer.upgrade.CustomizerUpgradeWrapper;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Común a Fabric y NeoForge. Lo único que cambia entre las versiones Backpacks/Storage está aquí arriba. */
public final class CustomizerMod {

	public static final String MOD_ID = "sf_backpacks_pokeball_customizer";
	/** Mod base (solo se depende de él, de Sophisticated Core, Cobblemon y Firework Capsules). */
	public static final String BASE_MOD = "sophisticatedbackpacks";
	public static final ResourceKey<CreativeModeTab> BASE_TAB = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(BASE_MOD, "main"));
	/** La mejora va en la pestaña creativa justo después de esta. */
	public static final ResourceLocation CREATIVE_ANCHOR = ResourceLocation.fromNamespaceAndPath(BASE_MOD, "smithing_upgrade");

	/** Tipos de almacén de Sophisticated donde se puede poner (Backpacks = "backpack"). */
	public static boolean allowedIn(String storageType) {
		return "backpack".equals(storageType);
	}

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final ResourceLocation UPGRADE_ID = ResourceLocation.fromNamespaceAndPath(MOD_ID, "pokeball_customizer_upgrade");
	public static Item UPGRADE_ITEM;
	public static final UpgradeContainerType<CustomizerUpgradeWrapper, CustomizerUpgradeContainer> CONTAINER_TYPE =
			new UpgradeContainerType<>(CustomizerUpgradeContainer::new);

	private CustomizerMod() {
	}
}
