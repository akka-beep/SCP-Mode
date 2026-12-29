package net.scpfoundation.mod.entity;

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
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class Scp008Entity extends HostileEntity {
    private static final int PLAGUE_TICKS = 200;

    public Scp008Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 160.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 14.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 36.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.18, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.85));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 16.0f));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, VillagerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient && this.age % 12 == 0) {
            this.getWorld().addParticle(ParticleTypes.SNEEZE, this.getX(), this.getY() + 1.35, this.getZ(), 0, 0.02, 0);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            boolean hasHazmat = Registries.ITEM.getId(living.getEquippedStack(EquipmentSlot.CHEST).getItem()).getPath().startsWith("hazmat_");
            int dur = hasHazmat ? Math.max(40, PLAGUE_TICKS / 3) : PLAGUE_TICKS;
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, dur, hasHazmat ? 0 : 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, dur, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, Math.max(60, dur / 2), 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, Math.max(60, dur / 2), 0));
            this.playAttackSound();
        }
        return hit;
    }

    @Override
    public boolean onKilledOther(ServerWorld world, LivingEntity other) {
        if (other instanceof VillagerEntity) {
            ZombieEntity infected = EntityType.ZOMBIE.create(world);
            if (infected != null) {
                infected.refreshPositionAndAngles(other.getX(), other.getY(), other.getZ(), other.getYaw(), other.getPitch());
                infected.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 12000, 0));
                world.spawnEntity(infected);
            }
        }
        return super.onKilledOther(world, other);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ZOMBIE_HURT, 1.60f, 0.52f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SLIME_SQUISH;
    }

    @Override
    protected float getSoundVolume() {
        return 1.30f;
    }

    @Override
    public float getSoundPitch() {
        return 0.58f;
    }
}
