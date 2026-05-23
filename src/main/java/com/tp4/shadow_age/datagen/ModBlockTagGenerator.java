package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.SHADOW_RESIDUE_ORE)
                .add(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE)
                .add(ModBlocks.SHADOW_POLYMER_ORE)
                .add(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE)
                .add(ModBlocks.TITAN_ORE)
                .add(ModBlocks.DEEPSLATE_TITAN_ORE)
                .add(ModBlocks.RUBY_ORE)
                .add(ModBlocks.DEEPSLATE_RUBY_ORE)
                .add(ModBlocks.RADIUM_ORE)
                .add(ModBlocks.DEEPSLATE_RADIUM_ORE)
                .add(ModBlocks.COOKER)
                .add(ModBlocks.TABLE)
                .add(ModBlocks.COMPUTER)
                .add(ModBlocks.CASH_REGISTER)
                .add(ModBlocks.BROKEN_RADIO);

        getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE)
                .add(ModBlocks.SAND_BAG)
                .add(ModBlocks.DEAD_BODY)
                .add(ModBlocks.BURNT_REMAIN);

        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE)
                .add(ModBlocks.COACH);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.SHADOW_RESIDUE_ORE)
                .add(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE);

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.SHADOW_POLYMER_ORE)
                .add(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE)
                .add(ModBlocks.RUBY_ORE)
                .add(ModBlocks.DEEPSLATE_RUBY_ORE)
                .add(ModBlocks.RADIUM_ORE)
                .add(ModBlocks.SHADOW_RESIDUE_ORE);

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.TITAN_ORE)
                .add(ModBlocks.DEEPSLATE_TITAN_ORE);
    }
}