package games.fatboychummy.the_cct_challenge.world.player;

import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissionHolder;
import games.fatboychummy.the_cct_challenge.world.permissions.PlayerPermissions;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class PlayerPermissionHandler {
    public static void init() {
        TheCCTChallenge.LOGGER.info("init permission handler");

        AttackEntityCallback.EVENT.register(
                (player, world, hand, entity, hitResult) -> {
                    if (player instanceof FakePlayer)
                        return InteractionResult.PASS;

                    PlayerPermissions perms = PlayerPermissionHolder.getPermissions(player);

                    if (perms == null) {
                        TheCCTChallenge.LOGGER.warn("Player {} failed to get permissions on entity attack!", player);
                        player.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
                        return InteractionResult.FAIL;
                    }

                    return perms.canAttack() ?
                            InteractionResult.PASS : InteractionResult.FAIL;
                }
        );



        PlayerBlockBreakEvents.BEFORE.register(
                (level, player, pos, state, blockEntity) -> {
                    if (player instanceof FakePlayer)
                        return true;

                    PlayerPermissions perms = PlayerPermissionHolder.getPermissions(player);

                    if (perms == null) {
                        TheCCTChallenge.LOGGER.warn("Player {} failed to get permissions on block break!", player);
                        player.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
                        return false;
                    }

                    return perms.canBreakBlock(state);
                }
        );



        UseBlockCallback.EVENT.register(
                (player, world, hand, hitResult) -> {
                    if (player instanceof FakePlayer)
                        return InteractionResult.PASS;

                    PlayerPermissions perms = PlayerPermissionHolder.getPermissions(player);
                    Item item = player.getItemInHand(hand).getItem();
                    BlockState state = world.getBlockState(hitResult.getBlockPos());

                    if (perms == null) {
                        TheCCTChallenge.LOGGER.warn("Player {} failed to get permissions on use block!", player);
                        player.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
                        return InteractionResult.FAIL;
                    }

                    if (perms.canPlaceBlock(item) && !state.hasBlockEntity()) {
                        return InteractionResult.PASS;
                    }

                    return perms.canUseBlock(state) ?
                            InteractionResult.PASS : InteractionResult.FAIL;
                }
        );



        UseItemCallback.EVENT.register(
                (player, world, hand) -> {
                    PlayerPermissions perms = PlayerPermissionHolder.getPermissions(player);
                    ItemStack stack = player.getItemInHand(hand);
                    if (player instanceof FakePlayer)
                        return InteractionResultHolder.pass(stack);

                    if (perms == null) {
                        TheCCTChallenge.LOGGER.warn("Player {} failed to get permissions on use item!", player);
                        player.sendSystemMessage(Component.translatable("message.the_cct_challenge.failed_permissions"));
                        return InteractionResultHolder.fail(stack);
                    }

                    return perms.canUseItem(stack) || perms.canPlaceBlock(stack.getItem()) ?
                            InteractionResultHolder.pass(stack) : InteractionResultHolder.fail(stack);
                }
        );



        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            PlayerPermissionHolder.registerPlayer(handler.getPlayer());
            TheCCTChallenge.LOGGER.info("Registered permissions for player {}", handler.getPlayer().getName().getString());
        });
    }
}
