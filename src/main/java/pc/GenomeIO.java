package pc;

import android.content.Context;
import com.saterskog.cell_lab.Gene;
import com.saterskog.cell_lab.PcBridge;
import com.saterskog.cell_lab.h;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public final class GenomeIO {
    private GenomeIO() {}

    public static void save(Context ctx, String name, Gene[] genes) throws IOException {
        String clean = cleanName(name);
        if (clean.isEmpty()) throw new IllegalArgumentException("empty name");
        try (OutputStream fos = ctx.openFileOutput(clean + ".genome", 0);
             ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(fos))) {
            oos.writeInt(95);
            for (int i = 0; i < 40; i++) {
                if (genes[i] == null) genes[i] = new Gene();
                genes[i].a(oos);
            }
        }
    }

    public static Gene[] load(Context ctx, String nameWithoutExt, boolean[] allowedTypes, h[] poolTypes) throws IOException {
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(ctx.openFileInput(nameWithoutExt + ".genome")))) {
            int ver = ois.readInt();
            if (ver > 95) throw new IOException("Genome file version too new: " + ver);
            int count = ver <= 3 ? 15 : (ver <= 17 ? 20 : 40);
            Gene[] out = new Gene[40];
            for (int i = 0; i < count; i++) {
                out[i] = new Gene();
                out[i].a(ois, ver);
            }
            for (int i = count; i < 40; i++) {
                out[i] = new Gene(out[0]);
                PcBridge.setGeneFlag(out[i], 4, false);
            }
            boolean neuroUnlocked = contains(poolTypes, h.NEUROCYTE) || contains(poolTypes, h.STEREOCYTE) || contains(poolTypes, h.SENSEOCYTE);
            h fallbackType = (poolTypes != null && poolTypes.length > 0) ? poolTypes[0] : h.PHOTOCYTE;
            boolean initialFound = false;
            for (int i = 0; i < 40; i++) {
                Gene g = out[i];
                if (!neuroUnlocked) {
                    for (Gene.a a : g.t) if (PcBridge.getTE(a) != 0) PcBridge.setTE(a, (short) 0);
                }
                if (!contains(poolTypes, g.s)) g.s = fallbackType;
                if (PcBridge.geneFlag(g, 4)) initialFound = true;
            }
            if (!initialFound) PcBridge.setGeneFlag(out[0], 4, true);
            return out;
        }
    }

    public static List<String> listSaved(Context ctx, String ext) {
        String[] files = ctx.fileList();
        java.util.Arrays.sort(files, String.CASE_INSENSITIVE_ORDER);
        List<String> names = new ArrayList<>();
        for (String f : files) {
            if (f.endsWith(ext)) names.add(f.substring(0, f.length() - ext.length()));
        }
        return names;
    }

    public static String cleanName(String s) {
        if (s == null) return "";
        return s.replaceAll("[^a-zA-Z0-9_\\- ]", "").trim();
    }

    private static boolean contains(h[] arr, h v) {
        if (arr == null) return false;
        for (h x : arr) if (x == v) return true;
        return false;
    }
}
