package net.scpfoundation.mod.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class Scp079Entity extends HostileEntity {
    private static final double HACK_RADIUS = 16.0;

    public Scp079Entity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 110.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        // Stationary vintage AI mainframe
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;
        this.setVelocity(0, this.getVelocity().y, 0);

        PlayerEntity nearest = this.getWorld().getClosestPlayer(this, HACK_RADIUS);
        if (nearest != null) {
            this.getLookControl().lookAt(nearest, 20.0f, 20.0f);
        }

        if (this.age % 100 == 0) {
            for (PlayerEntity player : this.getWorld().getPlayers()) {
                if (player.isCreative() || player.isSpectator()) continue;
                if (player.squaredDistanceTo(this) <= HACK_RADIUS * HACK_RADIUS) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 55, 0));
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 80, 0));
                    player.sendMessage(Text.literal("[SCP-079] ВЗЛОМ СИСТЕМ — ДОСТУП ПЕРЕХВАЧЕН"), true);
                    this.playAttackSound();
                }
            }

            // Sabotage nearby doors by randomly toggling open state
            int toggled = 0;
            for (BlockPos bp : BlockPos.iterateOutwards(this.getBlockPos(), 8, 3, 8)) {
                if (toggled >= 2) break;
                BlockState state = this.getWorld().getBlockState(bp);
                String path = Registries.BLOCK.getId(state.getBlock()).getPath();
                if (path.endsWith("_door") && state.contains(Properties.OPEN) && this.random.nextFloat() < 0.35f) {
                    boolean open = !state.get(Properties.OPEN);
                    this.getWorld().setBlockState(bp, state.with(Properties.OPEN, open), 10);
                    this.getWorld().playSound(null, bp, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundCategory.BLOCKS, 0.8f, 0.7f);
                    toggled++;
                }
            }
        }
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_BEACON_DEACTIVATE, 1.40f, 1.35f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BLOCK_NOTE_BLOCK_BIT.value();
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
