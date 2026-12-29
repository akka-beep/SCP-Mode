package net.scpfoundation.mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class Scp1025Entity extends PathAwareEntity {
    private static final int SYMPTOM_TICKS = 200;

    public Scp1025Entity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 80.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        // Stationary encyclopedia lectern
    }

    private boolean hasRing(PlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack st = player.getInventory().getStack(i);
            if (!st.isEmpty() && Registries.ITEM.getId(st.getItem()).getPath().equals("scp_714")) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (this.getWorld().isClient) return ActionResult.SUCCESS;

        int chapter = this.random.nextInt(7);
        String name;
        boolean ringBlocks = hasRing(player);

        switch (chapter) {
            case 0 -> {
                name = "Аппендицит";
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, SYMPTOM_TICKS, 1));
                player.damage(this.getDamageSources().magic(), 4.0f);
            }
            case 1 -> {
                name = "Бронхиальная астма";
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, SYMPTOM_TICKS, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, SYMPTOM_TICKS, 0));
            }
            case 2 -> {
                name = "Остановка сердца";
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, Math.max(80, SYMPTOM_TICKS / 2), 0));
            }
            case 3 -> {
                name = "Мигрень";
                if (!ringBlocks) player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, SYMPTOM_TICKS, 0));
            }
            case 4 -> {
                name = "Катаракта";
                if (!ringBlocks) player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, SYMPTOM_TICKS, 0));
            }
            case 5 -> {
                name = "Бессонница";
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, SYMPTOM_TICKS, 1));
            }
            default -> {
                name = "Адреналиновый криз";
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, SYMPTOM_TICKS, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE, SYMPTOM_TICKS, 1));
            }
        }
        this.playAttackSound();
        player.sendMessage(Text.literal("SCP-1025 · Глава: «" + name + "»"), true);
        return ActionResult.SUCCESS;
    }

    @Override
    public void tick() {
        super.tick();
        this.setVelocity(0, Math.min(this.getVelocity().y, 0), 0);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_NOTE_BLOCK_BIT.value(), 0.90f, 0.75f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_EVOKER_PREPARE_ATTACK;
    }

    @Override
    protected float getSoundVolume() {
        return 0.80f;
    }

    @Override
    public float getSoundPitch() {
        return 1.10f;
    }
}
