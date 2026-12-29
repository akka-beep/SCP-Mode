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
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class Scp049Entity extends HostileEntity {
    private static final double CONVERSION_CHANCE = 1.00;

    public Scp049Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 90.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 18.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.27)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.12, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.78));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, VillagerEntity.class, true));
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        if (target instanceof ZombieEntity && target.hasCustomName() && "SCP-049-2".equals(target.getCustomName().getString())) {
            return false;
        }
        return super.canTarget(target);
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 140, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 0));
            if (living instanceof PlayerEntity p && this.random.nextFloat() < 0.35f) {
                p.sendMessage(Text.literal("[SCP-049] «Я чувствую в вас Поветрие. Позвольте мне исцелить вас.»"), true);
            }
            this.playAttackSound();
        }
        return hit;
    }

    @Override
    public boolean onKilledOther(ServerWorld world, LivingEntity other) {
        if (other instanceof VillagerEntity && this.random.nextDouble() < CONVERSION_CHANCE) {
            ZombieEntity instance = EntityType.ZOMBIE.create(world);
            if (instance != null) {
                instance.refreshPositionAndAngles(other.getX(), other.getY(), other.getZ(), other.getYaw(), 0.0f);
                instance.setCustomName(Text.literal("SCP-049-2"));
                instance.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.LEATHER_CHESTPLATE));
                instance.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 12000, 0));
                world.spawnEntity(instance);
                world.spawnParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, other.getX(), other.getY() + 1.0, other.getZ(), 10, 0.3, 0.5, 0.3, 0.02);
            }
        }
        return super.onKilledOther(world, other);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_EVOKER_PREPARE_ATTACK, 1.20f, 0.70f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ZOMBIE_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.00f;
    }

    @Override
    public float getSoundPitch() {
        return 0.65f;
    }
}
