package org.firsttry.firsttry.core.buttons;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

import net.minecraft.client.gui.components.AbstractButton;
import org.firsttry.firsttry.SkillsData;

public class SkillButton extends AbstractButton {
    private final int skillId;
    private final String skillName;
    private final Runnable onPress;
    private int currentLevel;
    private int exp;
    private int reqExp;

    public SkillButton(int x, int y, int width, int height,
                                   int skillId, String skillName,
                                    Runnable onPress) {
        super(x, y, width, height, Component.literal(skillName));
        this.skillId = skillId;
        this.skillName = skillName;
        this.onPress = onPress;
        updateSkillData();
    }

    private void updateSkillData() {
        // Получаем актуальные данные о навыке
        this.currentLevel = SkillsData.SkillsList[skillId].GetLvl();
        this.exp = SkillsData.SkillsList[skillId].GetExp();
        this.reqExp = SkillsData.SkillsList[skillId].GetReqExp();
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        updateSkillData(); // Обновляем данные каждый кадр

        // Фон кнопки
        int backgroundColor = this.isHovered ? 0xFF555555 : 0xFF333333;
        guiGraphics.fill(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, backgroundColor);

        // Граница
        int borderColor = this.isHovered ? 0xFFFFFFFF : 0xFF666666;
        guiGraphics.renderOutline(this.getX(), this.getY(), this.width, this.height, borderColor);

        // Основной текст (название навыка)
        guiGraphics.drawString(Minecraft.getInstance().font, skillName,
                this.getX() + 5, this.getY() + 5, 0xFFFFFF);

        // Уровень навыка
        String levelText = "Ур. " + currentLevel;
        guiGraphics.drawString(Minecraft.getInstance().font, levelText,
                this.getX() + this.width - 35, this.getY() + 5, 0xFFFF00);

        // Полоса прогресса
        renderProgressBar(guiGraphics);

        // Бонус под полосой прогресса
        //renderCurrentBonus(guiGraphics);
    }

    private void renderProgressBar(GuiGraphics guiGraphics) {
        int progressBarY = this.getY() + this.height - 15;
        int progressBarHeight = 5;

        // Фон полосы прогресса
        guiGraphics.fill(this.getX() + 5, progressBarY,
                this.getX() + this.width - 5, progressBarY + progressBarHeight,
                0xFF444444);

        // Заполненная часть прогресса
        int progressWidth = (int)((this.width - 10) * exp / reqExp);
        if (progressWidth > 0) {
            // Цвет прогресса меняется в зависимости от заполненности
            int progressColor = getProgressColor(exp / reqExp);
            guiGraphics.fill(this.getX() + 5, progressBarY,
                    this.getX() + 5 + progressWidth, progressBarY + progressBarHeight,
                    progressColor);
        }

        // Процент прогресса над полосой
        //String progressText = String.format("%.1f%%", reqExp * 100);
        String progressText = String.format("%.2f",
                (double)SkillsData.SkillsList[skillId].GetExp() / SkillsData.SkillsList[skillId].GetReqExp() * 100) + "%";
        int textWidth = Minecraft.getInstance().font.width(progressText);
        guiGraphics.drawString(Minecraft.getInstance().font, progressText,
                this.getX() + (this.width - textWidth) / 2,
                progressBarY - 10, 0xAAAAAA);
    }

    private void renderCurrentBonus(GuiGraphics guiGraphics) {
        double currentBonus = calculateCurrentBonus(currentLevel, skillId);
        String bonusText = String.format("+%.2f%%", currentBonus);

        guiGraphics.drawString(Minecraft.getInstance().font, bonusText,
                this.getX() + 5, this.getY() + this.height - 25, 0x00FF00);
    }

    private int getProgressColor(double progress) {
        if (progress < 0.33) return 0xFFFF0000; // Красный
        if (progress < 0.66) return 0xFFFFFF00; // Желтый
        return 0xFF00FF00; // Зеленый
    }

    private double calculateCurrentBonus(double level, int skillId) {
        // Здесь ваша логика расчета бонуса на основе уровня и ID навыка
        // Пример для навыков добычи:
        switch(skillId) {
            case 1: return level * 0.1;
            case 2: return level * 0.3;
            case 3: return level * 0.5;
            case 4: return level * 0.3;
            case 5: return level * 0.5;
            default: return level * 0.1;
        }
    }

    @Override
    public void onPress() {
        this.onPress.run();
    }

    @Override
    public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }
}
