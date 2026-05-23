package com.tp4.shadow_age.item;

import com.tp4.shadow_age.ShadowAge;
import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.custom.FirstAidKit;
import com.tp4.shadow_age.item.custom.Jam;
import com.tp4.shadow_age.item.custom.CustomAnimationItem;
import com.tp4.shadow_age.item.custom.EffectRemoveItem;
import net.minecraft.block.Block;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.UseAction;

public class ModItems {

    public static final Item GLASS_POT = register("glass_pot", new Item(new Item.Settings()));
    public static final Item RAW_SHADOW_RESIDUE = register("raw_shadow_residue", new Item(new Item.Settings()));
    public static final Item RAW_SHADOW_POLYMER = register("raw_shadow_polymer", new Item(new Item.Settings()));
    public static final Item RAW_TITAN = register("raw_titan", new Item(new Item.Settings()));
    public static final Item RAW_RADIUM = register("raw_radium", new Item(new Item.Settings()));
    public static final Item RUBY = register("ruby", new Item(new Item.Settings()));
    public static final Item SHADOW_RESIDUE_INGOT = register("shadow_residue_ingot", new Item(new Item.Settings()));
    public static final Item SHADOW_POLYMER_INGOT = register("shadow_polymer_ingot", new Item(new Item.Settings()));
    public static final Item TITAN_INGOT = register("titan_ingot", new Item(new Item.Settings()));
    public static final Item RADIUM_INGOT = register("radium_ingot", new Item(new Item.Settings()));

    public static final Item CANNED_FOOD = register("canned_food", new Item(new Item.Settings().food(ModFoodComponents.CANNED_FOOD).maxCount(16)));
    public static final Item CANNED_BEANS = register("canned_beans", new Item(new Item.Settings().food(ModFoodComponents.CANNED_BEANS).maxCount(16)));
    public static final Item CANNED_FRUIT = register("canned_fruit", new Item(new Item.Settings().food(ModFoodComponents.CANNED_FRUIT).maxCount(16)));
    public static final Item CANNED_MEAT = register("canned_meat", new Item(new Item.Settings().food(ModFoodComponents.CANNED_MEAT).maxCount(16)));
    public static final Item CANNED_SOUP = register("canned_soup", new Item(new Item.Settings().food(ModFoodComponents.CANNED_SOUP).maxCount(16)));
    public static final Item CHIPS = register("chips", new Item(new Item.Settings().food(ModFoodComponents.CHIPS)));
    public static final Item BREAD_SLICE = register("bread_slice", new Item(new Item.Settings().food(ModFoodComponents.BREAD_SLICE)));
    public static final Item DOUGH = register("dough", new Item(new Item.Settings().food(ModFoodComponents.DOUGH).maxCount(16)));

