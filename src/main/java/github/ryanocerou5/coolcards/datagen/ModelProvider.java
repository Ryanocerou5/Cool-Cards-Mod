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
        itemModelGenerator.register(ItemInit.CARD_MAZMOUS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_TUSKED_BRUTE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_IRON_GOLEM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_JEBEDIAH, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CREEPER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MOJACK_HORSEBOY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BAARNEY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_RAINBOW_DERP, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MAN, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_LITTLE_BUDDY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MULTI_REPEATER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BEDROCK_BARRIER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BAD_DREAM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SNOOZEVILLE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CONVEYOR_SHUFFLE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SLASHING_SCYTHE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CLASSIC_BOMB, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_POTION_SPOUT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_JELLYFISH_SWARM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SUSSY_SHROOM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CONE_OF_KINGS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BUILDERS_TEA, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_THE_SUBSTANCE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WORMY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_HOPEFUL_BEACON, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BREWING_STAND, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_LITERALLY_GRASS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FRIENDLY_GEM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_REDSTONE_CLUSTER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WORKBENCH, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_COSY_BED, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOD_ROD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ENDERITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_OPALINE_SHELL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_NETHER_FURNACE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BWENSON, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_MOOBLOOM, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CLUCKLES, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BLOBBY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BLUEBERRY_IMP, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_TODD, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_STANLEY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FROSTFLAME, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_HARMONIUS_LU, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SUN_KNIGHT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_EXTENDO_SNATCHER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_AETHER_PORTAL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SQUID_GAZE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BOWNLING_BALL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SINKING_FEELING, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SPECIAL_DELIVERY, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_THIEVING_STAFF, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_OVERSEER_EYE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WAND_OF_WACK, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BANANA, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_BLAZE_CAKE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_WHITE_PUMPKIN, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CRUMBS, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_JUST_THE_BOWL, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_CLOUD_GOGGLES, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_PEAK_OF_ETNA, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_GOLDEN_GLOBE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_HYPNO_SILO, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FIBIFIER, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_THE_MARKET, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_ALMIGHTY_STICK, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_FRESH_FLESH, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_STINKY_BOOT, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_A_PRETTY_BIG_HOLE, Models.GENERATED);
        itemModelGenerator.register(ItemInit.CARD_SENTIENT_BOOGER, Models.GENERATED);
    }
}
