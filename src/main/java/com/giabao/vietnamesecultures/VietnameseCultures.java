
package com.giabao.vietnamesecultures;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VietnameseCultures implements ModInitializer {

    public static final String MOD_ID = "vietnamese-cultures";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModItems.initialize();
        ModEntities.initialize();

        ModLootTableModifiers.modifyLootTables();
        ModWorldGen.initialize();
        ModVillagers.initialize();
    }
}
