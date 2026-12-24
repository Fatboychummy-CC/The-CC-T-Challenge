package games.fatboychummy.the_cct_challenge.block.block_entities;

import games.fatboychummy.the_cct_challenge.peripheral.enchantment.MechanizedEnchanterPeripheral;
import games.fatboychummy.the_cct_challenge.peripheral.events.EnchanterLevelUpEvent;
import games.fatboychummy.the_cct_challenge.peripheral.events.EnchantmentResultEvent;
import games.fatboychummy.the_cct_challenge.resources.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.function.Predicate;

public class MechanizedEnchanterBlockEntity extends BlockEntity implements Container {
    private ItemStack stored = new ItemStack(Items.IRON_PICKAXE); //ItemStack.EMPTY;
    private int enchantmentLevel = 0;
    private int successfulEnchantments = 0;
    private boolean enchanting = false;
    private int ticksRemaining = 0;
    private final MechanizedEnchanterPeripheral peripheral;

    public MechanizedEnchanterBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
        peripheral = new MechanizedEnchanterPeripheral(this);
    }

    public MechanizedEnchanterBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ChallengeBlockEntityTypes.MECHANIZED_ENCHANTER, blockPos, blockState);
        peripheral = new MechanizedEnchanterPeripheral(this);
    }

    public MechanizedEnchanterPeripheral getPeripheral() {
        return peripheral;
    }

    public boolean isEnchanting() {
        return enchanting;
    }

    public boolean hasEnchantableItem() {
        if (stored.isEmpty())
            return false;

        return !EnchantmentData.ItemType.fromItemStack(stored).equals(EnchantmentData.ItemType.NONE_APPLICABLE);
    }

    public int getEnchantmentLevel() {
        return enchantmentLevel;
    }

    public int getSuccessfulEnchantments() {
        return successfulEnchantments;
    }

    public Object[] startEnchant() {
        if (enchanting) {
            return new Object[] {false, "enchanter is busy"};
        }

        if (!hasEnchantableItem()) {
            return new Object[] {false, "no enchantable item in enchanter"};
        }

        enchanting = true;
        ticksRemaining = 2; // FIXME Temporary
        /*ticksRemaining = EnchantmentResourceLoader.DATA
                .getLevel(enchantmentLevel)
                .getProgressionData()
                .enchantmentTime();

         */

        setChanged();

        return new Object[] {true};
    }

    public static void tick(
            Level level,
            BlockPos pos,
            BlockState state,
            MechanizedEnchanterBlockEntity blockEntity
    ) {
        if (blockEntity.enchanting) {
            blockEntity.ticksRemaining--;
            if (blockEntity.ticksRemaining <= 0 && !level.isClientSide) {
                blockEntity.finishEnchant(level);
            }
        }
    }

    public ItemStack getStoredItem() {
        return stored;
    }

    private void destroyItem() {
        stored = ItemStack.EMPTY;
    }

    private @Nullable EnchantmentEntry applyEnchant(EnchantmentData.ItemType itemType, Level level) {
        ProgressionData.StrengthType strength = EnchantmentResourceLoader.DATA.getLevel(enchantmentLevel).rollStrength(level.random);

        if (strength.equals(ProgressionData.StrengthType.FAIL))
            return EnchantmentEntry.NONE;

        if (strength.equals(ProgressionData.StrengthType.BREAK)) {
            //destroyItem(); temp disable
            return null;
        }

        EnchantmentEntry rolled = EnchantmentResourceLoader.DATA.getLevel(enchantmentLevel).rollEnchantment(
                level.random,
                itemType,
                strength
        );

        if (rolled == null)
            return EnchantmentEntry.NONE;

        stored.enchant(rolled.loaded(), rolled.power());

        return rolled;
    }

    private boolean canEnchantFurther(EnchantmentData.ItemType itemType) {
        return true; // FIXME
    }

    private void queueEnchantSuccess(String result, @Nullable Integer level) {
        peripheral.queueEvent(new EnchantmentResultEvent(
                peripheral.getUUID(),
                true,
                result,
                level
        ));
    }

    private void queueEnchantFail(String result) {
        peripheral.queueEvent(new EnchantmentResultEvent(
                peripheral.getUUID(),
                false,
                result,
                null
        ));
    }

    private void finishEnchant(Level level) {
        enchanting = false;
        setChanged();

        if (stored.isEmpty()) {
            queueEnchantFail("Item was removed.");
            return;
        }

        EnchantmentData.ItemType itemType = EnchantmentData.ItemType.fromItemStack(stored);

        if (!canEnchantFurther(itemType)) {
            queueEnchantFail("Cannot enchant item further.");
            return;
        }

        if (itemType.equals(EnchantmentData.ItemType.NONE_APPLICABLE)) {
            queueEnchantFail("Not a valid item for enchanting.");
            return;
        }

        EnchantmentEntry enchantment = applyEnchant(itemType, level);

        if (enchantment == null) {
            queueEnchantFail("Item broke.");
            return;
        }
        if (enchantment == EnchantmentEntry.NONE) {
            queueEnchantFail("Enchantment failed.");
            return;
        }

        queueEnchantSuccess(enchantment.name(), enchantment.power());
        successfullyEnchant();
    }

    private void successfullyEnchant() {
        successfulEnchantments++;

        if (shouldLevelUp()) {
            enchantmentLevel++;
            successfulEnchantments = 0;

            peripheral.queueEvent(new EnchanterLevelUpEvent(enchantmentLevel));

            setChanged();
            return;
        }

        setChanged();
    }

    private boolean shouldLevelUp() {
        ProgressionData data = EnchantmentResourceLoader.DATA.getLevel(enchantmentLevel).getProgressionData();
        if (data.threshold() == -1)
            return false; // Never level up on -1.

        return successfulEnchantments >= data.threshold();
    }


    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);

        compoundTag.put("Item", stored.save(new CompoundTag()));
        compoundTag.putInt("EnchantmentLevel", enchantmentLevel);
        compoundTag.putInt("SuccessfulEnchantments", successfulEnchantments);
        compoundTag.putInt("TicksRemaining", ticksRemaining);
        compoundTag.putBoolean("Enchanting", enchanting);
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);

        stored = ItemStack.of(compoundTag.getCompound("Item"));
        enchantmentLevel = compoundTag.getInt("EnchantmentLevel");
        successfulEnchantments = compoundTag.getInt("SuccessfulEnchantments");
        ticksRemaining = compoundTag.getInt("TicksRemaining");
        enchanting = compoundTag.getBoolean("Enchanting");
    }

    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    @NotNull
    public ItemStack getItem(int slot) {
        if (slot != 0)
            throw new IndexOutOfBoundsException("only one item in this bad boi");

        return stored;
    }

    @Override
    @NotNull
    public ItemStack removeItem(int slot, int limit) {
        if (slot != 0)
            throw new IndexOutOfBoundsException("only one item in this bad boi");

        ItemStack _stored = stored;
        stored = ItemStack.EMPTY;

        if (enchanting) {
            enchanting = false;
            ticksRemaining = 0;
            queueEnchantFail("Item was removed.");
        }

        this.setChanged();

        return _stored;
    }

    @Override
    @NotNull
    public ItemStack removeItemNoUpdate(int slot) {
        if (slot != 0)
            throw new IndexOutOfBoundsException("only one item in this bad boi");

        ItemStack _stored = stored;
        stored = ItemStack.EMPTY;

        return _stored;
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {
        if (slot != 0)
            throw new IndexOutOfBoundsException("only one item in this bad boi");

        stored = itemStack;

        this.setChanged();
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public void setChanged() {
        super.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }

    @Override
    public void startOpen(Player player) {
        // Nothing!
    }

    @Override
    public void stopOpen(Player player) {
        // NO THING
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack itemStack) {
        return slot == 0;
    }

    @Override
    public void clearContent() {
        stored = ItemStack.EMPTY;
    }

    @Override
    public boolean canTakeItem(Container container, int slot, ItemStack itemStack) {
        return slot == 0 && !stored.isEmpty();
    }

    @Override
    public int countItem(Item item) {
        return Container.super.countItem(item);
    }

    @Override
    public boolean hasAnyOf(Set<Item> set) {
        return Container.super.hasAnyOf(set);
    }

    @Override
    public boolean hasAnyMatching(Predicate<ItemStack> predicate) {
        return Container.super.hasAnyMatching(predicate);
    }
}
