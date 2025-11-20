package org.firsttry.firsttry;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.Objects;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BlockBreaker {
    //public static SkillsController skillsController = new SkillsController();
    private static float multiple = 1.0f;

    private static String blockName = "";
    private static String toolName = "";
    private static String Tag = "";

    private static int test = -1;

    private static ItemStack effectTool = null;

    private static final ItemStack[] list = new ItemStack[]
    {
        new ItemStack(Items.DIAMOND_PICKAXE),
        new ItemStack(Items.DIAMOND_AXE),
        new ItemStack(Items.DIAMOND_SHOVEL),
        new ItemStack(Items.DIAMOND_HOE)
    };


    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {

        BlockState brokenBlock = event.getState();
        blockName = brokenBlock.getBlock().getName().getString();

        int i = 0;
        float max = 0;
        try{
            effectTool = list[i];
            toolName = effectTool.getHoverName().getString();
        }catch (Exception e)
        {
            toolName = e.getMessage();
        }
        for (int j = 0; j < 4; j++)
        {
            if (list[j].getDestroySpeed(brokenBlock) > max)
            {
                max = list[j].getDestroySpeed(brokenBlock);
                i = j;
            }
        }
        effectTool = list[i];
        toolName = effectTool.getHoverName().getString();

        for (int s = 0; s < 4; s++)
        {
            if (Objects.equals(effectTool, list[s]))
            {
                multiple = SkillsData.SkillsList[s].GetSpeed();
            }
        }
        event.setNewSpeed(event.getOriginalSpeed() * multiple);
    }

    @SubscribeEvent
    public static void onBreakBlock(BlockEvent.BreakEvent event) {
        //Увеличение опыта навыка
        for (int s = 0; s < 4; s++)
        {
            if (Objects.equals(effectTool, list[s]))
            {
                SkillsData.SkillsList[s].IncreaseExp();
                test = s;
            }
        }

        //Выпадение дополнительного блока
        Level level = (Level) event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = event.getState();
        Block block = state.getBlock();
        ItemStack item = block.getCloneItemStack(level, pos, state);
        Block.popResource(level, pos, item);
        Player player = event.getPlayer();

        var Tags = state.getTags().toArray();

        Tag = "§6Теги блока §f" + block.getName().getString() + "(" + Tags.length + ")" + "§6: ";

        //player.sendSystemMessage(Component.literal("§6Сломан блок: §f" + block.getName().getString()));


//        for (var tag : Tags) {
//            player.sendSystemMessage(Component.literal("§a" + (tag)));
//        }
    }

    //Отрисовка тестовых данных
    @SubscribeEvent
    public static void onRenderHUD(RenderGuiEvent.Post event)
    {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) return;

        String text = "Вы сломали: " + blockName;

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int screenHeight = event.getWindow().getGuiScaledHeight();

        // Рендерим текст в центре экрана
        guiGraphics.drawString(
                mc.font,
                Component.literal(text),
                10,
                screenHeight / 2 - 20 /* mc.font.lineHeight */,
                0xFFFFFF
        );

        text = "Эффективный инструмент: " + toolName;
        guiGraphics.drawString(
                mc.font,
                Component.literal(text),
                10,
                screenHeight / 2 - 20 + mc.font.lineHeight + 2,
                0xFFFFFF
        );

        text = "list length: " + list.length;
        guiGraphics.drawString(
                mc.font,
                Component.literal(text),
                10,
                screenHeight / 2 - 20 + (mc.font.lineHeight + 2) * 2,
                0xFFFFFF
        );
        text = multiple + "";
        guiGraphics.drawString(
                mc.font,
                Component.literal(text),
                10,
                screenHeight / 2 - 20 + (mc.font.lineHeight + 2) * 3,
                0xFFFFFF
        );
        text = test + "";
        guiGraphics.drawString(
                mc.font,
                Component.literal(text),
                10,
                screenHeight / 2 - 20 + (mc.font.lineHeight + 2) * 4,
                0xFFFFFF
        );
        //text = Tag;
        guiGraphics.drawString(
                mc.font,
                Component.literal(Tag.toString()),
                10,
                screenHeight / 2 - 20 + (mc.font.lineHeight + 2) * 5,
                0xFFFFFF
        );
    }
}