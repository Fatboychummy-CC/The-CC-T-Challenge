package games.fatboychummy.the_cct_challenge.resources;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ResourcePacks {
    public static void init() {
        ResourceManagerHelper.registerBuiltinResourcePack(
                TheCCTChallenge.id("cct_challenge_overrides"),
                FabricLoader.getInstance().getModContainer(TheCCTChallenge.MOD_ID).orElseThrow(),
                Component.translatable("dataPack.cct_overrides.title"),
                ResourcePackActivationType.ALWAYS_ENABLED
        );
    }
}
