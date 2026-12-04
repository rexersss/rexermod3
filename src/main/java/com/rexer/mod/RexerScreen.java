package com.rexer.mod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.io.File;
import java.util.List;

public class RexerScreen extends Screen {

    private ButtonWidget playBtn, stopBtn, nextBtn, prevBtn;
    private int scrollOffset = 0;

    protected RexerScreen() {
        super(Text.literal("Rexer Music"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int cy = height / 2;

        prevBtn = ButtonWidget.builder(Text.literal("◄ PREV"), b -> MusicPlayer.prev())
                .dimensions(cx - 180, cy + 60, 80, 20).build();
        playBtn = ButtonWidget.builder(Text.literal("▶ PLAY"), b -> {
            if (!MusicPlayer.isPlaying() && !MusicPlayer.getTracks().isEmpty())
                MusicPlayer.play(0);
        }).dimensions(cx - 90, cy + 60, 80, 20).build();
        stopBtn = ButtonWidget.builder(Text.literal("■ STOP"), b -> MusicPlayer.stop())
                .dimensions(cx - 10, cy + 60, 80, 20).build();
        nextBtn = ButtonWidget.builder(Text.literal("NEXT ►"), b -> MusicPlayer.next())
                .dimensions(cx + 80, cy + 60, 80, 20).build();

        addDrawableChild(prevBtn);
        addDrawableChild(playBtn);
        addDrawableChild(stopBtn);
        addDrawableChild(nextBtn);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        int boxW = 400, boxH = 280;
        int x = (width - boxW) / 2;
        int y = (height - boxH) / 2;
        context.fill(x, y, x + boxW, y + boxH, 0xCC101010);
        context.drawBorder(x, y, boxW, boxH, 0xFF4444FF);

        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("REXER").formatted(Formatting.GOLD, Formatting.BOLD),
                width / 2, y + 15, 0xFFFFFF);

        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Music Player").formatted(Formatting.GRAY),
                width / 2, y + 32, 0xAAAAAA);

        List<File> tracks = MusicPlayer.getTracks();
        if (tracks.isEmpty()) {
            context.drawCenteredTextWithShadow(textRenderer,
                    Text.literal("Папка rexer_music пуста!").formatted(Formatting.RED),
                    width / 2, y + 60, 0xFF5555);
        } else {
            int listY = y + 60;
            for (int i = scrollOffset; i < Math.min(tracks.size(), scrollOffset + 8); i++) {
                File f = tracks.get(i);
                String name = f.getName();
                int color = (i == MusicPlayer.getCurrentIndex() && MusicPlayer.isPlaying())
                        ? 0x55FF55 : 0xFFFFFF;
                context.drawTextWithShadow(textRenderer, name, x + 15, listY, color);
                listY += 18;
            }
        }

        String status = MusicPlayer.isPlaying()
                ? "Playing: " + tracks.get(MusicPlayer.getCurrentIndex()).getName()
                : "Stopped";
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(status),
                width / 2, y + boxH - 20, 0x888888);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        List<File> tracks = MusicPlayer.getTracks();
        if (!tracks.isEmpty()) {
            scrollOffset = Math.max(0, Math.min(scrollOffset - (int) verticalAmount, tracks.size() - 8));
        }
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
