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
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp096Entity extends HostileEntity {
    private static final int AGITATION_TICKS = 80;
    private int state = 0; // 0 = IDLE, 1 = AGITATED, 2 = ENRAGED
    private int agitationTimer = 0;
    private int leapCooldown = 0;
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
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.45, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.42));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        if (leapCooldown > 0) leapCooldown--;

        if (state == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                if (player.squaredDistanceTo(this) > 48 * 48) continue;
                Vec3d look = player.getRotationVec(1.0F).normalize();
                Vec3d toFace = this.getEyePos().subtract(player.getEyePos()).normalize();
                if (look.dotProduct(toFace) > 0.93 && player.canSee(this)) {
                    triggerTarget = player;
                    state = 1;
                    agitationTimer = 1;
                    player.sendMessage(Text.literal("Вы посмотрели в лицо SCP-096!"), true);
                    this.playAttackSound();
                    break;
                }
            }
        } else if (state == 1) {
            agitationTimer++;
            this.getNavigation().stop();
            this.setVelocity(0, this.getVelocity().y, 0);
            if (this.age % 8 == 0 && this.getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.ANGRY_VILLAGER, this.getX(), this.getY() + 2.2, this.getZ(), 2, 0.25, 0.2, 0.25, 0.02);
            }
            if (agitationTimer >= AGITATION_TICKS) {
                state = 2;
                this.setTarget(triggerTarget);
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 1));
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 1200, 0));
                this.playAttackSound();
            }
        } else {
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) {
                state = 0;
                agitationTimer = 0;
                triggerTarget = null;
            } else if (leapCooldown == 0 && this.isOnGround()) {
                double distSq = this.squaredDistanceTo(target);
                if (distSq > 16.0 && distSq < 256.0) {
                    Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
                    this.setVelocity(dir.x * 1.05, 0.42, dir.z * 1.05);
                    leapCooldown = 45;
                    this.playAttackSound();
                }
            }
        }
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (state == 0 && source.getAttacker() instanceof PlayerEntity player) {
            triggerTarget = player;
            state = 1;
            agitationTimer = Math.max(1, AGITATION_TICKS / 2);
        }
        return super.damage(source, amount);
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
