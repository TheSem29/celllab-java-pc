package com.saterskog.cell_lab;

import android.content.Context;
import android.content.res.Resources;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public final class j {
    static ArrayList<a> a = null;
    static boolean[] b = null;
    static String[] c = null;

    public static int a(int i, Context context) throws Resources.NotFoundException {
        a(context);
        int i2 = 0;
        int i3 = 0;
        while (i3 < a.size()) {
            if (i3 != i) {
                int i4 = a.get(i3).i == -1 ? i2 + 1 : i2;
                i3++;
                i2 = i4;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public static int a(String str, Context context) throws Resources.NotFoundException {
        ArrayList<a> arrayListA = a(context);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < arrayListA.size()) {
                if (!arrayListA.get(i2).b.equals(str)) {
                    i = i2 + 1;
                } else {
                    return i2;
                }
            } else {
                return -1;
            }
        }
    }

    static class a {
        int A;
        double B;
        double C;
        String a;
        String b;
        String c;
        String d;
        String e;
        String f;
        String[] g;
        int i;
        int j;
        int l;
        int m;
        int n;
        int o;
        int p;
        int q;
        int r;
        int s;
        int t;
        int u;
        int v;
        int w;
        int x;
        int y;
        int z;
        boolean[] h = new boolean[5];
        int[] k = new int[com.saterskog.cell_lab.h.B.length];

        a() {
        }
    }

    static class XmlParser {
        XmlParser() {
        }

        public static Document a(String str) {
            try {
                DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                InputSource inputSource = new InputSource();
                inputSource.setCharacterStream(new StringReader(str));
                return documentBuilderNewDocumentBuilder.parse(inputSource);
            } catch (IOException e) {
                com.saterskog.b.a.a("Error: " + e.getMessage());
                return null;
            } catch (ParserConfigurationException e2) {
                com.saterskog.b.a.a("Error: " + e2.getMessage());
                return null;
            } catch (SAXException e3) {
                com.saterskog.b.a.a("Error: " + e3.getMessage());
                return null;
            }
        }

        public static String a(Element element, String str) {
            Node nodeItem = element.getElementsByTagName(str).item(0);
            if (nodeItem != null && nodeItem.hasChildNodes()) {
                for (Node firstChild = nodeItem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                    if (firstChild.getNodeType() == 3) {
                        return firstChild.getNodeValue();
                    }
                }
            }
            return "";
        }
    }

    static ArrayList<a> a(Context context) throws Resources.NotFoundException {
        String next;
        if (a == null) {
            a = new ArrayList<>();
            new XmlParser();
            try {
                next = new Scanner(context.getAssets().open("levels.xml")).useDelimiter("\\A").next();
            } catch (IOException e) {
                e.printStackTrace();
                next = null;
            }
            NodeList elementsByTagName = com.saterskog.cell_lab.j.XmlParser.a(next).getElementsByTagName("level");
            String[] stringArray = context.getResources().getStringArray(com.saterskog.cell_lab.R.array.level_strings);
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                a aVar = new a();
                Element element = (Element) elementsByTagName.item(i);
                aVar.b = com.saterskog.cell_lab.j.XmlParser.a(element, "id");
                if (aVar.b.startsWith("tuto")) {
                    aVar.i = Integer.parseInt(aVar.b.substring(4));
                } else {
                    aVar.i = -1;
                }
                for (int i2 = 0; i2 < com.saterskog.cell_lab.h.B.length; i2++) {
                    String strA = com.saterskog.cell_lab.j.XmlParser.a(element, "max-" + com.saterskog.cell_lab.h.values()[i2].toString().toLowerCase(Locale.ENGLISH));
                    if (strA == null || strA.length() == 0) {
                        aVar.k[i2] = -1;
                    } else {
                        aVar.k[i2] = Integer.parseInt(strA);
                    }
                }
                aVar.a = stringArray[(i * 4) + 0];
                aVar.c = stringArray[(i * 4) + 1];
                aVar.d = stringArray[(i * 4) + 2];
                if (aVar.d.length() == 0) {
                    aVar.d = null;
                }
                aVar.e = stringArray[(i * 4) + 3];
                if (aVar.e.length() == 0) {
                    aVar.e = null;
                }
                aVar.f = com.saterskog.cell_lab.j.XmlParser.a(element, "file");
                aVar.g = com.saterskog.cell_lab.j.XmlParser.a(element, "unlocks").split(",");
                if (aVar.g != null && aVar.g[0].length() == 0) {
                    aVar.g = null;
                }
                String strA2 = com.saterskog.cell_lab.j.XmlParser.a(element, "feature");
                if (strA2 != null && strA2.length() != 0) {
                    aVar.j = Integer.parseInt(strA2);
                } else {
                    aVar.j = -1;
                }
                String[] strArrSplit = com.saterskog.cell_lab.j.XmlParser.a(element, "tools").split(",");
                if (strArrSplit != null && strArrSplit.length > 0 && strArrSplit[0].length() != 0) {
                    for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                        if (strArrSplit[i3].equals("cell")) {
                            aVar.h[0] = true;
                        }
                        if (strArrSplit[i3].equals("move")) {
                            aVar.h[1] = true;
                        }
                        if (strArrSplit[i3].equals("remove")) {
                            aVar.h[3] = true;
                        }
                        if (strArrSplit[i3].equals("add")) {
                            aVar.h[2] = true;
                        }
                        if (strArrSplit[i3].equals("info")) {
                            aVar.h[4] = true;
                        }
                    }
                } else {
                    aVar.h[0] = true;
                    aVar.h[4] = true;
                }
                String strA3 = com.saterskog.cell_lab.j.XmlParser.a(element, "difficulty");
                if (strA3 == null || strA3.length() == 0) {
                    aVar.u = 0;
                } else {
                    aVar.u = Integer.parseInt(strA3);
                }
                String strA4 = com.saterskog.cell_lab.j.XmlParser.a(element, "user-cells");
                if (strA4 == null || strA4.length() == 0) {
                    aVar.m = -1;
                } else {
                    aVar.m = Integer.parseInt(strA4);
                }
                String strA5 = com.saterskog.cell_lab.j.XmlParser.a(element, "black-level-cells");
                if (strA5 == null || strA5.length() == 0) {
                    aVar.z = -1;
                } else {
                    aVar.z = Integer.parseInt(strA5);
                }
                String strA6 = com.saterskog.cell_lab.j.XmlParser.a(element, "red-level-cells");
                if (strA6 == null || strA6.length() == 0) {
                    aVar.v = -1;
                } else {
                    aVar.v = Integer.parseInt(strA6);
                }
                String strA7 = com.saterskog.cell_lab.j.XmlParser.a(element, "red-level-cells-min");
                if (strA7 == null || strA7.length() == 0) {
                    aVar.w = -1;
                } else {
                    aVar.w = Integer.parseInt(strA7);
                }
                String strA8 = com.saterskog.cell_lab.j.XmlParser.a(element, "yellow-level-cells");
                if (strA8 == null || strA8.length() == 0) {
                    aVar.x = -1;
                } else {
                    aVar.x = Integer.parseInt(strA8);
                }
                String strA9 = com.saterskog.cell_lab.j.XmlParser.a(element, "yellow-level-cells-min");
                if (strA9 == null || strA9.length() == 0) {
                    aVar.y = -1;
                } else {
                    aVar.y = Integer.parseInt(strA9);
                }
                String strA10 = com.saterskog.cell_lab.j.XmlParser.a(element, "total-cells-min");
                if (strA10 == null || strA10.length() == 0) {
                    aVar.n = -1;
                } else {
                    aVar.n = Integer.parseInt(strA10);
                }
                String strA11 = com.saterskog.cell_lab.j.XmlParser.a(element, "level-cells");
                if (strA11 == null || strA11.length() == 0) {
                    aVar.o = -1;
                } else {
                    aVar.o = Integer.parseInt(strA11);
                }
                String strA12 = com.saterskog.cell_lab.j.XmlParser.a(element, "level-cells-min");
                if (strA12 == null || strA12.length() == 0) {
                    aVar.p = -1;
                } else {
                    aVar.p = Integer.parseInt(strA12);
                }
                String strA13 = com.saterskog.cell_lab.j.XmlParser.a(element, "hybrid-cells-min");
                if (strA13 == null || strA13.length() == 0) {
                    aVar.l = -1;
                } else {
                    aVar.l = Integer.parseInt(strA13);
                }
                String strA14 = com.saterskog.cell_lab.j.XmlParser.a(element, "infected-level-cells");
                if (strA14 == null || strA14.length() == 0) {
                    aVar.s = -1;
                } else {
                    aVar.s = Integer.parseInt(strA14);
                }
                String strA15 = com.saterskog.cell_lab.j.XmlParser.a(element, "infected-level-cells-max");
                if (strA15 == null || strA15.length() == 0) {
                    aVar.t = -1;
                } else {
                    aVar.t = Integer.parseInt(strA15);
                }
                String strA16 = com.saterskog.cell_lab.j.XmlParser.a(element, "place-cells");
                if (strA16 == null || strA16.length() == 0) {
                    aVar.q = 1;
                } else {
                    aVar.q = Integer.parseInt(strA16);
                }
                String strA17 = com.saterskog.cell_lab.j.XmlParser.a(element, "remove-max");
                if (strA17 == null || strA17.length() == 0) {
                    aVar.A = -1;
                } else {
                    aVar.A = Integer.parseInt(strA17);
                }
                String strA18 = com.saterskog.cell_lab.j.XmlParser.a(element, "user-cells-max");
                if (strA18 == null || strA18.length() == 0) {
                    aVar.r = -1;
                } else {
                    aVar.r = Integer.parseInt(strA18);
                }
                String strA19 = com.saterskog.cell_lab.j.XmlParser.a(element, "max-time");
                if (strA19 == null || strA19.length() == 0) {
                    aVar.C = -1.0d;
                } else {
                    aVar.C = Double.parseDouble(strA19);
                }
                String strA20 = com.saterskog.cell_lab.j.XmlParser.a(element, "win-time");
                if (strA20 == null || strA20.length() == 0) {
                    aVar.B = -1.0d;
                } else {
                    aVar.B = Double.parseDouble(strA20);
                }
                a.add(aVar);
            }
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static synchronized boolean a(int i, com.saterskog.cell_lab.CellWorld cellWorld) {
        double dN = cellWorld.N;
        cellWorld.N = cellWorld.M;
        a aVar = a.get(i);
        int userCount = -1, levelCount = -1, hybCount = -1, infCount = -1;
        if (aVar.m != -1 || aVar.r != -1) userCount = cellWorld.b(1);
        if (aVar.o != -1 || aVar.p != -1) levelCount = cellWorld.b(0);
        if (aVar.l != -1) hybCount = cellWorld.b(6);
        if (aVar.s != -1 || aVar.o != -1 || aVar.p != -1) infCount = cellWorld.b(3);
        if (aVar.n != -1 && cellWorld.z < aVar.n) return false;
        if (aVar.m != -1 && userCount < aVar.m) return false;
        if (aVar.r != -1 && userCount > aVar.r) return false;
        if (aVar.o != -1 && levelCount + infCount > aVar.o) return false;
        if (aVar.p != -1 && levelCount + infCount < aVar.p) return false;
        if (aVar.s != -1 && infCount < aVar.s) return false;
        if (aVar.t != -1 && infCount > aVar.t) return false;
        if (aVar.l != -1 && hybCount < aVar.l) return false;
        if (aVar.C != -1.0d && cellWorld.M > aVar.C) return false;
        if (aVar.z != -1 && cellWorld.c() > aVar.z) return false;
        if (aVar.v != -1 && cellWorld.d() > aVar.v) return false;
        if (aVar.w != -1 && cellWorld.d() < aVar.w) return false;
        if (aVar.x != -1 && cellWorld.e() > aVar.x) return false;
        if (aVar.y != -1 && cellWorld.e() < aVar.y) return false;
        cellWorld.N = dN;
        if (aVar.B != -1.0d && cellWorld.M - cellWorld.N < aVar.B) return false;
        return true;
    }

    private static synchronized String[] d(Context context) {
        if (c == null) {
            c = context.fileList();
        }
        return c;
    }

    static synchronized boolean b(String str, Context context) {
        boolean z = true;
        synchronized (j.class) {
            boolean z2 = Calendar.getInstance().get(1) <= 2018;
            String[] strArrD = d(context);
            int length = strArrD.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                String str2 = strArrD[i];
                if (str2.equals(str + ".win") || (z2 && str2.equals("imafilthycheater.substrate"))) {
                    break;
                }
                i++;
            }
        }
        return z;
    }

    private static void e(Context context) {
        b = new boolean[3];
        Iterator<a> it = a(context).iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (b(next.b, context) && next.j != -1) {
                b[next.j] = true;
            }
        }
    }

    static boolean a(Context context, int i) {
        if (i == -1) {
            return true;
        }
        if (b == null) {
            e(context);
        }
        return b[i];
    }

    static synchronized void a() {
        c = null;
    }

    static synchronized boolean b(int i, Context context) {
        return b(a(context).get(i).b, context);
    }

    static synchronized void c(int i, Context context) {
        synchronized (j.class) {
            java.io.ObjectOutputStream oos = null;
            try {
                oos = new java.io.ObjectOutputStream(context.openFileOutput(a.get(i).b + ".win", 0));
                oos.writeInt(0);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            } finally {
                if (oos != null) {
                    try { oos.close(); } catch (java.io.IOException e) { e.printStackTrace(); }
                }
            }
            a();
            e(context);
        }
    }

    static synchronized String d(int i, Context context) {
        return a(context).get(i).c;
    }

    static synchronized String e(int i, Context context) {
        return a(context).get(i).d;
    }

    static synchronized int f(int i, Context context) {
        return a(context).get(i).u;
    }

    static synchronized boolean a(int i, Gene[] geneArr, Context context) {
        boolean z;
        h[] hVarArr = com.saterskog.cell_lab.h.B;
        int length = hVarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                h hVar = hVarArr[i2];
                int i3 = 0;
                int i4 = 0;
                while (i3 < 40) {
                    int i5 = geneArr[i3].s == hVar ? i4 + 1 : i4;
                    i3++;
                    i4 = i5;
                }
                int i6 = a(context).get(i).k[hVar.ordinal()];
                if (i6 != -1 && i4 > i6) {
                    z = false;
                    break;
                }
                i2++;
            } else {
                z = true;
                break;
            }
        }
        return z;
    }

    static synchronized String g(int i, Context context) {
        return a(context).get(i).e;
    }

    static synchronized String[] b(Context context) {
        String[] strArr;
        strArr = new String[a(context).size()];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr[i2] = a.get(i2).a;
        }
        return strArr;
    }

    public static synchronized String h(int i, Context context) {
        return a(context).get(i).f;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean[] i(int i, Context context) {
        synchronized (j.class) {
            if (i == -1) {
                boolean[] res = new boolean[h.B.length];
                for (a item : a(context)) {
                    if (b(item.b, context) && item.g != null) {
                        for (String str : item.g) {
                            res[h.valueOf(str.toUpperCase(Locale.ENGLISH)).ordinal()] = true;
                        }
                    }
                }
                res[h.PHOTOCYTE.ordinal()] = true;
                return res;
            } else {
                ObjectInputStream ois = null;
                try {
                    ois = new ObjectInputStream(context.getAssets().open(h(i, context)));
                    if (ois.readInt() > 95) {
                        throw new RuntimeException("Opening file from different version");
                    }
                    ois.readDouble();
                    ois.readInt();
                    Environment env = new Environment();
                    env.a(ois);
                    return env.t;
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                } finally {
                    if (ois != null) {
                        try { ois.close(); } catch (IOException e) { e.printStackTrace(); }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[Catch: all -> 0x002b, TryCatch #0 {, blocks: (B:6:0x0007, B:11:0x001f, B:8:0x0013, B:10:0x0019), top: B:17:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean[] a(int i) {
        synchronized (j.class) {
            if (i != -1 && a.get(i).h != null) {
                return a.get(i).h;
            }
            boolean[] all = new boolean[5];
            for (int k = 0; k < 5; k++) all[k] = true;
            return all;
        }
    }

    public static synchronized int c(Context context) {
        int i;
        a(context);
        int i2 = 0;
        while (true) {
            if (i2 < a.size()) {
                if (a.get(i2).g != null && !b(i2, context)) {
                    i = i2;
                    break;
                }
                i2++;
            } else {
                i = -1;
                break;
            }
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        r4 = new java.io.ObjectInputStream(r10.openFileInput(com.saterskog.cell_lab.j.a.get(r11).b + ".time"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        if (r4.readInt() == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        com.saterskog.b.a.a("LevelManager time version mismatch.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        r0 = r4.readLong();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r1 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        r1.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized long b(Context context, int i) {
        synchronized (j.class) {
            String name = a(context).get(i).b;
            String target = name + ".time";
            for (String f : d(context)) {
                if (f.equals(target)) {
                    ObjectInputStream ois = null;
                    try {
                        ois = new ObjectInputStream(context.openFileInput(target));
                        int ver = ois.readInt();
                        if (ver != 0) {
                            com.saterskog.b.a.a("LevelManager time version mismatch.");
                        }
                        return ois.readLong();
                    } catch (IOException e) {
                        e.printStackTrace();
                        return 0L;
                    } finally {
                        if (ois != null) {
                            try { ois.close(); } catch (IOException e) { e.printStackTrace(); }
                        }
                    }
                }
            }
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:10:0x0021, B:14:0x005b, B:15:0x005e, B:21:0x0066, B:42:0x008c, B:43:0x008f, B:45:0x0091, B:35:0x0080, B:38:0x0085, B:27:0x0071, B:30:0x0076, B:7:0x000d), top: B:53:0x0005, inners: #3, #4, #6, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(Context context, int i, long j) {
        synchronized (j.class) {
            if (i < 0 || i >= a.size()) {
                com.saterskog.b.a.a("Tried to clock out challenge: " + i);
                return;
            }
            long dt = System.currentTimeMillis() - j;
            long prev = b(context, i);
            String fname = a.get(i).b + ".time";
            ObjectOutputStream oos = null;
            try {
                oos = new ObjectOutputStream(context.openFileOutput(fname, 0));
                oos.writeInt(0);
                oos.writeLong(prev + dt);
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (oos != null) {
                    try { oos.close(); } catch (IOException e) { e.printStackTrace(); }
                }
            }
            a();
        }
    }
}
