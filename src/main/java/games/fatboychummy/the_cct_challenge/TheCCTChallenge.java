package games.fatboychummy.the_cct_challenge;

import games.fatboychummy.the_cct_challenge.block.ChallengeBlocks;
import games.fatboychummy.the_cct_challenge.command.ChallengeCommands;
import games.fatboychummy.the_cct_challenge.gamerules.ChallengeGameRules;
import games.fatboychummy.the_cct_challenge.peripheral.ChallengePeripherals;
import games.fatboychummy.the_cct_challenge.resources.EnchantmentResourceLoader;
import games.fatboychummy.the_cct_challenge.resources.ResourcePacks;
import games.fatboychummy.the_cct_challenge.world.player.PlayerPermissionHandler;
import games.fatboychummy.the_cct_challenge.world.player.PlayerWelcomer;
import games.fatboychummy.the_cct_challenge.world.worldgen.BonusTurtle;
import games.fatboychummy.the_cct_challenge.world.worldgen.SpawnItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheCCTChallenge implements ModInitializer {
	public static final String MOD_ID = "the_cct_challenge";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ResourceLocation id(String id) {
		return new ResourceLocation(MOD_ID, id);
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Init CC:T Challenge");
		PlayerPermissionHandler.init();
		ChallengeCommands.init();
		PlayerWelcomer.init();
		ResourcePacks.init();
		ChallengeGameRules.init();
		BonusTurtle.init();
		SpawnItems.init();
		ChallengeBlocks.init();
		ChallengePeripherals.init();
		EnchantmentResourceLoader.init();
	}
}
