package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class Scp173Entity extends HostileEntity {
    private static final int BLINK_INTERVAL_TICKS = 80;
    private int blinkTimer = 0;
    private int teleportCooldown = 0;

    public Scp173Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 120.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 40.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.45)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.65, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.7));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (teleportCooldown > 0) teleportCooldown--;
        blinkTimer++;
        boolean observed = isObservedByAnyPlayer() || isWatchedByScp131();
        boolean blinkWindow = blinkTimer >= BLINK_INTERVAL_TICKS;
        if (blinkWindow) blinkTimer = 0;

        if (observed && !blinkWindow) {
            this.getNavigation().stop();
            this.setVelocity(Vec3d.ZERO);
            return;
        }

        // Rapid blink-advance closer when unobserved or during player blink
        LivingEntity target = this.getTarget();
        if (target != null && teleportCooldown == 0) {
            double distSq = this.squaredDistanceTo(target);
            if (distSq > 9.0 && distSq < 625.0) {
                Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
                double step = Math.min(Math.sqrt(distSq) - 1.8, blinkWindow ? 5.5 : 4.0);
                double nx = this.getX() + dir.x * step;
                double nz = this.getZ() + dir.z * step;
                this.teleport(nx, target.getY(), nz);
                this.playSound(SoundEvents.BLOCK_STONE_BREAK, 0.7f, 0.55f);
                if (this.getWorld() instanceof ServerWorld sw) {
                    sw.spawnParticles(ParticleTypes.SMOKE, nx, this.getY() + 1.0, nz, 8, 0.3, 0.6, 0.3, 0.02);
                }
                teleportCooldown = 14;
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        if (target instanceof PlayerEntity player && player.getEquippedStack(EquipmentSlot.CHEST).isEmpty() && !isObservedByAnyPlayer()) {
            float dmg = (float) this.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE) * 1.6f;
            boolean hit = target.damage(this.getDamageSources().mobAttack(this), dmg);
            if (hit) this.playAttackSound();
            return hit;
        }
        boolean hit = super.tryAttack(target);
        if (hit) this.playAttackSound();
        return hit;
    }

    private boolean isWatchedByScp131() {
        Box area = this.getBoundingBox().expand(24.0);
        List<Entity> pods = this.getWorld().getOtherEntities(this, area, e -> e.getType().getTranslationKey().endsWith(".scp_131"));
        return !pods.isEmpty();
    }

    private boolean isObservedByAnyPlayer() {
        for (PlayerEntity player : this.getWorld().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) continue;
            if (player.hasStatusEffect(StatusEffects.BLINDNESS) || player.hasStatusEffect(StatusEffects.DARKNESS)) continue;
            if (player.squaredDistanceTo(this) > 48 * 48) continue;
            Vec3d look = player.getRotationVec(1.0F).normalize();
            Vec3d toEntity = this.getEyePos().subtract(player.getEyePos()).normalize();
            if (look.dotProduct(toEntity) > 0.52 && player.canSee(this)) {
                return true;
            }
        }
        return false;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_STONE_BREAK, 1.80f, 0.65f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_IRON_GOLEM_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.10f;
    }

    @Override
    public float getSoundPitch() {
        return 0.55f;
    }
}
