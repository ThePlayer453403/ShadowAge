package com.tp4.shadow_age.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;

public class EffectRemoveItem extends CustomAnimationItem{
    public final RegistryEntry<StatusEffect> effect;
    public EffectRemoveItem(Settings settings, UseAction action, SoundEvent sound, RegistryEntry<StatusEffect> effect) {
        super(settings, action, sound);
        this.effect = effect;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof ServerPlayerEntity serverPlayer) {
            serverPlayer.removeStatusEffect(effect);
        }
        return super.finishUsing(stack, world, user);
    }
}
