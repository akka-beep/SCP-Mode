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
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp066Entity extends HostileEntity {
    private static final double BLAST_RADIUS = 10.0;
    private int blastCooldown = 0;

    public Scp066Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 120.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 14.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 36.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.72));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        if (blastCooldown > 0) blastCooldown--;

        if (this.age % 220 == 0 && this.getTarget() == null) {
            PlayerEntity nearest = this.getWorld().getClosestPlayer(this, 8.0);
            if (nearest != null) {
                nearest.sendMessage(Text.literal("[SCP-066] «Эрик?»"), true);
            }
        }
    }

    private void emitSymphonyBlast() {
        if (blastCooldown > 0) return;
        blastCooldown = 60;
        this.playAttackSound();
        if (this.getWorld() instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.SONIC_BOOM, this.getX(), this.getY() + 0.35, this.getZ(), 1, 0, 0, 0, 0);
            sw.spawnParticles(ParticleTypes.NOTE, this.getX(), this.getY() + 0.6, this.getZ(), 10, 0.8, 0.4, 0.8, 0.2);
        }
        for (PlayerEntity player : this.getWorld().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) continue;
            if (player.squaredDistanceTo(this) <= BLAST_RADIUS * BLAST_RADIUS) {
                Vec3d push = player.getPos().subtract(this.getPos()).normalize();
                player.addVelocity(push.x * 1.05, 0.36, push.z * 1.05);
                player.velocityModified = true;
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 140, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 90, 1));
            }
        }
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean damaged = super.damage(source, amount);
        if (damaged && !this.getWorld().isClient) {
            this.emitSymphonyBlast();
        }
        return damaged;
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && !this.getWorld().isClient) {
            this.emitSymphonyBlast();
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 2.80f, 1.05f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BLOCK_BELL_USE;
    }

    @Override
    protected float getSoundVolume() {
        return 1.30f;
    }

    @Override
    public float getSoundPitch() {
        return 0.80f;
    }
}
