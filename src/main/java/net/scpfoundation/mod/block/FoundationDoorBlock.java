package net.scpfoundation.mod.block;

import net.minecraft.block.BlockSetType;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.scpfoundation.mod.item.KeycardItem;

public class FoundationDoorBlock extends DoorBlock {
    private final int requiredLevel;

    public FoundationDoorBlock(Settings settings, int requiredLevel) {
        super(settings, BlockSetType.IRON);
        this.requiredLevel = requiredLevel;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        ItemStack stack = player.getStackInHand(hand);
        if (stack.getItem() instanceof KeycardItem keycard) {
            if (keycard.getAccessLevel() >= this.requiredLevel) {
                if (!world.isClient) {
                    boolean open = !state.get(OPEN);
                    world.setBlockState(pos, state.with(OPEN, open), 10);
                    world.playSound(null, pos, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundCategory.BLOCKS, 1.0f, open ? 1.1f : 0.9f);
                }
                return ActionResult.SUCCESS;
            }
            if (!world.isClient) {
                player.sendMessage(Text.literal("Недостаточный уровень допуска. Требуется уровень " + requiredLevel), true);
            }
            return ActionResult.FAIL;
        }
        if (!world.isClient) {
            player.sendMessage(Text.literal("Требуется ключ-карта уровня " + requiredLevel + "+"), true);
        }
        return ActionResult.CONSUME;
    }
}
