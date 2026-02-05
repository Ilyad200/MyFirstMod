package org.firsttry.firsttry.core.buttons;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import org.firsttry.firsttry.SkillsData;

public class CurvedButton extends AbstractButton {
    private final int skillId;
    private final String skillName;
    private final Runnable onPress;
    private final int segmentCount;
    private final int segmentIndex;


    int centerX;
    int centerY;
    int outerRadius;
    int innerRadius;

    public CurvedButton(int centerX, int centerY, int outerRadius, int innerRadius,
                        int segmentCount, int segmentIndex,
                        int skillId, String skillName, Runnable onPress) {
        // Вычисляем примерные координаты и размеры для базового класса
        super(calculateX(centerX, outerRadius, segmentCount, segmentIndex),
                calculateY(centerY, outerRadius, segmentCount, segmentIndex),
//                calculateWidth(outerRadius, segmentCount),
//                calculateHeight(outerRadius, innerRadius),
                0, 0,
                Component.literal(skillName));

        this.centerX = centerX;
        this.centerY = centerY;
        this.outerRadius = outerRadius;
        this.innerRadius = innerRadius;
        this.skillId = skillId;
        this.skillName = skillName;
        this.onPress = onPress;
        this.segmentCount = segmentCount;
        this.segmentIndex = segmentIndex;
    }

    private static int calculateX(int centerX, int radius, int segments, int index) {
        double angle = 2 * Math.PI * index / segments;
        return centerX + (int)(radius * 0.7 * Math.cos(angle)) - 40;
    }

    private static int calculateY(int centerY, int radius, int segments, int index) {
        double angle = 2 * Math.PI * index / segments;
        return centerY + (int)(radius * 0.7 * Math.sin(angle)) - 15;
    }

    private static int calculateWidth(int radius, int segments) {
        return 80; // Фиксированная ширина для текста
    }

    private static int calculateHeight(int outerRadius, int innerRadius) {
        return outerRadius - innerRadius;
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        this.isHovered = isMouseOver(mouseX, mouseY);

        double progress = (double) SkillsData.SkillsList[skillId].GetExp() / SkillsData.SkillsList[skillId].GetReqExp();

        // Отрисовываем изогнутый сегмент
        renderCurvedSegment(guiGraphics, progress);

        // Текст в центре сегмента
        renderText(guiGraphics, SkillsData.SkillsList[skillId].GetLvl());
    }

    private void renderCurvedSegment(GuiGraphics guiGraphics, double progress) {
        double startAngle = 2 * Math.PI * segmentIndex / segmentCount;
        double endAngle = 2 * Math.PI * (segmentIndex + 1) / segmentCount;
        double progressAngle = startAngle + (endAngle - startAngle) * progress;

        int color = getSegmentColor();
        int progressColor = getProgressColor();

        // Рисуем основной сегмент
        drawCurvedSegment(guiGraphics,
                startAngle, endAngle, color);
        drawSegmentProgress(guiGraphics,
                startAngle, endAngle, progress);
        // Рисуем прогресс поверх основного сегмента
//        drawCurvedSegment(guiGraphics, centerX, centerY, outerRadius, innerRadius,
//                startAngle, progressAngle, progressColor);

        // Границы сегмента
//        drawSegmentBorders(guiGraphics,
//                startAngle, endAngle);
    }

    private void drawCurvedSegment(GuiGraphics guiGraphics,
                                   double startAngle, double endAngle, int color) {
        int steps = 50; // Количество шагов для гладкости

        for (int i = 0; i < steps; i++) {
            double angle1 = startAngle + (endAngle - startAngle) * i / steps;
            double angle2 = startAngle + (endAngle - startAngle) * (i + 1) / steps;

            // Внешняя дуга
            int x1o = centerX + (int)(outerRadius * Math.cos(angle1));
            int y1o = centerY + (int)(outerRadius * Math.sin(angle1));
            int x2o = centerX + (int)(outerRadius * Math.cos(angle2));
            int y2o = centerY + (int)(outerRadius * Math.sin(angle2));

            // Внутренняя дуга
            int x1i = centerX + (int)(innerRadius * Math.cos(angle1));
            int y1i = centerY + (int)(innerRadius * Math.sin(angle1));
            int x2i = centerX + (int)(innerRadius * Math.cos(angle2));
            int y2i = centerY + (int)(innerRadius * Math.sin(angle2));

            // Заполняем трапецию между дугами
            fillQuad(guiGraphics, x1o, y1o, x2o, y2o, x2i, y2i, x1i, y1i, color);
        }
    }

