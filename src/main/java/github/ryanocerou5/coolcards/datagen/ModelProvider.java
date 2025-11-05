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
    }
}
