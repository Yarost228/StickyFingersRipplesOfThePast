package com.hk47bot.rotp_stfn.action.stand;

import com.github.standobyte.jojo.action.ActionConditionResult;
import com.github.standobyte.jojo.action.ActionTarget;
import com.github.standobyte.jojo.action.stand.StandAction;
import com.github.standobyte.jojo.init.ModParticles;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.hk47bot.rotp_stfn.RotpStickyFingersAddon;
import com.hk47bot.rotp_stfn.init.InitParticles;
import net.minecraft.block.AirBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;

public class StickyFingersPassThroughWalls extends StandAction {
    public StickyFingersPassThroughWalls(StandAction.Builder builder) {
        super(builder.holdType());
    }

    @Override
    public ActionConditionResult checkConditions(LivingEntity user, IStandPower power, ActionTarget target) {
        if (!user.isOnGround()){
            return ActionConditionResult.NEGATIVE_CONTINUE_HOLD;
        }
        BlockPos eyeBlockPos = new BlockPos(user.getX(), user.getEyeY(), user.getZ());
        if (user.level.getBlockState(eyeBlockPos).getBlock() instanceof AirBlock && power.getHeldActionTicks() > 10) {
            power.setCooldownTimer(this, cooldown);
            return ActionConditionResult.NEGATIVE;
        }
        return ActionConditionResult.POSITIVE;
    }
    @Override
    protected void holdTick(World world, LivingEntity user, IStandPower power, int ticksHeld, ActionTarget target, boolean requirementsFulfilled) {
        if (world.isClientSide()){
            if (ticksHeld == 1){
                world.addParticle(InitParticles.FLOOR_ZIPPER.get(), user.getX(), user.getY() + 0.1F, user.getZ(), 0, 0, 0);
            }
        }
        else {
            if (user instanceof PlayerEntity && ((PlayerEntity) user).abilities.instabuild) return;
            power.consumeStamina(5F);
        }
    }

    @Override
    public void stoppedHolding(World world, LivingEntity user, IStandPower power, int ticksHeld, boolean willFire) {
        if (world.isClientSide()){
            BlockPos eyeBlockPos = new BlockPos(user.getX(), user.getEyeY(), user.getZ());
            Vector3d particlePos = Vector3d.atBottomCenterOf(eyeBlockPos).add(0, 0.1, 0);
            world.addParticle(InitParticles.FLOOR_ZIPPER.get(), user.getX(), particlePos.y(), user.getZ(), 0, 0, 0);
        }
    }
}
