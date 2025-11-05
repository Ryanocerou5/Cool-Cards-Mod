package github.ryanocerou5.coolcards.item;

import github.ryanocerou5.coolcards.CoolCardsMod;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class InfoItem extends Item {
    private final String baseKey;
    private final CardClass classKey;
    public InfoItem(Settings settings, String baseKey, CardClass classKey) {
        super(settings);
        this.baseKey = baseKey;
        this.classKey = classKey;
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        if(Screen.hasShiftDown()) {
            tooltip.add(Text.translatable("tooltip." + CoolCardsMod.MOD_ID + "." + baseKey + ".cost")
                    .styled(style -> style.withColor(0xFC54FC)));
            if(classKey == CardClass.CREATURE)
            {
                tooltip.add(Text.translatable("tooltip." + CoolCardsMod.MOD_ID + "." + baseKey + ".stats")
                        .styled(style -> style.withColor(0xFC5454)));
            }
            tooltip.add(Text.translatable("tooltip." + CoolCardsMod.MOD_ID + "." + classKey.getKey())
                    .styled(style -> style.withColor(classKey.getColor())));
            tooltip.add(Text.translatable("tooltip." + CoolCardsMod.MOD_ID + "." + baseKey + ".hint")
                    .formatted(Formatting.GRAY));
        } else {
            tooltip.add(Text.translatable("tooltip." + CoolCardsMod.MOD_ID + ".hover").formatted(Formatting.GRAY));
        }
    }
}
