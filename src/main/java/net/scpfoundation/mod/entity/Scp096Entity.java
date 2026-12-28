package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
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

public class Scp096Entity extends HostileEntity {
    private static final int AGITATION_TICKS = 80;
    private int agitationTimer = 0;
    private boolean enraged = false;
    private PlayerEntity triggerTarget;

    public Scp096Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 220.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 28.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.48)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.35, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.45));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (!enraged && agitationTimer == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                if (player.squaredDistanceTo(this) > 40 * 40) continue;
                Vec3d look = player.getRotationVec(1.0F).normalize();
                Vec3d toFace = this.getEyePos().subtract(player.getEyePos()).normalize();
                if (look.dotProduct(toFace) > 0.94 && player.canSee(this)) {
                    triggerTarget = player;
                    agitationTimer = 1;
                    this.playAttackSound();
                    break;
                }
            }
        } else if (!enraged && agitationTimer > 0) {
            agitationTimer++;
            this.getNavigation().stop();
            if (agitationTimer >= AGITATION_TICKS) {
                enraged = true;
                this.setTarget(triggerTarget);
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 1));
                this.playAttackSound();
            }
        } else if (enraged && (this.getTarget() == null || !this.getTarget().isAlive())) {
            enraged = false;
            agitationTimer = 0;
            triggerTarget = null;
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) this.playAttackSound();
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_ENDERMAN_SCREAM, 2.20f, 0.55f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_GHAST_SCREAM;
    }

    @Override
    protected float getSoundVolume() {
        return 1.60f;
    }

    @Override
    public float getSoundPitch() {
        return 0.70f;
    }
}
