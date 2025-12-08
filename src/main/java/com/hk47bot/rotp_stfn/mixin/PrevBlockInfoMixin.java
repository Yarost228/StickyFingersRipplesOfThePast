package com.hk47bot.rotp_stfn.mixin;

import com.github.standobyte.jojo.capability.chunk.ChunkCap;
import com.hk47bot.rotp_stfn.block.StickyFingersZipperBlock;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ChunkCap.PrevBlockInfo.class, remap = false)
public class PrevBlockInfoMixin {

    @Shadow @Final
    public BlockState state;

    @Inject(method = "onRestore", at = @At("RETURN"), cancellable = true)
    private void cancelZipperRestoration(CallbackInfoReturnable<Boolean> cir){
        if (state.getBlock() instanceof StickyFingersZipperBlock){
            cir.setReturnValue(false);
        }
    }
}
