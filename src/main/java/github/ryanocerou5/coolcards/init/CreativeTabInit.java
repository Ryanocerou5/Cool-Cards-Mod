package github.ryanocerou5.coolcards.init;

import github.ryanocerou5.coolcards.CoolCardsMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CreativeTabInit {
    public static final ItemGroup COOL_CARDS_TAB = Registry.register(Registries.ITEM_GROUP,
            new Identifier(CoolCardsMod.MOD_ID, "card"),
            FabricItemGroup.builder().displayName(Text.translatable("itemGroup.card"))
                    .icon(() -> new ItemStack(ItemInit.CARD_STEVE)).entries((displayContext, entries) -> {
                        entries.add(ItemInit.CARD_STEVE);
                        entries.add(ItemInit.CARD_ZOMBIE);
                        entries.add(ItemInit.CARD_ENDERMAN);
                        entries.add(ItemInit.CARD_SLIME);
                        entries.add(ItemInit.CARD_BALD_MAN);
                        entries.add(ItemInit.CARD_GOOD_BOY);
                        entries.add(ItemInit.CARD_BASKETBALL_BOY);
                        entries.add(ItemInit.CARD_WHITE_EYES);
                        entries.add(ItemInit.CARD_GUARDIAN);
                        entries.add(ItemInit.CARD_FLEETING_SOUL);
                        entries.add(ItemInit.CARD_MILK_FLOOD);
                        entries.add(ItemInit.CARD_THE_HARVEST);
                        entries.add(ItemInit.CARD_BLOOD_MOON);
                        entries.add(ItemInit.CARD_MOLTEN_FLOOD);
                        entries.add(ItemInit.CARD_JUST_A_ROCK);
                        entries.add(ItemInit.CARD_FRAGRANCE);
                        entries.add(ItemInit.CARD_LUCKY_FLAMINGO);
                        entries.add(ItemInit.CARD_MINECART_RIDE);
                        entries.add(ItemInit.CARD_DIRTY_DIRT);
                        entries.add(ItemInit.CARD_COOKIE);
                        entries.add(ItemInit.CARD_CAKE_SLICE);
                        entries.add(ItemInit.CARD_SLICE_O_MELON);
                        entries.add(ItemInit.CARD_GOLDSHROOM);
                        entries.add(ItemInit.CARD_MILK_BUCKET);
                        entries.add(ItemInit.CARD_SPIRIT_TREE);
                        entries.add(ItemInit.CARD_EMERALD);
                        entries.add(ItemInit.CARD_ANVIL);
                        entries.add(ItemInit.CARD_FURNACE);
                        entries.add(ItemInit.CARD_FROSTBARK_TREE);
                        entries.add(ItemInit.CARD_AURA_FRAGMENT);
                        entries.add(ItemInit.CARD_CONTINUUM_CLOCK);
                        entries.add(ItemInit.CARD_COMPASS);
                        entries.add(ItemInit.CARD_BOOKSHELF);
                        entries.add(ItemInit.CARD_DRAGON_HEAD);
                        entries.add(ItemInit.CARD_FLAMEWAVE);
                        entries.add(ItemInit.CARD_SKELLY);
                        entries.add(ItemInit.CARD_WITHER_SKELLY);
                        entries.add(ItemInit.CARD_FLAMBO);
                        entries.add(ItemInit.CARD_ALEX);
                        entries.add(ItemInit.CARD_BAD_BOY);
                        entries.add(ItemInit.CARD_FARLANDER);
                        entries.add(ItemInit.CARD_AXIE);
                        entries.add(ItemInit.CARD_DERP);
                        entries.add(ItemInit.CARD_SPAGHETERS);
                        entries.add(ItemInit.CARD_NOTCH);
                        entries.add(ItemInit.CARD_MEGAFLUSH);
                        entries.add(ItemInit.CARD_POISON_PARTY);
                        entries.add(ItemInit.CARD_STORM_STRIKE);
                        entries.add(ItemInit.CARD_SNAKE_ARMY);
                        entries.add(ItemInit.CARD_GETAWAY_PORTAL);
                        entries.add(ItemInit.CARD_HOPPER);
                        entries.add(ItemInit.CARD_ULTIMATE_OINK);
                        entries.add(ItemInit.CARD_DARK_REVIVAL);
                        entries.add(ItemInit.CARD_PRESSIE);
                        entries.add(ItemInit.CARD_FRIED_EGG);
                        entries.add(ItemInit.CARD_CUPPA_JOE);
                        entries.add(ItemInit.CARD_GOLDEN_APPLE);
                        entries.add(ItemInit.CARD_BUTTER);
                        entries.add(ItemInit.CARD_CHOCOLATE);
                        entries.add(ItemInit.CARD_NETHERITE_INGOT);
                        entries.add(ItemInit.CARD_PISTON);
                        entries.add(ItemInit.CARD_WATER_BUCKET);
                        entries.add(ItemInit.CARD_TOP_HAT);
                        entries.add(ItemInit.CARD_ENCHANTING_TABLE);
                        entries.add(ItemInit.CARD_CHEST);
                        entries.add(ItemInit.CARD_GOLEM_TEARS);
                        entries.add(ItemInit.CARD_CYCLOPS_EYE);
                        entries.add(ItemInit.CARD_MOAI_TOTEM);
                        entries.add(ItemInit.CARD_GOLD_GAUNTLET);
                        entries.add(ItemInit.CARD_BONE_FISH);
                    }).build());

    public static void registerItemGroups()
    {
        CoolCardsMod.LOGGER.info("Registering Item Groups for " + CoolCardsMod.MOD_ID);
    }
}
