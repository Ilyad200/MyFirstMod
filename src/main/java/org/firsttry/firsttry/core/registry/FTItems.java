package org.firsttry.firsttry.core.registry;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import org.firsttry.firsttry.Firsttry;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.block.Block;

public class FTItems extends Item {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Firsttry.MODID);
    public static final RegistryObject<Item> FIRST_ITEM = ITEMS.register(
            "first_item", () -> new Item(new Item.Properties()));


    public FTItems(Properties properties) {
        super(properties);
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
