package org.firsttry.firsttry;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.logging.LogUtils;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
//import org.firsttry.firsttry.core.SkillScreens.MainScreen;
import org.firsttry.firsttry.core.registry.FTBlocks;
import org.firsttry.firsttry.core.registry.FTCreativeTabs;
import org.firsttry.firsttry.core.registry.FTItems;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.world.entity.player.Player;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Firsttry.MODID)
public class Firsttry {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "firsttry";
    // Directly reference a slf4j logger
    ////private static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "firsttry" namespace
    ////public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "firsttry" namespace
    ////public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "firsttry" namespace
    ////public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a new Block with the id "firsttry:example_block", combining the namespace and path
    ////public static final RegistryObject<Block> EXAMPLE_BLOCK = BLOCKS.register("example_block", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)));
    // Creates a new BlockItem with the id "firsttry:example_block", combining the namespace and path
    ////public static final RegistryObject<Item> EXAMPLE_BLOCK_ITEM = ITEMS.register("example_block", () -> new BlockItem(EXAMPLE_BLOCK.get(), new Item.Properties()));

    // Creates a new food item with the id "firsttry:example_id", nutrition 1 and saturation 2
    ////public static final RegistryObject<Item> EXAMPLE_ITEM = ITEMS.register("example_item", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().alwaysEat().nutrition(1).saturationMod(2f).build())));

    // Creates a creative tab with the id "firsttry:example_tab" for the example item, that is placed after the combat tab
    ////public static final RegistryObject<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder().withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> EXAMPLE_ITEM.get().getDefaultInstance()).displayItems((parameters, output) -> {
    ////    output.accept(EXAMPLE_ITEM.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
    ////}).build());

//    private int woodCuttingLevel = 0;
//    private int stoneMiningLevel = 0;
//
//    @SubscribeEvent
//    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
//        Player player = event.getEntity();
//        //BlockPos pos = event.getPos();
//        //var block = player.level.getBlockState(pos).getBlock();
//        //player.getAttribute();
//        // Получение навыков
//        //PlayerSkills skills = getPlayerSkills(player);
//
////        if (block == Blocks.OAK_LOG || block == Blocks.BIRCH_LOG || block == Blocks.SPRUCE_LOG) {
////            int level = skills.getWoodCuttingLevel();
////            // Увеличение скорости в зависимости от уровня
////            event.setNewSpeed(event.getOriginalSpeed() * (1 + 0.1 * level));
////        } else if (block == Blocks.STONE || block == Blocks.COBBLESTONE) {
////            int level = skills.getStoneMiningLevel();
////            event.setNewSpeed(event.getOriginalSpeed() * (1 + 0.1 * level));
////        }
//    }

    public Firsttry() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        ////BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ////ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        ////CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
        FTItems.register(modEventBus);
        FTBlocks.register(modEventBus);
        FTCreativeTabs.register(modEventBus);

        // Register the item to a creative tab
//        modEventBus.addListener(this::addCreative);
//        modEventBus.addListener(this::clientSetup);


        MinecraftForge.EVENT_BUS.register(this);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ////ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        ////LOGGER.info("HELLO FROM COMMON SETUP");
        ////LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        ////if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        ////LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        ////Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));

        ////MinecraftForge.EVENT_BUS.register(BlockBreaker.class);
    }

//    private void clientSetup(final FMLClientSetupEvent event) {
//        MinecraftForge.EVENT_BUS.register(this);
//    }

    // Add the example block item to the building blocks tab
//    private void addCreative(BuildCreativeModeTabContentsEvent event) {
//        if (event.getTabKey() == CreativeModeTabs.FIRST_TAB)
//            event.accept(FTItems.FIRST_ITEM.get());
//    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        ////LOGGER.info("HELLO from server starting");
    }

    public static final KeyMapping OPEN_BLOCK_LIST = new KeyMapping(
            "key.blocklist.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_I,
            "key.categories.misc"
    );

    public static final KeyMapping OPEN_SKILL_LIST = new KeyMapping(
            "key.newskills.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            "key.categories.misc"
    );

    @SubscribeEvent
    public void registerKeybinds(RegisterKeyMappingsEvent event) {
        event.register(OPEN_BLOCK_LIST);
        event.register(OPEN_SKILL_LIST);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && OPEN_BLOCK_LIST.consumeClick()) {
            Minecraft.getInstance().setScreen(new BlockListScreen());
        }
        if (event.phase == TickEvent.Phase.END && OPEN_SKILL_LIST.consumeClick()) {
            Minecraft.getInstance().setScreen(new NewSkillsScreen());
        }
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Some client setup code
            ////LOGGER.info("HELLO FROM CLIENT SETUP");
            ////LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}
