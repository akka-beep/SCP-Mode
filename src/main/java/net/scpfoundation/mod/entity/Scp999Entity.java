package net.scpfoundation.mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class Scp999Entity extends PathAwareEntity {
    private static final double HEAL_RADIUS = 5.0;

    public Scp999Entity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 80.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new LookAtEntityGoal(this, PlayerEntity.class, 12.0f));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.9));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) {
            if (this.age % 12 == 0) {
                this.getWorld().addParticle(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.6, this.getZ(), 0, 0.05, 0);
            }
            return;
        }

        if (this.age % 40 == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.squaredDistanceTo(this) <= HEAL_RADIUS * HEAL_RADIUS) {
                    player.removeStatusEffect(StatusEffects.WITHER);
                    player.removeStatusEffect(StatusEffects.POISON);
                    player.removeStatusEffect(StatusEffects.SLOWNESS);
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 100, 0));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 160, 0));
                    this.getNavigation().startMovingTo(player, 1.1);
                    if (this.age % 120 == 0) this.playAttackSound();
                }
            }
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_CAT_PURR, 0.80f, 1.50f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SLIME_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 0.90f;
    }

    @Override
    public float getSoundPitch() {
        return 1.65f;
    }
}
