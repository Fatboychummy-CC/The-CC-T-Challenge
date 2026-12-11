package games.fatboychummy.the_cct_challenge.mixin;

import dan200.computercraft.api.turtle.ITurtleAccess;
import dan200.computercraft.api.turtle.TurtleAnimation;
import dan200.computercraft.api.turtle.TurtleCommandResult;
import dan200.computercraft.shared.turtle.core.MoveDirection;
import dan200.computercraft.shared.turtle.core.TurtleMoveCommand;
import games.fatboychummy.the_cct_challenge.TheCCTChallenge;
import net.minecraft.BlockUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.PortalForcer;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(TurtleMoveCommand.class)
public class TurtleMoveNetherPortalMixin {
	@Shadow
	@Final
	private MoveDirection direction;

	@Unique
	@Nullable
    private static BlockPos getPortalDestination(
			ServerLevel source,
			ServerLevel destination,
			BlockPos sourcePos,
			Direction direction
	) {
		double scale = DimensionType.getTeleportationScale(
				source.dimensionType(),
				destination.dimensionType()
		);

		BlockPos target = destination.getWorldBorder().clampToBounds(
				sourcePos.getX() * scale,
				sourcePos.getY(),
				sourcePos.getZ() * scale
		);

		boolean isNether =
				destination.dimension() == Level.NETHER;

		PortalForcer forcer = destination.getPortalForcer();
        Optional<BlockUtil.FoundRectangle> portal = forcer.findPortalAround(
				target,
				isNether,
				destination.getWorldBorder()
		);

		if (portal.isEmpty()) {
			// Create the portal.
			// Noting that we use getClockWise because the portal axis is actually the portal blocks itself,
			// not the direction the player or (in this case) the turtle exits.
			portal = forcer.createPortal(target, direction.getClockWise().getAxis());
		}

		return portal.isPresent() ? portal.get().minCorner : null;
	}

	@Inject(
			at = @At(
					value = "INVOKE",
					target = "Ldan200/computercraft/shared/util/WorldUtil;isEmptyBlock(Lnet/minecraft/world/level/block/state/BlockState;)Z"
			),
			method = "execute",
			cancellable = true
	)
	private void beforeObstructionCheck(ITurtleAccess turtle, CallbackInfoReturnable<TurtleCommandResult> cir) {
		TheCCTChallenge.LOGGER.info("We done injected successfully nerds");
		ServerLevel level = (ServerLevel) turtle.getLevel();
		Direction moveDirection = this.direction.toWorldDir(turtle);
		BlockPos currentPosition = turtle.getPosition();
		BlockPos newPosition = currentPosition.relative(moveDirection);
		BlockState state = turtle.getLevel().getBlockState(newPosition);

		if (state.is(BlockTags.PORTALS)) {
			TheCCTChallenge.LOGGER.info("Le portalis");
			// Force movement into the portal to succeed... So long as there's fuel.

			if (turtle.isFuelNeeded() && turtle.getFuelLevel() < 1) {
				cir.setReturnValue(TurtleCommandResult.failure("Out of fuel"));
				return;
			}


			ServerLevel targetLevel = level.dimension() == Level.OVERWORLD ?
					level.getServer().getLevel(Level.NETHER) :
					level.getServer().getLevel(Level.OVERWORLD);

			if (targetLevel == null) {
				TheCCTChallenge.LOGGER.warn("Failed to get target level.");
				cir.setReturnValue(TurtleCommandResult.failure("Movement failed"));
				return;
			}

			BlockPos netherPortalPos = getPortalDestination(
					level,
					targetLevel,
					newPosition,
					moveDirection
			);

			if (netherPortalPos == null) {
				TheCCTChallenge.LOGGER.warn("Failed to create portal in other dimension.");
				cir.setReturnValue(TurtleCommandResult.failure("Movement failed"));
				return;
			}

			newPosition = netherPortalPos.relative(moveDirection);
			if (!turtle.teleportTo(targetLevel, newPosition)) {
				TheCCTChallenge.LOGGER.warn("Failed to yeet to other dimension.");
				TheCCTChallenge.LOGGER.info("Position: {} | Dim: {}-{}", newPosition, level, level.dimension());
				cir.setReturnValue(TurtleCommandResult.failure("Movement failed"));
				return;
			}

			level.sendParticles(
					ParticleTypes.END_ROD,
					currentPosition.getX() + 0.5,
					currentPosition.getY() + 0.5,
					currentPosition.getZ() + 0.5,
					25, 0.5, 1.0, 0.5, 0.05
			);
			targetLevel.sendParticles(
					ParticleTypes.END_ROD,
					newPosition.getX() + 0.5,
					newPosition.getY() + 0.5,
					newPosition.getZ() + 0.5,
					25, 0.5, 1.0, 0.5, 0.05
			);

			TheCCTChallenge.LOGGER.info("The turtle should have succeeded...");

			turtle.consumeFuel(1);

			switch (this.direction) {
				case FORWARD -> turtle.playAnimation(TurtleAnimation.MOVE_FORWARD);
				case BACK -> turtle.playAnimation(TurtleAnimation.MOVE_BACK);
				case UP -> turtle.playAnimation(TurtleAnimation.MOVE_UP);
				case DOWN -> turtle.playAnimation(TurtleAnimation.MOVE_DOWN);
			}

			cir.setReturnValue(TurtleCommandResult.success());
		}
	}
}