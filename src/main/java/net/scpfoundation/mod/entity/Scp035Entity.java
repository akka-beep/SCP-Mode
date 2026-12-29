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
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp035Entity extends HostileEntity {
    private static final double AURA_RADIUS = 9.0;

    public Scp035Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 180.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 16.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.24)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.08, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.7));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.age % 30 == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                double distSq = player.squaredDistanceTo(this);
                if (distSq <= AURA_RADIUS * AURA_RADIUS) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 110, 0));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 90, 0));
                    // Subtle hypnotic pull when player stares directly at the mask
                    Vec3d look = player.getRotationVec(1.0F).normalize();
                    Vec3d toMask = this.getEyePos().subtract(player.getEyePos()).normalize();
                    if (look.dotProduct(toMask) > 0.85 && distSq > 4.0) {
                        player.addVelocity(toMask.x * 0.18, 0.02, toMask.z * 0.18);
                        player.velocityModified = true;
                        if (this.age % 180 == 0) {
                            player.sendMessage(Text.literal("[SCP-035] «Подойди ближе... просто примерь меня.»"), true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            this.playAttackSound();
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 110, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 80, 0));
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_WITCH_AMBIENT, 1.30f, 0.60f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BLOCK_GLASS_BREAK;
    }

    @Override
    protected float getSoundVolume() {
        return 1.00f;
    }

    @Override
    public float getSoundPitch() {
        return 1.20f;
    }
}
