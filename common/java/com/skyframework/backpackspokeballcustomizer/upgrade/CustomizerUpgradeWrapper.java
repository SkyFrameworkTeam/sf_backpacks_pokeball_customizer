package com.skyframework.backpackspokeballcustomizer.upgrade;

import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeWrapperBase;

import java.util.function.Consumer;

/** Sin estado propio: las cápsulas se guardan en los Pokémon (como hace la Capsule Station). */
public class CustomizerUpgradeWrapper extends UpgradeWrapperBase<CustomizerUpgradeWrapper, CustomizerUpgradeItem> {

	protected CustomizerUpgradeWrapper(IStorageWrapper storageWrapper, ItemStack upgrade, Consumer<ItemStack> upgradeSaveHandler) {
		super(storageWrapper, upgrade, upgradeSaveHandler);
	}

	@Override
	public boolean canBeDisabled() {
		return false;
	}
}
