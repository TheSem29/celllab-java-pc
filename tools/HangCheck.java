package com.saterskog.cell_lab;

import android.app.Activity;
import java.io.*;
import java.util.Map;

public class HangCheck {
    public static void main(String[] args) throws Exception {
        Activity ctx = new Activity();
        String file = args.length > 0 ? args[0] : "level2.substrate";
        byte[] data;
        try (InputStream in = ctx.getAssets().open(file)) { data = in.readAllBytes(); }
        Environment env = new Environment();
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            ois.readInt(); ois.readDouble(); ois.readInt(); env.a(ois);
        }
        final CellWorld world = new CellWorld(false, env);
        try (InputStream in = new ByteArrayInputStream(data)) {
            System.out.println("loading...");
            int v = world.a(in);
            System.out.println("loaded ver=" + v + " z=" + world.z);
        }
        Thread watchdog = new Thread(() -> {
            try { Thread.sleep(12000); } catch (InterruptedException e) { return; }
            System.err.println("=== WATCHDOG DUMP ===");
            for (Map.Entry<Thread, StackTraceElement[]> e : Thread.getAllStackTraces().entrySet()) {
                if (e.getKey().getName().contains("main") || e.getKey().getName().contains("pool")) {
                    System.err.println("THREAD " + e.getKey().getName() + " state=" + e.getKey().getState());
                    for (StackTraceElement st : e.getValue()) System.err.println("  at " + st);
                }
            }
            System.exit(2);
        });
        watchdog.setDaemon(true);
        watchdog.start();
        for (int i = 0; i < 200; i++) {
            System.out.println("step " + i + " z=" + world.z);
            world.b(true, 1.0d);
            world.a(1.0d);
        }
        System.out.println("DONE z=" + world.z);
        System.exit(0);
    }
}
