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
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp939Entity extends HostileEntity {
    private static final int LUNGE_COOLDOWN = 90;
    private int lungeTimer = 0;

    public Scp939Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 150.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 19.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.36)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.3, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.85));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, 10, true, false, e -> {
            // Blind pack predator: sneaking players beyond 5 blocks stay hidden!
            if (e instanceof PlayerEntity p && p.isSneaking() && this.squaredDistanceTo(p) > 25.0) {
                return false;
            }
            return true;
        }));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        lungeTimer++;
        LivingEntity target = this.getTarget();
        if (target != null && lungeTimer >= LUNGE_COOLDOWN && this.isOnGround()) {
            double distSq = this.squaredDistanceTo(target);
            if (distSq > 14.0 && distSq < 196.0) {
                lungeTimer = 0;
                Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
                this.setVelocity(dir.x * 1.0, 0.38, dir.z * 1.0);
                this.playAttackSound();
            }
        }
        if (this.age % 200 == 0 && target == null) {
            SoundEvent lure = this.random.nextBoolean() ? SoundEvents.ENTITY_VILLAGER_AMBIENT : SoundEvents.ENTITY_PLAYER_HURT;
            this.playSound(lure, 0.9f, 0.9f);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            this.playAttackSound();
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 90, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 110, 0));
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_WOLF_GROWL, 1.60f, 0.55f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_FOX_SCREECH;
    }

    @Override
    protected float getSoundVolume() {
        return 1.30f;
    }

    @Override
    public float getSoundPitch() {
        return 0.60f;
    }
}
