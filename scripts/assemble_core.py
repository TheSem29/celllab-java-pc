#!/usr/bin/env python3
"""Assemble clean Java core sources from JADX-raw + verified method bodies (VF / smali)."""
import os, re

JADX = '/home/fedor/celllab-pc/jadx-raw/sources'
VF = '/home/fedor/.cache/celllab-tools/vf-out'
DEST = '/home/fedor/celllab-java-pc/src/main/java'

def replace_method_by_sig(src, sig_prefix, new_code):
    idx = src.index(sig_prefix)
    b = src.index('{', idx)
    depth = 0
    for i in range(b, len(src)):
        if src[i] == '{': depth += 1
        elif src[i] == '}':
            depth -= 1
            if depth == 0:
                return src[:idx] + new_code.strip() + src[i+1:]
    raise RuntimeError('unclosed method ' + sig_prefix)



for d in [f'{DEST}/com/saterskog/cell_lab', f'{DEST}/com/saterskog/b']:
    os.makedirs(d, exist_ok=True)

core_files = ['Cell', 'CellWorld', 'Environment', 'Food', 'Gene', 'Link', 'h', 'u', 'd', 'q', 'n', 'j', 'R', 'e', 'c']
def qualify_enum_h(src):
    return re.sub(r'(?<![.\w])h\.(?!length\b)', 'com.saterskog.cell_lab.h.', src)

for name in core_files:
    s = open(f'{JADX}/com/saterskog/cell_lab/{name}.java', encoding='utf-8').read()
    s = s.replace('/* loaded from: classes.dex */\n', '')
    if name != 'h':
        s = qualify_enum_h(s)
    if name != 'R':
        s = re.sub(r'(?<![.\w])R\.(?=(?:raw|drawable|array|string|color|layout|id)\b)', 'com.saterskog.cell_lab.R.', s)
    if name == 'Gene':
        s = s.replace('(short) (r2.d - 4)', '(short) (this.t[i12].d - 4)')
    if name == 'Link':
        s = s.replace('public final void a(ObjectInputStream objectInputStream, int i) {', 'public final void a(ObjectInputStream objectInputStream, int i) throws java.io.IOException {')
    if name == 'j':
        s = s.replace('import java.io.ObjectOutputStream;', 'import java.io.ObjectInputStream;\nimport java.io.ObjectOutputStream;')
        s = re.sub(r'(?<![.\w])b\.a\(', 'com.saterskog.cell_lab.j.b.a(', s)
        c_sig = 'static synchronized void c(int i, Context context)'
        j_c_method = '''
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
    }'''
        s = replace_method_by_sig(s, c_sig, j_c_method)
    open(f'{DEST}/com/saterskog/cell_lab/{name}.java', 'w', encoding='utf-8').write(s)

for name in ['b', 'd', 'e']:
    s = open(f'{JADX}/com/saterskog/b/{name}.java', encoding='utf-8').read()
    s = s.replace('/* loaded from: classes.dex */\n', '')
    open(f'{DEST}/com/saterskog/b/{name}.java', 'w', encoding='utf-8').write(s)


def replace_method_with_throw(src, exc_fragment, new_method_code):
    marker = 'Method not decompiled: ' + exc_fragment
    idx = src.index(marker)
    prefix = src[:idx]
    matches = list(re.finditer(r'\n    (?:public|private|protected|static)[^\n{]*\{', prefix))
    assert matches, 'method start not found for ' + exc_fragment
    m = matches[-1]
    start = m.start() + 1
    b = src.index('{', start)
    depth = 0
    for j in range(b, len(src)):
        if src[j] == '{': depth += 1
        elif src[j] == '}':
            depth -= 1
            if depth == 0:
                return src[:start] + new_method_code.rstrip() + src[j+1:]
    raise RuntimeError('no closing brace for ' + exc_fragment)

