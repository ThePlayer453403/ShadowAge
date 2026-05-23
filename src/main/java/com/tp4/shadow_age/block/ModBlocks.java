package com.tp4.shadow_age.block;

import com.tp4.shadow_age.ShadowAge;
import com.tp4.shadow_age.block.custom.Furniture;
import com.tp4.shadow_age.block.custom.RotatableFurniture;
import net.minecraft.block.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {
    public static final Block SHADOW_RESIDUE_ORE = register("shadow_residue_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block SHADOW_POLYMER_ORE = register("shadow_polymer_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block TITAN_ORE = register("titan_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block RADIUM_ORE = register("radium_ore", new ExperienceDroppingBlock(UniformIntProvider.create(3, 7), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block RUBY_ORE = register("ruby_ore", new ExperienceDroppingBlock(UniformIntProvider.create(3, 7), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_SHADOW_RESIDUE_ORE = register("deepslate_shadow_residue_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_SHADOW_POLYMER_ORE = register("deepslate_shadow_polymer_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_TITAN_ORE = register("deepslate_titan_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_RADIUM_ORE = register("deepslate_radium_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block DEEPSLATE_RUBY_ORE = register("deepslate_ruby_ore", new ExperienceDroppingBlock(ConstantIntProvider.create(0), AbstractBlock.Settings.copy(Blocks.IRON_ORE)));

    public static final Block SAND_BAG = register("sand_bag", new Block(AbstractBlock.Settings.copy(Blocks.SAND)));
    public static final Block COOKER = register("cooker", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK), 0, 0, 2, 16, 14, 16));
    public static final Block TABLE = register("table", new Furniture(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK), 0, 0, 0, 16, 12.5f, 16));
    public static final Block COACH = register("coach", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.WHITE_WOOL), 0, 0, 0, 16, 10, 16));
    public static final Block COMPUTER = register("computer", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.RAIL), 0, 0, 0, 16, 2, 16));
    public static final Block DEAD_BODY = register("dead_body", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.HONEYCOMB_BLOCK), 0, 0, 4, 16, 16, 13));
    public static final Block BURNT_REMAIN = register("burnt_remain", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.SAND), 1, 0, 1, 15, 7, 15));
    public static final Block CASH_REGISTER = register("cash_register", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK), 1, 0, 1, 15, 9, 15));
    public static final Block BROKEN_RADIO = register("broken_radio", new RotatableFurniture(AbstractBlock.Settings.copy(Blocks.FLOWER_POT), 2.5f, 0, 6.5f, 13.5f, 6, 9.5f));

    public static Block register(String id, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(ShadowAge.MOD_ID, id), block);
    }

    public static void register() {}
}
