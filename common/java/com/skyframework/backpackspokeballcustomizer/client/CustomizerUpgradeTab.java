package com.skyframework.backpackspokeballcustomizer.client;

import com.cobblemon.mod.common.client.CobblemonClient;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.skyframework.backpackspokeballcustomizer.CustomizerMod;
import com.skyframework.backpackspokeballcustomizer.upgrade.CustomizerUpgradeContainer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeSettingsTab;
import net.p3pp3rf1y.sophisticatedcore.client.gui.controls.WidgetBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Dimension;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Position;

import java.util.List;

/** Pestaña "Cápsulas": 6 ranuras (3x2) = tu equipo; al pasar el ratón muestra qué Pokémon es. */
public class CustomizerUpgradeTab extends UpgradeSettingsTab<CustomizerUpgradeContainer> {

	private static final int COLS = 3;
	private static final int GAP = 22;
	private static final int W = COLS * GAP;
	private static final int H = 2 * GAP;

	private final CapsuleControl control;

	public CustomizerUpgradeTab(CustomizerUpgradeContainer container, Position position, StorageScreenBase<?> screen) {
		super(container, position, screen,
				Component.translatable("gui." + CustomizerMod.MOD_ID + ".tab"),
				Component.translatable("gui." + CustomizerMod.MOD_ID + ".tab.tooltip"));
		openTabDimension = new Dimension(W + 8, 24 + H + 4);
		control = addHideableChild(new CapsuleControl(new Position(x + 4, y + 24), container));
	}

	@Override
	protected void moveSlotsToTab() {
		List<Slot> slots = getContainer().getCapsuleSlots();
		for (int i = 0; i < slots.size(); i++) {
			Slot slot = slots.get(i);
			slot.x = control.left() - screen.getLeftX() + (i % COLS) * GAP + 2;
			slot.y = control.top() - screen.getTopY() + (i / COLS) * GAP + 2;
		}
	}

	private static final class CapsuleControl extends WidgetBase {
		private final CustomizerUpgradeContainer container;

		private CapsuleControl(Position position, CustomizerUpgradeContainer container) {
			super(position, new Dimension(W, H));
			this.container = container;
		}

		int left() {
			return x;
		}

		int top() {
			return y;
		}

		@Override
		protected void renderBg(GuiGraphics graphics, Minecraft minecraft, int mouseX, int mouseY) {
			for (int i = 0; i < CustomizerUpgradeContainer.PARTY_SLOTS; i++) {
				int fx = x + (i % COLS) * GAP + 1;
				int fy = y + (i / COLS) * GAP + 1;
				graphics.fill(fx, fy, fx + 18, fy + 18, 0xFF373737);
				graphics.fill(fx + 1, fy + 1, fx + 18, fy + 18, 0xFFFFFFFF);
				// Sin Pokémon en ese hueco: más oscuro (la ranura no acepta cápsulas).
				graphics.fill(fx + 1, fy + 1, fx + 17, fy + 17, container.hasPokemon(i) ? 0xFF8B8B8B : 0xFF4A4A4A);
			}
		}

		@Override
		protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
		}

		@Override
		public void renderTooltip(Screen screen, GuiGraphics graphics, int mouseX, int mouseY) {
			super.renderTooltip(screen, graphics, mouseX, mouseY);
			for (int i = 0; i < CustomizerUpgradeContainer.PARTY_SLOTS; i++) {
				int fx = x + (i % COLS) * GAP + 1;
				int fy = y + (i / COLS) * GAP + 1;
				if (mouseX >= fx && mouseX < fx + 18 && mouseY >= fy && mouseY < fy + 18) {
					Pokemon pokemon = CobblemonClient.INSTANCE.getStorage().getParty().get(i);
					Component text = pokemon != null ? pokemon.getDisplayName(false)
							: Component.translatable("gui." + CustomizerMod.MOD_ID + ".empty_slot");
					graphics.renderTooltip(Minecraft.getInstance().font, text, mouseX, mouseY);
				}
			}
		}

		@Override
		public void updateNarration(NarrationElementOutput output) {
		}
	}
}
