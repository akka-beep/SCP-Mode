package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class Scp682Entity extends HostileEntity {
    private static final float REGEN_PER_SECOND = 4.0f;
    private String lastDamageType = "";
    private int repeatHits = 0;

    public Scp682Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 480.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 24.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30)
                .add(EntityAttributes.GENERIC_ARMOR, 14.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 56.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.15, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.85));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PassiveEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient && this.age % 20 == 0 && this.getHealth() < this.getMaxHealth()) {
            this.heal(REGEN_PER_SECOND);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) this.playAttackSound();
        return hit;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        String name = source.getName();
        if (name.equals(lastDamageType)) {
            repeatHits = Math.min(repeatHits + 1, 5);
            amount *= Math.max(0.2f, 1.0f - repeatHits * 0.16f);
        } else {
            lastDamageType = name;
            repeatHits = 0;
        }
        return super.damage(source, amount);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_WARDEN_ROAR, 2.50f, 0.50f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_WARDEN_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.80f;
    }

    @Override
    public float getSoundPitch() {
        return 0.55f;
    }
}
