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
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

public class PlayerPermissionHandler {
    public static String BYPASS_NBT = "cct_challenge:BypassPermissionCheck";

    private static final Set<EntityType<?>> DISALLOWED_ENTITIES = new HashSet<>();

    public static void init() {
        TheCCTChallenge.LOGGER.info("init permission handler");

        // End mobs
        DISALLOWED_ENTITIES.add(EntityType.ENDERMITE);
        DISALLOWED_ENTITIES.add(EntityType.ENDER_DRAGON);
        DISALLOWED_ENTITIES.add(EntityType.ENDERMAN);
        DISALLOWED_ENTITIES.add(EntityType.SHULKER);

        // Nether mobs
        DISALLOWED_ENTITIES.add(EntityType.BLAZE);
        DISALLOWED_ENTITIES.add(EntityType.GHAST);
        DISALLOWED_ENTITIES.add(EntityType.ZOMBIFIED_PIGLIN);
        DISALLOWED_ENTITIES.add(EntityType.PIGLIN_BRUTE);
        DISALLOWED_ENTITIES.add(EntityType.PIGLIN);
        DISALLOWED_ENTITIES.add(EntityType.MAGMA_CUBE);
        DISALLOWED_ENTITIES.add(EntityType.STRIDER);
        DISALLOWED_ENTITIES.add(EntityType.WITHER_SKELETON);
        DISALLOWED_ENTITIES.add(EntityType.ZOGLIN);
        DISALLOWED_ENTITIES.add(EntityType.HOGLIN);

        // Boss Mobs
        DISALLOWED_ENTITIES.add(EntityType.WITHER);
        DISALLOWED_ENTITIES.add(EntityType.WARDEN);
        DISALLOWED_ENTITIES.add(EntityType.ELDER_GUARDIAN);
        DISALLOWED_ENTITIES.add(EntityType.VINDICATOR);
        DISALLOWED_ENTITIES.add(EntityType.RAVAGER);
        DISALLOWED_ENTITIES.add(EntityType.ILLUSIONER); // nobody would ever face one still afaik???

        // Boss Mob assistants or whatever you want to call them
        DISALLOWED_ENTITIES.add(EntityType.WITHER_SKULL);
        DISALLOWED_ENTITIES.add(EntityType.VEX);
        DISALLOWED_ENTITIES.add(EntityType.EVOKER);
        DISALLOWED_ENTITIES.add(EntityType.GUARDIAN);
        DISALLOWED_ENTITIES.add(EntityType.PILLAGER);

        // Mobs that drop useful items that should be collected by turtles.
        DISALLOWED_ENTITIES.add(EntityType.IRON_GOLEM);
        DISALLOWED_ENTITIES.add(EntityType.WITCH);
        //DISALLOWED_ENTITIES.add(EntityType.WANDERING_TRADER);
        //DISALLOWED_ENTITIES.add(EntityType.TRADER_LLAMA);

        // Annoying mobs that players need to find a way around
        DISALLOWED_ENTITIES.add(EntityType.SILVERFISH);
        DISALLOWED_ENTITIES.add(EntityType.PHANTOM);

        // Let's not allow trolling
        DISALLOWED_ENTITIES.add(EntityType.PLAYER);

        AttackEntityCallback.EVENT.register(
                (player, world, hand, entity, hitResult) -> {
                    if (player instanceof FakePlayer)
                        return InteractionResult.PASS;

                    ItemStack item = player.getItemInHand(hand);
                    CompoundTag tag = item.getTag();
                    if (tag != null && tag.contains(BYPASS_NBT) && !DISALLOWED_ENTITIES.contains(entity.getType())) {
                        if (world instanceof ServerLevel) {
                            Vec3 pos = entity.getPosition(0.0f);
                            world.explode(
                                    entity,
                                    pos.x,
                                    pos.y,
                                    pos.z,
                                    1.0f,
                                    Level.ExplosionInteraction.NONE
                            );
                        }

                        return InteractionResult.PASS;
                    }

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
