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
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp082Entity extends HostileEntity {
    private static final float FEAST_HEAL = 8.0f;
    private static final String[] GREETINGS = {
        "[SCP-082] «Добрый вечер, сударь! Позвольте пригласить вас к ужину.»",
        "[SCP-082] «Какая восхитительная встреча в моих владениях!»",
        "[SCP-082] «Не бойтесь, я всегда соблюдаю хорошие манеры за столом.»"
    };

    public Scp082Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 360.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 25.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 44.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.92);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.08, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.65));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.age % 220 == 0 && this.getTarget() instanceof PlayerEntity player) {
            player.sendMessage(Text.literal(GREETINGS[this.random.nextInt(GREETINGS.length)]), true);
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) {
            this.heal(FEAST_HEAL);
            Vec3d push = target.getPos().subtract(this.getPos()).normalize();
            target.addVelocity(push.x * 0.65, 0.38, push.z * 0.65);
            this.playAttackSound();
        }
        return hit;
    }

    @Override
    public boolean onKilledOther(ServerWorld world, LivingEntity other) {
        this.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 160, 1));
        this.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 240, 0));
        return super.onKilledOther(world, other);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_RAVAGER_ROAR, 2.00f, 0.58f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_IRON_GOLEM_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.40f;
    }

    @Override
    public float getSoundPitch() {
        return 0.70f;
    }
}
