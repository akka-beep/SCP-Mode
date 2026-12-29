package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class Scp3008_2Entity extends HostileEntity {
    private static final float NIGHT_BONUS_MULT = 1.40f;

    public Scp3008_2Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 15.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.29)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.22, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.72));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, 10, true, false, e -> this.getWorld().isNight()));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.getWorld().isNight()) {
            if (this.age % 120 == 0) {
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 140, 0, false, false));
            }
            if (this.age % 220 == 0 && this.getTarget() instanceof PlayerEntity player) {
                player.sendMessage(Text.literal("[SCP-3008-2] «Магазин закрыт! Пожалуйста, покиньте здание.»"), true);
            }
        } else {
            // Strictly neutral during daytime
            if (this.getTarget() instanceof PlayerEntity && this.age % 20 == 0) {
                this.setTarget(null);
            }
            if (this.age % 260 == 0) {
                PlayerEntity nearest = this.getWorld().getClosestPlayer(this, 7.0);
                if (nearest != null) {
                    nearest.sendMessage(Text.literal("[SCP-3008-2] «Добро пожаловать. Чем могу помочь?»"), true);
                }
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit;
        if (this.getWorld().isNight()) {
            hit = target.damage(this.getDamageSources().mobAttack(this), (float) this.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE) * NIGHT_BONUS_MULT);
        } else {
            hit = super.tryAttack(target);
        }
        if (hit) this.playAttackSound();
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ZOMBIE_HURT, 1.30f, 0.60f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_VILLAGER_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.10f;
    }

    @Override
    public float getSoundPitch() {
        return 0.70f;
    }
}
