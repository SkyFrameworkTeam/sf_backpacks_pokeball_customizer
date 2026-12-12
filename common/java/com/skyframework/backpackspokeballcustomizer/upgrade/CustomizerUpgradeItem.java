package com.skyframework.backpackspokeballcustomizer.upgrade;

import com.skyframework.backpackspokeballcustomizer.CustomizerMod;

import net.minecraft.resources.ResourceLocation;
import net.p3pp3rf1y.sophisticatedcore.upgrades.IUpgradeCountLimitConfig;
import net.p3pp3rf1y.sophisticatedcore.upgrades.IUpgradeItem.UpgradeConflictDefinition;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeGroup;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeItemBase;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeType;

import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CustomizerUpgradeItem extends UpgradeItemBase<CustomizerUpgradeWrapper> {

	private static final UpgradeType<CustomizerUpgradeWrapper> TYPE = new UpgradeType<>(CustomizerUpgradeWrapper::new);

	/** Una por almacén, y solo en los tipos de almacén de su mod base (ver CustomizerMod#allowedIn). */
	private static final IUpgradeCountLimitConfig LIMITS = new IUpgradeCountLimitConfig() {
		@Override
		public int getMaxUpgradesPerStorage(String storageType, @Nullable ResourceLocation upgradeRegistryName) {
			return CustomizerMod.allowedIn(storageType) ? 1 : 0;
		}

		@Override
		public int getMaxUpgradesInGroupPerStorage(String storageType, UpgradeGroup upgradeGroup) {
			return Integer.MAX_VALUE;
		}
	};

	public CustomizerUpgradeItem() {
		super(LIMITS);
	}

	@Override
	public UpgradeType<CustomizerUpgradeWrapper> getType() {
		return TYPE;
	}

	@Override
	public List<UpgradeConflictDefinition> getUpgradeConflicts() {
		return List.of();
	}
}
