package github.ryanocerou5.coolcards.datagen;

import github.ryanocerou5.coolcards.init.ItemInit;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModelProvider extends FabricModelProvider {

    // --- ADD BLOCKSTATE, BLOCK AND ITEM MODEL JSONS ---
    public ModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        /* --- ADDING SIMPLE CUBE MODEL ---
        blockStateModelGenerator.registerSimpleCubeAll(BlockInit.BLOCK_1); */

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        /* --- ADDING DEFAULT GENERATED ITEM ---
        itemModelGenerator.register(ItemInit.ITEM_1, Models.GENERATED); */

        itemModelGenerator.register(ItemInit.CARD_STEVE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ZOMBIE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ENDERMAN, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SLIME, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BALD_MAN, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOOD_BOY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BASKETBALL_BOY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WHITE_EYES, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GUARDIAN, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FLEETING_SOUL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MILK_FLOOD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_THE_HARVEST, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BLOOD_MOON, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MOLTEN_FLOOD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_JUST_A_ROCK, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FRAGRANCE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_LUCKY_FLAMINGO, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MINECART_RIDE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_DIRTY_DIRT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_COOKIE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CAKE_SLICE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SLICE_O_MELON, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOLDSHROOM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MILK_BUCKET, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SPIRIT_TREE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_EMERALD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ANVIL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FURNACE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FROSTBARK_TREE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_AURA_FRAGMENT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CONTINUUM_CLOCK, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_COMPASS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BOOKSHELF, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_DRAGON_HEAD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FLAMEWAVE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SKELLY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WITHER_SKELLY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FLAMBO, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ALEX, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BAD_BOY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FARLANDER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_AXIE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_DERP, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SPAGHETERS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_NOTCH, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MEGAFLUSH, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_POISON_PARTY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_STORM_STRIKE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SNAKE_ARMY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GETAWAY_PORTAL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_HOPPER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ULTIMATE_OINK, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_DARK_REVIVAL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_PRESSIE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FRIED_EGG, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CUPPA_JOE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOLDEN_APPLE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BUTTER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CHOCOLATE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_NETHERITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_PISTON, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WATER_BUCKET, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_TOP_HAT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ENCHANTING_TABLE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CHEST, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOLEM_TEARS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CYCLOPS_EYE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MOAI_TOTEM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOLD_GAUNTLET, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BONE_FISH, Models.GENERATED);
    }
}
