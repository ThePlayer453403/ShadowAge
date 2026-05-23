package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.SHADOW_RESIDUE_ORE, oreDrops(ModBlocks.SHADOW_RESIDUE_ORE, ModItems.RAW_SHADOW_RESIDUE));
        addDrop(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE, oreDrops(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE, ModItems.RAW_SHADOW_RESIDUE));
        addDrop(ModBlocks.SHADOW_POLYMER_ORE, oreDrops(ModBlocks.SHADOW_POLYMER_ORE, ModItems.RAW_SHADOW_POLYMER));
        addDrop(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE, oreDrops(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE, ModItems.RAW_SHADOW_POLYMER));
        addDrop(ModBlocks.TITAN_ORE, oreDrops(ModBlocks.TITAN_ORE, ModItems.RAW_TITAN));
        addDrop(ModBlocks.DEEPSLATE_TITAN_ORE, oreDrops(ModBlocks.DEEPSLATE_TITAN_ORE, ModItems.RAW_TITAN));
        addDrop(ModBlocks.RUBY_ORE, oreDrops(ModBlocks.RUBY_ORE, ModItems.RUBY));
        addDrop(ModBlocks.DEEPSLATE_RUBY_ORE, oreDrops(ModBlocks.DEEPSLATE_RUBY_ORE, ModItems.RUBY));
        addDrop(ModBlocks.RADIUM_ORE, oreDrops(ModBlocks.RADIUM_ORE, ModItems.RAW_RADIUM));
        addDrop(ModBlocks.DEEPSLATE_RADIUM_ORE, oreDrops(ModBlocks.DEEPSLATE_RADIUM_ORE, ModItems.RAW_RADIUM));

        addDrop(ModBlocks.SAND_BAG);
        addDrop(ModBlocks.COOKER);
        addDrop(ModBlocks.TABLE);
        addDrop(ModBlocks.COACH);
        addDrop(ModBlocks.COMPUTER);
        addDrop(ModBlocks.DEAD_BODY);
        addDrop(ModBlocks.BURNT_REMAIN, oreDrops(ModBlocks.BURNT_REMAIN, Items.CHARCOAL));
        addDrop(ModBlocks.CASH_REGISTER);
        addDrop(ModBlocks.BROKEN_RADIO);
    }
}
