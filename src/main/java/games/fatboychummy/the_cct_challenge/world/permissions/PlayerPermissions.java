package games.fatboychummy.the_cct_challenge.world.permissions;

import games.fatboychummy.the_cct_challenge.world.ChallengeTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class PlayerPermissions {
    /*
     * The permissions work as follows:
     * 1. In base mode and hardcore mode, the player cannot break blocks, place blocks, attack mobs, or use blocks
     *    (other than buttons, pressure plates, levers, and monitors).
     * 2. In autonomous mode, the player cannot even interact with the above non-restrictions.
     */

    private boolean isBypassed = false;
    private boolean level2 = false;
    private boolean hasBypassed = false;



    /**
     * Sets whether the player is bypassing permission restrictions.
     * @param bypass If true, allows the player to bypass restrictions.
     */
    public void setBypassing(boolean bypass) {
        isBypassed = bypass;
        hasBypassed = isBypassed || hasBypassed;
    }



    /**
     * Returns whether this player has ever bypassed in the past.
     * @return True if the player has ever bypassed.
     */
    public boolean playerHasBypassed() {
        return hasBypassed;
    }



    public boolean playerIsBypassing() {
        return isBypassed;
    }



    /**
     * No reversing this decision is allowed. Once the player goes into level 2 (autonomous mode), it is assumed
     * they will stick to it for the entire world duration.
     */
    public void markLevel2() {
        level2 = true;
    }



    public boolean isLevel2() {
        return level2;
    }



    public boolean canBreakBlock(BlockState block) {
        if (!level2 && block.is(ChallengeTags.BREAKABLE_BLOCKS))
            return true;

        return isBypassed;
    }



    public boolean canPlaceBlock(Item item) {
        if (item instanceof BlockItem blockItem)
            if (!level2 && blockItem.getBlock().defaultBlockState().is(ChallengeTags.PLACEABLE_BLOCKS))
                return true;

        return isBypassed;
    }



    public boolean canUseItem(ItemStack item) {
        if (item.isEdible())
            return true;

        return isBypassed;
    }



    public boolean canPickupItems() {
        return isBypassed;
    }



    public boolean canUseBlock(BlockState state) {
        if (!level2 && state.is(ChallengeTags.USABLE_BLOCKS)) {
            return true;
        }

        return isBypassed;
    }



    public boolean canAttack() {
        return isBypassed;
    }
}
