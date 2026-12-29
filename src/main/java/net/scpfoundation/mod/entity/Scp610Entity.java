package net.scpfoundation.mod.entity;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class Scp610Entity extends HostileEntity {
    private static final int INFECTION_TICKS = 140;

    public Scp610Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 190.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 17.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.24)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.7);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.12, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.75));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, VillagerEntity.class, true));
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            boolean hasHazmat = Registries.ITEM.getId(living.getEquippedStack(EquipmentSlot.CHEST).getItem()).getPath().startsWith("hazmat_");
            int dur = hasHazmat ? INFECTION_TICKS / 2 : INFECTION_TICKS;
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, dur, hasHazmat ? 0 : 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, dur, 1));
            this.playAttackSound();
        }
        return hit;
    }

    @Override
    public boolean onKilledOther(ServerWorld world, LivingEntity other) {
        if (other instanceof VillagerEntity) {
            ZombieEntity infected = EntityType.ZOMBIE.create(world);
            if (infected != null) {
                infected.refreshPositionAndAngles(other.getX(), other.getY(), other.getZ(), other.getYaw(), 0.0f);
                infected.setCustomName(Text.literal("SCP-610-A"));
                infected.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 12000, 0));
                world.spawnEntity(infected);
            }
        }
        return super.onKilledOther(world, other);
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        super.onDeath(damageSource);
        if (!this.getWorld().isClient && this.getWorld() instanceof ServerWorld sw) {
            AreaEffectCloudEntity cloud = new AreaEffectCloudEntity(sw, this.getX(), this.getY(), this.getZ());
            cloud.setRadius(3.0f);
            cloud.setDuration(140);
            cloud.setWaitTime(10);
            cloud.addEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0));
            sw.spawnEntity(cloud);
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_SLIME_SQUISH, 1.70f, 0.50f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ZOMBIE_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.30f;
    }

    @Override
    public float getSoundPitch() {
        return 0.48f;
    }
}
