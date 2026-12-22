package games.fatboychummy.the_cct_challenge.client;

import games.fatboychummy.the_cct_challenge.client.datagen.ChallengeBlockTagProvider;
import games.fatboychummy.the_cct_challenge.client.datagen.ChallengeItemTagProvider;
import games.fatboychummy.the_cct_challenge.client.datagen.ChallengeModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class TheCCTChallengeDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ChallengeBlockTagProvider::new);
		pack.addProvider(ChallengeItemTagProvider::new);
		pack.addProvider(ChallengeModelProvider::new);
	}
}
