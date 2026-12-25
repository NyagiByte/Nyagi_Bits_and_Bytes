package net.madelyn.nyagibits_bytes.content.block.custom;

import net.madelyn.nyagibits_bytes.content.block.NBNBBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ForgeHooks;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.world.level.block.NetherWartBlock.AGE;

//This block, on random ticks, increases the growth stage of nether wart planted on top.
public class RichSoulSoilBlock extends NBNBBlock {

    public RichSoulSoilBlock(Properties properties){
        super(properties);
    }

    @Override
    public boolean isRandomlyTicking(@NotNull BlockState state){
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockState above = level.getBlockState(pos.above());
        //This is the logic nether wart uses when growing. Replicating it should ensure compatibility.
        if(above.is(Blocks.NETHER_WART) && above.getValue(AGE) < 3
        && ForgeHooks.onCropsGrowPre(level, pos.above(), above, true)){ //the "true" here replaces the 10% chance to grow. If you want a dial to tweak, start here.
            above = above.setValue(AGE, above.getValue(AGE) + 1);
            level.setBlock(pos.above(), above, 2);
            ForgeHooks.onCropsGrowPost(level, pos.above(), above);
        }
    }


}
