package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.*;
import net.minecraft.item.ArmorItem;
import net.minecraft.util.Identifier;

public class ModModelGenerator extends FabricModelProvider {
    public ModModelGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SHADOW_RESIDUE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SHADOW_POLYMER_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TITAN_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RADIUM_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RUBY_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_TITAN_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_RADIUM_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_RUBY_ORE);

        Identifier SandBagModelId = TexturedModel.CUBE_BOTTOM_TOP.upload(ModBlocks.SAND_BAG, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.blockStateCollector.accept(VariantsBlockStateSupplier.create(ModBlocks.SAND_BAG, BlockStateVariant.create().put(VariantSettings.MODEL, SandBagModelId)));
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.GLASS_POT, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_SHADOW_RESIDUE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_SHADOW_POLYMER, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_TITAN, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_RADIUM, Models.GENERATED);
        itemModelGenerator.register(ModItems.RUBY, Models.GENERATED);
        itemModelGenerator.register(ModItems.SHADOW_RESIDUE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.SHADOW_POLYMER_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.TITAN_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.RADIUM_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CANNED_FOOD, Models.GENERATED);
        itemModelGenerator.register(ModItems.CANNED_BEANS, Models.GENERATED);
        itemModelGenerator.register(ModItems.CANNED_FRUIT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CANNED_MEAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CANNED_SOUP, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHIPS, Models.GENERATED);
        itemModelGenerator.register(ModItems.BREAD_SLICE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DOUGH, Models.GENERATED);
        itemModelGenerator.register(ModItems.COKE, Models.GENERATED);
        itemModelGenerator.register(ModItems.SODA, Models.GENERATED);
        itemModelGenerator.register(ModItems.JUICE, Models.GENERATED);
        itemModelGenerator.register(ModItems.BOTTLED_WATER, Models.GENERATED);
        itemModelGenerator.register(ModItems.JAM, Models.GENERATED);
        itemModelGenerator.register(ModItems.VODKA, Models.GENERATED);
        itemModelGenerator.register(ModItems.WHISKEY, Models.GENERATED);
        itemModelGenerator.register(ModItems.GREEN_APPLE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROTTEN_APPLE, Models.GENERATED);
        itemModelGenerator.register(ModItems.PAINKILLERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.ASPIRIN, Models.GENERATED);
        itemModelGenerator.register(ModItems.ANTI_HUNGER_PILL, Models.GENERATED);
        itemModelGenerator.register(ModItems.ANTI_RADON_ENHANCED_PILL, Models.GENERATED);
        itemModelGenerator.register(ModItems.NIGHT_VISION_PILL, Models.GENERATED);
        itemModelGenerator.register(ModItems.PROTECTION_PILL, Models.GENERATED);
        itemModelGenerator.register(ModItems.PSYCHO_PILL, Models.GENERATED);
        itemModelGenerator.register(ModItems.BANDAGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.FIRST_AID_KIT, Models.GENERATED);
        itemModelGenerator.register(ModItems.NIGHT_VISION_SYRINGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.SPEED_SYRINGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.DRUG_SYRINGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.INFLECTION_SYRINGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ANTI_SELECTIVE_VACCINE, Models.GENERATED);
        itemModelGenerator.register(ModItems.ADRENALINE, Models.GENERATED);
        itemModelGenerator.register(ModItems.BATTERY, Models.GENERATED);
        itemModelGenerator.register(ModItems.ACCUMULATOR, Models.GENERATED);

        itemModelGenerator.registerArmor((ArmorItem) ModItems.COMBAT_HELMET);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.COMBAT_CHESTPLATE);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.COMBAT_LEGGINGS);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.COMBAT_BOOTS);

        itemModelGenerator.registerArmor((ArmorItem) ModItems.GHILLIE_HELMET);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.GHILLIE_CHESTPLATE);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.GHILLIE_LEGGINGS);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.GHILLIE_BOOTS);

        itemModelGenerator.registerArmor((ArmorItem) ModItems.EXO_HELMET);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.EXO_CHESTPLATE);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.EXO_LEGGINGS);
        itemModelGenerator.registerArmor((ArmorItem) ModItems.EXO_BOOTS);
    }
}
