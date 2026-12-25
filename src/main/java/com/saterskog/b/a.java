package com.saterskog.b;

public final class a {
    public static int a = 0;
    private static long start = System.currentTimeMillis();

    public static void a() {}
    public static void b() {}
    public static void a(Throwable t) { if (t != null) System.err.println("[CellLab] " + t); }
    public static void a(String s, Throwable t) { if (seen.add(s)) System.out.println("[CellLab] " + s); if (t != null) t.printStackTrace(System.out); }
    private static final java.util.Set<String> seen = java.util.Collections.synchronizedSet(new java.util.HashSet<String>());
    public static void a(String s) { if (seen.add(s)) System.out.println("[CellLab] " + s); }
    public static void b(String s) { /* verbose trace hook from original simulation - keep quiet */ }
    public static void c(String s) { System.out.println("[CellLab] " + s); }
    public static long c() { return System.currentTimeMillis(); }
    public static long d() { return System.currentTimeMillis() - start; }
}
