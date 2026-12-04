package com.rexer.mod;

import net.minecraft.client.sound.AbstractSoundInstance;
import net.minecraft.client.sound.AudioStream;
import net.minecraft.client.sound.SoundLoader;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FolderSoundInstance extends AbstractSoundInstance {

    private final File file;

    public FolderSoundInstance(File file) {
        super(Identifier.of("rexermod", "custom_track"),
              SoundCategory.MUSIC,
              1.0f, 1.0f,
              false, 0,
              AttenuationType.NONE,
              0, 0, 0, true);
        this.file = file;
        this.repeat = true;
    }

    @Override
    public AudioStream getAudioStream(SoundLoader soundLoader) {
        return new AudioStream() {
            private InputStream stream;

            @Override
            public void init() throws IOException {
                stream = new FileInputStream(file);
            }

            @Override
            public void close() throws IOException {
                if (stream != null) stream.close();
            }

            @Override
            public int read(byte[] buffer) throws IOException {
                return stream.read(buffer);
            }
        };
    }
}
