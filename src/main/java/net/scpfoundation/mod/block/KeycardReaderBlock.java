package net.scpfoundation.mod.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.scpfoundation.mod.item.KeycardItem;

public class KeycardReaderBlock extends Block {
    public KeycardReaderBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack stack = player.getStackInHand(hand);
        if (!(stack.getItem() instanceof KeycardItem card)) {
            if (!world.isClient) {
                player.sendMessage(Text.literal("Приложите ключ-карту Фонда"), true);
            }
            return ActionResult.PASS;
        }

        if (!world.isClient) {
            for (Direction dir : Direction.values()) {
                BlockPos neighbor = pos.offset(dir);
                BlockState neighborState = world.getBlockState(neighbor);
                if (neighborState.getBlock() instanceof FoundationDoorBlock door) {
                    return door.onUse(neighborState, world, neighbor, player, hand, hit);
                }
            }
            world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_BIT.value(), SoundCategory.BLOCKS, 0.8f, 1.4f);
            player.sendMessage(Text.literal("Карта принята: уровень " + card.getAccessLevel()), true);
        }
        return ActionResult.SUCCESS;
    }
}
