package net.scpfoundation.mod.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;

public class ContainmentBatonItem extends Item {
    public ContainmentBatonItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 2));
        target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 1));
        target.takeKnockback(1.2, attacker.getX() - target.getX(), attacker.getZ() - target.getZ());
        attacker.playSound(SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT, 0.4f, 1.8f);
        stack.damage(1, attacker, p -> p.sendToolBreakStatus(attacker.getActiveHand()));
        return true;
    }
}
