package com.timyr.targethud;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TargetHudMod implements ModInitializer {
	public static final String MOD_ID = "target-hud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Target HUD mod loaded!");
	}
}