    public static final Item COKE = register("coke", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.COKE).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));
    public static final Item SODA = register("soda", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.SODA).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));
    public static final Item JUICE = register("juice", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.JUICE).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));
    public static final Item BOTTLED_WATER = register("bottled_water", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.BOTTLED_WATER).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));
    public static final Item JAM = register("jam", new Jam());

    public static final Item VODKA = register("vodka", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.VODKA).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));
    public static final Item WHISKEY = register("whiskey", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.WHISKEY).maxCount(16), UseAction.DRINK, SoundEvents.ENTITY_GENERIC_DRINK));

    public static final Item GREEN_APPLE = register("green_apple", new Item(new Item.Settings().food(ModFoodComponents.GREEN_APPLE)));
    public static final Item ROTTEN_APPLE = register("rotten_apple", new Item(new Item.Settings().food(ModFoodComponents.ROTTEN_APPLE)));


    public static final Item PAINKILLERS = register("painkillers", new Item(new Item.Settings().food(ModFoodComponents.PAINKILLERS).maxCount(16)));
    public static final Item ASPIRIN = register("aspirin", new EffectRemoveItem(new Item.Settings().food(ModFoodComponents.DIZZINESS_PILL).maxCount(16), UseAction.EAT, SoundEvents.ENTITY_GENERIC_EAT, StatusEffects.NAUSEA));
    public static final Item ANTI_HUNGER_PILL = register("anti_hunger_pill", new EffectRemoveItem(new Item.Settings().food(ModFoodComponents.ANTI_HUNGER_PILL).maxCount(16), UseAction.EAT, SoundEvents.ENTITY_GENERIC_EAT, StatusEffects.HUNGER));
    public static final Item ANTI_RADON_ENHANCED_PILL = register("anti_radon_enhanced_pill", new Item(new Item.Settings().food(ModFoodComponents.ANTI_RADON_ENHANCED_PILL).maxCount(16)));
    public static final Item NIGHT_VISION_PILL = register("night_vision_pill", new Item(new Item.Settings().food(ModFoodComponents.NIGHT_VISION_PILL).maxCount(16)));
    public static final Item PROTECTION_PILL = register("protection_pill", new Item(new Item.Settings().food(ModFoodComponents.PROTECTION_PILL).maxCount(16)));
    public static final Item PSYCHO_PILL = register("psycho_pill", new Item(new Item.Settings().food(ModFoodComponents.PSYCHO_PILL).maxCount(16)));
    public static final Item BANDAGE = register("bandage", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.BANDAGE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_WOOL_BREAK));
    public static final Item FIRST_AID_KIT = register("first_aid_kit", new FirstAidKit());

    public static final Item NIGHT_VISION_SYRINGE = register("night_vision_syringe", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.NIGHT_VISION_SYRINGE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK));
    public static final Item SPEED_SYRINGE = register("speed_syringe", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.SPEED_SYRINGE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK));
    public static final Item DRUG_SYRINGE = register("drug_syringe", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.DRUG_SYRINGE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK));
    public static final Item INFLECTION_SYRINGE = register("inflection_syringe", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.INFLECTION_SYRINGE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK));
    public static final Item ANTI_SELECTIVE_VACCINE = register("anti_selective_vaccine", new EffectRemoveItem(new Item.Settings().food(ModFoodComponents.ANTI_SELECTIVE_VACCINE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK, StatusEffects.POISON));
    public static final Item ADRENALINE = register("adrenaline", new CustomAnimationItem(new Item.Settings().food(ModFoodComponents.ADRENALINE).maxCount(16), UseAction.BOW, SoundEvents.BLOCK_GLASS_BREAK));

    public static final Item FIRE_AXE = register("fire_axe", new AxeItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.BASIC, 8.0F, -3.0F)).maxDamage(250)));
    public static final Item ICE_AXE = register("ice_axe", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 8, -2.8F)).maxDamage(320)));
    public static final Item CROWBAR = register("crowbar", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 6, -2.8F)).maxDamage(170)));
    public static final Item WRENCH = register("wrench", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 9, -3.1F)).maxDamage(250)));
    public static final Item GOLF_CLUB = register("golf_club", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 5, -2.8F)).maxDamage(230)));
    public static final Item POLICE_BATON = register("police_baton", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 4, -2.4F)).maxDamage(180)));
    public static final Item BASEBALL_BAT = register("baseball_bat", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 5, -2.4F)).maxDamage(120)));
    public static final Item HOMEMADE_CUDGEL = register("homemade_cudgel", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 14, -3.1F)).maxDamage(1700)));
    public static final Item PIPE = register("pipe", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 4, -2.8F)).maxDamage(80)));
    public static final Item KNIFE = register("knife", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 4, -2.2F)).maxDamage(50)));
    public static final Item KATANA = register("katana", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 9, -2.2F)).maxDamage(200)));
    public static final Item ELECTRO_KATANA = register("electro_katana", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().rarity(Rarity.RARE).attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 24, -2.4F)).maxDamage(400)));
    public static final Item MACHETE = register("machete", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 7, -2.4F)).maxDamage(280)));
    public static final Item MILITARY_MACHETE = register("military_machete", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 14, -2.4F)).maxDamage(1400)));
    public static final Item ELECTRO_MACHETE = register("electro_machete", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().rarity(Rarity.RARE).attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 24, -2.4F)).maxDamage(1800)));
    public static final Item FLINT_KNIFE = register("flint_knife", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 4, -2.3F)).maxDamage(40)));
    public static final Item HUNTER_KNIFE = register("hunter_knife", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 7, -2.4F)).maxDamage(300)));
    public static final Item SLEDGE_SAW = register("sledge_saw", new AxeItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 29, -2.6F)).maxDamage(2000)));
    public static final Item BUTCHER_KNIFE = register("butcher_knife", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 5, -2.4F)).maxDamage(80)));
    public static final Item CLEAVER = register("cleaver", new SwordItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 4, -2.6F)).maxDamage(50)));
    public static final Item HAMMER = register("hammer", new PickaxeItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 17, -3.2F)).maxDamage(180)));
    public static final Item RAIDER_HAMMER = register("raider_hammer", new PickaxeItem(ModToolMaterial.BASIC, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.BASIC, 26, -3.0F)).maxDamage(1900)));
    
    public static final Item BATTERY = register("battery", new Item(new Item.Settings()));
    public static final Item ACCUMULATOR = register("accumulator", new Item(new Item.Settings()));

    public static final Item SHADOW_RESIDUE_ORE = register(ModBlocks.SHADOW_RESIDUE_ORE);
    public static final Item SHADOW_POLYMER_ORE = register(ModBlocks.SHADOW_POLYMER_ORE);
    public static final Item TITAN_ORE = register(ModBlocks.TITAN_ORE);
    public static final Item RADIUM_ORE = register(ModBlocks.RADIUM_ORE);
    public static final Item RUBY_ORE = register(ModBlocks.RUBY_ORE);
    public static final Item DEEPSLATE_SHADOW_RESIDUE_ORE = register(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE);
    public static final Item DEEPSLATE_SHADOW_POLYMER_ORE = register(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE);
    public static final Item DEEPSLATE_TITAN_ORE = register(ModBlocks.DEEPSLATE_TITAN_ORE);
    public static final Item DEEPSLATE_RADIUM_ORE = register(ModBlocks.DEEPSLATE_RADIUM_ORE);
    public static final Item DEEPSLATE_RUBY_ORE = register(ModBlocks.DEEPSLATE_RUBY_ORE);

    public static final Item SAND_BAG = register(ModBlocks.SAND_BAG);
    public static final Item COOKER = register(ModBlocks.COOKER);
    public static final Item TABLE = register(ModBlocks.TABLE);
    public static final Item COACH = register(ModBlocks.COACH);
    public static final Item COMPUTER = register(ModBlocks.COMPUTER);
    public static final Item DEAD_BODY = register(ModBlocks.DEAD_BODY);
    public static final Item BURNT_REMAIN = register(ModBlocks.BURNT_REMAIN);
    public static final Item CASH_REGISTER = register(ModBlocks.CASH_REGISTER);
    public static final Item BROKEN_RADIO = register(ModBlocks.BROKEN_RADIO);

    public static final Item COMBAT_HELMET = register("combat_helmet", new ArmorItem(ModArmorMaterials.COMBAT, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(441)));
    public static final Item COMBAT_CHESTPLATE = register("combat_chestplate", new ArmorItem(ModArmorMaterials.COMBAT, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(641)));
    public static final Item COMBAT_LEGGINGS = register("combat_leggings", new ArmorItem(ModArmorMaterials.COMBAT, ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(601)));
    public static final Item COMBAT_BOOTS = register("combat_boots", new ArmorItem(ModArmorMaterials.COMBAT, ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(521)));

    public static final Item GHILLIE_HELMET = register("ghillie_helmet", new ArmorItem(ModArmorMaterials.GHILLIE, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(66)));
    public static final Item GHILLIE_CHESTPLATE = register("ghillie_chestplate", new ArmorItem(ModArmorMaterials.GHILLIE, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(96)));
    public static final Item GHILLIE_LEGGINGS = register("ghillie_leggings", new ArmorItem(ModArmorMaterials.GHILLIE, ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(90)));
    public static final Item GHILLIE_BOOTS = register("ghillie_boots", new ArmorItem(ModArmorMaterials.GHILLIE, ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(78)));

    public static final Item EXO_HELMET = register("exo_helmet", new ArmorItem(ModArmorMaterials.EXO, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(936)));
    public static final Item EXO_CHESTPLATE = register("exo_chestplate", new ArmorItem(ModArmorMaterials.EXO, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxDamage(1361)));
    public static final Item EXO_LEGGINGS = register("exo_leggings", new ArmorItem(ModArmorMaterials.EXO, ArmorItem.Type.LEGGINGS, new Item.Settings().maxDamage(1276)));
    public static final Item EXO_BOOTS = register("exo_boots", new ArmorItem(ModArmorMaterials.EXO, ArmorItem.Type.BOOTS, new Item.Settings().maxDamage(1106)));


    public static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), Identifier.of(ShadowAge.MOD_ID, id)), item);
    }

    public static Item register(Block block) {
        return Registry.register(Registries.ITEM, Registries.BLOCK.getId(block), new BlockItem(block, new Item.Settings()));
    }

    public static void register() {}
}
