package com.tp4.shadow_age.item;

import com.tp4.shadow_age.ShadowAge;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

@SuppressWarnings("unused")
public class ModCreativeTabs {
    public static final ItemGroup MEDICAL_AND_FOOD = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(ShadowAge.MOD_ID, "medical_and_food"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.CANNED_FOOD))
                    .displayName(Text.translatable("itemGroup.shadow_age.medical_and_food"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.CANNED_FOOD);
                        entries.add(ModItems.CANNED_BEANS);
                        entries.add(ModItems.CANNED_SOUP);
                        entries.add(ModItems.CANNED_FRUIT);
                        entries.add(ModItems.CANNED_MEAT);
                        entries.add(ModItems.CHIPS);
                        entries.add(ModItems.GREEN_APPLE);
                        entries.add(ModItems.ROTTEN_APPLE);
                        entries.add(ModItems.BOTTLED_WATER);
                        entries.add(ModItems.JAM);
                        entries.add(ModItems.GLASS_POT);
                        entries.add(ModItems.VODKA);
                        entries.add(ModItems.WHISKEY);
                        entries.add(ModItems.COKE);
                        entries.add(ModItems.SODA);
                        entries.add(ModItems.JUICE);
                        entries.add(ModItems.DOUGH);
                        entries.add(ModItems.BREAD_SLICE);

                        entries.add(ModItems.ANTI_HUNGER_PILL);
                        entries.add(ModItems.ANTI_RADON_ENHANCED_PILL);
                        entries.add(ModItems.NIGHT_VISION_PILL);
                        entries.add(ModItems.PROTECTION_PILL);
                        entries.add(ModItems.PSYCHO_PILL);
                        entries.add(ModItems.ASPIRIN);
                        entries.add(ModItems.PAINKILLERS);
                        entries.add(ModItems.BANDAGE);
                        entries.add(ModItems.FIRST_AID_KIT);

                        entries.add(ModItems.NIGHT_VISION_SYRINGE);
                        entries.add(ModItems.SPEED_SYRINGE);
                        entries.add(ModItems.DRUG_SYRINGE);
                        entries.add(ModItems.INFLECTION_SYRINGE);
                        entries.add(ModItems.ANTI_SELECTIVE_VACCINE);
                        entries.add(ModItems.ADRENALINE);
                    })
                    .build()
    );

    public static final ItemGroup WEAPON = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(ShadowAge.MOD_ID, "weapon"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.ELECTRO_KATANA))
                    .displayName(Text.translatable("itemGroup.shadow_age.weapon"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.FIRE_AXE);
                        entries.add(ModItems.ICE_AXE);
                        entries.add(ModItems.CROWBAR);
                        entries.add(ModItems.WRENCH);
                        entries.add(ModItems.GOLF_CLUB);
                        entries.add(ModItems.POLICE_BATON);
                        entries.add(ModItems.BASEBALL_BAT);
                        entries.add(ModItems.HOMEMADE_CUDGEL);
                        entries.add(ModItems.PIPE);
                        entries.add(ModItems.KNIFE);
                        entries.add(ModItems.KATANA);
                        entries.add(ModItems.ELECTRO_KATANA);
                        entries.add(ModItems.MACHETE);
                        entries.add(ModItems.MILITARY_MACHETE);
                        entries.add(ModItems.ELECTRO_MACHETE);
                        entries.add(ModItems.FLINT_KNIFE);
                        entries.add(ModItems.HUNTER_KNIFE);
                        entries.add(ModItems.SLEDGE_SAW);
                        entries.add(ModItems.BUTCHER_KNIFE);
                        entries.add(ModItems.CLEAVER);
                        entries.add(ModItems.HAMMER);
                        entries.add(ModItems.RAIDER_HAMMER);
                    })
                    .build()
    );

    public static final ItemGroup BLOCK = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(ShadowAge.MOD_ID, "block"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.SHADOW_POLYMER_ORE))
                    .displayName(Text.translatable("itemGroup.shadow_age.block"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.SHADOW_RESIDUE_ORE);
                        entries.add(ModItems.DEEPSLATE_SHADOW_RESIDUE_ORE);
                        entries.add(ModItems.SHADOW_POLYMER_ORE);
                        entries.add(ModItems.DEEPSLATE_SHADOW_POLYMER_ORE);
                        entries.add(ModItems.TITAN_ORE);
                        entries.add(ModItems.DEEPSLATE_TITAN_ORE);
                        entries.add(ModItems.RUBY_ORE);
                        entries.add(ModItems.DEEPSLATE_RUBY_ORE);
                        entries.add(ModItems.RADIUM_ORE);
                        entries.add(ModItems.DEEPSLATE_RADIUM_ORE);
                        entries.add(ModItems.SAND_BAG);
                        entries.add(ModItems.COOKER);
                        entries.add(ModItems.TABLE);
                        entries.add(ModItems.COACH);
                        entries.add(ModItems.COMPUTER);
                        entries.add(ModItems.DEAD_BODY);
                        entries.add(ModItems.BURNT_REMAIN);
                        entries.add(ModItems.CASH_REGISTER);
                        entries.add(ModItems.BROKEN_RADIO);
                    })
                    .build()
    );

    public static final ItemGroup MISC = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(ShadowAge.MOD_ID, "misc"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.RUBY))
                    .displayName(Text.translatable("itemGroup.shadow_age.misc"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.RAW_SHADOW_RESIDUE);
                        entries.add(ModItems.RAW_SHADOW_POLYMER);
                        entries.add(ModItems.RAW_TITAN);
                        entries.add(ModItems.RAW_RADIUM);
                        entries.add(ModItems.RUBY);
                        entries.add(ModItems.SHADOW_RESIDUE_INGOT);
                        entries.add(ModItems.SHADOW_POLYMER_INGOT);
                        entries.add(ModItems.TITAN_INGOT);
                        entries.add(ModItems.RADIUM_INGOT);
                        entries.add(ModItems.BATTERY);
                        entries.add(ModItems.ACCUMULATOR);
                    })
                    .build()
    );

    public static final ItemGroup ARMOR = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(ShadowAge.MOD_ID, "armor"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.COMBAT_HELMET))
                    .displayName(Text.translatable("itemGroup.shadow_age.armor"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.COMBAT_HELMET);
                        entries.add(ModItems.COMBAT_CHESTPLATE);
                        entries.add(ModItems.COMBAT_LEGGINGS);
                        entries.add(ModItems.COMBAT_BOOTS);

                        entries.add(Items.STICK);

                        entries.add(ModItems.GHILLIE_HELMET);
                        entries.add(ModItems.GHILLIE_CHESTPLATE);
                        entries.add(ModItems.GHILLIE_LEGGINGS);
                        entries.add(ModItems.GHILLIE_BOOTS);

                        entries.add(ModItems.EXO_HELMET);
                        entries.add(ModItems.EXO_CHESTPLATE);
                        entries.add(ModItems.EXO_LEGGINGS);
                        entries.add(ModItems.EXO_BOOTS);
                    })
                    .build()
            
    );

    public static void register() {}
}