package net.scpfoundation.mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.scpfoundation.mod.ScpMod;

public class Scp914Entity extends PathAwareEntity {
    private static final String[] MODES = {"Rough", "Coarse", "1:1", "Fine", "Very Fine"};
    private static final double VERY_FINE_CHANCE = 0.45;
    private int modeIndex = 3; // Default: Fine

    public Scp914Entity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 400.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void initGoals() {
        // Stationary clockwork machine
    }

    private ItemStack modItemOr(String path, Item fallback) {
        return Registries.ITEM.getOrEmpty(ScpMod.id(path))
                .map(ItemStack::new)
                .orElseGet(() -> new ItemStack(fallback));
    }

    private ItemStack refine(ItemStack input) {
        String path = Registries.ITEM.getId(input.getItem()).getPath();
        // Fine or Very Fine upgrades
        if (modeIndex >= 3) {
            if (path.equals("keycard_l1")) return modItemOr("keycard_l2", Items.IRON_INGOT);
            if (path.equals("keycard_l2")) return modItemOr("keycard_l3", Items.GOLD_INGOT);
            if (path.equals("keycard_l3")) return modItemOr("keycard_l4", Items.EMERALD);
            if (path.equals("keycard_l4")) return modItemOr("keycard_l5", Items.DIAMOND);
            if (path.equals("keycard_l5")) {
                if (modeIndex == 4 && this.random.nextDouble() < VERY_FINE_CHANCE) {
                    return modItemOr("keycard_omni", Items.NETHER_STAR);
                }
                return modItemOr("keycard_l5", Items.DIAMOND);
            }
            if (input.isOf(Items.APPLE)) return new ItemStack(Items.GOLDEN_APPLE);
            if (input.isOf(Items.GOLDEN_APPLE) && modeIndex == 4 && this.random.nextDouble() < VERY_FINE_CHANCE) {
                return modItemOr("scp_500", Items.ENCHANTED_GOLDEN_APPLE);
            }
            if (input.isOf(Items.RAW_IRON)) return new ItemStack(Items.IRON_INGOT, 2);
            if (input.isOf(Items.IRON_INGOT)) return new ItemStack(modeIndex == 4 ? Items.DIAMOND : Items.GOLD_INGOT);
            if (input.isOf(Items.GOLD_INGOT)) return new ItemStack(Items.DIAMOND);
            if (input.isOf(Items.DIAMOND) && modeIndex == 4) return new ItemStack(Items.NETHERITE_INGOT);
            if (input.isOf(Items.PAPER)) return modItemOr("keycard_l1", Items.MAP);
            if (input.isOf(Items.LEATHER_CHESTPLATE)) return modItemOr("hazmat_chestplate", Items.IRON_CHESTPLATE);
            return input.copyWithCount(1);
        }
        // Rough or Coarse downgrades
        if (modeIndex <= 1) {
            if (input.isOf(Items.IRON_INGOT)) return new ItemStack(Items.IRON_NUGGET, 6);
            if (input.isOf(Items.GOLD_INGOT)) return new ItemStack(Items.GOLD_NUGGET, 6);
            if (input.isOf(Items.DIAMOND)) return new ItemStack(Items.COAL, 3);
            if (path.startsWith("keycard_")) return new ItemStack(Items.PAPER, 2);
            return new ItemStack(Items.FLINT);
        }
        // 1:1 equivalent swaps
        if (input.isOf(Items.IRON_INGOT)) return new ItemStack(Items.COPPER_INGOT);
        if (input.isOf(Items.COPPER_INGOT)) return new ItemStack(Items.IRON_INGOT);
        if (input.isOf(Items.RED_DYE)) return new ItemStack(Items.BLUE_DYE);
        if (input.isOf(Items.BLUE_DYE)) return new ItemStack(Items.RED_DYE);
        return input.copyWithCount(1);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (this.getWorld().isClient) return ActionResult.SUCCESS;

        if (player.isSneaking()) {
            modeIndex = (modeIndex + 1) % MODES.length;
            this.playAttackSound();
            player.sendMessage(Text.literal("SCP-914 режим: " + MODES[modeIndex]), true);
            return ActionResult.SUCCESS;
        }

        ItemStack held = player.getStackInHand(hand);
        if (held.isEmpty()) {
            player.sendMessage(Text.literal("SCP-914 [" + MODES[modeIndex] + "] — держите предмет или Shift+ПКМ"), true);
            return ActionResult.CONSUME;
        }

        ItemStack result = refine(held);
        if (!player.getAbilities().creativeMode) {
            held.decrement(1);
        }
        if (!player.getInventory().insertStack(result)) {
            player.dropItem(result, false);
        }
        this.playAttackSound();
        if (this.getWorld() instanceof ServerWorld sw) {
            sw.spawnParticles(ParticleTypes.CRIT, this.getX(), this.getY() + 1.5, this.getZ(), 12, 0.5, 0.4, 0.5, 0.1);
        }
        player.sendMessage(Text.literal("SCP-914 [" + MODES[modeIndex] + "]: " + result.getName().getString()), true);
        return ActionResult.SUCCESS;
    }

    @Override
    public void tick() {
        super.tick();
        this.setVelocity(0, Math.min(this.getVelocity().y, 0), 0);
    }

    protected void playAttackSound() {
        this.playSound(SoundEvents.BLOCK_ANVIL_LAND, 1.10f, 1.20f);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_IRON_GOLEM_HURT;
    }

    @Override
    protected float getSoundVolume() {
        return 1.00f;
    }

    @Override
    public float getSoundPitch() {
        return 0.90f;
    }
}
