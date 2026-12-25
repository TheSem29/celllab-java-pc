package com.saterskog.cell_lab;

import android.content.Context;
import java.io.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/** Bridge for package-private fields of original game classes (in same package on purpose). */
public final class PcBridge {
    private PcBridge() {}

    public static final class LevelInfo {
        public String title, id, obj, hintD, hintE, file;
        public String[] unlocks;
        public boolean[] tools;
        public int tutIndex, feature, difficulty;
        public int[] limits;
        public int A, l, m, n, o, p, q, r, s, t, v, w, x, y, z;
        public double B, C;
    }

    public static List<LevelInfo> levels(Context ctx) {
        ArrayList<j.a> list = j.a(ctx);
        List<LevelInfo> out = new ArrayList<>();
        for (j.a it : list) {
            LevelInfo li = new LevelInfo();
            li.title = it.a; li.id = it.b; li.obj = it.c;
            li.hintD = it.d; li.hintE = it.e; li.file = it.f;
            li.unlocks = it.g; li.tools = it.h; li.tutIndex = it.i; li.feature = it.j;
            li.limits = it.k; li.difficulty = it.u;
            li.A = it.A; li.B = it.B; li.C = it.C;
            li.l = it.l; li.m = it.m; li.n = it.n; li.o = it.o; li.p = it.p; li.q = it.q;
            li.r = it.r; li.s = it.s; li.t = it.t; li.v = it.v; li.w = it.w;
            li.x = it.x; li.y = it.y; li.z = it.z;
            out.add(li);
        }
        return out;
    }

    public static int challengeNumber(int idx, Context ctx) { return j.a(idx, ctx) + 1; }
    public static int nextMilestoneUnwon(Context ctx) { return j.c(ctx); }
    public static boolean isWon(int idx, Context ctx) { return j.b(idx, ctx); }
    public static long bestTime(Context ctx, int idx) { return j.b(ctx, idx); }
    public static boolean featureUnlocked(Context ctx, int feature) { return j.a(ctx, feature); }
    public static boolean levelHasWonFile(String id, Context ctx) { return j.b(id, ctx); }
    public static void markWon(int idx, Context ctx) { j.c(idx, ctx); }
    public static String assetFile(int idx, Context ctx) { return j.h(idx, ctx); }
    public static String[] allLevelTitles(Context ctx) { return j.b(ctx); }
    public static int findLevelById(String id, Context ctx) { return j.a(id, ctx); }
    public static boolean cellTypeAllowed(int idx, h type, Context ctx) {
        int[] lim = j.a(ctx).get(idx).k;
        if (lim == null || type.ordinal() >= lim.length) return true;
        return lim[type.ordinal()] != 0;
    }
    public static int maxModesOfType(int idx, h type, Context ctx) {
        int[] lim = j.a(ctx).get(idx).k;
        return (lim != null && type.ordinal() < lim.length) ? lim[type.ordinal()] : -1;
    }
    public static boolean genomeWithinLimits(int idx, Gene[] genes, Context ctx) { return j.a(idx, genes, ctx); }
    public static boolean[] toolsFor(int idx) { return j.a(idx); }
    public static boolean[] genePool(int idx, Context ctx) { return j.i(idx, ctx); }
    public static String levelObjective(int idx, Context ctx) { return j.d(idx, ctx); }

    public static Environment copyEnv(Environment e) {
        Environment c = new Environment();
        c.a(e);
        return c;
    }

    public static double radius(CellWorld w) { return w.e.k; }
    public static double time(CellWorld w) { return w.M; }
    public static void setTime(CellWorld w, double t) { w.M = t; }
    public static int cellCount(CellWorld w) { return w.z; }
    public static int foodCount(CellWorld w) { return w.B; }
    public static Cell[] cells(CellWorld w) { return w.x; }
    public static Environment envOf(CellWorld w) { return w.e; }
    public static boolean isMirrored(Cell c) { return c.y; }
    public static double foodMass(CellWorld w) { return w.f(); }

