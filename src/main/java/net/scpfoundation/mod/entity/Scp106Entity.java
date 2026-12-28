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
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class Scp106Entity extends HostileEntity {
    private static final int PHASE_COOLDOWN_TICKS = 200;
    private int phaseTimer = 0;

    public Scp106Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 260.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 14.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.21)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.7));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        phaseTimer++;
        LivingEntity target = this.getTarget();
        if (target != null && phaseTimer >= PHASE_COOLDOWN_TICKS && this.squaredDistanceTo(target) > 36 && this.squaredDistanceTo(target) < 400) {
            phaseTimer = 0;
            double tx = target.getX() + (this.random.nextDouble() - 0.5) * 3.0;
            double tz = target.getZ() + (this.random.nextDouble() - 0.5) * 3.0;
            this.teleport(tx, target.getY(), tz);
            this.playAttackSound();
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            this.playAttackSound();
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 120, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
            if (living instanceof ServerPlayerEntity player && this.random.nextFloat() < 0.25f) {
                double rx = player.getX() + (this.random.nextDouble() - 0.5) * 24.0;
                double rz = player.getZ() + (this.random.nextDouble() - 0.5) * 24.0;
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 80, 0));
                player.requestTeleport(rx, Math.max(player.getY() - 8, 6), rz);
                player.sendMessage(Text.literal("Вы попали в коррозионный разлом SCP-106!"), true);
            }
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.30f, 0.45f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SLIME_SQUISH;
    }

    @Override
    protected float getSoundVolume() {
        return 1.20f;
    }

    @Override
    public float getSoundPitch() {
        return 0.45f;
    }
}
