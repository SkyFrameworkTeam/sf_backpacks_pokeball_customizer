package com.skyframework.backpackspokeballcustomizer;

import com.skyframework.backpackspokeballcustomizer.client.CustomizerUpgradeTab;
import com.skyframework.backpackspokeballcustomizer.upgrade.CustomizerUpgradeItem;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeGuiManager;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerRegistry;

@Mod(CustomizerMod.MOD_ID)
public class CustomizerNeoForge {
	public CustomizerNeoForge(IEventBus modBus) {
		modBus.addListener((RegisterEvent event) -> event.register(Registries.ITEM, helper -> {
			CustomizerMod.UPGRADE_ITEM = new CustomizerUpgradeItem();
			helper.register(CustomizerMod.UPGRADE_ID, CustomizerMod.UPGRADE_ITEM);
		}));
		modBus.addListener((FMLCommonSetupEvent event) ->
				event.enqueueWork(() -> UpgradeContainerRegistry.register(CustomizerMod.UPGRADE_ID, CustomizerMod.CONTAINER_TYPE)));
		modBus.addListener(CustomizerNeoForge::onBuildCreativeTabs);
		if (FMLEnvironment.dist == Dist.CLIENT) {
			// Mismo evento en el que Sophisticated registra sus pestañas.
			modBus.addListener((RegisterMenuScreensEvent event) ->
					UpgradeGuiManager.registerTab(CustomizerMod.CONTAINER_TYPE, CustomizerUpgradeTab::new));
		}
	}

	private static void onBuildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
		if (!event.getTabKey().equals(CustomizerMod.BASE_TAB)) {
			return;
		}
		Item anchorItem = BuiltInRegistries.ITEM.get(CustomizerMod.CREATIVE_ANCHOR);
		ItemStack anchor = event.getParentEntries().stream().filter(stack -> stack.is(anchorItem)).findFirst().orElse(null);
		ItemStack ours = new ItemStack(CustomizerMod.UPGRADE_ITEM);
		if (anchor != null) {
			event.insertAfter(anchor, ours, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
		} else {
			event.accept(ours);
		}
	}
}
