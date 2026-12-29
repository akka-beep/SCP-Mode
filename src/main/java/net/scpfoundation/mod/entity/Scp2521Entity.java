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
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class Scp2521Entity extends HostileEntity {
    private static final double ABDUCT_RANGE = 24.0;
    private int warpCooldown = 0;

    public Scp2521Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.setSilent(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 260.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 22.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.36)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 56.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.85);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.28, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.75));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        if (warpCooldown > 0) warpCooldown--;

        if (this.age % 14 == 0 && this.getWorld() instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 1.2, this.getZ(), 4, 0.3, 0.8, 0.3, 0.05);
        }

        LivingEntity target = this.getTarget();
        if (target != null && warpCooldown == 0 && this.squaredDistanceTo(target) > 36.0 && this.squaredDistanceTo(target) < 784.0) {
            warpCooldown = 120;
            Vec3d back = target.getRotationVec(1.0F).multiply(-2.2);
            this.teleport(target.getX() + back.x, target.getY(), target.getZ() + back.z);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            this.playAttackSound();
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
            if (living instanceof ServerPlayerEntity player) {
                double rx = player.getX() + (this.random.nextDouble() - 0.5) * ABDUCT_RANGE * 2.0;
                double rz = player.getZ() + (this.random.nextDouble() - 0.5) * ABDUCT_RANGE * 2.0;
                int safeY = this.getWorld().getTopY(Heightmap.Type.WORLD_SURFACE, (int) rx, (int) rz);
                player.requestTeleport(rx, Math.max(safeY, 64), rz);
            }
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.60f, 0.40f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_WITHER_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.20f;
    }

    @Override
    public float getSoundPitch() {
        return 0.55f;
    }
}
