package com.saterskog.cell_lab;

import android.app.Activity;
import java.io.*;
import java.util.ArrayList;

public class HeadlessTest {
    public static void main(String[] args) throws Exception {
        Activity ctx = new Activity();
        ArrayList<j.a> levels = j.a(ctx);
        System.out.println("Parsed levels=" + levels.size());
        for (int idx : new int[]{0, 1, 2, 5, 10, 20, 40, 69}) {
            j.a a = levels.get(idx);
            String file = j.h(idx, ctx);
            byte[] data;
            try (InputStream in = ctx.getAssets().open(file)) { data = in.readAllBytes(); }
            Environment env = new Environment();
            try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
                int ver = ois.readInt();
                double t = ois.readDouble();
                int z = ois.readInt();
                env.a(ois);
                System.out.println("Header idx=" + idx + " ver=" + ver + " cells=" + z + " time=" + t + " env.r=" + env.r + " env.s=" + env.s + " env.k=" + env.k);
            }
            CellWorld world = new CellWorld(false, env);
            int v;
            try (InputStream in = new ByteArrayInputStream(data)) { v = world.a(in); }
            int z0 = world.z;
            long t0 = System.nanoTime();
            for (int s = 0; s < 200; s++) {
                world.b(true, 1.0d);
                world.a(1.0d);
            }
            long dt = (System.nanoTime() - t0) / 1000000;
            System.out.println("Loaded idx=" + idx + " " + a.a + " ver=" + v + " cells " + z0 + " -> " + world.z + " B=" + world.B + " time=" + String.format("%.2f", world.M) + " win=" + j.a(idx, world) + " sim200ms=" + dt);
        }
        System.out.println("HEADLESS OK");
    }
}
