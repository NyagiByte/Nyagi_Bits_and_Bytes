package net.madelyn.nyagibits_bytes.content.item.custom;

import net.madelyn.nyagibits_bytes.content.item.NBNBItem;
import net.madelyn.nyagibits_bytes.registry.helpers.ItemInfo;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SignApplicator;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

//This item can wax things, like honeycombs
public class CustomWaxingItem extends NBNBItem implements SignApplicator {

    public CustomWaxingItem(ItemInfo.ItemProperties props){
        super(props);
    }


    public InteractionResult useOn(UseOnContext p_150869_) {
        Level level = p_150869_.getLevel();
        BlockPos blockpos = p_150869_.getClickedPos();
        BlockState blockstate = level.getBlockState(blockpos);
        return HoneycombItem.getWaxed(blockstate).map((p_238251_) -> {
            Player player = p_150869_.getPlayer();
            ItemStack itemstack = p_150869_.getItemInHand();
            if (player instanceof ServerPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer)player, blockpos, itemstack);
            }
            if(getTraits().contains(ItemTraits.HAS_DURABILITY)&& player instanceof ServerPlayer srvPlayer){
                itemstack.hurtAndBreak(1, player, p -> {
                    p.broadcastBreakEvent(p_150869_.getHand());
                });
            } else  itemstack.shrink(1);
            level.setBlock(blockpos, p_238251_, 11);
            level.gameEvent(GameEvent.BLOCK_CHANGE, blockpos, GameEvent.Context.of(player, p_238251_));
            level.levelEvent(player, 3003, blockpos, 0);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }).orElse(InteractionResult.PASS);
    }





    @Override
    public boolean tryApplyToSign(Level level, SignBlockEntity sign, boolean flag, Player player) {
        if (sign.setWaxed(true)) {
            level.levelEvent((Player)null, 3003, sign.getBlockPos(), 0);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean canApplyToSign(SignText p_278084_, Player p_277515_) {
        return true;
    }
}
