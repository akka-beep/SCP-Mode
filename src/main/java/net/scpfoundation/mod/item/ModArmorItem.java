package net.scpfoundation.mod.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ModArmorItem extends ArmorItem {
    public ModArmorItem(ArmorMaterial material, Type type, Settings settings) {
        super(material, type, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient && entity instanceof PlayerEntity player) {
            if (this.getMaterial() == ModArmorMaterials.NVG && player.getEquippedStack(EquipmentSlot.HEAD) == stack) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 260, 0, false, false));
            }
            if (this.getMaterial() == ModArmorMaterials.SCP_268 && player.getEquippedStack(EquipmentSlot.HEAD) == stack) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 260, 0, false, false));
            }
            if (this.getMaterial() == ModArmorMaterials.HAZMAT && player.getEquippedStack(EquipmentSlot.CHEST) == stack) {
                player.removeStatusEffect(StatusEffects.POISON);
            }
        }
        super.inventoryTick(stack, world, entity, slot, selected);
    }
}
