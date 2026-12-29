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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class Scp966Entity extends HostileEntity {
    private static final double NVG_REVEAL_RADIUS = 18.0;

    public Scp966Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 140.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.34)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 13.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.9));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 20.0f));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.age % 20 == 0) {
            boolean revealed = false;
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.squaredDistanceTo(this) <= NVG_REVEAL_RADIUS * NVG_REVEAL_RADIUS) {
                    String headId = Registries.ITEM.getId(player.getEquippedStack(EquipmentSlot.HEAD).getItem()).getPath();
                    if (headId.equals("nvg_goggles") || player.hasStatusEffect(StatusEffects.NIGHT_VISION)) {
                        revealed = true;
                        break;
                    }
                }
            }
            if (!revealed) {
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 45, 0, false, false));
            } else {
                this.removeStatusEffect(StatusEffects.INVISIBILITY);
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 120, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 160, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 120, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 140, 1));
            this.playAttackSound();
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_PHANTOM_BITE, 1.50f, 0.78f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SKELETON_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.10f;
    }

    @Override
    public float getSoundPitch() {
        return 0.65f;
    }
}
