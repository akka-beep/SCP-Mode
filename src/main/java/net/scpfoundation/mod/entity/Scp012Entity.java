package net.scpfoundation.mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp012Entity extends PathAwareEntity {
    private static final double PULL_RADIUS = 8.0;

    public Scp012Entity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        // Stationary anomalous sheet music stand
    }

    private boolean hasRing(PlayerEntity player) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack st = player.getInventory().getStack(i);
            if (!st.isEmpty() && Registries.ITEM.getId(st.getItem()).getPath().equals("scp_714")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        this.setVelocity(0, Math.min(this.getVelocity().y, 0), 0);

        if (this.getWorld().isClient) {
            if (this.age % 10 == 0) {
                this.getWorld().addParticle(ParticleTypes.DAMAGE_INDICATOR, this.getX(), this.getY() + 1.0, this.getZ(), 0, 0.04, 0);
            }
            return;
        }

        if (this.age % 10 == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                double d2 = player.squaredDistanceTo(this);
                if (d2 <= PULL_RADIUS * PULL_RADIUS && d2 > 0.8) {
                    if (hasRing(player)) continue;
                    Vec3d dir = this.getPos().subtract(player.getPos()).normalize().multiply(0.085);
                    player.addVelocity(dir.x, 0, dir.z);
                    player.velocityModified = true;
                    if (this.age % 30 == 0) {
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 80, 0, false, false));
                    }
                    if (d2 <= 6.25 && this.age % 40 == 0) {
                        player.damage(this.getDamageSources().magic(), 3.0f);
                        this.playAttackSound();
                    }
                }
            }
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_BELL_USE, 1.80f, 0.45f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BLOCK_GLASS_BREAK;
    }

    @Override
    protected float getSoundVolume() {
        return 0.90f;
    }

    @Override
    public float getSoundPitch() {
        return 0.70f;
    }
}
