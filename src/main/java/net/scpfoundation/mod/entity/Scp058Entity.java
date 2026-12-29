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

public class Scp058Entity extends HostileEntity {
    private static final int MONOLOGUE_INTERVAL_TICKS = 180;
    private int pounceCooldown = 0;
    private static final String[] MONOLOGUES = {
        "[SCP-058] «Короли пьют пепел, когда ветер забывает вкус железа...»",
        "[SCP-058] «Сердце бьётся громче часов, но время давно сбежало.»",
        "[SCP-058] «Смех в стенах слаще, чем ржавчина на моих лапах.»",
        "[SCP-058] «Огонь шепчет имена тех, кто не закрыл дверь.»",
        "[SCP-058] «Я видел дно короны, и там спали слепые кузнечики.»",
        "[SCP-058] «Кровь — всего лишь чернила для тех, кто боится тишины.»"
    };

    public Scp058Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 240.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 24.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.44)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 52.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.4, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.92));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        if (pounceCooldown > 0) pounceCooldown--;

        if (this.age % 12 == 0 && this.getWorld() instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.CRIMSON_SPORE, this.getX(), this.getY() + 0.5, this.getZ(), 3, 0.35, 0.25, 0.35, 0.01);
        }

        LivingEntity target = this.getTarget();
        if (target != null && pounceCooldown == 0 && this.isOnGround() && this.squaredDistanceTo(target) > 12.0 && this.squaredDistanceTo(target) < 196.0) {
            Vec3d dir = target.getPos().subtract(this.getPos()).normalize();
            this.setVelocity(dir.x * 1.15, 0.35, dir.z * 1.15);
            pounceCooldown = 50;
        }

        if (this.age % MONOLOGUE_INTERVAL_TICKS == 0 && target instanceof PlayerEntity player) {
            String line = MONOLOGUES[this.random.nextInt(MONOLOGUES.length)];
            player.sendMessage(Text.literal(line), true);
            this.playAttackSound();
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 140, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 80, 0));
            this.playAttackSound();
        }
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_RAVAGER_ROAR, 1.80f, 1.10f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SLIME_SQUISH;
    }

    @Override
    protected float getSoundVolume() {
        return 1.40f;
    }

    @Override
    public float getSoundPitch() {
        return 0.65f;
    }
}
