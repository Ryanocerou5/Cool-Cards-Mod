package github.ryanocerou5.coolcards.init;

import github.ryanocerou5.coolcards.CoolCardsMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockInit {

    private static Item registerBlockItem(String name, Block block)
    {
        return Registry.register(Registries.ITEM, new Identifier(CoolCardsMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    private static Block registerBlock(String name, Block block)
    {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(CoolCardsMod.MOD_ID, name), block);
    }

    public static final Block COIN_BLOCK = registerBlock("coin_block",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK)));

    public static void registerBlocks()
    {
        CoolCardsMod.LOGGER.info("Registering blocks for " + CoolCardsMod.MOD_ID);
    }
}
