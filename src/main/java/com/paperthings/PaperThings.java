package com.paperthings;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaperThings implements ModInitializer {

	public static final String MOD_ID = "pt";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		String version = FabricLoader.getInstance()
				.getModContainer(MOD_ID)
				.map(container -> container.getMetadata().getVersion().getFriendlyString())
				.orElse("unknown");

		ModItems.registerModItems();

		ModCreativeTabs.registerCreativeTabs();

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.player;
			player.sendSystemMessage(Component.literal("§a[PaperThings] PaperThings by RedButton v" + version));

			ItemStack coin = new ItemStack(ModItems.COIN, 1);
			player.getInventory().add(coin);
		});

		LOGGER.info("PaperThings initialized!");
		LOGGER.info("PaperThings version: {}", version);
	}
}