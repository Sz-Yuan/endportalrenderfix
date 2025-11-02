package kite.endportalrenderfix;

import kite.endportalrenderfix.config.ModConfig;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EndPortalRenderFix implements ModInitializer {
    public static final String MOD_ID = "endportalrenderfix";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModConfig.init();
        LOGGER.info("End Portal Render Fix initialized!");
    }
}