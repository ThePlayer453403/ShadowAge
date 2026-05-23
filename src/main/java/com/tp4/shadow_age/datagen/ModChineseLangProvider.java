package com.tp4.shadow_age.datagen;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModChineseLangProvider extends FabricLanguageProvider {
    public ModChineseLangProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, "zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("itemGroup.shadow_age.medical_and_food", "暗影纪元: 医疗与食物");
        translationBuilder.add("itemGroup.shadow_age.weapon", "暗影纪元: 武器");
        translationBuilder.add("itemGroup.shadow_age.block", "暗影纪元: 方块");
        translationBuilder.add("itemGroup.shadow_age.misc", "暗影纪元: 杂项");
        translationBuilder.add("itemGroup.shadow_age.armor", "暗影纪元: 护甲");

        translationBuilder.add(ModItems.RAW_SHADOW_RESIDUE, "粗暗影残渣");
        translationBuilder.add(ModItems.RAW_SHADOW_POLYMER, "粗暗影合金");
        translationBuilder.add(ModItems.RAW_TITAN, "粗泰坦");
        translationBuilder.add(ModItems.RAW_RADIUM, "粗镭");
        translationBuilder.add(ModItems.RUBY, "红宝石");
        translationBuilder.add(ModItems.SHADOW_RESIDUE_INGOT, "暗影残渣锭");
        translationBuilder.add(ModItems.SHADOW_POLYMER_INGOT, "暗影合金锭");
        translationBuilder.add(ModItems.TITAN_INGOT, "泰坦锭");
        translationBuilder.add(ModItems.RADIUM_INGOT, "镭锭");
        translationBuilder.add(ModItems.CANNED_FOOD, "罐头");
        translationBuilder.add(ModItems.CANNED_BEANS, "豆子罐头");
        translationBuilder.add(ModItems.CANNED_SOUP, "汤罐头");
        translationBuilder.add(ModItems.CANNED_FRUIT, "水果罐头");
        translationBuilder.add(ModItems.CANNED_MEAT, "午餐肉罐头");
        translationBuilder.add(ModItems.CHIPS, "薯条");
        translationBuilder.add(ModItems.GREEN_APPLE, "青苹果");
        translationBuilder.add(ModItems.ROTTEN_APPLE, "腐烂的苹果");
        translationBuilder.add(ModItems.BOTTLED_WATER, "瓶装水");
        translationBuilder.add(ModItems.JAM, "果酱");
        translationBuilder.add(ModItems.GLASS_POT, "玻璃罐");
        translationBuilder.add(ModItems.VODKA, "伏特加");
        translationBuilder.add(ModItems.WHISKEY, "威士忌");
        translationBuilder.add(ModItems.COKE, "可乐");
        translationBuilder.add(ModItems.SODA, "苏打水");
        translationBuilder.add(ModItems.JUICE, "果汁");
        translationBuilder.add(ModItems.DOUGH, "面团");
        translationBuilder.add(ModItems.BREAD_SLICE, "面包片");
        translationBuilder.add(ModItems.ANTI_HUNGER_PILL, "抗饥饿胶囊");
        translationBuilder.add(ModItems.ANTI_RADON_ENHANCED_PILL, "抗辐射胶囊");
        translationBuilder.add(ModItems.NIGHT_VISION_PILL, "夜视胶囊");
        translationBuilder.add(ModItems.PROTECTION_PILL, "抗性胶囊");
        translationBuilder.add(ModItems.PSYCHO_PILL, "亢奋胶囊");
        translationBuilder.add(ModItems.ASPIRIN, "阿司匹林");
        translationBuilder.add(ModItems.PAINKILLERS, "止痛药");
        translationBuilder.add(ModItems.BANDAGE, "绷带");
        translationBuilder.add(ModItems.FIRST_AID_KIT, "急救箱");
        translationBuilder.add(ModItems.NIGHT_VISION_SYRINGE, "夜视注射剂");
        translationBuilder.add(ModItems.SPEED_SYRINGE, "速度注射剂");
        translationBuilder.add(ModItems.DRUG_SYRINGE, "违禁品");
        translationBuilder.add(ModItems.INFLECTION_SYRINGE, "污染的注射器");
        translationBuilder.add(ModItems.ANTI_SELECTIVE_VACCINE, "血清");
        translationBuilder.add(ModItems.ADRENALINE, "肾上腺素");

        translationBuilder.add(ModItems.FIRE_AXE, "消防斧");
        translationBuilder.add(ModItems.ICE_AXE, "冰镐");
        translationBuilder.add(ModItems.CROWBAR, "撬棍");
        translationBuilder.add(ModItems.WRENCH, "扳手");
        translationBuilder.add(ModItems.GOLF_CLUB, "高尔夫球棒");
        translationBuilder.add(ModItems.POLICE_BATON, "警棍");
        translationBuilder.add(ModItems.BASEBALL_BAT, "棒球棒");
        translationBuilder.add(ModItems.HOMEMADE_CUDGEL, "自制短棍");
        translationBuilder.add(ModItems.PIPE, "管道");
        translationBuilder.add(ModItems.KNIFE, "刀");
        translationBuilder.add(ModItems.KATANA, "武士刀");
        translationBuilder.add(ModItems.ELECTRO_KATANA, "电动武士刀");
        translationBuilder.add(ModItems.MACHETE, "弯刀");
        translationBuilder.add(ModItems.MILITARY_MACHETE, "军用弯刀");
        translationBuilder.add(ModItems.ELECTRO_MACHETE, "电动弯刀");
        translationBuilder.add(ModItems.FLINT_KNIFE, "燧石小刀");
        translationBuilder.add(ModItems.HUNTER_KNIFE, "猎手小刀");
        translationBuilder.add(ModItems.SLEDGE_SAW, "长柄圆锯");
        translationBuilder.add(ModItems.BUTCHER_KNIFE, "屠刀");
        translationBuilder.add(ModItems.CLEAVER, "切肉刀");
        translationBuilder.add(ModItems.HAMMER, "锤子");
        translationBuilder.add(ModItems.RAIDER_HAMMER, "破墙锤");

        translationBuilder.add(ModItems.BATTERY, "电池");
        translationBuilder.add(ModItems.ACCUMULATOR, "蓄电池");

        translationBuilder.add(ModBlocks.SHADOW_RESIDUE_ORE, "暗影残渣矿石");
        translationBuilder.add(ModBlocks.SHADOW_POLYMER_ORE, "暗影聚合物矿石");
        translationBuilder.add(ModBlocks.TITAN_ORE, "泰坦矿石");
        translationBuilder.add(ModBlocks.RUBY_ORE, "红宝石矿石");
        translationBuilder.add(ModBlocks.RADIUM_ORE, "镭矿石");
        translationBuilder.add(ModBlocks.DEEPSLATE_SHADOW_RESIDUE_ORE, "深层暗影残渣矿石");
        translationBuilder.add(ModBlocks.DEEPSLATE_SHADOW_POLYMER_ORE, "深层暗影聚合物矿石");
        translationBuilder.add(ModBlocks.DEEPSLATE_TITAN_ORE, "深层泰坦矿石");
        translationBuilder.add(ModBlocks.DEEPSLATE_RUBY_ORE, "深层红宝石矿石");
        translationBuilder.add(ModBlocks.DEEPSLATE_RADIUM_ORE, "深层镭矿石");

        translationBuilder.add(ModBlocks.SAND_BAG, "沙袋");
        translationBuilder.add(ModBlocks.COOKER, "灶台");
        translationBuilder.add(ModBlocks.TABLE, "桌子");
        translationBuilder.add(ModBlocks.COACH, "沙发");
        translationBuilder.add(ModBlocks.COMPUTER, "计算机");
        translationBuilder.add(ModBlocks.DEAD_BODY, "尸体");
        translationBuilder.add(ModBlocks.BURNT_REMAIN, "余烬");
        translationBuilder.add(ModBlocks.CASH_REGISTER, "收银机");
        translationBuilder.add(ModBlocks.BROKEN_RADIO, "损坏的收音机");

        translationBuilder.add(ModItems.COMBAT_HELMET, "战斗头盔");
        translationBuilder.add(ModItems.COMBAT_CHESTPLATE, "战斗背心");
        translationBuilder.add(ModItems.COMBAT_LEGGINGS, "战斗护腿");
        translationBuilder.add(ModItems.COMBAT_BOOTS, "战斗靴子");

        translationBuilder.add(ModItems.GHILLIE_HELMET, "吉利服头盔");
        translationBuilder.add(ModItems.GHILLIE_CHESTPLATE, "吉利服胸甲");
        translationBuilder.add(ModItems.GHILLIE_LEGGINGS, "吉利服护腿");
        translationBuilder.add(ModItems.GHILLIE_BOOTS, "吉利服靴子");

        translationBuilder.add(ModItems.EXO_HELMET, "动力外骨骼头盔");
        translationBuilder.add(ModItems.EXO_CHESTPLATE, "动力外骨骼胸甲");
        translationBuilder.add(ModItems.EXO_LEGGINGS, "动力外骨骼护腿");
        translationBuilder.add(ModItems.EXO_BOOTS, "动力外骨骼靴子");
    }
}
