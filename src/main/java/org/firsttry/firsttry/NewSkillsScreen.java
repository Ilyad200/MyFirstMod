//package org.firsttry.firsttry;
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.components.Button;
//import net.minecraft.client.gui.components.AbstractScrollWidget;
//import net.minecraft.client.gui.narration.NarratedElementType;
//import net.minecraft.client.gui.narration.NarrationElementOutput;
//import net.minecraft.client.gui.screens.Screen;
//import net.minecraft.network.chat.Component;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//public class NewSkillsScreen extends Screen {
//
//
//    public NewSkillsScreen() {
//        super(Component.literal("Список навыков"));
//    }
//    // Текущий путь навигации (например, ["Добыча", "Древесина"])
//    private List<String> navigationPath = new ArrayList<>();
//
//    @Override
//    protected void init() {
//        super.init();
//        // Очищаем старые кнопки
//        clearWidgets();
//
//        // Кнопка закрытия
//        this.addRenderableWidget(Button.builder(
//                Component.literal("Закрыть"),
//                button -> this.onClose()
//            )
//            .bounds(
//                this.width / 2 - 50,
//                this.height - 30,
//                100,
//                20
//            )
//            .build()
//        );
//
//        // Кнопка закрытия
//        this.addRenderableWidget(Button.builder(
//                Component.literal("Закрыть"),
//                button -> this.onClose()
//            )
//            .bounds(
//                this.width / 2 - 50,
//                this.height - 30,
//                100,
//                20
//            )
//            .build()
//        );
//    }
//}



package org.firsttry.firsttry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.firsttry.firsttry.SkillsData;
import org.firsttry.firsttry.core.buttons.CurvedButton;
import org.firsttry.firsttry.core.buttons.SkillButton;
import java.util.function.Supplier;
import java.util.ArrayList;
import java.util.List;

public class NewSkillsScreen extends Screen {

    private int segmentCount = 0;

    public NewSkillsScreen() {
        super(Component.literal("⚡ Круговые Навыки"));
        this.segmentCount = SkillsData.SkillsList.length;
    }

    @Override
    protected void init() {
        super.init();

        int centerX = this.width / 2;
        int centerY = this.height / 2;
        int outerRadius = 120;
        int innerRadius = 60;

        // Определяем навыки в зависимости от количества сегментов
        List<CircularSegmentData> segments = new ArrayList<CircularSegmentData>();
        segments.add(new CircularSegmentData(0, "⛏️ Добыча", () -> {return null;}));
        segments.add(new CircularSegmentData(1, "⛏️ Лесорубство", () -> {return null;}));
        segments.add(new CircularSegmentData(2, "⛏️ Копание", () -> {return null;}));
        segments.add(new CircularSegmentData(3, "⛏️ Фермерство", () -> {return null;}));

        // Создаем изогнутые кнопки
        for (int i = 0; i < segmentCount; i++) {
            CircularSegmentData segment = segments.get(i);

            CurvedButton button = new CurvedButton(
                    centerX, centerY, (int)(centerY * 0.8), (int)(centerY * 0.4),
                    segmentCount, i,
                    segment.skillId(), segment.skillName(),
                    () -> this.minecraft.setScreen(segment.nextScreen().get())
            );

            this.addRenderableWidget(button);
        }

        // Центральная кнопка для закрытия
        this.addRenderableWidget(Button.builder(Component.literal("Закрыть"), button -> {
            this.onClose();
        }).pos(centerX - 30, centerY - 10).size(60, 20).build());
    }
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics);

        // Заголовок
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 30, 0xFFFFFF);

        // Подпись в центре
        String centerText = segmentCount + " основных навыка";
        guiGraphics.drawCenteredString(this.font, centerText, this.width / 2, this.height / 2 - 25, 0xAAAAAA);

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    private record CircularSegmentData(
            int skillId,
            String skillName,
            Supplier<Screen> nextScreen
    ) {}

//    public MainScreen() {
//        super(Component.literal("Основные навыки"));
//    }
//    @Override
//    protected void init() {
//        super.init();
//
//        this.addRenderableWidget(new SkillButton(
//                10,
//                10,
//                160,
//                70,
//                1,
//                "Woddcutting",
//                        this::onClose
//        )
//        );
//    }
//
//    @Override
//    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
//        this.renderBackground(guiGraphics);
//        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
//        super.render(guiGraphics, mouseX, mouseY, partialTicks);
//    }
}
