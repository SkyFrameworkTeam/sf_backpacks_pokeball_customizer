package com.skyframework.backpackspokeballcustomizer.client;

import com.skyframework.backpackspokeballcustomizer.CustomizerMod;

import net.fabricmc.api.ClientModInitializer;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeGuiManager;

public class CustomizerFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		UpgradeGuiManager.registerTab(CustomizerMod.CONTAINER_TYPE, CustomizerUpgradeTab::new);
	}
}
