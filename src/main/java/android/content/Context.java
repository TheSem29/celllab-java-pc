package android.content;

import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.*;
import java.nio.file.*;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Context {
    public static final int MODE_PRIVATE = 0;
    public static final int MODE_APPEND = 32768;

    public static final Queue<Runnable> UI_QUEUE = new ConcurrentLinkedQueue<>();
    private static File assetRoot = new File(System.getProperty("celllab.assets", "assets"));
    private static File resRoot = new File(System.getProperty("celllab.res", "res"));
    private static AssetManager assetManager;
    private static Resources resources;

    private File filesDir;
    private File appDir;

    public Context() {
        String base = System.getProperty("celllab.userdir", System.getProperty("user.home") + "/.celllab-pc");
        appDir = new File(base);
        filesDir = new File(appDir, "files");
        filesDir.mkdirs();
    }

    public Context(File filesDir, File assets, File res) {
        this.filesDir = filesDir;
        this.filesDir.mkdirs();
        if (assets != null) { assetRoot = assets; assetManager = null; }
        if (res != null) { resRoot = res; resources = null; }
    }

    public static synchronized void configure(File assets, File res) {
        assetRoot = assets; assetManager = new AssetManager(assets);
        resRoot = res; resources = new Resources(res);
    }

    public synchronized AssetManager getAssets() {
        if (assetManager == null) assetManager = new AssetManager(assetRoot);
        return assetManager;
    }
    public synchronized Resources getResources() {
        if (resources == null) resources = new Resources(resRoot);
        return resources;
    }
    public Context getApplicationContext() { return this; }
    public String getPackageName() { return "com.saterskog.cell_lab"; }
    public String getString(int id) { return getResources().getString(id); }
    public String getString(int id, Object... args) { return getResources().getString(id, args); }

    public SharedPreferences getSharedPreferences(String name, int mode) {
        return SharedPreferencesImpl.get(name);
    }

    private File safeFile(String name) {
        String clean = Paths.get(name).getFileName().toString();
        return new File(filesDir, clean);
    }
    public String[] fileList() {
        String[] l = filesDir.list();
        return l != null ? l : new String[0];
    }
    public InputStream openFileInput(String name) throws FileNotFoundException {
        return new FileInputStream(safeFile(name));
    }
    public FileOutputStream openFileOutput(String name, int mode) throws FileNotFoundException {
        boolean append = (mode & MODE_APPEND) != 0;
        return new FileOutputStream(safeFile(name), append);
    }
    public File getFilesDir() { return filesDir; }
    public boolean deleteFile(String name) { return safeFile(name).delete(); }

    public void runOnUiThread(Runnable r) { UI_QUEUE.add(r); }
    public static void drainUiQueue() { Runnable r; while ((r = UI_QUEUE.poll()) != null) { try { r.run(); } catch (Throwable t) { t.printStackTrace(); } } }
}
