package android.content.res;

import java.io.*;
import java.nio.file.*;

public class AssetManager {
    private final File root;
    public AssetManager(File root) { this.root = root; }
    public InputStream open(String name) throws IOException {
        File f = new File(root, name);
        if (!f.exists()) throw new FileNotFoundException("Asset not found: " + name + " in " + root.getAbsolutePath());
        return new BufferedInputStream(new FileInputStream(f));
    }
    public String[] list(String path) throws IOException {
        File f = path == null || path.isEmpty() ? root : new File(root, path);
        return f.list();
    }
}
