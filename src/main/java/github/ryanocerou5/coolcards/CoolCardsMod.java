package github.ryanocerou5.coolcards;

import github.ryanocerou5.coolcards.init.BlockInit;
import github.ryanocerou5.coolcards.init.CreativeTabInit;
import github.ryanocerou5.coolcards.init.ItemInit;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CoolCardsMod implements ModInitializer {
	public static final String MOD_ID = "coolcards";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CreativeTabInit.registerItemGroups();
		ItemInit.registerModItems();
		BlockInit.registerBlocks();
	}
}