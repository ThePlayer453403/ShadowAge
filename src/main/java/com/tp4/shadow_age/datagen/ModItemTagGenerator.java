package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends FabricTagProvider.ItemTagProvider {
    public ModItemTagGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.COMBAT_HELMET)
                .add(ModItems.COMBAT_CHESTPLATE)
                .add(ModItems.COMBAT_LEGGINGS)
                .add(ModItems.COMBAT_BOOTS)

                .add(ModItems.GHILLIE_HELMET)
                .add(ModItems.GHILLIE_CHESTPLATE)
                .add(ModItems.GHILLIE_LEGGINGS)
                .add(ModItems.GHILLIE_BOOTS)

                .add(ModItems.EXO_HELMET)
                .add(ModItems.EXO_CHESTPLATE)
                .add(ModItems.EXO_LEGGINGS)
                .add(ModItems.EXO_BOOTS);
    }
}
