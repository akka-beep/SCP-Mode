package net.scpfoundation.mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Scp173Entity extends HostileEntity {
    private static final int BLINK_INTERVAL_TICKS = 80;
    private int blinkTimer = 0;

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
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.45, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 0.7));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        blinkTimer++;
        boolean observed = isObservedByAnyPlayer();
        boolean blinkWindow = blinkTimer >= BLINK_INTERVAL_TICKS;
        if (blinkWindow) blinkTimer = 0;

        if (observed && !blinkWindow) {
            this.getNavigation().stop();
            this.setVelocity(Vec3d.ZERO);
        }
    }

    private boolean isObservedByAnyPlayer() {
        for (PlayerEntity player : this.getWorld().getPlayers()) {
            if (player.isCreative() || player.isSpectator()) continue;
            if (player.squaredDistanceTo(this) > 48 * 48) continue;
            Vec3d look = player.getRotationVec(1.0F).normalize();
            Vec3d toEntity = this.getEyePos().subtract(player.getEyePos()).normalize();
            if (look.dotProduct(toEntity) > 0.55 && player.canSee(this)) {
                return true;
            }
        }
        return false;
    }
}
