package github.ryanocerou5.coolcards.init;

import github.ryanocerou5.coolcards.CoolCardsMod;
import github.ryanocerou5.coolcards.item.CardClass;
import github.ryanocerou5.coolcards.item.InfoItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItemInit {
    private static Item registerItem(String name, Item item)
    {
        return Registry.register(Registries.ITEM, new Identifier(CoolCardsMod.MOD_ID, name), item);
    }
    public static void registerModItems()
    {
        CoolCardsMod.LOGGER.info("Registering Mod Items for " + CoolCardsMod.MOD_ID);
    }

    public static final Item CARD_STEVE = registerItem("steve", new InfoItem(new FabricItemSettings(), "steve", CardClass.CREATURE));
    public static final Item CARD_ZOMBIE = registerItem("zombie", new InfoItem(new FabricItemSettings(), "zombie", CardClass.CREATURE));
    public static final Item CARD_ENDERMAN = registerItem("enderman", new InfoItem(new FabricItemSettings(), "enderman", CardClass.CREATURE));
    public static final Item CARD_SLIME = registerItem("slime", new InfoItem(new FabricItemSettings(), "slime", CardClass.CREATURE));
    public static final Item CARD_BALD_MAN = registerItem("bald_man", new InfoItem(new FabricItemSettings(), "bald_man", CardClass.CREATURE));
    public static final Item CARD_GOOD_BOY = registerItem("good_boy", new InfoItem(new FabricItemSettings(), "good_boy", CardClass.CREATURE));
    public static final Item CARD_BASKETBALL_BOY = registerItem("basketball_boy", new InfoItem(new FabricItemSettings(), "basketball_boy", CardClass.CREATURE));
    public static final Item CARD_WHITE_EYES = registerItem("white_eyes", new InfoItem(new FabricItemSettings(), "white_eyes", CardClass.CREATURE));
    public static final Item CARD_GUARDIAN = registerItem("guardian", new InfoItem(new FabricItemSettings(), "guardian", CardClass.CREATURE));
    public static final Item CARD_FLEETING_SOUL = registerItem("fleeting_soul", new InfoItem(new FabricItemSettings(), "fleeting_soul", CardClass.CREATURE));
    public static final Item CARD_MILK_FLOOD = registerItem("milk_flood", new InfoItem(new FabricItemSettings(), "milk_flood", CardClass.EVENT));
    public static final Item CARD_THE_HARVEST = registerItem("the_harvest", new InfoItem(new FabricItemSettings(), "the_harvest", CardClass.EVENT));
    public static final Item CARD_BLOOD_MOON = registerItem("blood_moon", new InfoItem(new FabricItemSettings(), "blood_moon", CardClass.EVENT));
    public static final Item CARD_MOLTEN_FLOOD = registerItem("molten_flood", new InfoItem(new FabricItemSettings(), "molten_flood", CardClass.EVENT));
    public static final Item CARD_JUST_A_ROCK = registerItem("just_a_rock", new InfoItem(new FabricItemSettings(), "just_a_rock", CardClass.EVENT));
    public static final Item CARD_FRAGRANCE = registerItem("fragrance", new InfoItem(new FabricItemSettings(), "fragrance", CardClass.EVENT));
    public static final Item CARD_LUCKY_FLAMINGO = registerItem("lucky_flamingo", new InfoItem(new FabricItemSettings(), "lucky_flamingo", CardClass.EVENT));
    public static final Item CARD_MINECART_RIDE = registerItem("minecart_ride", new InfoItem(new FabricItemSettings(), "minecart_ride", CardClass.EVENT));
    public static final Item CARD_DIRTY_DIRT = registerItem("dirty_dirt", new InfoItem(new FabricItemSettings(), "dirty_dirt", CardClass.EVENT));
    public static final Item CARD_COOKIE = registerItem("cookie", new InfoItem(new FabricItemSettings(), "cookie", CardClass.FOOD));
    public static final Item CARD_CAKE_SLICE = registerItem("cake_slice", new InfoItem(new FabricItemSettings(), "cake_slice", CardClass.FOOD));
    public static final Item CARD_SLICE_O_MELON = registerItem("slice_o_melon", new InfoItem(new FabricItemSettings(), "slice_o_melon", CardClass.FOOD));
    public static final Item CARD_GOLDSHROOM = registerItem("goldshroom", new InfoItem(new FabricItemSettings(), "goldshroom", CardClass.FOOD));
    public static final Item CARD_MILK_BUCKET = registerItem("milk_bucket", new InfoItem(new FabricItemSettings(), "milk_bucket", CardClass.FOOD));
    public static final Item CARD_SPIRIT_TREE = registerItem("spirit_tree", new InfoItem(new FabricItemSettings(), "spirit_tree", CardClass.ITEM));
    public static final Item CARD_EMERALD = registerItem("emerald", new InfoItem(new FabricItemSettings(), "emerald", CardClass.ITEM));
    public static final Item CARD_ANVIL = registerItem("anvil", new InfoItem(new FabricItemSettings(), "anvil", CardClass.ITEM));
    public static final Item CARD_FURNACE = registerItem("furnace", new InfoItem(new FabricItemSettings(), "furnace", CardClass.ITEM));
    public static final Item CARD_FROSTBARK_TREE = registerItem("frostbark_tree", new InfoItem(new FabricItemSettings(), "frostbark_tree", CardClass.ITEM));
    public static final Item CARD_AURA_FRAGMENT = registerItem("aura_fragment", new InfoItem(new FabricItemSettings(), "aura_fragment", CardClass.ITEM));
    public static final Item CARD_CONTINUUM_CLOCK = registerItem("continuum_clock", new InfoItem(new FabricItemSettings(), "continuum_clock", CardClass.ITEM));
    public static final Item CARD_COMPASS = registerItem("compass", new InfoItem(new FabricItemSettings(), "compass", CardClass.ITEM));
    public static final Item CARD_BOOKSHELF = registerItem("bookshelf", new InfoItem(new FabricItemSettings(), "bookshelf", CardClass.ITEM));
    public static final Item CARD_DRAGON_HEAD = registerItem("dragon_head", new InfoItem(new FabricItemSettings(), "dragon_head", CardClass.ITEM));
    public static final Item CARD_FLAMEWAVE = registerItem("flamewave", new InfoItem(new FabricItemSettings(), "flamewave", CardClass.ITEM));
    public static final Item CARD_SKELLY = registerItem("skelly", new InfoItem(new FabricItemSettings(), "skelly", CardClass.CREATURE));
    public static final Item CARD_WITHER_SKELLY = registerItem("wither_skelly", new InfoItem(new FabricItemSettings(), "wither_skelly", CardClass.CREATURE));
    public static final Item CARD_FLAMBO = registerItem("flambo", new InfoItem(new FabricItemSettings(), "flambo", CardClass.CREATURE));
    public static final Item CARD_ALEX = registerItem("alex", new InfoItem(new FabricItemSettings(), "alex", CardClass.CREATURE));
    public static final Item CARD_BAD_BOY = registerItem("bad_boy", new InfoItem(new FabricItemSettings(), "bad_boy", CardClass.CREATURE));
    public static final Item CARD_FARLANDER = registerItem("farlander", new InfoItem(new FabricItemSettings(), "farlander", CardClass.CREATURE));
    public static final Item CARD_AXIE = registerItem("axie", new InfoItem(new FabricItemSettings(), "axie", CardClass.CREATURE));
    public static final Item CARD_DERP = registerItem("derp", new InfoItem(new FabricItemSettings(), "derp", CardClass.CREATURE));
    public static final Item CARD_SPAGHETERS = registerItem("spagheters", new InfoItem(new FabricItemSettings(), "spagheters", CardClass.CREATURE));
    public static final Item CARD_NOTCH = registerItem("notch", new InfoItem(new FabricItemSettings(), "notch", CardClass.CREATURE));
    public static final Item CARD_MEGAFLUSH = registerItem("megaflush", new InfoItem(new FabricItemSettings(), "megaflush", CardClass.EVENT));
    public static final Item CARD_POISON_PARTY = registerItem("poison_party", new InfoItem(new FabricItemSettings(), "poison_party", CardClass.EVENT));
    public static final Item CARD_STORM_STRIKE = registerItem("storm_strike", new InfoItem(new FabricItemSettings(), "storm_strike", CardClass.EVENT));
    public static final Item CARD_SNAKE_ARMY = registerItem("snake_army", new InfoItem(new FabricItemSettings(), "snake_army", CardClass.EVENT));
    public static final Item CARD_GETAWAY_PORTAL = registerItem("getaway_portal", new InfoItem(new FabricItemSettings(), "getaway_portal", CardClass.EVENT));
    public static final Item CARD_HOPPER = registerItem("hopper", new InfoItem(new FabricItemSettings(), "hopper", CardClass.EVENT));
    public static final Item CARD_ULTIMATE_OINK = registerItem("ultimate_oink", new InfoItem(new FabricItemSettings(), "ultimate_oink", CardClass.EVENT));
    public static final Item CARD_DARK_REVIVAL = registerItem("dark_revival", new InfoItem(new FabricItemSettings(), "dark_revival", CardClass.EVENT));
    public static final Item CARD_PRESSIE = registerItem("pressie", new InfoItem(new FabricItemSettings(), "pressie", CardClass.EVENT));
    public static final Item CARD_FRIED_EGG = registerItem("fried_egg", new InfoItem(new FabricItemSettings(), "fried_egg", CardClass.FOOD));
    public static final Item CARD_CUPPA_JOE = registerItem("cuppa_joe", new InfoItem(new FabricItemSettings(), "cuppa_joe", CardClass.FOOD));
    public static final Item CARD_GOLDEN_APPLE = registerItem("golden_apple", new InfoItem(new FabricItemSettings(), "golden_apple", CardClass.FOOD));
    public static final Item CARD_BUTTER = registerItem("butter", new InfoItem(new FabricItemSettings(), "butter", CardClass.FOOD));
    public static final Item CARD_CHOCOLATE = registerItem("chocolate", new InfoItem(new FabricItemSettings(), "chocolate", CardClass.FOOD));
    public static final Item CARD_NETHERITE_INGOT = registerItem("netherite_ingot", new InfoItem(new FabricItemSettings(), "netherite_ingot", CardClass.ITEM));
    public static final Item CARD_PISTON = registerItem("piston", new InfoItem(new FabricItemSettings(), "piston", CardClass.ITEM));
    public static final Item CARD_WATER_BUCKET = registerItem("water_bucket", new InfoItem(new FabricItemSettings(), "water_bucket", CardClass.ITEM));
    public static final Item CARD_TOP_HAT = registerItem("top_hat", new InfoItem(new FabricItemSettings(), "top_hat", CardClass.ITEM));
    public static final Item CARD_ENCHANTING_TABLE = registerItem("enchanting_table", new InfoItem(new FabricItemSettings(), "enchanting_table", CardClass.ITEM));
    public static final Item CARD_CHEST = registerItem("chest", new InfoItem(new FabricItemSettings(), "chest", CardClass.ITEM));
    public static final Item CARD_GOLEM_TEARS = registerItem("golem_tears", new InfoItem(new FabricItemSettings(), "golem_tears", CardClass.ITEM));
    public static final Item CARD_CYCLOPS_EYE = registerItem("cyclops_eye", new InfoItem(new FabricItemSettings(), "cyclops_eye", CardClass.ITEM));
    public static final Item CARD_MOAI_TOTEM = registerItem("moai_totem", new InfoItem(new FabricItemSettings(), "moai_totem", CardClass.ITEM));
    public static final Item CARD_GOLD_GAUNTLET = registerItem("gold_gauntlet", new InfoItem(new FabricItemSettings(), "gold_gauntlet", CardClass.ITEM));
    public static final Item CARD_BONE_FISH = registerItem("bone_fish", new InfoItem(new FabricItemSettings(), "bone_fish", CardClass.ITEM));
}
