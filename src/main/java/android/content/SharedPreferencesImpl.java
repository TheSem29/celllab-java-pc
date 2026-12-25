package android.content;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SharedPreferencesImpl implements SharedPreferences {
    private static final Map<String, SharedPreferencesImpl> INSTANCES = new HashMap<>();
    private static File dir() {
        String d = System.getProperty("celllab.userdir", System.getProperty("user.home") + "/.celllab-pc");
        File f = new File(d, "prefs");
        f.mkdirs();
        return f;
    }
    public static synchronized SharedPreferencesImpl get(String name) {
        return INSTANCES.computeIfAbsent(name, n -> new SharedPreferencesImpl(n));
    }

    private final String name;
    private final Properties props = new Properties();
    private SharedPreferencesImpl(String name) {
        this.name = name;
        File f = new File(dir(), name + ".properties");
        if (f.exists()) {
            try (InputStream in = new FileInputStream(f)) { props.load(in); } catch (IOException ignored) {}
        }
    }
    private synchronized void save() {
        File f = new File(dir(), name + ".properties");
        try (OutputStream out = new FileOutputStream(f)) { props.store(out, "Cell Lab PC preferences"); }
        catch (IOException e) { e.printStackTrace(); }
    }
    @Override public Map<String, ?> getAll() { Map<String, Object> m = new HashMap<>(); for (String k : props.stringPropertyNames()) m.put(k, props.getProperty(k)); return m; }
    @Override public String getString(String key, String def) { return props.getProperty(key, def); }
    @Override public int getInt(String key, int def) { try { return Integer.parseInt(props.getProperty(key)); } catch (Exception e) { return def; } }
    @Override public long getLong(String key, long def) { try { return Long.parseLong(props.getProperty(key)); } catch (Exception e) { return def; } }
    @Override public float getFloat(String key, float def) { try { return Float.parseFloat(props.getProperty(key)); } catch (Exception e) { return def; } }
    @Override public boolean getBoolean(String key, boolean def) { String v = props.getProperty(key); return v == null ? def : Boolean.parseBoolean(v); }
    @Override public boolean contains(String key) { return props.containsKey(key); }
    @Override public Editor edit() {
        return new Editor() {
            private final Properties changes = new Properties();
            private final Set<String> removed = new HashSet<>();
            private boolean clear = false;
            public Editor putString(String k, String v) { if (v == null) removed.add(k); else { changes.setProperty(k, v); removed.remove(k); } return this; }
            public Editor putInt(String k, int v) { return putString(k, String.valueOf(v)); }
            public Editor putLong(String k, long v) { return putString(k, String.valueOf(v)); }
            public Editor putFloat(String k, float v) { return putString(k, String.valueOf(v)); }
            public Editor putBoolean(String k, boolean v) { return putString(k, String.valueOf(v)); }
            public Editor remove(String k) { removed.add(k); return this; }
            public Editor clear() { clear = true; return this; }
            public boolean commit() { apply(); return true; }
            public void apply() {
                synchronized (SharedPreferencesImpl.this) {
                    if (clear) props.clear();
                    for (String k : removed) props.remove(k);
                    for (String k : changes.stringPropertyNames()) props.setProperty(k, changes.getProperty(k));
                    save();
                }
            }
        };
    }
}
