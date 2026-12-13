package games.fatboychummy.the_cct_challenge.world.worldgen;

import dan200.computercraft.api.turtle.ITurtleAccess;
import dan200.computercraft.shared.turtle.blocks.TurtleBlockEntity;
import games.fatboychummy.the_cct_challenge.world.data.ChallengeWorldData;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;

public class BonusTurtle {
    public static void init() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            ServerLevel level = server.overworld();
            ChallengeWorldData data = ChallengeWorldData.get(level);

            if (data.hasStarterTurtleSpawned())
                return;

            if (spawn(level))
                data.setStarterTurtleSpawned();
        });
    }

    private static boolean spawn(ServerLevel level) {
        BlockPos spawn = level.getSharedSpawnPos();
        int spawnX = spawn.getX();
        int spawnZ = spawn.getZ();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        Block turtleBlock = BuiltInRegistries.BLOCK.get(
                new ResourceLocation("computercraft", "turtle_normal")
        );

        for (int x = -10; x <= 10; x++) {
            for (int z = -10; z <= 10; z++) {
                mutable.set(spawnX + x, 0, spawnZ + z);
                BlockPos pos = level.getHeightmapPos(
                        Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                        mutable
                );

                if (!level.isEmptyBlock(pos) && !level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
                    continue;
                }

                if (!level.setBlock(pos, turtleBlock.defaultBlockState(), 3)) {
                    continue;
                }

                if (level.getBlockEntity(pos) instanceof TurtleBlockEntity turtleEntity) {
                    ITurtleAccess turtle = turtleEntity.getAccess();

                    // Starting inventory.
                    Container turtleInventory = turtle.getInventory();
                    turtleInventory.setItem(0, new ItemStack(Items.CRAFTING_TABLE));
                    turtleInventory.setItem(1, new ItemStack(Items.WOODEN_AXE));

                    // Starting fuel of 100.
                    turtle.addFuel(100);

                    turtleEntity.setChanged(); // TODO: Check if needed?

                    return true;
                }

                level.removeBlock(pos, false);
            }
        }

        return false;
    }
}
