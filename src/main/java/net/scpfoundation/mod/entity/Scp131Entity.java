package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class Scp131Entity extends PathAwareEntity {
    private static final double WATCH_RADIUS = 14.0;

    public Scp131Entity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 60.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.32);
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
            if (this.age % 24 == 0) {
                this.getWorld().addParticle(ParticleTypes.HEART, this.getX(), this.getY() + 0.45, this.getZ(), 0, 0.04, 0);
            }
            return;
        }

        if (this.age % 10 == 0) {
            Box area = this.getBoundingBox().expand(WATCH_RADIUS);
            List<Entity> watched = this.getWorld().getOtherEntities(this, area, e -> e.getType().getTranslationKey().endsWith(".scp_173"));
            for (Entity e : watched) {
                if (e instanceof MobEntity mob) {
                    mob.getNavigation().stop();
                    mob.setVelocity(Vec3d.ZERO);
                    this.getLookControl().lookAt(mob, 30.0f, 30.0f);
                }
            }
            if (!watched.isEmpty() && this.getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.4, this.getZ(), 1, 0.1, 0.1, 0.1, 0.01);
            }
            if (!watched.isEmpty() && this.age % 80 == 0) {
                this.playAttackSound();
            }

            // Dodge away from SCP-682
            List<Entity> threats = this.getWorld().getOtherEntities(this, this.getBoundingBox().expand(10.0), e -> e.getType().getTranslationKey().endsWith(".scp_682"));
            if (!threats.isEmpty()) {
                Vec3d away = this.getPos().subtract(threats.get(0).getPos()).normalize().multiply(6.0);
                this.getNavigation().startMovingTo(this.getX() + away.x, this.getY(), this.getZ() + away.z, 1.35);
                return;
            }
        }
        if (this.age % 40 == 0) {
            PlayerEntity nearest = this.getWorld().getClosestPlayer(this, 18.0);
            if (nearest != null && this.squaredDistanceTo(nearest) > 7.0) {
                this.getNavigation().startMovingTo(nearest, 1.18);
            }
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ALLAY_AMBIENT_WITH_ITEM, 0.70f, 1.60f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_AXOLOTL_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 0.80f;
    }

    @Override
    public float getSoundPitch() {
        return 1.50f;
    }
}
