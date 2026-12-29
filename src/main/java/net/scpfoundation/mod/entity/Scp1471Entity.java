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

public class Scp1471Entity extends HostileEntity {
    private static final int STALK_COOLDOWN_TICKS = 160;
    private int stalkTimer = 0;

    public Scp1471Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 150.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 12.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.34)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 56.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.75));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        stalkTimer++;
        LivingEntity target = this.getTarget();
        if (target != null && stalkTimer >= STALK_COOLDOWN_TICKS) {
            double distSq = this.squaredDistanceTo(target);
            if (distSq > 25 && distSq < 900) {
                stalkTimer = 0;
                if (this.getWorld() instanceof ServerWorld sw) {
                    sw.spawnParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.1, this.getZ(), 10, 0.3, 0.7, 0.3, 0.02);
                }
                Vec3d back = target.getRotationVec(1.0F).multiply(-2.8);
                this.teleport(target.getX() + back.x, target.getY(), target.getZ() + back.z);
                this.playAttackSound();
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 90, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 0));
            this.playAttackSound();
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_PHANTOM_BITE, 1.10f, 0.65f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ENDERMAN_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 0.90f;
    }

    @Override
    public float getSoundPitch() {
        return 0.50f;
    }
}
