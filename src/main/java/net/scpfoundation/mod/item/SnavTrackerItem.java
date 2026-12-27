package net.scpfoundation.mod.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import java.util.List;

public class SnavTrackerItem extends Item {
    public SnavTrackerItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            Box area = user.getBoundingBox().expand(64.0);
            List<Entity> found = world.getOtherEntities(user, area, e -> e.getType().getTranslationKey().contains("scpmod.scp_"));
            if (found.isEmpty()) {
                user.sendMessage(Text.literal("S-NAV: аномалии в радиусе 64 блоков не обнаружены"), true);
            } else {
                Entity nearest = found.get(0);
                double dist = Math.round(user.distanceTo(nearest) * 10.0) / 10.0;
                user.sendMessage(Text.literal("S-NAV: " + nearest.getName().getString() + " — " + dist + " м"), true);
            }
            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
