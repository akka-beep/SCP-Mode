package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class Scp3199Entity extends HostileEntity {
    private static final double EGG_HATCH_CHANCE = 0.50;
    private int leapCooldown = 0;

    public Scp3199Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 130.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 18.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.35)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.32, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.85));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PassiveEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        if (leapCooldown > 0) leapCooldown--;

        LivingEntity target = this.getTarget();
        if (target != null && leapCooldown == 0 && this.isOnGround()) {
            double distSq = this.squaredDistanceTo(target);
            if (distSq > 12.0 && distSq < 196.0) {
                Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
                this.setVelocity(dir.x * 1.0, 0.44, dir.z * 1.0);
                leapCooldown = 55;
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) this.playAttackSound();
        return hit;
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        super.onDeath(damageSource);
        if (!this.getWorld().isClient && this.getWorld() instanceof ServerWorld sw && !this.isBaby() && this.random.nextDouble() < EGG_HATCH_CHANCE) {
            Box area = this.getBoundingBox().expand(24.0);
            List<Scp3199Entity> nearby = sw.getEntitiesByClass(Scp3199Entity.class, area, e -> true);
            if (nearby.size() < 6) {
                Entity spawned = this.getType().create(sw);
                if (spawned instanceof Scp3199Entity child) {
                    child.setBaby(true);
                    child.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), this.getYaw(), 0.0f);
                    sw.spawnEntity(child);
                }
            }
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_FOX_SCREECH, 1.80f, 1.35f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_CHICKEN_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.40f;
    }

    @Override
    public float getSoundPitch() {
        return 0.60f;
    }
}
