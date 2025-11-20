//package org.firsttry.firsttry.core.SkillScreens;
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.components.Button;
//import net.minecraft.client.gui.screens.Screen;
//import net.minecraft.network.chat.Component;
//import org.firsttry.firsttry.SkillsData;
//import org.firsttry.firsttry.core.buttons.CurvedButton;
//import org.firsttry.firsttry.core.buttons.SkillButton;
//import java.util.function.Supplier;
//import java.util.ArrayList;
//import java.util.List;
//
//public class MainScreen extends Screen {
//
//    private int segmentCount = 0;
//
//    public MainScreen() {
//        super(Component.literal("⚡ Круговые Навыки"));
//        this.segmentCount = SkillsData.SkillsList.length;
//    }
//
//    @Override
//    protected void init() {
//        super.init();
//
//        int centerX = this.width / 2;
//        int centerY = this.height / 2;
//        int outerRadius = 120;
//        int innerRadius = 60;
//
//        // Определяем навыки в зависимости от количества сегментов
//        List<CircularSegmentData> segments = new ArrayList<CircularSegmentData>();
//        segments.add(new CircularSegmentData(0, "⛏️ Добыча", () -> {return null;}));
//        segments.add(new CircularSegmentData(1, "⛏️ Лесорубство", () -> {return null;}));
//        segments.add(new CircularSegmentData(2, "⛏️ Копание", () -> {return null;}));
//        segments.add(new CircularSegmentData(3, "⛏️ Фермерство", () -> {return null;}));
//
//        // Создаем изогнутые кнопки
//        for (int i = 0; i < segmentCount; i++) {
//            CircularSegmentData segment = segments.get(i);
//
//            CurvedButton button = new CurvedButton(
//                    centerX, centerY, outerRadius, innerRadius,
//                    segmentCount, i,
//                    segment.skillId(), segment.skillName(),
//                    () -> this.minecraft.setScreen(segment.nextScreen().get())
//            );
//
//            this.addRenderableWidget(button);
//        }
//
//        // Центральная кнопка для закрытия
//        this.addRenderableWidget(Button.builder(Component.literal("Закрыть"), button -> {
//            this.onClose();
//        }).pos(centerX - 30, centerY - 10).size(60, 20).build());
//    }
//    @Override
//    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
//        this.renderBackground(guiGraphics);
//
//        // Заголовок
//        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 30, 0xFFFFFF);
//
//        // Подпись в центре
//        String centerText = segmentCount + " основных навыка";
//        guiGraphics.drawCenteredString(this.font, centerText, this.width / 2, this.height / 2 - 25, 0xAAAAAA);
//
//        super.render(guiGraphics, mouseX, mouseY, partialTick);
//    }
//
//    private record CircularSegmentData(
//            int skillId,
//            String skillName,
//            Supplier<Screen> nextScreen
//    ) {}
//
////    public MainScreen() {
////        super(Component.literal("Основные навыки"));
////    }
////    @Override
////    protected void init() {
////        super.init();
////
////        this.addRenderableWidget(new SkillButton(
////                10,
////                10,
////                160,
////                70,
////                1,
////                "Woddcutting",
////                        this::onClose
////        )
////        );
////    }
////
////    @Override
////    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
////        this.renderBackground(guiGraphics);
////        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
////        super.render(guiGraphics, mouseX, mouseY, partialTicks);
////    }
//}
