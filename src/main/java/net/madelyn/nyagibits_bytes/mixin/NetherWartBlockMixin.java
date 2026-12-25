package net.madelyn.nyagibits_bytes.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.madelyn.nyagibits_bytes.misc.ModTags.Blocks.CAN_GROW_NETHER_WART;

@Mixin(NetherWartBlock.class)
public class NetherWartBlockMixin {
    @Inject(method = "mayPlaceOn", at = @At("RETURN"), cancellable = true)
    private void checkForSoilTag(BlockState p_54991_, BlockGetter p_54992_, BlockPos p_54993_, CallbackInfoReturnable<Boolean> cir){
        cir.setReturnValue(p_54991_.is(CAN_GROW_NETHER_WART));
    }
}
