package com.skyframework.backpackspokeballcustomizer.upgrade;

import com.necro.fireworkcapsules.common.gui.capsulestation.CapsuleContainer;
import com.necro.fireworkcapsules.common.gui.capsulestation.CapsuleSlot;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerBase;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerType;

import java.util.ArrayList;
import java.util.List;

/**
 * Capsule Station portátil: 6 ranuras, una por Pokémon del equipo del jugador que abre la mochila/almacén.
 * Se reutilizan TAL CUAL las clases de Cobblemon Firework Capsules (CapsuleContainer + CapsuleSlot), así que
 * poner/quitar una Ball Capsule hace exactamente lo mismo que en el bloque Capsule Station: se guarda en el
 * Pokémon (datos persistentes) y se sincroniza.
 */
public class CustomizerUpgradeContainer extends UpgradeContainerBase<CustomizerUpgradeWrapper, CustomizerUpgradeContainer> {

	public static final int PARTY_SLOTS = 6;

	private final List<Slot> capsuleSlots = new ArrayList<>();
	private final CapsuleContainer capsules;

	public CustomizerUpgradeContainer(Player player, int upgradeContainerId, CustomizerUpgradeWrapper upgradeWrapper,
			UpgradeContainerType<CustomizerUpgradeWrapper, CustomizerUpgradeContainer> type) {
		super(player, upgradeContainerId, upgradeWrapper, type);
		capsules = CapsuleContainer.create(player);
		for (int i = 0; i < PARTY_SLOTS; i++) {
			Slot slot = new CapsuleSlot(capsules, i, -100, -100);
			slots.add(slot);
			capsuleSlots.add(slot);
		}
	}

	public List<Slot> getCapsuleSlots() {
		return capsuleSlots;
	}

	/** ¿Hay Pokémon en ese hueco del equipo? (sin Pokémon la ranura no acepta cápsulas). */
	public boolean hasPokemon(int slot) {
		return capsules.isActive(slot);
	}

	@Override
	public void handlePacket(CompoundTag data) {
	}
}
