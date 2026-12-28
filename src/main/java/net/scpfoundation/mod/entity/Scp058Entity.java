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
import net.minecraft.world.World;

public class Scp058Entity extends HostileEntity {
    private static final int MONOLOGUE_INTERVAL_TICKS = 180;
    private static final String[] MONOLOGUES = {
        "[SCP-058] «Короли пьют пепел, когда ветер забывает вкус железа...»",
        "[SCP-058] «Сердце бьётся громче часов, но время давно сбежало.»",
        "[SCP-058] «Смех в стенах слаще, чем ржавчина на моих лапах.»",
        "[SCP-058] «Огонь шепчет имена тех, кто не закрыл дверь.»"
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
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.35, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.9));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.age % MONOLOGUE_INTERVAL_TICKS == 0 && this.getTarget() instanceof PlayerEntity player) {
            String line = MONOLOGUES[this.random.nextInt(MONOLOGUES.length)];
            player.sendMessage(Text.literal(line), true);
            this.playAttackSound();
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 120, 1));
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
