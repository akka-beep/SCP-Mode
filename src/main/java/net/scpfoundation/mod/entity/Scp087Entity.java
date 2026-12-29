package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp087Entity extends HostileEntity {
    private static final double DARKNESS_RADIUS = 14.0;

    public Scp087Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setSilent(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 140.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 18.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.85);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.15, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.65));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.age % 25 == 0) {
            if (this.getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.1, this.getZ(), 2, 0.18, 0.25, 0.18, 0.01);
            }
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                if (player.squaredDistanceTo(this) <= DARKNESS_RADIUS * DARKNESS_RADIUS) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 110, 0));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 80, 0));
                }
            }
        }

        // Silent ambush glide behind distracted players
        LivingEntity target = this.getTarget();
        if (target != null && this.age % 120 == 0 && this.squaredDistanceTo(target) > 64.0 && this.squaredDistanceTo(target) < 576.0) {
            Vec3d behind = target.getRotationVec(1.0F).multiply(-3.2);
            this.teleport(target.getX() + behind.x, target.getY() + 0.1, target.getZ() + behind.z);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 60, 0));
            this.playAttackSound();
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_SCULK_SHRIEKER_SHRIEK, 1.90f, 0.50f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_GHAST_SCREAM;
    }

    @Override
    protected float getSoundVolume() {
        return 1.40f;
    }

    @Override
    public float getSoundPitch() {
        return 0.45f;
    }
}