    public static boolean geneFlag(Gene g, int i) {
        switch (i) {
            case 0: return g.l;
            case 1: return g.m;
            case 2: return g.n;
            case 3: return g.o;
            case 4: return g.p;
            case 5: return g.q;
            case 6: return g.r;
            default: return false;
        }
    }
    public static void setGeneFlag(Gene g, int i, boolean v) {
        switch (i) {
            case 0: g.l = v; break;
            case 1: g.m = v; break;
            case 2: g.n = v; break;
            case 3: g.o = v; break;
            case 4: g.p = v; break;
            case 5: g.q = v; break;
            case 6: g.r = v; break;
        }
    }
    public static float getTA(Gene.a t) { return t.a; }
    public static float getTB(Gene.a t) { return t.b; }
    public static float getTC(Gene.a t) { return t.c; }
    public static short getTD(Gene.a t) { return t.d; }
    public static short getTE(Gene.a t) { return t.e; }
    public static void setTA(Gene.a t, float v) { t.a = v; }
    public static void setTB(Gene.a t, float v) { t.b = v; }
    public static void setTC(Gene.a t, float v) { t.c = v; }
    public static void setTD(Gene.a t, short v) { t.d = v; }
    public static void setTE(Gene.a t, short v) { t.e = v; }

    // Environment field access by index (for clean generic slider bindings)
    public static double envGet(Environment e, char field) {
        switch (field) {
            case 'a': return e.a; case 'b': return e.b; case 'c': return e.c; case 'd': return e.d;
            case 'e': return e.e; case 'f': return e.f; case 'g': return e.g; case 'h': return e.h;
            case 'i': return e.i; case 'j': return e.j; case 'k': return e.k; case 'l': return e.l;
            case 'm': return e.m; case 'n': return e.n; case 'o': return e.o; case 'p': return e.p;
            case 'q': return e.q; case 'z': return e.z;
            default: return 0;
        }
    }
    public static void envSet(Environment e, char field, double v) {
        switch (field) {
            case 'a': e.a = v; break; case 'b': e.b = v; break; case 'c': e.c = v; break; case 'd': e.d = v; break;
            case 'e': e.e = v; break; case 'f': e.f = v; break; case 'g': e.g = v; break; case 'h': e.h = v; break;
            case 'i': e.i = v; break; case 'j': e.j = v; break; case 'k': e.k = v; break; case 'l': e.l = v; break;
            case 'm': e.m = v; break; case 'n': e.n = (float) v; break; case 'o': e.o = (float) v; break;
            case 'p': e.p = v; break; case 'q': e.q = v; break; case 'z': e.z = v; break;
        }
    }
    public static int maxCellsCap(Environment e) { return e.r; }
    public static int maxFoodCap(Environment e) { return e.s; }
    public static void setCaps(Environment e, int r, int s) { e.r = r; e.s = s; }
    public static boolean envBool(Environment e, char field) {
        switch (field) {
            case 'u': return e.u; case 'v': return e.v; case 'w': return e.w;
            case 'x': return e.x; case 'y': return e.y;
            default: return false;
        }
    }
    public static void envBool(Environment e, char field, boolean val) {
        switch (field) {
            case 'u': e.u = val; break; case 'v': e.v = val; break; case 'w': e.w = val; break;
            case 'x': e.x = val; break; case 'y': e.y = val; break;
        }
    }
    public static boolean[] pool(Environment e) { return e.t; }

