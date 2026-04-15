package net.specialserval.craftables;

import net.fabricmc.api.ModInitializer;

import net.specialserval.craftables.block.ModBlocks;
import net.specialserval.craftables.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Craftables implements ModInitializer {
	public static final String MOD_ID = "craftables";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}