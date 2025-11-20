package org.firsttry.firsttry.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.firsttry.firsttry.Firsttry;

public class FTCreativeTabs extends Block {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Firsttry.MODID);
    public static final RegistryObject<CreativeModeTab> FIRST_TAB = CREATIVE_MODE_TAB.register("first_tab", () -> CreativeModeTab
            .builder()
            .icon(() -> FTItems.FIRST_ITEM.get().getDefaultInstance())
            .title(Component.translatable("creative_tab.firsttry.first_tab"))
            .displayItems((parameters, output) -> {
                //output.accept(FTItems.FIRST_ITEM.get());
                //output.accept(FTBlocks.FIRST_BLOCK.get());

                //тоже самое, ток через цикл
                FTItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
            })
            .build());

    public FTCreativeTabs(Properties properties) {
        super(properties);
    }

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TAB.register(bus);
    }
}