    /** Synchronous substrate save identical to original q save block (format 95). */
    public static void saveWorldNow(CellWorld world, OutputStream outputStream) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(outputStream);
        oos.writeInt(95);
        oos.writeDouble(world.M);
        oos.writeInt(world.z);
        world.e.a(oos);
        oos.flush();
        GZIPOutputStream gz = new GZIPOutputStream(outputStream);
        ObjectOutputStream oos2 = new ObjectOutputStream(gz);
        oos2.writeDouble(world.O);
        for (int i = 0; i < world.z; i++) world.x[i].a(oos2);
        oos2.writeInt(world.B);
        for (int i = 0; i < world.B; i++) {
            Food f = world.A[i];
            oos2.writeFloat(f.a); oos2.writeFloat(f.b); oos2.writeFloat(f.c);
            oos2.writeFloat(f.d); oos2.writeFloat(f.e); oos2.writeFloat(f.f);
        }
        oos2.flush();
        oos2.close();
        gz.close();
        oos.close();
    }

    // q helpers
    public static CellWorld worldOf(q q) { return q.r; }
    public static void applyEnv(q q, Environment env) { q.s.a(env); q.t = true; }
    public static void requestSterilize(q q) { q.P = true; }
    public static void requestLoad(q q, InputStream in, int tagIdx) { q.a(in, tagIdx); }
    public static float slowFactor(q q) { return q.C; }
    public static void slowFactor(q q, float v) { q.C = v; }
    public static void tap(q q, double wx, double wy) { q.v = wx; q.w = wy; q.u = true; }
    public static void pointerDown(q q, int id, double wx, double wy) {
        if (q.ac < 200) { q.af[q.ac] = (float) wx; q.ag[q.ac] = (float) wy; q.aj[q.ac] = id; q.ac++; }
    }
    public static void pointerMove(q q, int id, double wx, double wy) {
        if (q.ae < 200) { q.ah[q.ae] = (float) wx; q.ai[q.ae] = (float) wy; q.al[q.ae] = id; q.ae++; }
    }
    public static void pointerUp(q q, int id) { q.a(id); }
    public static void fling(q q, float s, float t) { q.S = s; q.T = t; }
    public static void center(q q, float bx, float by) { q.b = bx; q.c = by; }
    public static void clampView(d view) { view.b(); }
    public static double screenToWorldX(d view, float sx) { return view.a(sx); }
    public static double screenToWorldY(d view, float sy) { return view.b(sy); }

    // n preview helpers
    public static void setPreview(n n, Gene[] genes, double hours, int mode) { n.v = genes; n.u = hours; n.w = mode; }
    public static void previewInvalidate(n n) { if (n != null) n.t = false; }
    public static void previewZoom(n n, float factor) {
        if (n == null) return;
        n.d *= factor;
        if (n.d < 0.5f) n.d = 0.5f;
        if (n.d > 500f) n.d = 500f;
        n.b();
    }
    public static CellWorld previewWorld(n n) { return n.p; }

    private static Field fAq;
    public static Gene[] copyGenomeFromCell(Cell c) {
        if (c == null || c.I == null) return null;
        Gene[] out = new Gene[40];
        for (int i = 0; i < 40; i++) {
            out[i] = new Gene(c.I[i]);
            setGeneFlag(out[i], 4, i == c.D);
        }
        return out;
    }
    public static void setFollow(q q, boolean v) {
        try {
            Field f = q.class.getDeclaredField("aq");
            f.setAccessible(true);
            f.setBoolean(q, v);
        } catch (Exception ignored) {}
    }
    public static boolean isFollowing(q q) {
        try {
            if (fAq == null) { fAq = q.class.getDeclaredField("aq"); fAq.setAccessible(true); }
            return fAq.getBoolean(q);
        } catch (Exception e) { return false; }
    }

    public static void shutdownRenderer(Object renderer) {
        if (renderer == null) return;
        try {
            for (java.lang.reflect.Field f : renderer.getClass().getDeclaredFields()) {
                if (java.util.concurrent.ExecutorService.class.isAssignableFrom(f.getType())) {
                    f.setAccessible(true);
                    java.util.concurrent.ExecutorService es = (java.util.concurrent.ExecutorService) f.get(renderer);
                    if (es != null) es.shutdownNow();
                }
            }
        } catch (Throwable ignored) {}
    }

}
