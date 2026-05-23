package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    public ModEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("itemGroup.shadow_age.medical_and_food", "Shadow Age: Medical & Food");
        translationBuilder.add("itemGroup.shadow_age.weapon", "Shadow Age: Weapon");
        translationBuilder.add("itemGroup.shadow_age.block", "Shadow Age: Block");
        translationBuilder.add("itemGroup.shadow_age.misc", "Shadow Age: Misc");
        translationBuilder.add("itemGroup.shadow_age.armor", "Shadow Age: Armor");

        translationBuilder.add(ModItems.RAW_SHADOW_RESIDUE, "Raw Shadow Residue");
        translationBuilder.add(ModItems.RAW_SHADOW_POLYMER, "Raw Shadow Polymer");
        translationBuilder.add(ModItems.RAW_TITAN, "Raw Titan");
        translationBuilder.add(ModItems.RAW_RADIUM, "Raw Radium");
        translationBuilder.add(ModItems.RUBY, "Ruby");
        translationBuilder.add(ModItems.SHADOW_RESIDUE_INGOT, "Shadow Residue Ingot");
        translationBuilder.add(ModItems.SHADOW_POLYMER_INGOT, "Shadow Polymer Ingot");
        translationBuilder.add(ModItems.TITAN_INGOT, "Titan Ingot");
        translationBuilder.add(ModItems.RADIUM_INGOT, "Radium Ingot");
        translationBuilder.add(ModItems.CANNED_FOOD, "Canned Food");
        translationBuilder.add(ModItems.CANNED_BEANS, "Canned Beans");
        translationBuilder.add(ModItems.CANNED_SOUP, "Canned Soup");
        translationBuilder.add(ModItems.CANNED_FRUIT, "Canned Fruit");
        translationBuilder.add(ModItems.CANNED_MEAT, "Canned Meat");
        translationBuilder.add(ModItems.CHIPS, "Chips");
        translationBuilder.add(ModItems.GREEN_APPLE, "Green Apple");
        translationBuilder.add(ModItems.ROTTEN_APPLE, "Rotten Apple");
        translationBuilder.add(ModItems.BOTTLED_WATER, "Bottled Water");
        translationBuilder.add(ModItems.JAM, "Jam");
        translationBuilder.add(ModItems.GLASS_POT, "Glass Pot");
        translationBuilder.add(ModItems.VODKA, "Vodka");
        translationBuilder.add(ModItems.WHISKEY, "Whiskey");
        translationBuilder.add(ModItems.COKE, "Coke");
        translationBuilder.add(ModItems.SODA, "Soda");
        translationBuilder.add(ModItems.JUICE, "Juice");
        translationBuilder.add(ModItems.DOUGH, "Dough");
        translationBuilder.add(ModItems.BREAD_SLICE, "Bread Slice");
        translationBuilder.add(ModItems.ANTI_HUNGER_PILL, "Anti-Hunger Pill");
        translationBuilder.add(ModItems.ANTI_RADON_ENHANCED_PILL, "Anti-Radon-Enhanced Pill");
        translationBuilder.add(ModItems.NIGHT_VISION_PILL, "Night-Vision Pill");
        translationBuilder.add(ModItems.PROTECTION_PILL, "Protection Pill");
        translationBuilder.add(ModItems.PSYCHO_PILL, "Psycho Pill");
        translationBuilder.add(ModItems.ASPIRIN, "Aspirin");
        translationBuilder.add(ModItems.PAINKILLERS, "Painkillers");
        translationBuilder.add(ModItems.BANDAGE, "Bandage");
        translationBuilder.add(ModItems.FIRST_AID_KIT, "First Aid Kit");
        translationBuilder.add(ModItems.NIGHT_VISION_SYRINGE, "Night-Vision Syringe");
        translationBuilder.add(ModItems.SPEED_SYRINGE, "Speed Syringe");
        translationBuilder.add(ModItems.DRUG_SYRINGE, "Drug");
        translationBuilder.add(ModItems.INFLECTION_SYRINGE, "Inflection Syringe");
        translationBuilder.add(ModItems.ANTI_SELECTIVE_VACCINE, "Anti-Selective Vaccine");
        translationBuilder.add(ModItems.ADRENALINE, "Adrenaline");

        translationBuilder.add(ModItems.FIRE_AXE, "Fire Axe");
        translationBuilder.add(ModItems.ICE_AXE, "Ice Axe");
        translationBuilder.add(ModItems.CROWBAR, "Crowbar");
        translationBuilder.add(ModItems.WRENCH, "Wrench");
        translationBuilder.add(ModItems.GOLF_CLUB, "Golf Club");
        translationBuilder.add(ModItems.POLICE_BATON, "Police Baton");
        translationBuilder.add(ModItems.BASEBALL_BAT, "Baseball Bat");
        translationBuilder.add(ModItems.HOMEMADE_CUDGEL, "Homemade Cudgel");
        translationBuilder.add(ModItems.PIPE, "Pipe");
        translationBuilder.add(ModItems.KNIFE, "Knife");
        translationBuilder.add(ModItems.KATANA, "Katana");
        translationBuilder.add(ModItems.ELECTRO_KATANA, "Electro Katana");
        translationBuilder.add(ModItems.MACHETE, "Machete");
        translationBuilder.add(ModItems.MILITARY_MACHETE, "Military Machete");
        translationBuilder.add(ModItems.ELECTRO_MACHETE, "Electro Machete");
        translationBuilder.add(ModItems.FLINT_KNIFE, "Flint Knife");
        translationBuilder.add(ModItems.HUNTER_KNIFE, "Hunter Knife");
        translationBuilder.add(ModItems.SLEDGE_SAW, "Sledge Saw");
        translationBuilder.add(ModItems.BUTCHER_KNIFE, "Butcher Knife");
        translationBuilder.add(ModItems.CLEAVER, "Cleaver");
        translationBuilder.add(ModItems.HAMMER, "Hammer");
        translationBuilder.add(ModItems.RAIDER_HAMMER, "Raider Hammer");

        translationBuilder.add(ModItems.BATTERY, "Battery");
        translationBuilder.add(ModItems.ACCUMULATOR, "Accumulator");

        translationBuilder.add(ModBlocks.SHADOW_RESIDUE_ORE, "Shadow Residue Ore");
        translationBuilder.add(ModBlocks.SHADOW_POLYMER_ORE, "Shadow Polymer Ore");
        translationBuilder.add(ModBlocks.TITAN_ORE, "Titan Ore");
        translationBuilder.add(ModBlocks.RUBY_ORE, "Ruby Ore");
        translationBuilder.add(ModBlocks.RADIUM_ORE, "Radium Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE, "Deepslate Shadow Residue Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE, "Deepslate Shadow Polymer Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_TITAN_ORE, "Deepslate Titan Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_RUBY_ORE, "Deepslate Ruby Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_RADIUM_ORE, "Deepslate Radium Ore");

        translationBuilder.add(ModBlocks.SAND_BAG, "Sand Bag");
        translationBuilder.add(ModBlocks.COOKER, "Cooker");
        translationBuilder.add(ModBlocks.TABLE, "Table");
        translationBuilder.add(ModBlocks.COACH, "Coach");
        translationBuilder.add(ModBlocks.COMPUTER, "Computer");
        translationBuilder.add(ModBlocks.DEAD_BODY, "Dead Body");
        translationBuilder.add(ModBlocks.BURNT_REMAIN, "Burnt Remain");
        translationBuilder.add(ModBlocks.CASH_REGISTER, "Cash Register");
        translationBuilder.add(ModBlocks.BROKEN_RADIO, "Broken Radio");

        translationBuilder.add(ModItems.COMBAT_HELMET, "Combat Helmet");
        translationBuilder.add(ModItems.COMBAT_CHESTPLATE, "Combat Vest");
        translationBuilder.add(ModItems.COMBAT_LEGGINGS, "Combat Leggings");
        translationBuilder.add(ModItems.COMBAT_BOOTS, "Combat Boots");

        translationBuilder.add(ModItems.GHILLIE_HELMET, "Ghillie Helmet");
        translationBuilder.add(ModItems.GHILLIE_CHESTPLATE, "Ghillie Chestplate");
        translationBuilder.add(ModItems.GHILLIE_LEGGINGS, "Ghillie Leggings");
        translationBuilder.add(ModItems.GHILLIE_BOOTS, "Ghillie Boots");

        translationBuilder.add(ModItems.EXO_HELMET, "Exo Helmet");
        translationBuilder.add(ModItems.EXO_CHESTPLATE, "Exo Chestplate");
        translationBuilder.add(ModItems.EXO_LEGGINGS, "Exo Leggings");
        translationBuilder.add(ModItems.EXO_BOOTS, "Exo Boots");
    }
}
