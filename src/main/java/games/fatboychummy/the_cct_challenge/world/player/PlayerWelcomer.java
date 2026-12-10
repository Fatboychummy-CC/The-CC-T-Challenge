package games.fatboychummy.the_cct_challenge.world.player;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerGamePacketListener;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public class PlayerWelcomer {
    public static void init() {
        ServerPlayConnectionEvents.JOIN.register(PlayerWelcomer::welcomePlayer);
    }



    private static void welcomePlayer(ServerGamePacketListener handler, PacketSender sender, MinecraftServer server) {
        ServerPlayer player = ((ServerGamePacketListenerImpl) handler).getPlayer();

        player.sendSystemMessage(Component.translatable("message.the_cct_challenge.welcome"));
    }
}
