package net.scpfoundation.mod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import java.util.List;

public class Scp1048Entity extends HostileEntity {
    private static final int SUMMON_COOLDOWN_TICKS = 260;
    private int summonTimer = 0;

    public Scp1048Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 75.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.31)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.9));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        if (this.getTarget() != null && this.getWorld() instanceof ServerWorld sw) {
            summonTimer++;
            if (summonTimer >= SUMMON_COOLDOWN_TICKS) {
                summonTimer = 0;
                Box area = this.getBoundingBox().expand(24.0);
                List<ZombieEntity> existing = sw.getEntitiesByClass(ZombieEntity.class, area, z -> z.hasCustomName() && "SCP-1048-A".equals(z.getCustomName().getString()));
                if (existing.size() < 4) {
                    ZombieEntity clone = EntityType.ZOMBIE.create(sw);
                    if (clone != null) {
                        clone.setBaby(true);
                        clone.setCustomName(Text.literal("SCP-1048-A"));
                        clone.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
                        clone.equipStack(EquipmentSlot.BOOTS, new ItemStack(Items.IRON_BOOTS));
                        clone.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 6000, 0));
                        clone.refreshPositionAndAngles(
                            this.getX() + (this.random.nextDouble() - 0.5) * 2.4,
                            this.getY(),
                            this.getZ() + (this.random.nextDouble() - 0.5) * 2.4,
                            this.getYaw(), 0.0f
                        );
                        clone.setTarget(this.getTarget());
                        sw.spawnEntity(clone);
                        this.playAttackSound();
                    }
                }
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) this.playAttackSound();
        return hit;
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.ENTITY_VEX_CHARGE, 1.30f, 1.40f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_AXOLOTL_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 0.90f;
    }

    @Override
    public float getSoundPitch() {
        return 1.25f;
    }
}
