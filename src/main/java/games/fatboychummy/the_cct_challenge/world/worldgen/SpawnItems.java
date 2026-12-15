package games.fatboychummy.the_cct_challenge.world.worldgen;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.gamerules.ChallengeGameRules;
import games.fatboychummy.the_cct_challenge.world.data.ChallengeWorldData;
import games.fatboychummy.the_cct_challenge.world.player.PlayerPermissionHandler;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerGamePacketListener;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameRules;

public class SpawnItems {
    public static void init() {
        ServerPlayConnectionEvents.JOIN.register(SpawnItems::givePlayerSpawnItems);
    }


    private static void givePlayerSpawnItems(ServerGamePacketListener handler, PacketSender sender, MinecraftServer server) {
        ServerPlayer player = ((ServerGamePacketListenerImpl) handler).getPlayer();
        TheCCTChallenge.LOGGER.info("Giving spawn items to {}", player.getName());
        ServerLevel level = server.overworld();
        ChallengeWorldData data = ChallengeWorldData.get(level);
        GameRules gameRules = server.getGameRules();

        if (!gameRules.getBoolean(ChallengeGameRules.STARTER_ITEMS)) {
            TheCCTChallenge.LOGGER.info("Starter items were opted-out.");
            return;
        }

        if (data.hasReceivedSpawnItems(player.getUUID())) {
            TheCCTChallenge.LOGGER.info("Player already has the spawn items.");
            return;
        }

        Inventory inv = player.getInventory();

        ItemStack totem = new ItemStack(Items.TOTEM_OF_UNDYING);
        totem.setHoverName(
                Component.translatable("item.the_cct_challenge.totem")
                        .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
        );

        ItemStack rations = new ItemStack(Items.BREAD, 2);
        rations.setHoverName(
                Component.translatable("item.the_cct_challenge.bread")
                        .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
        );

        ItemStack sword = new ItemStack(Items.IRON_SWORD);
        sword.getOrCreateTag().putBoolean(PlayerPermissionHandler.BYPASS_NBT, true);
        sword.setDamageValue(sword.getMaxDamage() - gameRules.getInt(ChallengeGameRules.SWORD_DURABILITY));
        sword.setRepairCost(999999999);
        sword.setHoverName(
                Component.translatable("item.the_cct_challenge.sword")
                        .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
        );
        sword.enchant(Enchantments.SHARPNESS, 120);
        sword.enchant(Enchantments.UNBREAKING, 1);


        inv.add(totem.copy());
        inv.add(rations.copy());
        inv.add(sword.copy());

        data.markSpawnItemsGiven(player.getUUID());
    }
}
