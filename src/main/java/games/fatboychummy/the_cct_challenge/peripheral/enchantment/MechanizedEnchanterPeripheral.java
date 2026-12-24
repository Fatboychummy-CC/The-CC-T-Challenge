package games.fatboychummy.the_cct_challenge.peripheral.enchantment;

import dan200.computercraft.api.detail.VanillaDetailRegistries;
import dan200.computercraft.api.lua.*;
import dan200.computercraft.api.peripheral.IComputerAccess;
import dan200.computercraft.api.peripheral.IPeripheral;
import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import games.fatboychummy.the_cct_challenge.block.block_entities.MechanizedEnchanterBlockEntity;
import games.fatboychummy.the_cct_challenge.peripheral.events.ComputerEvent;
import games.fatboychummy.the_cct_challenge.peripheral.events.EnchantmentResultEvent;
import games.fatboychummy.the_cct_challenge.resources.EnchantmentData;
import games.fatboychummy.the_cct_challenge.resources.EnchantmentResourceLoader;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class MechanizedEnchanterPeripheral implements IPeripheral {
    private final List<@NotNull IComputerAccess> computers = new ArrayList<>();
    private final MechanizedEnchanterBlockEntity blockEntity;
    private final UUID peripheralUUID = UUID.randomUUID();

    public MechanizedEnchanterPeripheral(MechanizedEnchanterBlockEntity blockEntity) {
        this.blockEntity = blockEntity;
    }

    public UUID getUUID() {
        return peripheralUUID;
    }

    @Override
    @NotNull
    public String getType() {
        return TheCCTChallenge.id("mechanized_enchanter").toString();
    }

    @Override
    @NotNull
    public Set<String> getAdditionalTypes() {
        return IPeripheral.super.getAdditionalTypes();
    }

    @Override
    @Nullable
    public Object getTarget() {
        return this.blockEntity;
    }

    @Override
    public boolean equals(@Nullable IPeripheral other) {
        if (other instanceof MechanizedEnchanterPeripheral mep) {
            return peripheralUUID == mep.peripheralUUID;
        }

        return false;
    }

    @LuaFunction
    public final MethodResult enchant(ILuaContext context) throws LuaException {
        return new EnchantCallback(
                this.peripheralUUID.toString(),
                context.issueMainThreadTask(blockEntity::startEnchant)
        ).pull;
    }

    @LuaFunction(mainThread = true)
    public final int getLevel() {
        return blockEntity.getEnchantmentLevel() + 1;
    }

    @LuaFunction(mainThread = true)
    public final int getTime() {
        return EnchantmentResourceLoader.DATA.getLevel(blockEntity.getEnchantmentLevel())
                .getProgressionData()
                .enchantmentTime();
    }

    @LuaFunction(mainThread = true)
    public final int getToolLimit() {
        return EnchantmentResourceLoader.DATA.getLevel(blockEntity.getEnchantmentLevel())
                .getEnchantmentLimitFor(EnchantmentData.ItemType.PICKAXE);
    }

    @LuaFunction(mainThread = true)
    public final int getArmorLimit() {
        return EnchantmentResourceLoader.DATA.getLevel(blockEntity.getEnchantmentLevel())
                .getEnchantmentLimitFor(EnchantmentData.ItemType.CHESTPLATE);
    }

    @LuaFunction(mainThread = true)
    public final int getEnchantsToNextLevel() {
        return EnchantmentResourceLoader.DATA.getLevel(blockEntity.getEnchantmentLevel())
                .getProgressionData().threshold() - blockEntity.getSuccessfulEnchantments();
    }

    @LuaFunction(mainThread = true)
    public final @Nullable Map<?, ?> getItem() {
        ItemStack stored = blockEntity.getStoredItem();

        return stored.isEmpty() ? null : VanillaDetailRegistries.ITEM_STACK.getDetails(stored);
    }

    @LuaFunction(mainThread = true)
    public final String testBlockEntity() {
        var storage = ItemStorage.SIDED.find(
                blockEntity.getLevel(),
                blockEntity.getBlockPos(),
                blockEntity.getBlockState(),
                blockEntity,
                null
        );


        TheCCTChallenge.LOGGER.info("ENCHANTER STORAGE: {}", storage);
        return storage == null ? "NAR" : "YAR";
    }



    @Override
    public void attach(@NotNull IComputerAccess computer) {
        synchronized (computers) {
            computers.add(computer);
        }
    }

    @Override
    public void detach(@NotNull IComputerAccess computer) {
        synchronized (computers) {
            computers.remove(computer);
        }
    }

    public void queueEvent(@NotNull ComputerEvent event) {
        Object[] args = event.getArgs();
        Object[] objects = new Object[args.length + 1]; // is it required to copy to a new object? idfk
        System.arraycopy(args, 0, objects, 1, args.length);

        synchronized (computers) {
            for (IComputerAccess computer : computers) {
                objects[0] = computer.getAttachmentName();
                computer.queueEvent(event.getEventName(), objects);
            }
        }
    }

    private static final class EnchantCallback implements ILuaCallback {
        private static final String MALFORMED = "Event is malformed. Is something spoofing our event?";
        final MethodResult pull = MethodResult.pullEvent(null, this);
        private final String uuid;
        private final long taskID;

        EnchantCallback(String uuid, long taskID) {
            this.uuid = uuid;
            this.taskID = taskID;
        }

        // these are some crazy event loops happening here
        @Override
        @NotNull
        public MethodResult resume(Object @NotNull [] objects) {

            // No args, ignore
            if (objects.length == 0)
                return pull;

            // Early check for `task_complete`.
            if ("task_complete".equals(objects[0])) {
                if (objects.length < 3)
                    return pull; // malformed task_completed

                if (!(objects[1] instanceof Number id) || id.longValue() != taskID)
                    return pull; // not our task

                if (!(objects[2] instanceof Boolean success) || !success) {
                    String error = objects.length > 3 && objects[3] instanceof String s ? s + " | Please report this." : "Task execution failed. Please report this.";
                    return MethodResult.of(false, error); // Unknown (or possibly known) error
                }

                if (objects.length < 4 || !(objects[3] instanceof Boolean started))
                    return MethodResult.of(false, MALFORMED); // malformed task_completed for our own task


                if (objects.length > 4 && objects[4] instanceof String message)
                    return MethodResult.of(false, message); // Already enchanting / no enchantable item

                if (!started)
                    return MethodResult.of(false, "The enchanter doesn't feel like it right now."); // Any other reason for failure???

                return pull; // Enchanter started successfully, wait for the result.
            }


            // Not our event
            if (objects.length < 5 || !EnchantmentResultEvent.EVENT.equals(objects[0]))
                return pull;

            // Not our enchanter
            if (!(objects[2] instanceof String eventUUID) || !uuid.equals(eventUUID))
                return pull;

            // Validation
            if (!(objects[3] instanceof Boolean success) || !(objects[4] instanceof String message))
                return MethodResult.of(false, MALFORMED);
            if (success) {
                if (objects.length != 6 || !(objects[5] instanceof Number power))
                    return MethodResult.of(false, MALFORMED);

                // We all good
                return MethodResult.of(true, message, power);
            }

            return MethodResult.of(false, message);
        }
    }
}