    private void fillQuad(GuiGraphics guiGraphics, int x1, int y1, int x2, int y2,
                          int x3, int y3, int x4, int y4, int color) {
        // Простая реализация заливки четырехугольника
        // В реальном коде нужно использовать триангуляцию
        guiGraphics.fill(x1, y1, x2, y2, color);
        guiGraphics.fill(x2, y2, x3, y3, color);
        guiGraphics.fill(x3, y3, x4, y4, color);
        guiGraphics.fill(x4, y4, x1, y1, color);
    }



    private void testFillQuad(GuiGraphics guiGraphics, int x1, int y1, int x2, int y2,
                              int x3, int y3, int x4, int y4, int color) {
        // Простая реализация заливки четырехугольника
        // В реальном коде нужно использовать триангуляцию

//        guiGraphics.fill(x1, y1, x2, y2, color);
//        guiGraphics.fill(x2, y2, x3, y3, color);
//        guiGraphics.fill(x3, y3, x4, y4, color);
//        guiGraphics.fill(x4, y4, x1, y1, color);
//        guiGraphics.fill(x2, y2, x4, y4, color);
    }

    private void drawSegmentProgress(GuiGraphics guiGraphics,
                                    double startAngle, double endAngle, double progress) {
        //int steps = 5; // Количество шагов для гладкости

//        for (int i = 0; i < steps; i++) {
//            double angle1 = startAngle + (endAngle - startAngle) * i / steps;
//            double angle2 = startAngle + (endAngle - startAngle) * (i + 1) / steps;
//
//            // Внешняя дуга
//            int x1o = (int)(centerX + (int)((outerRadius * 1.15) * Math.cos(angle1)));
//            int y1o = (int)(centerY + (int)((outerRadius * 1.15) * Math.sin(angle1)));
//            int x2o = (int)(centerX + (int)((outerRadius * 1.15) * Math.cos(angle2)));
//            int y2o = (int)(centerY + (int)((outerRadius * 1.15) * Math.sin(angle2)));
//
//            // Внутренняя дуга
//            int x1i = (int)(centerX + (int)((outerRadius * 1.05) * Math.cos(angle1)));
//            int y1i = (int)(centerY + (int)((outerRadius * 1.05) * Math.sin(angle1)));
//            int x2i = (int)(centerX + (int)((outerRadius * 1.05) * Math.cos(angle2)));
//            int y2i = (int)(centerY + (int)((outerRadius * 1.05) * Math.sin(angle2)));
//
//            // Заполняем трапецию между дугами
//            //fillQuad(guiGraphics, x1o, y1o, x2o, y2o, x2i, y2i, x1i, y1i, 0x8090EE90);
//            testFillQuad(guiGraphics, x1o, y1o, x2o, y2o, x2i, y2i, x1i, y1i, 0x8090EE90);
//        }
        int steps = 200;

        for (int i = 0; i <= steps * progress; i++) {
            double angle = startAngle + (endAngle - startAngle) * i / steps;

            // Внешняя точка
            int xOuter = centerX + (int)((innerRadius) * Math.cos(angle));
            int yOuter = centerY + (int)((innerRadius) * Math.sin(angle));
            //guiGraphics.fill(xOuter, yOuter, xOuter + 1, yOuter + 1, 0x8090EE90);

            // Внутренняя точка
            int xInner = centerX + (int)((innerRadius * 1.05) * Math.cos(angle));
            int yInner = centerY + (int)((innerRadius * 1.05) * Math.sin(angle));
            //guiGraphics.fill(xInner, yInner, xInner + 1, yInner + 1, 0x8090EE90);

            if (xOuter == xInner && progress != 0) xOuter += 1;
            if (yOuter == yInner && progress != 0) yOuter += 1;
            guiGraphics.fill(xOuter, yOuter, xInner, yInner, 0xFF00FF00);
        }
    }

