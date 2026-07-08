package com.paperthings;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {

	// Ключ вкладки — потрібен для реєстрації
	public static final ResourceKey<CreativeModeTab> PAPERTHINGS_TAB_KEY = ResourceKey.create(
			BuiltInRegistries.CREATIVE_MODE_TAB.key(),
			Identifier.fromNamespaceAndPath(PaperThings.MOD_ID, "paperthings_tab")
	);

	// Сама вкладка
	public static final CreativeModeTab PAPERTHINGS_TAB = FabricCreativeModeTab.builder()
			.icon(() -> new ItemStack(ModItems.COIN))
			.title(Component.translatable("creativeTab.pt.paperthings_tab"))
			.displayItems((params, output) -> {
				output.accept(ModItems.COIN);
			})
			.build();

	public static void registerCreativeTabs() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PAPERTHINGS_TAB_KEY, PAPERTHINGS_TAB);
	}
}