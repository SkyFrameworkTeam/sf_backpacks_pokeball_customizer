package com.skyframework.backpackspokeballcustomizer;

import com.skyframework.backpackspokeballcustomizer.upgrade.CustomizerUpgradeItem;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerRegistry;

public class CustomizerFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		CustomizerMod.UPGRADE_ITEM = Registry.register(BuiltInRegistries.ITEM, CustomizerMod.UPGRADE_ID, new CustomizerUpgradeItem());
		UpgradeContainerRegistry.register(CustomizerMod.UPGRADE_ID, CustomizerMod.CONTAINER_TYPE);
		ItemGroupEvents.modifyEntriesEvent(CustomizerMod.BASE_TAB).register(entries ->
				entries.addAfter(BuiltInRegistries.ITEM.get(CustomizerMod.CREATIVE_ANCHOR), CustomizerMod.UPGRADE_ITEM));
	}
}
