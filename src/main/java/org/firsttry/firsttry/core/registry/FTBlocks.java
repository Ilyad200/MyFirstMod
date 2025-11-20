package org.firsttry.firsttry.core.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.firsttry.firsttry.BlockBreaker;
import org.firsttry.firsttry.Firsttry;

import javax.tools.Tool;
import java.util.function.Supplier;

public class FTBlocks extends Block {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Firsttry.MODID);
    public static final RegistryObject<Block> FIRST_BLOCK = registerBlock(
            "first_block", () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
                    .strength(4.0f, 5.0f)
                    .lightLevel(state -> 7)
                    .instrument(NoteBlockInstrument.BIT)));

    public static final RegistryObject<Block> FIRST_ORE = registerBlock(
            "first_ore", () -> new DropExperienceBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .sound(SoundType.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0f, 2.0f)
                    .lightLevel(state -> 4), UniformInt.of(5, 7)));

//    public static final RegistryObject<Block> FIRST_BLOCK = BLOCKS.register(
//            "first_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE)));
//
//    public static final RegistryObject<Item> FIRST_BLOCK_ITEM = FTItems.ITEMS.register(
//            "first_block", () -> new BlockItem(FIRST_BLOCK.get(), new Item.Properties()));


    public FTBlocks(Block.Properties properties) {
        super(properties);
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier block)
    {
        RegistryObject<T> registryObject = BLOCKS.register(name, block);
        registerBlockItem(name, registryObject);
        return registryObject;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block)
    {
        FTItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
