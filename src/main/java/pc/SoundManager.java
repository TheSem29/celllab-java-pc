package pc;

import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private final Map<String, byte[]> pcm = new HashMap<>();
    private final Map<String, AudioFormat> formats = new HashMap<>();
    private final String[] slots = new String[12];
    private boolean soundEnabled = true;
    private boolean musicEnabled = true;
    private float volume = 0.8f;
    private float musicVolume = 0.35f;
    private Clip musicClip;
    private String currentMusic;

    public SoundManager(File soundDir) {
        String[] names = {"button", "button2", "select_cell", "deselect_cell", "invalid", "sterilize",
                "place_cell", "win", "tut_good", "save", "split2", "menu", "experiment_song", "challenge_song"};
        for (String n : names) {
            File f = new File(soundDir, n + ".wav");
            if (!f.exists()) continue;
            try (AudioInputStream ais = AudioSystem.getAudioInputStream(f)) {
                AudioFormat base = ais.getFormat();
                AudioFormat pcmFmt = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, base.getSampleRate(),
                        16, base.getChannels(), base.getChannels() * 2, base.getSampleRate(), false);
                byte[] data = ais.readNBytes((int) Math.min(Integer.MAX_VALUE, f.length() * 2L));
                if (ais.getFrameLength() > 0) data = ais.readAllBytes();
                // re-read full cleanly with conversion stream
            } catch (Exception ignored) {}
            try (AudioInputStream raw = AudioSystem.getAudioInputStream(f)) {
                AudioFormat base = raw.getFormat();
                AudioFormat pcmFmt = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, base.getSampleRate(),
                        16, base.getChannels(), base.getChannels() * 2, base.getSampleRate(), false);
                AudioInputStream pcmIn = AudioSystem.getAudioInputStream(pcmFmt, raw);
                byte[] data = pcmIn.readAllBytes();
                pcm.put(n, data);
                formats.put(n, pcmFmt);
            } catch (Exception e) {
                System.err.println("Sound load failed " + n + ": " + e);
            }
        }
        // Exact PlayActivity SoundPool B[] slot mapping
        slots[0] = "sterilize";
        slots[1] = "invalid";
        slots[2] = "deselect_cell";
        slots[3] = "place_cell";
        slots[4] = "win";
        slots[5] = "tut_good";
        slots[6] = "button";
        slots[7] = "save";
        slots[8] = "select_cell";
        slots[9] = "button";
        slots[10] = "split2";
        slots[11] = "button2";
    }

    public void play(short slot) {
        if (slot >= 0 && slot < slots.length) playName(slots[slot], slot == 10 ? 0.6f : 1.0f);
    }
    public void click() { playName("button", 0.8f); }

    public synchronized void playName(String name, float vol) {
        if (!soundEnabled) return;
        byte[] data = pcm.get(name);
        if (data == null) return;
        float v = volume * vol;
        Thread t = new Thread(() -> {
            try {
                Clip clip = AudioSystem.getClip();
                clip.open(formats.get(name), data, 0, data.length);
                FloatControl fc = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                float gain = v <= 0.001f ? -80f : (float) (20.0 * Math.log10(Math.min(1.0, v)));
                fc.setValue(Math.max(fc.getMinimum(), Math.min(fc.getMaximum(), gain)));
                clip.start();
                clip.addLineListener(ev -> {
                    if (ev.getType() == LineEvent.Type.STOP) {
                        try { clip.close(); } catch (Exception ignored) {}
                    }
                });
            } catch (Exception ignored) {}
        }, "sfx-" + name);
        t.setDaemon(true);
        t.start();
    }

    public synchronized void stopMusic() {
        if (musicClip != null) {
            try { musicClip.stop(); musicClip.close(); } catch (Exception ignored) {}
            musicClip = null;
        }
        currentMusic = null;
    }

    public synchronized void playMusic(String name) {
        if (name == null) return;
        if (name.equals(currentMusic) && musicClip != null && musicClip.isRunning()) {
            if (!musicEnabled && musicClip.isOpen()) { musicClip.stop(); }
            else if (musicEnabled) { musicClip.start(); }
            return;
        }
        stopMusicInternal();
        currentMusic = name;
        if (!musicEnabled) return;
        startMusicClip(name);
    }

    private void startMusicClip(String name) {
        byte[] data = pcm.get(name);
        if (data == null) return;
        try {
            musicClip = AudioSystem.getClip();
            musicClip.open(formats.get(name), data, 0, data.length);
            applyMusicVolume();
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
        } catch (Exception e) {
            System.err.println("Music failed: " + e);
        }
    }

    private void applyMusicVolume() {
        if (musicClip == null || !musicClip.isOpen()) return;
        try {
            FloatControl fc = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);
            float v = Math.max(0.0005f, musicVolume);
            float gain = v <= 0.001f ? -80f : (float) (20.0 * Math.log10(v));
            fc.setValue(Math.max(fc.getMinimum(), Math.min(fc.getMaximum(), gain)));
        } catch (Exception ignored) {}
    }

    public synchronized void setMusicEnabled(boolean on) {
        this.musicEnabled = on;
        if (!on) {
            if (musicClip != null && musicClip.isOpen()) musicClip.stop();
        } else if (currentMusic != null) {
            playMusic(currentMusic);
        }
    }

    public synchronized void setMusicVolume(float v) {
        this.musicVolume = v;
        applyMusicVolume();
    }

    public void setSoundEnabled(boolean on) { this.soundEnabled = on; }
    public boolean isSoundEnabled() { return soundEnabled; }
    public boolean isMusicEnabled() { return musicEnabled; }
    public float getMusicVolume() { return musicVolume; }
    public void setVolume(float v) { this.volume = v; }
    public float getVolume() { return volume; }

    private void stopMusicInternal() {
        if (musicClip != null) {
            try { musicClip.stop(); musicClip.close(); } catch (Exception ignored) {}
            musicClip = null;
        }
    }
}