    private void drawArc(GuiGraphics guiGraphics, int centerX, int centerY, int radius,
                         double startAngle, double endAngle, int color) {
        int steps = 30;
        for (int i = 0; i < steps; i++) {
            double angle = startAngle + (endAngle - startAngle) * i / steps;
            double nextAngle = startAngle + (endAngle - startAngle) * (i + 1) / steps;

            int x1 = centerX + (int)(radius * Math.cos(angle));
            int y1 = centerY + (int)(radius * Math.sin(angle));
            int x2 = centerX + (int)(radius * Math.cos(nextAngle));
            int y2 = centerY + (int)(radius * Math.sin(nextAngle));

            guiGraphics.hLine(x1, x2, y1, color);
            guiGraphics.vLine(x1, y1, y2, color);
        }
    }

    private void drawRadialLine(GuiGraphics guiGraphics, int centerX, int centerY,
                                int innerRadius, int outerRadius, double angle, int color) {
        int x1 = centerX + (int)(innerRadius * Math.cos(angle));
        int y1 = centerY + (int)(innerRadius * Math.sin(angle));
        int x2 = centerX + (int)(outerRadius * Math.cos(angle));
        int y2 = centerY + (int)(outerRadius * Math.sin(angle));

        guiGraphics.hLine(x1, x2, y1, color);
        guiGraphics.vLine(x2, y1, y2, color);
    }

    private void renderText(GuiGraphics guiGraphics, double currentLevel) {
        double middleAngle = 2 * Math.PI * (segmentIndex + 0.5) / segmentCount;
        int textRadius = (outerRadius + innerRadius) / 2;
        int textX = centerX + (int)(textRadius * Math.cos(middleAngle));
        int textY = centerY + (int)(textRadius * Math.sin(middleAngle));

        Font font = Minecraft.getInstance().font;

        // Название навыка
        guiGraphics.drawString(font, skillName, textX - font.width(skillName) / 2, textY - 10, 0xFFFFFF);

        // Уровень
        String levelText = "Ур. " + (int)currentLevel;
        guiGraphics.drawString(font, levelText, textX - font.width(levelText) / 2, textY + 2, 0xFFFF00);

        // Уровень
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(textX - 8, textY - 28, 0);
        guiGraphics.pose().scale(1,1,1);
        guiGraphics.renderItem(
                SkillsData.SkillsList[segmentIndex].GetIcon(),
                0,
                0);
        guiGraphics.pose().popPose();

    }

    private int getSegmentColor() {
        if (this.isHovered) {
            return 0x805555FF; // Более светлый при наведении
        }

        // Разные цвета для разных сегментов
        switch (segmentIndex % 6) {
            case 0: return 0x803366AA; // Синий
            case 1: return 0x8033AA66; // Зеленый
            case 2: return 0x80AA6633; // Коричневый
            case 3: return 0x80AA3333; // Красный
            case 4: return 0x806633AA; // Фиолетовый
            case 5: return 0x80AAAA33; // Желтый
            default: return 0x803366AA;
        }
    }

    private int getProgressColor() {
        return 0x8000FF00; // Зеленый для прогресса
    }

    @Override
    public boolean isMouseOver(double mouseX, double mouseY) {
        // Проверяем, находится ли точка внутри сегмента
        return isPointInSegment(mouseX, mouseY);
    }

    private boolean isPointInSegment(double mouseX, double mouseY) {
        // Вычисляем расстояние до центра
        double distance = Math.sqrt(Math.pow(mouseX - centerX, 2) + Math.pow(mouseY - centerY, 2));

        // Проверяем расстояние
        if (distance < innerRadius || distance > outerRadius) {
            return false;
        }

        // Вычисляем угол точки
        double angle = Math.atan2(mouseY - centerY, mouseX - centerX);
        if (angle < 0) angle += 2 * Math.PI;

        // Вычисляем границы сегмента
        double startAngle = 2 * Math.PI * segmentIndex / segmentCount;
        double endAngle = 2 * Math.PI * (segmentIndex + 1) / segmentCount;

        // Проверяем попадание в угловой диапазон
        return angle >= startAngle && angle <= endAngle;
    }

    @Override
    public void onPress() {
        this.onPress.run();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && isPointInSegment(mouseX, mouseY)) {
            SkillsData.SkillsList[skillId].IncreaseExp();
            return super.mouseClicked(mouseX, mouseY, button);
        }
        return false;
    }

    @Override
    public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
