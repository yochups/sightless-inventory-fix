package yochups.blindfix;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SightlessInventoryFix implements ModInitializer {
	public static final String MOD_ID = "sightless-inventory-fix";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Sightless Inventory Fix initialized");
	}
}
