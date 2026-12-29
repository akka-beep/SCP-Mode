package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp682Entity extends HostileEntity {
    private static final float REGEN_PER_SECOND = 4.0f;
    private final ServerBossBar bossBar = new ServerBossBar(
            Text.literal("SCP-682 — Неуязвимая рептилия"),
            BossBar.Color.RED,
            BossBar.Style.NOTCHED_10
    );
    private String lastDamageType = "";
    private int repeatHits = 0;
    private int roarCooldown = 0;

    public Scp682Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 480.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 24.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30)
                .add(EntityAttributes.GENERIC_ARMOR, 14.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.85));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, IronGolemEntity.class, true));
        this.targetSelector.add(3, new ActiveTargetGoal<>(this, HostileEntity.class, 10, true, false, e -> !(e instanceof Scp682Entity)));
        this.targetSelector.add(4, new ActiveTargetGoal<>(this, PassiveEntity.class, true));
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (roarCooldown > 0) roarCooldown--;
        if (this.age % 20 == 0 && this.getHealth() < this.getMaxHealth()) {
            this.heal(REGEN_PER_SECOND);
        }

        // Periodic shockwave roar that knocks back nearby targets
        LivingEntity target = this.getTarget();
        if (target != null && roarCooldown == 0 && this.squaredDistanceTo(target) < 81.0 && this.getHealth() < this.getMaxHealth() * 0.75f) {
            roarCooldown = 180;
            this.playAttackSound();
            if (this.getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 1.2, this.getZ(), 5, 1.5, 0.6, 1.5, 0.02);
            }
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                if (player.squaredDistanceTo(this) <= 100.0) {
                    Vec3d push = player.getPos().subtract(this.getPos()).normalize();
                    player.addVelocity(push.x * 1.15, 0.42, push.z * 1.15);
                    player.velocityModified = true;
                }
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) {
            target.addVelocity(0, 0.28, 0);
            this.playAttackSound();
        }
        return hit;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        String name = source.getName();
        if (name.equals(lastDamageType)) {
            repeatHits = Math.min(repeatHits + 1, 6);
            float mult = Math.max(0.15f, 1.0f - repeatHits * 0.14f);
            amount *= mult;
            if (repeatHits == 3 && source.getAttacker() instanceof ServerPlayerEntity player) {
                player.sendMessage(Text.literal("SCP-682 адаптируется к типу урона (" + Math.round((1.0f - mult) * 100) + "% сопротивление)"), true);
            }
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
