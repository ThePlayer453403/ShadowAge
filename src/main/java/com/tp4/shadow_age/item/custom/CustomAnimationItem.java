package com.tp4.shadow_age.item.custom;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.UseAction;

public class CustomAnimationItem extends Item {
    public final UseAction action;
    public final SoundEvent sound;
    public CustomAnimationItem(Settings settings, UseAction action, SoundEvent sound) {
        super(settings);
        this.action = action;
        this.sound = sound;
    }

    @Override
    public SoundEvent getBreakSound() {
        return sound;
    }

    @Override
    public SoundEvent getDrinkSound() {
        return sound;
    }

    @Override
    public SoundEvent getEatSound() {
        return sound;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return action;
    }
}
