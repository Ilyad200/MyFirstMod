package org.firsttry.firsttry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.AbstractScrollWidget;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;
import org.firsttry.firsttry.BlockBreaker;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BlockListScreen extends Screen {
    private ScrollPanel scrollPanel;
    private float currentScroll = 0;
    private float currentHeight = 0;

    public BlockListScreen() {
        super(Component.literal("Список навыков"));
    }

    @Override
    protected void init() {
        super.init();

        this.scrollPanel = new ScrollPanel(
                this.minecraft,
                this.width - 60,  // ширина панели
                this.height - 80, // высота панели
                40,              // позиция X
                30               // позиция Y
        );

        this.addRenderableWidget(this.scrollPanel);

        // Кнопка закрытия
        this.addRenderableWidget(Button.builder(
                Component.literal("Закрыть"),
                button -> this.onClose()
            )
            .bounds(
                    this.width / 2 - 50,
                    this.height - 30,
                    100,
                    20
            )
            .build()
        );
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
    }

    // Вложенный класс ScrollPanel
    private class ScrollPanel extends AbstractScrollWidget {
        private final int slotHeight = 20;

        public ScrollPanel(Minecraft mc, int width, int height, int x, int y) {
            super(x, y, width, height, Component.empty());

            currentHeight = this.height;
        }

        // 1. Обязательные методы AbstractScrollWidget
        @Override
        protected int getInnerHeight() {
            return  0/* this.visibleBlocks.size() * this.slotHeight */;
        }

        @Override
        protected double scrollRate() {
            return slotHeight;
        }

        // 2. Методы рендеринга
        @Override
        protected void renderBackground(GuiGraphics guiGraphics) {
            guiGraphics.fill(this.getX(), this.getY(),
                    this.getX() + this.width,
                    this.getY() + this.height,
                    0x80000000);
        }

        @Override
        protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {

            RenderSkill(guiGraphics);
        }

        public void RenderSkill(GuiGraphics guiGraphics){
            for (int i = 0; i < Arrays.stream(SkillsData.SkillsList).count(); i++)
            {
                guiGraphics.pose().pushPose();
                guiGraphics.pose().translate(this.getX() + 5, this.getY() + 5 + 37 * i, 0);
                guiGraphics.pose().scale(2,2,1);
                guiGraphics.renderItem(
                        SkillsData.SkillsList[i].GetIcon(),
                        0,
                        0);
                guiGraphics.pose().popPose();
                float t = (float) (this.width - (5 + 32 + 5 + 5 + font.width("100.00%") + 5)) / SkillsData.SkillsList[i].GetReqExp() * SkillsData.SkillsList[i].GetExp();
                int endx = (int)(this.getX() + 5 + 32 + 5 + t);

                guiGraphics.drawString(
                        font,
                        SkillsData.SkillsList[i].GetName() + " " + SkillsData.SkillsList[i].GetLvl() + "ур.",
                        this.getX() + 5 + 32 + 5,
                        this.getY() + 5 + 3 + 37 * i,
                        0xFFFFFF);

                guiGraphics.drawString(font, String.valueOf(endx), 5, 5, 0xFFFFFF);
                guiGraphics.fill(
                        this.getX() + 5 + 32 + 5, // start x
                        this.getY() + 5 + 3 + font.lineHeight + 4 + 37 * i, // start y
                        this.getX() + 5 + 32 + 5 + this.width - (5 + 32 + 5 + 5 + font.width("100.00%") + 5), // end x
                        this.getY() + 5 + 3 + font.lineHeight + 5 + 4 + 37 * i, // end y
                        0xFF888888);
                guiGraphics.fill(
                        this.getX() + 5 + 32 + 5, // start x
                        this.getY() + 5 + 3 + font.lineHeight + 4 + 37 * i, // start y
                        endx, // end x
                        this.getY() + 5 + 3 + font.lineHeight + 5 + 4 + 37 * i, // end y
                        0xFF00FF00);

                guiGraphics.drawString(
                        font,
                        SkillsData.SkillsList[i].GetExp() + "",
                        this.getX() + 5 + 32 + 5,
                        this.getY() + 5 + 3 + font.lineHeight + 5 + 4 + 5 + 37 * i,
                        0xFFFFFF);
                guiGraphics.drawString(
                        font,
                        "/" + SkillsData.SkillsList[i].GetReqExp(),
                        this.getX() + 5 + 32 + 5 + font.width(String.valueOf(SkillsData.SkillsList[i].GetExp())),
                        this.getY() + 5 + 3 + font.lineHeight + 5 + 4 + 5 + 37 * i,
                        0xFFFFFF);

                float progress = (float) SkillsData.SkillsList[i].GetExp() / SkillsData.SkillsList[i].GetReqExp() * 100;
                String str = String.valueOf(progress);
                guiGraphics.drawString(
                        font,
                        String.format("%.2f", progress) + "%",
                        this.getX() + this.width - font.width("100.00%") - 5,
                        this.getY() + 5 + 2 + font.lineHeight + 5 + 37 * i,
                        0xFFFFFF);
            }
        }
        // 3. Обработка прокрутки
        @Override
        public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
            // Ограничиваем прокрутку
            double newScroll = Math.max(0, Math.min(scrollAmount() - Math.signum(delta) * scrollRate(), getInnerHeight() - height));
            this.setScrollAmount(newScroll);

            currentScroll = (float) this.scrollAmount();
            return true;
        }

        // 4. Narration (обязательно для 1.19.4+)
        @Override
        public void updateWidgetNarration(NarrationElementOutput output) {
            output.add(NarratedElementType.TITLE, Component.translatable("narration.block_list"));
        }
    }
}