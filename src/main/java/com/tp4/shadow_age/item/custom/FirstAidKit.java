package com.tp4.shadow_age.item.custom;

import com.tp4.shadow_age.item.ModFoodComponents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;

public class FirstAidKit extends CustomAnimationItem {
    public FirstAidKit() {
        super(new Settings().food(ModFoodComponents.FIRST_AID_KIT).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_WOOL_BREAK);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof ServerPlayerEntity serverPlayer) {
            serverPlayer.setHealth(serverPlayer.getMaxHealth());
        }
        return super.finishUsing(stack, world, user);
    }
}