package net.scpfoundation.mod.item;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import java.util.List;

public class KeycardItem extends Item {
    private final int accessLevel;

    public KeycardItem(Settings settings, int accessLevel) {
        super(settings);
        this.accessLevel = accessLevel;
    }

    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        String label = accessLevel >= 6 ? "Omni (O5)" : "Уровень " + accessLevel;
        tooltip.add(Text.literal("Допуск: " + label).formatted(Formatting.GOLD));
    }
}
