//package org.firsttry.firsttry.core.SkillScreens;
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.components.Button;
//import net.minecraft.client.gui.screens.Screen;
//import net.minecraft.network.chat.Component;
//
//public class SubScreen extends Screen {
//
//    public SubScreen() {
//        super(Component.literal("Поднавыки"));
//    }
//
//    @Override
//    protected void init() {
//        super.init();
//
//        this.addRenderableWidget(Button.builder(
//                                Component.literal("Основные навыки"),
//                                button -> {
//                                    Minecraft.getInstance().setScreen(new MainScreen());
//                                }
//                        )
//                        .bounds(
//                                this.width / 2 - 50,
//                                this.height - 30,
//                                100,
//                                20
//                        )
//                        .build()
//        );
//    }
//
//    @Override
//    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
//        this.renderBackground(guiGraphics);
//        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
//        super.render(guiGraphics, mouseX, mouseY, partialTicks);
//    }
//}