def vf_method(vf_src, decl_sub):
    i = vf_src.index(decl_sub)
    # back up to line start
    ls = vf_src.rfind('\n', 0, i) + 1
    b = vf_src.index('{', i)
    depth = 0
    for j in range(b, len(vf_src)):
        if vf_src[j] == '{': depth += 1
        elif vf_src[j] == '}':
            depth -= 1
            if depth == 0:
                code = vf_src[ls:j+1]
                return code
    raise RuntimeError('no end ' + decl_sub)

# 1) Cell.a(int, int)
p = f'{DEST}/com/saterskog/cell_lab/Cell.java'
s = open(p, encoding='utf-8').read()
cell_a = '''    public final float a(int i, int i2) {
        Gene.a aVar = this.I[this.D].t[i];
        float f;
        if (aVar.e != 0) {
            float val = 0.0f;
            if (aVar.d < 4) {
                val = this.U[aVar.d + i2];
            } else {
                switch (aVar.d) {
                    case 4: val = (float) (this.w / 0.36d); break;
                    case 5: val = (float) (this.o * 0.004166666666666667d); break;
                    case 6: val = (float) this.p; break;
                    case 7: val = this.C / 20.0f; break;
                    default: break;
                }
            }
            if (aVar.e == 1) {
                f = val * aVar.a + aVar.b;
            } else {
                f = val < aVar.c ? aVar.a : aVar.b;
            }
        } else {
            f = aVar.b;
        }
        if (f < -1.0f) f = -1.0f;
        if (f > 1.0f) f = 1.0f;
        return (f + 1.0f) * ((Gene.y[i] - Gene.x[i]) * 0.5f) + Gene.x[i];
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.Cell.a(int, int):float', cell_a)
open(p, 'w', encoding='utf-8').write(s)

# 2) CellWorld 4 methods from VF with enum mapping
vf_src = open(f'{VF}/CellWorld.java', encoding='utf-8').read()
enum_map = {'a':'PHAGOCYTE','b':'FLAGELLOCYTE','c':'PHOTOCYTE','d':'DEVOROCYTE','e':'LIPOCYTE','f':'KERATINOCYTE',
            'g':'BUOYOCYTE','h':'GLUEOCYTE','i':'VIROCYTE','j':'NITROCYTE','k':'STEREOCYTE','l':'SENSEOCYTE',
            'm':'MYOCYTE','n':'NEUROCYTE','o':'SECROCYTE','p':'STEMOCYTE','q':'GAMETE','r':'CILIOCYTE'}
p = f'{DEST}/com/saterskog/cell_lab/CellWorld.java'
s = open(p, encoding='utf-8').read()
cw_specs = [
    ('private void b(double var1)', 'com.saterskog.cell_lab.CellWorld.b(double):void'),
    ('private void d(int var1)', 'com.saterskog.cell_lab.CellWorld.d(int):void'),
    ('private void e(double var1)', 'com.saterskog.cell_lab.CellWorld.e(double):void'),
    ('private void g(double var1)', 'com.saterskog.cell_lab.CellWorld.g(double):void'),
]
for vdecl, exc in cw_specs:
    code = vf_method(vf_src, vdecl)
    code = re.sub(r'\bh\.([a-r])\b', lambda m: 'h.' + enum_map[m.group(1)], code)
    # indent to 4 spaces style (cosmetic)
    lines = code.splitlines()
    indented = [lines[0]] + ['    ' + l if l.strip() else '' for l in lines[1:]]
    code = '\n'.join(indented)
    s = replace_method_with_throw(s, exc, code)
s = s.replace('switch (2.a[', 'switch (Cell.AnonymousClass2.a[')
open(p, 'w', encoding='utf-8').write(s)

# 3) j 5 methods exact from smali
p = f'{DEST}/com/saterskog/cell_lab/j.java'
s = open(p, encoding='utf-8').read()
# write exact without dummy
j_win = '''    static synchronized boolean a(int i, com.saterskog.cell_lab.CellWorld cellWorld) {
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
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.j.a(int, com.saterskog.cell_lab.CellWorld):boolean', j_win)

j_i = '''    public static synchronized boolean[] i(int i, Context context) {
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
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.j.i(int, android.content.Context):boolean[]', j_i)

j_a1 = '''    public static synchronized boolean[] a(int i) {
        synchronized (j.class) {
            if (i != -1 && a.get(i).h != null) {
                return a.get(i).h;
            }
            boolean[] all = new boolean[5];
            for (int k = 0; k < 5; k++) all[k] = true;
            return all;
        }
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.j.a(int):boolean[]', j_a1)

j_b = '''    public static synchronized long b(Context context, int i) {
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
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.j.b(android.content.Context, int):long', j_b)

j_a3 = '''    public static synchronized void a(Context context, int i, long j) {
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
    }'''
s = replace_method_with_throw(s, 'com.saterskog.cell_lab.j.a(android.content.Context, int, long):void', j_a3)
open(p, 'w', encoding='utf-8').write(s)
print('Core assembled OK')

# ---- Final cleanups on patched core files ----
cw_p = f'{DEST}/com/saterskog/cell_lab/CellWorld.java'
m = open(cw_p, encoding='utf-8').read()
# Fix d(int) (already replaced by VF method in file) local var type merges
di = m.index('private void d(int var1)')
db = m.index('{', di)
dd = 0
for dj in range(db, len(m)):
    if m[dj] == '{': dd += 1
    elif m[dj] == '}':
        dd -= 1
        if dd == 0:
            dend = dj + 1
            break
dmethod = m[di:dend]
# split secretion tail where var195 is reused as int
pos1 = dmethod.index('if (var226 == 3')
pos2 = dmethod.index('var195 = 0;', pos1)
head, tail = dmethod[:pos2], dmethod[pos2:]
tail = 'var195i = 0;' + tail[len('var195 = 0;'):]
tail = re.sub(r'\bvar195\b', 'var195i', tail)
j0 = head.index('boolean var195;')
h1, h2 = head[:j0], head[j0:]
h2 = re.sub(r'\bvar195\b', 'var195b', h2).replace('var195b = 1;', 'var195b = true;').replace('var195b = 0;', 'var195b = false;')
head2 = h1 + h2
i0 = head2.index('boolean var192;')
i1 = head2.index('for (int var207 = 0;', i0)
seg192 = head2[i0:i1].replace('boolean var192;', 'boolean var192b;')
seg192 = seg192.replace('var192 = 1;', 'var192b = true;').replace('var192 = 0;', 'var192b = false;')
seg192 = re.sub(r'\bvar192\b', 'var192b', seg192).replace('(boolean)var192b', 'var192b')
# remaining var192 outside i0:i1 are int loop counter (lines 1533-1546)
head2 = head2[:i0] + seg192 + head2[i1:]
# rename remaining var192 (int counter) to var192i and declare it
head2 = re.sub(r'\bvar192\b', 'var192i', head2)
dmethod = h2  # placeholder unused
dmethod = head2 + tail
dmethod = dmethod.replace('{', '{\n      int var192i, var195i;\n      boolean var209, var205, var194, var214, var186, var188;', 1)
dmethod = dmethod.replace('this.a(null)', 'this.a((Cell) null)')
m = m[:di] + dmethod + m[dend:]
m = m.replace('this.a(null)', 'this.a((Cell) null)')
# g(double) random generator type collision with com.saterskog.cell_lab.d
m = m.replace('d var29 = this.Y;', 'com.saterskog.b.d var29 = this.Y;')
open(cw_p, 'w', encoding='utf-8').write(m)

# d.java abstract method throws + t class shadowing
d_p = f'{DEST}/com/saterskog/cell_lab/d.java'
ds = open(d_p, encoding='utf-8').read()
ds = ds.replace('protected abstract void a(float[] fArr);', 'protected abstract void a(float[] fArr) throws Exception;')
ds = ds.replace('a(this.m);', 'try { a(this.m); } catch (Exception ex) { ex.printStackTrace(); }')
ds = ds.replace('t.b(', 'com.saterskog.cell_lab.t.b(')
open(d_p, 'w', encoding='utf-8').write(ds)

# q.java fixes
q_p = f'{DEST}/com/saterskog/cell_lab/q.java'
qs = open(q_p, encoding='utf-8').read()
qs = re.sub(r'(?<![.\w])t\.(?=[ab]\()', 'com.saterskog.cell_lab.t.', qs)
qs = re.sub(r'(?<![.\w])j\.(?=[abc]\()', 'com.saterskog.cell_lab.j.', qs)
qs = qs.replace('q.a(q.this,', 'com.saterskog.cell_lab.q.a(q.this,')
qs = qs.replace('(float) (r1[i] +', '(float) (this.D[i] +')
# q implements Renderer -> make a(float[]) public to match protected in d? d is package-private abstract protected; widening is fine
qs = qs.replace('public final void a(float[] fArr) throws', 'public final void a(float[] fArr) throws')
old_loop_q = """int i10 = 0;
        while (true) {
            int i11 = i10;
            if (i11 >= 4) {
                break;
            }
            int i12 = 0;
            while (true) {
                int i13 = i12;
                if (i13 < 4) {
                    this.K[(i13 * 4) + i11] = 0.0f;
                    for (int i14 = 0; i14 < 4; i14++) {
                        float[] fArr2 = this.K;
                        int i15 = (i13 * 4) + i11;
                        fArr2[i15] = fArr2[i15] + (this.L[(i13 * 4) + i14] * fArr[(i14 * 4) + i11]);
                    }
                    i12 = i13 + 1;
                }
            }
            i10 = i11 + 1;
        }"""
new_loop_q = """for (int i11 = 0; i11 < 4; i11++) {
            for (int i13 = 0; i13 < 4; i13++) {
                this.K[(i13 * 4) + i11] = 0.0f;
                for (int i14 = 0; i14 < 4; i14++) {
                    this.K[(i13 * 4) + i11] += this.L[(i13 * 4) + i14] * fArr[(i14 * 4) + i11];
                }
            }
        }"""
assert old_loop_q in qs
qs = qs.replace(old_loop_q, new_loop_q)
open(q_p, 'w', encoding='utf-8').write(qs)

# com.saterskog.b.c glGetProgramiv overload fix
bc_p = f'{DEST}/com/saterskog/b/c.java'
bcs = open(bc_p, encoding='utf-8').read()
if 'glGetProgramiv(prog, 35714, ok, 0)' in bcs:
    bcs = bcs.replace('org.lwjgl.opengl.GL20.glGetProgramiv(prog, 35714, ok, 0);',
                      'java.nio.IntBuffer ib = java.nio.ByteBuffer.allocateDirect(16).order(java.nio.ByteOrder.nativeOrder()).asIntBuffer(); ib.put(0); ib.position(0); org.lwjgl.opengl.GL20.glGetProgramiv(prog, 35714, ib); ok[0] = ib.get(0);')
    open(bc_p, 'w', encoding='utf-8').write(bcs)

# j.java inner class b renamed to XmlParser to avoid field b shadowing
j_p = f'{DEST}/com/saterskog/cell_lab/j.java'
js = open(j_p, encoding='utf-8').read()
cls_i = js.index('    static class b {')
cls_end = js.index('\n    }\n', cls_i) + len('\n    }\n')
cls_txt = js[cls_i:cls_end]
cls_txt = cls_txt.replace('static class b {', 'static class XmlParser {', 1).replace('\n        b() {', '\n        XmlParser() {')
js = js[:cls_i] + cls_txt + js[cls_end:]
js = js.replace('com.saterskog.cell_lab.j.b.a(', 'com.saterskog.cell_lab.j.XmlParser.a(')
js = js.replace('new b();', 'new XmlParser();')
open(j_p, 'w', encoding='utf-8').write(js)


# FIX_CELLWORLD_GAMETE_OVERLAP_LOOP: JADX emitted `while (true)` without break in overlap pass `i()`.
import pathlib
cw_path = pathlib.Path(DEST) / 'com/saterskog/cell_lab/CellWorld.java'
cw_s = cw_path.read_text(encoding='utf-8')
_start = cw_s.index('    private void i() {')
_end = cw_s.index('    private void d(double d) {', _start)
seg = cw_s[_start:_end]
old_head = (
    "    private void i() {\n"
    "        for (int i = 0; i < this.z; i++) {\n"
    "            Cell cell = this.x[i];\n"
    "            cell.B = 0;\n"
    "            int i2 = 0;\n"
    "            while (true) {\n"
    "                int i3 = i2;\n"
    "                if (i3 < 4) {"
)
assert old_head in seg, "old_head not found in i()"
new_head = (
    "    private void i() {\n"
    "        for (int i = 0; i < this.z; i++) {\n"
    "            Cell cell = this.x[i];\n"
    "            cell.B = 0;\n"
    "            for (int i2 = 0; i2 < 4; i2++) {\n"
    "                int i3 = i2;"
)
seg2 = seg.replace(old_head, new_head, 1)
old_tail = (
    "                    i2 = i3 + 1;\n"
    "                }\n"
    "            }\n"
    "        }\n"
    "    }"
)
assert old_tail in seg2, "old_tail not found in i()"
seg2 = seg2.replace(old_tail, "            }\n        }\n    }", 1)
cw_s = cw_s[:_start] + seg2 + cw_s[_end:]
cw_path.write_text(cw_s, encoding='utf-8')
print("Applied i() loop fix OK")

# Restore VF geometry primitive builder a(float,float,float,float) + CW_SWITCH_2
vf_src_full = open(f'{VF}/CellWorld.java', encoding='utf-8').read()
geom_code = vf_method(vf_src_full, 'public final void a(float var1, float var2, float var3, float var4)')
geom_code = re.sub(r'\bh\.([a-r])\b', lambda m: 'h.' + enum_map[m.group(1)], geom_code)
geom_code = geom_code.replace('com.saterskog.cell_lab.CellWorld.2.a', 'CW_SWITCH_2').replace('switch (2.a[', 'switch (CW_SWITCH_2[').replace('CellWorld.2.a', 'CW_SWITCH_2').replace('com.saterskog.cell_lab.CW_SWITCH_2', 'CW_SWITCH_2')
geom_code = geom_code.replace('byte var112', 'int var112').replace('.a(var44.A[1])', '.compareTo(var44.A[1])')
geom_code = geom_code.replace('compareTo(u)', 'compareTo(u)')
geom_code = re.sub(r'(var\d+\.A\[0\])\.a\((var\d+\.A\[1\])\)', r'\1.compareTo(\2)', geom_code)
g_lines = geom_code.splitlines()
geom_code = '\n'.join([g_lines[0]] + ['    ' + l if l.strip() else '' for l in g_lines[1:]])

cw_s = cw_path.read_text(encoding='utf-8')
cw_s = replace_method_by_sig(cw_s, 'public final void a(float f, float f2, float f3, float f4)', geom_code)
cw_s = qualify_enum_h(cw_s)

sw2 = """    static final int[] CW_SWITCH_2 = new int[com.saterskog.cell_lab.h.B.length];
    static {
        CW_SWITCH_2[com.saterskog.cell_lab.h.LIPOCYTE.ordinal()] = 1;
        CW_SWITCH_2[com.saterskog.cell_lab.h.SECROCYTE.ordinal()] = 2;
        CW_SWITCH_2[com.saterskog.cell_lab.h.PHOTOCYTE.ordinal()] = 3;
        CW_SWITCH_2[com.saterskog.cell_lab.h.GAMETE.ordinal()] = 4;
        CW_SWITCH_2[com.saterskog.cell_lab.h.NEUROCYTE.ordinal()] = 5;
        CW_SWITCH_2[com.saterskog.cell_lab.h.STEREOCYTE.ordinal()] = 6;
        CW_SWITCH_2[com.saterskog.cell_lab.h.SENSEOCYTE.ordinal()] = 7;
        CW_SWITCH_2[com.saterskog.cell_lab.h.MYOCYTE.ordinal()] = 8;
        CW_SWITCH_2[com.saterskog.cell_lab.h.STEMOCYTE.ordinal()] = 9;
    }
"""
anchor = 'public class CellWorld implements Parcelable {'
if 'CW_SWITCH_2 =' not in cw_s:
    pos = cw_s.index(anchor) + len(anchor)
    cw_s = cw_s[:pos] + '\n' + sw2 + cw_s[pos:]
cw_path.write_text(cw_s, encoding='utf-8')
print('Applied VF geometry builder fix OK')

# RESTORED_TAIL_N_AND_J
n_path = f'{DEST}/com/saterskog/cell_lab/n.java'
ns = open(n_path, encoding='utf-8').read()
n_start = ns.index('        float[] fArr3 = new float[16];') + len('        float[] fArr3 = new float[16];\n')
n_end = ns.index('        if (!this.t) {', n_start)
ns = ns[:n_start] + """        for (int i2 = 0; i2 < 4; i2++) {
            for (int i4 = 0; i4 < 4; i4++) {
                fArr3[(i4 * 4) + i2] = 0.0f;
                for (int i5 = 0; i5 < 4; i5++) {
                    fArr3[(i4 * 4) + i2] += fArr2[(i4 * 4) + i5] * fArr[(i5 * 4) + i2];
                }
            }
        }
""" + ns[n_end:]
open(n_path, 'w', encoding='utf-8').write(ns)

js = open(j_p, encoding='utf-8').read()
js = js.replace('public static Document a(String str) throws ParserConfigurationException {', 'public static Document a(String str) {')
open(j_p, 'w', encoding='utf-8').write(js)
js = open(j_p, encoding='utf-8').read()
old_jb = """        strArr = new String[a(context).size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < strArr.length) {
                strArr[i2] = a.get(i2).a;
                i = i2 + 1;
            }
        }
        return strArr;"""
if old_jb in js:
    js = js.replace(old_jb, """        strArr = new String[a(context).size()];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr[i2] = a.get(i2).a;
        }
        return strArr;""")
    open(j_p, 'w', encoding='utf-8').write(js)
print('Applied n and j tail fixes OK')

# Fix 3 JADX-decompiled missing break statements in q.java (verified against smali q.d() and q.a([F)V)
q_path = f'{DEST}/com/saterskog/cell_lab/q.java'
qs = open(q_path, encoding='utf-8').read()

old_b1 = """                            d = d6;
                            d2 = d5;
                            d3 = d4;
                        }
                    }"""
new_b1 = """                            d = d6;
                            d2 = d5;
                            d3 = d4;
                            break;
                        }
                    }"""
assert old_b1 in qs, 'q loop1 anchor missing'
qs = qs.replace(old_b1, new_b1, 1)

old_b2 = """                                this.Z[i2] = true;
                                this.ab++;
                            }
                        }
                    }"""
new_b2 = """                                this.Z[i2] = true;
                                this.ab++;
                            }
                            break;
                        }
                    }"""
assert old_b2 in qs, 'q loop2 anchor missing'
qs = qs.replace(old_b2, new_b2, 1)

old_b3 = """                        } else if (this.r.a(i4 + 100) == -1) {
                            this.Z[i4] = false;
                            this.ab--;
                        } else {
                            this.U[i4] = this.ah[i3];
                            this.V[i4] = this.ai[i3];
                        }"""
new_b3 = """                        } else if (this.r.a(i4 + 100) == -1) {
                            this.Z[i4] = false;
                            this.ab--;
                            break;
                        } else {
                            this.U[i4] = this.ah[i3];
                            this.V[i4] = this.ai[i3];
                            break;
                        }"""
assert old_b3 in qs, 'q loop3 anchor missing'
qs = qs.replace(old_b3, new_b3, 1)
open(q_path, 'w', encoding='utf-8').write(qs)
print('Applied q.java 3 smali break fixes OK')
