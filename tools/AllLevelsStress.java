package com.saterskog.cell_lab;

import android.app.Activity;
import java.io.*;
import java.util.*;

public class AllLevelsStress {
    static String fileOf(Activity ctx, int i) {
        return j.h(i, ctx);
    }

    public static void main(String[] args) throws Exception {
        Activity ctx = new Activity();
        int n = j.a(ctx).size();
        System.out.println("Testing " + n + " levels...");
        int failed = 0;
        for (int idx = 0; idx < n; idx++) {
            String file = fileOf(ctx, idx);
            byte[] data;
            try (InputStream in = ctx.getAssets().open(file)) { data = in.readAllBytes(); }
            Environment env = new Environment();
            try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
                ois.readInt(); ois.readDouble(); ois.readInt(); env.a(ois);
            }
            final CellWorld world = new CellWorld(false, env);
            final Throwable[] err = new Throwable[1];
            Thread t = new Thread(() -> {
                try {
                    world.a(new ByteArrayInputStream(data));
                    for (int s = 0; s < 150; s++) {
                        world.b(true, 1.0d);
                        world.a(1.0d);
                    }
                } catch (Throwable ex) { err[0] = ex; }
            }, "sim-" + idx);
            t.setDaemon(true);
            long t0 = System.nanoTime();
            t.start();
            t.join(5000);
            long ms = (System.nanoTime() - t0) / 1_000_000;
            if (t.isAlive()) {
                System.out.println("HANG idx=" + idx + " file=" + file);
                for (StackTraceElement st : t.getStackTrace()) {
                    if (st.getClassName().contains("cell_lab")) System.out.println("   at " + st);
                }
                failed++;
            } else if (err[0] != null) {
                System.out.println("ERR idx=" + idx + " file=" + file + " -> " + err[0]);
                err[0].printStackTrace(System.out);
                failed++;
            } else {
                if (idx % 10 == 0 || ms > 1500 || world.z > 0) {
                    System.out.printf("OK idx=%d %-28s z=%d B=%d t=%.1f ms=%d win=%s%n", idx, file, world.z, world.B, world.M, ms, j.a(idx, world));
                }
            }
        }
        // Sandbox reproduction test: place one phagocyte cell in default sandbox environment and simulate
        Environment senv = new Environment();
        senv.g = 60.0; senv.a = 10.5; senv.b = 0.25; senv.q = 0.03; senv.n = 0.3f; senv.z = 1.0;
        senv.r = 1000; senv.s = 3500; senv.k = 1.0;
        boolean[] pool = j.i(-1, ctx);
        for (int i = 0; i < 18; i++) senv.t[i] = pool[i] && (i == 0 || i == 1);
        if (!senv.t[0]) senv.t[0] = true;
        CellWorld sw = new CellWorld(false, senv);
        Cell c = new Cell();
        c.b = 0; c.c = 0; c.p = 1.0; c.T = -1; c.w = 0.288; c.d = Math.sqrt(c.w/400.0);
        c.I = new Gene[40];
        for (int i = 0; i < 40; i++) { c.I[i] = new Gene(); c.I[i].p = (i == 0); c.I[i].b = 0.252f; c.I[i].s = h.PHAGOCYTE; c.I[i].i = i; c.I[i].j = i; c.I[i].o = true; }
        c.D = 0; c.E = 1; c.J[3] = 1.0f; c.J[0] = 0.8f;
        for (int i = 0; i < 4; i++) c.U[i] = 0.01f;
        sw.a(c);
        long st0 = System.nanoTime();
        for (int s = 0; s < 5000; s++) { sw.b(true, 1.0d); sw.a(1.0d); }
        System.out.printf("SANDBOX: after %.1f sim hours -> cells=%d food=%d (wall %d ms)%n", sw.M, sw.z, sw.B, (System.nanoTime()-st0)/1_000_000);
        System.out.println("FAILED LEVELS=" + failed);
    }
}
