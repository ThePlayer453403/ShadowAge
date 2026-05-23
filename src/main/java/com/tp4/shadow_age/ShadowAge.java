package com.tp4.shadow_age;

import com.tp4.shadow_age.block.ModBlocks;
import com.tp4.shadow_age.item.ModCreativeTabs;
import com.tp4.shadow_age.item.ModItems;
import net.fabricmc.api.ModInitializer;

public class ShadowAge implements ModInitializer {
    public static final String MOD_ID = "shadow_age";

    @Override
    public void onInitialize() {
        ModItems.register();
        ModCreativeTabs.register();

        ModBlocks.register();
    }
}
