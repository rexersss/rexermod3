package com.rexer.mod;

import net.minecraft.client.MinecraftClient;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MusicPlayer {

    private static final String MUSIC_FOLDER = "rexer_music";
    private static List<File> tracks = new ArrayList<>();
    private static int currentIndex = -1;
    private static FolderSoundInstance currentSound;

    public static void init() {
        File dir = new File(MinecraftClient.getInstance().runDirectory, MUSIC_FOLDER);
        if (!dir.exists()) dir.mkdirs();
        scanTracks(dir);
    }

    public static void scanTracks(File dir) {
        tracks.clear();
        File[] files = dir.listFiles((d, name) ->
                name.toLowerCase().endsWith(".ogg") ||
                name.toLowerCase().endsWith(".mp3") ||
                name.toLowerCase().endsWith(".wav"));
        if (files != null) {
            for (File f : files) tracks.add(f);
        }
    }

    public static List<File> getTracks() {
        return tracks;
    }

    public static void play(int index) {
        stop();
        if (index < 0 || index >= tracks.size()) return;
        currentIndex = index;
        currentSound = new FolderSoundInstance(tracks.get(index));
        MinecraftClient.getInstance().getSoundManager().play(currentSound);
    }

    public static void stop() {
        if (currentSound != null) {
            MinecraftClient.getInstance().getSoundManager().stop(currentSound);
            currentSound = null;
        }
    }

    public static void next() {
        if (tracks.isEmpty()) return;
        int next = (currentIndex + 1) % tracks.size();
        play(next);
    }

    public static void prev() {
        if (tracks.isEmpty()) return;
        int prev = (currentIndex - 1 + tracks.size()) % tracks.size();
        play(prev);
    }

    public static boolean isPlaying() {
        return currentSound != null;
    }

    public static int getCurrentIndex() {
        return currentIndex;
    }
}
