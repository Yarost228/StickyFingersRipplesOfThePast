package com.hk47bot.rotp_stfn.mixin;

import com.github.standobyte.jojo.action.stand.GoldExperienceHeal;
import com.hk47bot.rotp_stfn.entity.bodypart.BodyPartEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GoldExperienceHeal.class, remap = false)
public abstract class GoldExperienceHealMixin {
    @Shadow
    public static boolean isLiving(LivingEntity entity){return true;}

    @Inject(method = "isLiving", at = @At("RETURN"), cancellable = true)
    private static void isBodyPartLiving(LivingEntity entity, CallbackInfoReturnable<Boolean> cir){
        if (entity instanceof BodyPartEntity){
            BodyPartEntity bodyPart = (BodyPartEntity) entity;
            if (bodyPart.getOwner() != null){
                cir.setReturnValue(isLiving(bodyPart.getOwner()));
            }
        }
    }
}
