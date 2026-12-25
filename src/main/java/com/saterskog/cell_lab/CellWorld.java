package com.saterskog.cell_lab;

import android.content.Context;
import android.opengl.GLES20;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

public class CellWorld implements Parcelable {
    static final int[] CW_SWITCH_2 = new int[com.saterskog.cell_lab.h.B.length];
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

    Food[] A;
    int B;
    int C;
    int[][] D;
    int[] E;
    public float F;
    public float G;
    public float H;
    public boolean I;
    final Link[] J;
    final int[] K;
    public boolean L;
    double M;
    double N;
    double O;
    double P;
    double Q;
    int R;
    int S;
    double T;
    boolean U;
    public int V;
    public int W;
    int X;
    public com.saterskog.b.d Y;
    private final int Z;
    private int[] aA;
    private int[] aB;
    private int aC;
    private int aD;
    private int aE;
    private int aF;
    private int aG;
    private int aH;
    private int aI;
    private int aJ;
    private int aK;
    private int aL;
    private int aM;
    private int aN;
    private int aO;
    private int aP;
    private int[] aQ;
    private int aR;
    private int aS;
    private int aT;
    private int aU;
    private int[][] aV;
    private int[] aW;
    private int aX;
    private int[] aY;
    private int[] aZ;
    private final int aa;
    private int ab;
    private int ac;
    private final float[] ad;
    private final float[] ae;
    private final float[] af;
    private final float[] ag;
    private final float[] ah;
    private final float[] ai;
    private final float[] aj;
    private final float[] ak;
    private final float[] al;
    private final float[] am;
    private final float[] an;
    private final float[] ao;
    private int ap;
    private final short[] aq;
    private int ar;
    private int as;
    private int at;
    private int[] au;
    private int[] av;
    private int[] aw;
    private int[] ax;
    private int[] ay;
    private int[] az;
    private int[][] ba;
    private short[][] bb;
    private int[] bc;
    private final int bd;
    private int be;
    private int bf;
    private boolean bg;
    private int bh;
    private int bi;
    final int d;
    final Environment e;
    ByteBuffer f;
    ByteBuffer g;
    ByteBuffer h;
    ByteBuffer i;
    ByteBuffer j;
    FloatBuffer k;
    FloatBuffer l;
    FloatBuffer m;
    FloatBuffer n;
    FloatBuffer o;
    ShortBuffer p;
    final int[][] q;
    final int[][] r;
    final int[][] s;
    final int[][] t;
    final int[] u;
    final double[] v;
    final double[] w;
    Cell[] x;
    e[] y;
    int z;
    static final double a = Math.sqrt(2.0d);
    static final double b = Math.sqrt(3.0d) / 4.0d;
    static final double c = 2.0d / Math.sqrt(Math.sqrt(2.0d) + 2.0d);
    public static final Parcelable.Creator<CellWorld> CREATOR = new Parcelable.Creator<CellWorld>() { // from class: com.saterskog.cell_lab.CellWorld.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CellWorld[] newArray(int i) {
            return new CellWorld[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CellWorld createFromParcel(Parcel parcel) {
            return new CellWorld(parcel);
        }
    };

    public static long a(Environment environment) {
        long jMin = (Math.min(206, (int) ((environment.k / 0.03d) - 0.1d)) / 2) * 2;
        long j = (jMin + 2) * (2 + jMin) * 203 * 4;
        long jMin2 = Math.min(207, (int) ((2.0d * environment.k) / 0.36d));
        long j2 = (jMin2 + 2) * (2 + jMin2) * 404 * 6;
        long j3 = (28 * environment.r * 4) + (56 * environment.r * 4) + (28 * environment.r * 4) + (56 * environment.r * 4) + (21 * environment.r * 4) + (environment.s * 6 * 2) + (environment.s * 6 * 2) + (environment.s * 6 * 4);
        int i = environment.r / 4;
        return j + (environment.r * 24320) + (environment.s * 40) + j2 + ((j3 + (i * 6 * 4) + (i * 6 * 2) + (i * 6 * 4) + (environment.r * 12 * 7) + (environment.r * 6 * 7)) * 8);
    }

    public CellWorld(boolean z, Environment environment) {
        this.e = new Environment();
        this.ac = 202;
        this.v = new double[9];
        this.w = new double[9];
        this.D = new int[com.saterskog.cell_lab.h.B.length + 1][];
        this.E = new int[com.saterskog.cell_lab.h.B.length + 1];
        this.H = -1.0f;
        this.I = false;
        this.J = new Link[20];
        this.be = 0;
        this.bf = 0;
        this.N = 0.0d;
        this.O = 1.5707963267948966d;
        this.Y = new com.saterskog.b.d();
        this.bg = z;
        if (!z) {
            this.d = environment.r;
            this.aa = environment.s;
            this.ab = this.d / 10;
        } else {
            this.d = 100;
            this.aa = 0;
        }
        this.ac = (this.d + 3) / 4;
        if (this.e == null) {
            com.saterskog.b.a.a("changeEnvironment: env is null");
        }
        if (environment == null) {
            com.saterskog.b.a.a("changeEnvironment: e is null");
        }
        this.e.a(environment);
        this.Z = (Math.min(206, (int) ((this.e.k / 0.03d) - 0.1d)) / 2) * 2;
        this.bd = Math.min(207, (int) ((2.0d * this.e.k) / 0.36d));
        if (0.06d >= (this.e.k * 2.0d) / this.Z) {
            com.saterskog.b.a.a("skit:Too large Cell.MAX_R for grid.");
        }
        this.K = new int[this.d + 3];
        this.x = new Cell[this.d];
        for (int i = 0; i < this.d; i++) {
            this.x[i] = new Cell();
        }
        this.z = 0;
        if (z) {
            this.A = null;
        } else {
            this.A = new Food[this.aa];
            for (int i2 = 0; i2 < this.aa; i2++) {
                this.A[i2] = new Food();
            }
        }
        this.B = 0;
        this.y = new e[this.ac];
        for (int i3 = 0; i3 < this.ac; i3++) {
            this.y[i3] = new e();
        }
        this.C = 0;
        this.M = 0.0d;
        for (int i4 = 0; i4 < 20; i4++) {
            this.J[i4] = new Link();
        }
        this.aV = new int[(this.Z + 2) * (this.Z + 2)][];
        this.aW = new int[(this.Z + 2) * (this.Z + 2)];
        for (int i5 = 0; i5 < (this.Z + 2) * (this.Z + 2); i5++) {
            this.aV[i5] = new int[203];
            this.aW[i5] = 0;
        }
        this.ba = new int[(this.bd + 2) * (this.bd + 2)][];
        this.bb = new short[(this.bd + 2) * (this.bd + 2)][];
        this.bc = new int[(this.bd + 2) * (this.bd + 2)];
        for (int i6 = 0; i6 < (this.bd + 2) * (this.bd + 2); i6++) {
            this.ba[i6] = new int[404];
            this.bb[i6] = new short[404];
            this.bc[i6] = 0;
        }
        this.aY = new int[this.d * 20];
        this.aZ = new int[this.d * 20];
        int i7 = this.bg ? 2 : 1;
        this.ad = new float[this.d * 28 * 4 * i7];
        this.ae = new float[this.d * 56 * 4 * i7];
        this.af = new float[this.d * 28 * 4 * i7];
        this.ag = new float[this.d * 56 * 4 * i7];
        this.aq = new short[i7 * this.d * 21 * 4];
        this.ah = new float[this.aa * 6 * 2];
        this.ai = new float[this.aa * 6 * 2];
        this.aj = new float[this.aa * 6 * 4];
        this.ak = new float[this.ac * 6 * 4];
        this.al = new float[this.ac * 6 * 2];
        this.am = new float[this.ac * 6 * 4];
        this.an = new float[this.d * 12 * 7];
        this.ao = new float[this.d * 6 * 7];
        this.f = ByteBuffer.allocateDirect(Math.max(this.ad.length, Math.max(this.ah.length, Math.max(this.ak.length, this.an.length))) * 4).order(ByteOrder.nativeOrder());
        this.l = this.f.asFloatBuffer();
        this.g = ByteBuffer.allocateDirect(Math.max(this.af.length, Math.max(this.ai.length, this.al.length)) * 4).order(ByteOrder.nativeOrder());
        this.m = this.g.asFloatBuffer();
        this.h = ByteBuffer.allocateDirect(Math.max(this.ae.length, this.ao.length) * 4).order(ByteOrder.nativeOrder());
        this.n = this.h.asFloatBuffer();
        this.i = ByteBuffer.allocateDirect(Math.max(this.ag.length, Math.max(this.am.length, this.aj.length)) * 4).order(ByteOrder.nativeOrder());
        this.o = this.i.asFloatBuffer();
        this.j = ByteBuffer.allocateDirect(this.aq.length * 2).order(ByteOrder.nativeOrder());
        this.p = this.j.asShortBuffer();
        this.u = new int[(this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length];
        this.q = new int[(this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length][];
        this.r = new int[(this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length][];
        this.s = new int[(this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length][];
        this.t = new int[(this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length][];
        int i8 = 0;
        while (true) {
            if (i8 >= (this.bg ? 1 : 0) + com.saterskog.cell_lab.h.B.length) {
                break;
            }
            this.q[i8] = new int[201];
            this.r[i8] = new int[201];
            this.s[i8] = new int[201];
            this.t[i8] = new int[201];
            i8++;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(48);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        this.k = byteBufferAllocateDirect.asFloatBuffer();
        this.k.put(new float[]{1.1f, 1.1f, 1.1f, -1.1f, -1.1f, -1.1f, -1.1f, -1.1f, -1.1f, 1.1f, 1.1f, 1.1f}, 0, 12);
        this.k.position(0);
        this.aU = 0;
        this.L = false;
        int i9 = 0;
        while (true) {
            if (i9 >= (z ? 1 : 0) + com.saterskog.cell_lab.h.B.length) {
                break;
            }
            this.E[i9] = 0;
            this.D[i9] = new int[this.d];
            i9++;
        }
        if (((Math.sqrt(1.7999999999999998E-4d) * this.e.g) / 0.072d) * 0.02d > 1.0d) {
            com.saterskog.b.a.a("skit:Too large timestep, close to unstable simulation.");
        }
        a(true, 0.0d);
    }

    public CellWorld(Parcel parcel) {
        this(parcel.readInt() == 1, (Environment) parcel.readParcelable(Environment.class.getClassLoader()));
        this.z = parcel.readInt();
        this.x = (Cell[]) parcel.createTypedArray(Cell.ad);
        this.B = parcel.readInt();
        this.A = (Food[]) parcel.createTypedArray(Food.g);
        this.M = parcel.readDouble();
        this.O = parcel.readDouble();
        this.V = parcel.readInt();
        this.W = parcel.readInt();
        this.S = parcel.readInt();
        this.R = parcel.readInt();
    }

    public final int a(InputStream inputStream) throws IOException {
        ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
        int i = objectInputStream.readInt();
        if (i > 95) {
            throw new RuntimeException("bad cellworld format for load: " + i + "!=95");
        }
        this.M = objectInputStream.readDouble();
        this.z = objectInputStream.readInt();
        this.e.a(objectInputStream);
        ObjectInputStream objectInputStream2 = i <= 12 ? objectInputStream : new ObjectInputStream(new GZIPInputStream(inputStream, 65536));
        if (i > 23) {
            this.O = objectInputStream2.readDouble();
        }
        for (int i2 = 0; i2 < this.z; i2++) {
            this.x[i2].a(objectInputStream2);
        }
        this.B = objectInputStream2.readInt();
        for (int i3 = 0; i3 < this.B; i3++) {
            Food food = this.A[i3];
            if (i >= 8) {
                food.a = objectInputStream2.readFloat();
                food.b = objectInputStream2.readFloat();
                food.c = objectInputStream2.readFloat();
            } else {
                food.a = (float) objectInputStream2.readDouble();
                food.b = (float) objectInputStream2.readDouble();
                food.c = (float) objectInputStream2.readDouble();
            }
            if (i >= 22) {
                food.d = objectInputStream2.readFloat();
                food.e = objectInputStream2.readFloat();
                food.f = objectInputStream2.readFloat();
            } else {
                food.d = 0.0f;
                food.e = 0.0f;
                food.f = 0.0f;
            }
        }
        a(true, 0.0d);
        this.C = 0;
        this.V = 0;
        this.W = 0;
        return i;
    }

    private void g() {
        for (int i = 0; i < this.aW.length; i++) {
            this.aW[i] = 0;
        }
        for (int i2 = 0; i2 < this.bc.length; i2++) {
            this.bc[i2] = 0;
        }
        int i3 = this.z;
        for (int i4 = 0; i4 < i3; i4++) {
            Cell cell = this.x[i4];
            int i5 = ((int) ((((this.e.k + cell.b) / (2.0d * this.e.k)) * this.bd) + 1.0d)) + (((int) ((((this.e.k + cell.c) / (2.0d * this.e.k)) * this.bd) + 1.0d)) * (this.bd + 2));
            int i6 = this.bc[i5];
            if (i6 < 404) {
                this.ba[i5][i6] = i4;
                this.bb[i5][i6] = 0;
                int[] iArr = this.bc;
                iArr[i5] = iArr[i5] + 1;
                if (cell.I[cell.D].s == com.saterskog.cell_lab.h.SECROCYTE && cell.p >= 0.2d) {
                    if (cell.I[cell.D].u[4] == 0) {
                        this.ba[i5][i6] = (-1) - i4;
                        this.bb[i5][i6] = 1;
                        int[] iArr2 = this.bc;
                        iArr2[i5] = iArr2[i5] + 1;
                    }
                    if (cell.I[cell.D].u[4] == 4) {
                        this.ba[i5][i6] = (-1) - i4;
                        this.bb[i5][i6] = 2;
                        int[] iArr3 = this.bc;
                        iArr3[i5] = iArr3[i5] + 1;
                    }
                    if (cell.I[cell.D].u[4] == 5) {
                        this.ba[i5][i6] = (-1) - i4;
                        this.bb[i5][i6] = 3;
                        int[] iArr4 = this.bc;
                        iArr4[i5] = iArr4[i5] + 1;
                    }
                    if (cell.I[cell.D].u[4] == 6) {
                        this.ba[i5][i6] = (-1) - i4;
                        this.bb[i5][i6] = 5;
                        int[] iArr5 = this.bc;
                        iArr5[i5] = iArr5[i5] + 1;
                    }
                }
            } else {
                com.saterskog.b.a.a("smellGridnMAX exhausted");
            }
            int i7 = (int) (((((this.e.k + cell.b) - cell.d) / (2.0d * this.e.k)) * this.Z) + 1.0d);
            cell.K = (((int) (((((this.e.k + cell.c) - cell.d) / (2.0d * this.e.k)) * this.Z) + 1.0d)) * (this.Z + 2)) + i7;
            if (this.aW[cell.K] < 203) {
                this.aV[cell.K][this.aW[cell.K]] = i4;
                int[] iArr6 = this.aW;
                int i8 = cell.K;
                iArr6[i8] = iArr6[i8] + 1;
            } else {
                com.saterskog.b.a.a("gridnMAX exhausted: 203, " + cell.K);
            }
            int i9 = (int) (((((this.e.k + cell.c) + cell.d) / (2.0d * this.e.k)) * this.Z) + 1.0d);
            cell.L = i7 + ((this.Z + 2) * i9);
            if (cell.L == cell.K) {
                cell.L = -1;
            } else if (this.aW[cell.L] < 203) {
                this.aV[cell.L][this.aW[cell.L]] = i4;
                int[] iArr7 = this.aW;
                int i10 = cell.L;
                iArr7[i10] = iArr7[i10] + 1;
            } else {
                com.saterskog.b.a.a("gridnMAX exhausted: 203");
            }
            int i11 = (int) (((((this.e.k + cell.b) + cell.d) / (2.0d * this.e.k)) * this.Z) + 1.0d);
            cell.M = (i9 * (this.Z + 2)) + i11;
            if (cell.M == cell.K || cell.M == cell.L) {
                cell.M = -1;
            } else if (this.aW[cell.M] < 203) {
                this.aV[cell.M][this.aW[cell.M]] = i4;
                int[] iArr8 = this.aW;
                int i12 = cell.M;
                iArr8[i12] = iArr8[i12] + 1;
            } else {
                com.saterskog.b.a.a("gridnMAX exhausted: 203");
            }
            cell.N = i11 + (((int) (((((this.e.k + cell.c) - cell.d) / (2.0d * this.e.k)) * this.Z) + 1.0d)) * (this.Z + 2));
            if (cell.N == cell.K || cell.N == cell.L || cell.N == cell.M) {
                cell.N = -1;
            } else if (this.aW[cell.N] < 203) {
                this.aV[cell.N][this.aW[cell.N]] = i4;
                int[] iArr9 = this.aW;
                int i13 = cell.N;
                iArr9[i13] = iArr9[i13] + 1;
            } else {
                com.saterskog.b.a.a("gridnMAX exhausted: 203");
            }
        }
    }

    public final boolean a(Cell cell) {
        if (this.z >= this.d || (cell != null && (cell.b * cell.b) + (cell.c * cell.c) >= this.e.k * this.e.k)) {
            return false;
        }
        if (cell != null) {
            this.x[this.z].a(cell);
        }
        this.z++;
        return true;
    }

    private void b(double d, double d2) {
        if (a((Cell) null)) {
            Cell cell = this.x[this.z - 1];
            cell.b = d;
            cell.c = d2;
            cell.w = 0.21599999999999997d;
            cell.d = Math.sqrt(cell.w / 400.0d);
            cell.E = 2;
            cell.F = 0;
            cell.p = 1.0d;
            cell.T = -1;
            cell.y = this.Y.nextInt(1) == 1;
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= 40) {
                    break;
                }
                cell.I[i2].b = (float) (0.072d + (this.Y.nextDouble() * 0.288d));
                cell.I[i2].a[0] = (float) this.Y.nextDouble();
                cell.I[i2].a[1] = (float) this.Y.nextDouble();
                cell.I[i2].a[2] = (float) this.Y.nextDouble();
                cell.I[i2].d = (float) (this.Y.nextDouble() * 2.0d * 3.141592653589793d);
                cell.I[i2].c = (float) (0.5d + (this.Y.b() * 0.2d));
                cell.I[i2].e = (float) (this.Y.nextDouble() * 2.0d * 3.141592653589793d);
                cell.I[i2].f = (float) (this.Y.nextDouble() * 2.0d * 3.141592653589793d);
                cell.I[i2].g = (float) (10.0d + (this.Y.b() * 3.0d));
                do {
                    cell.I[i2].s = com.saterskog.cell_lab.h.B[this.Y.nextInt(com.saterskog.cell_lab.h.B.length)];
                } while (!this.e.t[cell.I[i2].s.ordinal()]);
                cell.I[i2].i = this.Y.nextInt(40);
                cell.I[i2].j = this.Y.nextInt(40);
                cell.I[i2].l = this.Y.b() > 0.0d;
                cell.I[i2].m = this.Y.b() > 0.0d;
                cell.I[i2].n = this.Y.b() > 0.0d;
                cell.I[i2].h = ((float) this.Y.nextDouble()) * 35.0f;
                cell.I[i2].q = this.Y.nextInt(1) == 1;
                cell.I[i2].r = this.Y.nextInt(1) == 1;
                for (int i3 = 0; i3 < 11; i3++) {
                    if (this.e.t[com.saterskog.cell_lab.h.NEUROCYTE.ordinal()] || this.e.t[com.saterskog.cell_lab.h.SENSEOCYTE.ordinal()] || this.e.t[com.saterskog.cell_lab.h.STEREOCYTE.ordinal()]) {
                        cell.I[i2].t[i3].e = (short) (this.Y.nextInt(2) + 1);
                        cell.I[i2].t[i3].d = (short) this.Y.nextInt(8);
                        cell.I[i2].t[i3].b = ((float) this.Y.b()) * 8.0f;
                        cell.I[i2].t[i3].a = ((float) this.Y.b()) * 8.0f;
                        cell.I[i2].t[i3].c = ((float) this.Y.b()) * 8.0f;
                    } else {
                        cell.I[i2].t[i3].e = (short) 0;
                        cell.I[i2].t[i3].d = (short) this.Y.nextInt(8);
                        cell.I[i2].t[i3].b = (float) this.Y.b();
                        cell.I[i2].t[i3].a = 0.0f;
                        cell.I[i2].t[i3].c = 0.0f;
                    }
                }
                for (int i4 = 0; i4 < 11; i4++) {
                    cell.I[i2].u[i4] = this.Y.nextInt(Gene.w[i4]);
                }
                for (int i5 = 0; i5 < 7; i5++) {
                    cell.I[i2].v[i5] = Gene.z[i5] + (((float) this.Y.nextDouble()) * (Gene.A[i5] - Gene.z[i5]));
                }
                cell.I[i2].v[5] = ((float) Math.pow(this.Y.nextDouble(), 3.0d)) * Gene.A[5];
                i = i2 + 1;
            }
            cell.D = this.Y.nextInt(40);
            if (cell.I[cell.D].s == com.saterskog.cell_lab.h.LIPOCYTE) {
                cell.S = 1.8f * ((float) this.Y.nextDouble());
            }
            cell.J[0] = cell.I[cell.D].a[0];
            cell.J[1] = cell.I[cell.D].a[1];
            cell.J[2] = cell.I[cell.D].a[2];
            cell.J[3] = 1.0f;
            cell.e = 0.0d;
            cell.f = 0.0d;
            cell.x = false;
            cell.l = 0.0d;
            cell.n = 0.0d;
            cell.k = this.Y.b() * 3.141592653589793d;
            cell.m = this.Y.b() * 3.141592653589793d;
            cell.C = 0;
            cell.o = 0.0d;
            cell.G = 0;
        }
    }

    public final void a(double d, double d2, double d3, float f) {
        if (this.B >= this.aa) {
            com.saterskog.b.a.a("skit:Maximum number of foods reached (" + Integer.toString(this.aa) + "). This was not supposed to happen, maybe increase CellWorld.MAX_FOODS?");
            return;
        }
        if ((d * d) + (d2 * d2) < this.e.k * this.e.k) {
            this.A[this.B].a = (float) d;
            this.A[this.B].b = (float) d2;
            this.A[this.B].c = (float) d3;
            this.A[this.B].d = 0.0f;
            this.A[this.B].e = 0.0f;
            this.A[this.B].f = f;
            this.B++;
        }
    }

    public final void a(Context context) {
        int length = (com.saterskog.cell_lab.h.B.length * 2) + (this.bg ? 1 : 0);
        this.au = new int[length];
        this.ax = new int[length];
        this.ay = new int[length];
        this.az = new int[length];
        this.aA = new int[length];
        this.aB = new int[length];
        this.av = new int[length];
        this.aw = new int[length];
        this.aQ = new int[length];
        int length2 = com.saterskog.cell_lab.h.B.length + (this.bg ? 1 : 0);
        for (int i = 0; i < length; i++) {
            if (i < com.saterskog.cell_lab.h.B.length) {
                this.au[i] = com.saterskog.b.c.a(context, com.saterskog.cell_lab.h.B[i].w, com.saterskog.cell_lab.h.B[i].x);
            } else if (this.bg && i == com.saterskog.cell_lab.h.B.length) {
                this.au[i] = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.raw.arrow_vert, com.saterskog.cell_lab.R.raw.arrow_frag);
            } else if (com.saterskog.cell_lab.h.B[i - length2].y != -1) {
                this.au[i] = com.saterskog.b.c.a(context, com.saterskog.cell_lab.h.B[i - length2].y, com.saterskog.cell_lab.h.B[i - length2].z);
            }
            GLES20.glUseProgram(this.au[i]);
            this.ax[i] = GLES20.glGetAttribLocation(this.au[i], "vPosition");
            this.ay[i] = GLES20.glGetAttribLocation(this.au[i], "vTPosition");
            this.az[i] = GLES20.glGetAttribLocation(this.au[i], "vCenter");
            this.aA[i] = GLES20.glGetAttribLocation(this.au[i], "vColor");
            this.aB[i] = GLES20.glGetUniformLocation(this.au[i], "tex1");
            this.aQ[i] = GLES20.glGetUniformLocation(this.au[i], "uMVPMatrix");
        }
        this.ar = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.raw.food_vert, com.saterskog.cell_lab.R.raw.food_frag);
        this.aC = GLES20.glGetAttribLocation(this.ar, "vPosition");
        this.aD = GLES20.glGetAttribLocation(this.ar, "vCenter");
        this.aE = GLES20.glGetAttribLocation(this.ar, "color");
        this.aF = GLES20.glGetUniformLocation(this.ar, "uMVPMatrix");
        this.at = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.raw.dead_vert, com.saterskog.cell_lab.R.raw.dead_frag);
        this.aG = GLES20.glGetAttribLocation(this.at, "vPosition");
        this.aI = GLES20.glGetAttribLocation(this.at, "vCenter");
        this.aH = GLES20.glGetAttribLocation(this.at, "vColor");
        this.aJ = GLES20.glGetUniformLocation(this.at, "uMVPMatrix");
        this.aT = GLES20.glGetUniformLocation(this.at, "tex1");
        this.aM = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.raw.link_vert, com.saterskog.cell_lab.R.raw.link_frag);
        this.aN = GLES20.glGetAttribLocation(this.aM, "vPosition");
        this.aO = GLES20.glGetAttribLocation(this.aM, "vTP");
        this.aP = GLES20.glGetUniformLocation(this.aM, "uMVPMatrix");
        this.as = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.raw.bg_vert, com.saterskog.cell_lab.R.raw.bg_frag);
        this.aK = GLES20.glGetAttribLocation(this.as, "vPosition");
        this.bi = GLES20.glGetUniformLocation(this.as, "radius");
        this.bh = GLES20.glGetUniformLocation(this.as, "dir");
        this.aL = GLES20.glGetUniformLocation(this.as, "uMVPMatrix");
        this.aR = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.drawable.small_dots, false);
        this.aS = com.saterskog.b.c.a(context, com.saterskog.cell_lab.R.drawable.gauss_bessel_integral, true);
    }

    public final void a(int i, boolean z) {
        for (int i2 = 0; i2 < this.x[i].C; i2++) {
            if (this.x[i].H[i2].a != -1) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.x[this.x[i].H[i2].a].C) {
                        break;
                    }
                    if (this.x[this.x[i].H[i2].a].H[i3].a != i) {
                        i3++;
                    } else {
                        this.x[this.x[i].H[i2].a].H[i3].a(this.x[this.x[i].H[i2].a].H[this.x[this.x[i].H[i2].a].C - 1]);
                        Cell cell = this.x[this.x[i].H[i2].a];
                        cell.C--;
                        break;
                    }
                }
            }
        }
        for (int i4 = 0; i4 < this.x[this.z - 1].C; i4++) {
            if (this.x[this.z - 1].H[i4].a != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= this.x[this.x[this.z - 1].H[i4].a].C) {
                        break;
                    }
                    if (this.x[this.x[this.z - 1].H[i4].a].H[i5].a != this.z - 1) {
                        i5++;
                    } else {
                        this.x[this.x[this.z - 1].H[i4].a].H[i5].a = i;
                        break;
                    }
                }
            }
        }
        if (z) {
            if (this.B >= this.aa) {
                com.saterskog.b.a.a("Too many pieces of food!!");
            } else {
                a(this.x[i].b, this.x[i].c, 0.9d * this.x[i].w, this.x[i].b().s == com.saterskog.cell_lab.h.LIPOCYTE ? 0.5f : 0.0f);
            }
        }
        if (this.C < this.ac) {
            Cell cell2 = this.x[i];
            if ((cell2.b * cell2.b) + (cell2.c * cell2.c) <= this.e.k * this.e.k) {
                this.y[this.C].a = cell2.b;
                this.y[this.C].b = cell2.c;
                this.y[this.C].c = cell2.d;
                this.y[this.C].d = 0.0d;
                this.y[this.C].e[0] = cell2.J[0];
                this.y[this.C].e[1] = cell2.J[1];
                this.y[this.C].e[2] = cell2.J[2];
                this.y[this.C].e[3] = cell2.J[3];
                this.C++;
            }
        }
        this.x[i].a(this.x[this.z - 1]);
        this.z--;
        this.R++;
    }

    public final int a(double d, double d2) {
        double d3 = 0.009d;
        int i = -1;
        for (int i2 = 0; i2 < this.z; i2++) {
            double d4 = ((d - this.x[i2].b) * (d - this.x[i2].b)) + ((d2 - this.x[i2].c) * (d2 - this.x[i2].c));
            if (d4 <= this.x[i2].d * this.x[i2].d && d4 < d3) {
                i = i2;
                d3 = d4;
            }
        }
        return i;
    }

    public final int a(int i) {
        for (int i2 = 0; i2 < this.z; i2++) {
            if (this.x[i2].F == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void a(boolean z, double d) {
        b(z, d);
        a(d);
    }

    public final void b(boolean z, double d) {
        if (this.X != 0) {
            throw new RuntimeException("Tried to run update1 too early");
        }
        this.X++;
        double d2 = 0.02d * d;
        this.M += d2;
        this.O += this.e.e * d2;
        this.P = Math.cos(this.O);
        this.Q = Math.sin(this.O);
        com.saterskog.b.a.b();
        if (!this.bg) {
            i(d2);
            k();
        }
        com.saterskog.b.a.b();
        f(d2);
        com.saterskog.b.a.b();
        e(d2);
        com.saterskog.b.a.b();
        j();
        com.saterskog.b.a.b();
        g();
        com.saterskog.b.a.b();
        if (!this.bg) {
            d(d2);
        }
        com.saterskog.b.a.b();
        h(d2);
        com.saterskog.b.a.b();
        i();
        com.saterskog.b.a.b();
        c(z, d2);
        com.saterskog.b.a.b();
        c(d2);
        h();
        this.L = true;
        com.saterskog.b.a.b();
        com.saterskog.b.a.a();
        this.X++;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
   private void b(double var1) {
          float var5 = (float)var1 / 4.0F;
          int var9 = 0;
          int var8 = 4;

          for (int var6 = 0; var9 < 4; var6 = 4 - var6) {
             int var7 = 0;

             while (var7 < this.z) {
                int var21;
                label127: {
                   Cell var13 = this.x[var7];
                   if (var9 == 0) {
                      if (Double.isNaN(var13.Q)) {
                         com.saterskog.b.a.b("NaN final");
                         var13.Q = 0.0;
                         this.a(var7, false);
                         var21 = var7 - 1;
                         break label127;
                      }

                      var13.w = var13.Q;
                      var13.X = var13.Z;
                      var13.p = var13.R;
                   }

                   Gene var14 = var13.I[var13.D];
                   if (var14.s == com.saterskog.cell_lab.h.NEUROCYTE) {
                      for (int var10 = 0; var10 < 4; var10++) {
                         var13.W[var10] = 0.0F;
                      }

                      for (int var18 = 0; var18 < 4; var18++) {
                         float var4 = var13.a(var18 + 7, var6);
                         float var3 = var4;
                         if (var4 < -20.0F) {
                            var3 = -20.0F;
                         }

                         var4 = var3;
                         if (var3 > 20.0F) {
                            var4 = 20.0F;
                         }

                         float[] var15 = var13.W;
                         int var11 = var14.u[var18 + 5];
                         var15[var11] += var4;
                      }
                   }

                   for (int var19 = 0; var19 < 4; var19++) {
                      var13.U[var8 + var19] = var13.U[var6 + var19] + (var13.W[var19] - 5.0F * var13.U[var6 + var19]) * var5;
                      if (var9 == 3) {
                         var13.V[var19] = var13.W[var19];
                         var13.W[var19] = 0.0F;
                      }
                   }

                   for (int var20 = 0; var20 < var13.C; var20++) {
                      if (var13.H[var20].a >= 0) {
                         Cell var24 = this.x[var13.H[var20].a];
                         if (var14.s != com.saterskog.cell_lab.h.LIPOCYTE && var24.I[var24.D].s != com.saterskog.cell_lab.h.LIPOCYTE) {
                            for (int var22 = 0; var22 < 4; var22++) {
                               float[] var16 = var13.U;
                               int var12 = var8 + var22;
                               var16[var12] += 5.0F * (var24.U[var6 + var22] - var13.U[var6 + var22]) * var5;
                            }
                         }
                      }
                   }

                   int var23 = 0;

                   while (true) {
                      var21 = var7;
                      if (var23 >= 4) {
                         break;
                      }

                      if (var13.U[var8 + var23] < -1.0F) {
                         var13.U[var8 + var23] = -1.0F;
                      }

                      if (var13.U[var8 + var23] > 1.0F) {
                         var13.U[var8 + var23] = 1.0F;
                      }

                      var23++;
                   }
                }

                var7 = var21 + 1;
             }

             var9++;
             var8 = var6;
          }
       }

    public final void a(double d) {
        if (this.X != 2) {
            throw new RuntimeException("Tried to run update2 too early");
        }
        double d2 = 0.02d * d;
        g(d2);
        com.saterskog.b.a.b();
        b(d2);
        this.X = 0;
    }

    private void c(double d) {
        double d2;
        double d3;
        int i = this.z;
        for (int i2 = 0; i2 < i; i2++) {
            Cell cell = this.x[i2];
            double d4 = cell.w;
            double d5 = 0.7d * cell.w * cell.d * cell.d;
            double d6 = (cell.g / d4) * d;
            double d7 = (cell.h / d4) * d;
            double d8 = (cell.j * d) / d5;
            cell.q += cell.i * d * 10.0d;
            double d9 = 1.0d - (cell.q * 3.0d);
            if (d9 < 0.0d) {
                d9 = 0.0d;
            }
            if (d9 > 4.0d) {
                d9 = 4.0d;
            }
            double d10 = cell.w * d9;
            if (cell.z) {
                double d11 = this.e.l * d10;
                if ((d6 * d6) + (d7 * d7) > d11 * d11 * d * d || Math.abs(d8) > d11 * d * 0.6666666666666666d) {
                    cell.z = false;
                }
            }
            if (!cell.z) {
                double d12 = cell.e + d6;
                double d13 = d7 + cell.f;
                double d14 = d8 + cell.l;
                double dSqrt = Math.sqrt((d12 * d12) + (d13 * d13));
                if (cell.l != 0.0d) {
                    double dAbs = dSqrt / (cell.d * Math.abs(cell.l));
                    double d15 = dAbs * dAbs;
                    d2 = ((0.1d * dAbs) + d15) / (((0.1d * dAbs) + d15) + 0.15d);
                    d3 = (1.0d - ((d15 + dAbs) / ((dAbs + d15) + 5.0d))) * 0.65d;
                    if (Double.isNaN(d2) || Double.isNaN(d3)) {
                        d2 = 1.0d;
                        d3 = 0.0d;
                    }
                } else {
                    d2 = 1.0d;
                    d3 = 0.0d;
                }
                double d16 = d2 * this.e.m * d10;
                double d17 = d3 * this.e.m * cell.w;
                double d18 = (d16 / cell.w) * d;
                double d19 = (d17 / d5) * d;
                boolean z = false;
                if ((d12 * d12) + (d13 * d13) <= d18 * d18) {
                    cell.e = 0.0d;
                    cell.f = 0.0d;
                    z = true;
                } else {
                    cell.e = d12 - ((d12 * d18) / dSqrt);
                    cell.f = d13 - ((d18 * d13) / dSqrt);
                }
                if (Math.abs(d14) <= d19) {
                    cell.l = 0.0d;
                    if (z) {
                        cell.z = true;
                    }
                } else {
                    cell.l = d14 - (Math.signum(cell.l) * d19);
                }
            }
            cell.g = cell.e;
            cell.h = cell.f;
            cell.j = cell.l;
        }
    }

    private void h() {
        double dSqrt;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        for (int i = 0; i < this.aX; i++) {
            Cell cell = this.x[this.aY[i]];
            Cell cell2 = null;
            double d7 = cell.b;
            double d8 = cell.c;
            double d9 = cell.d;
            double d10 = 0.0d;
            double d11 = 0.0d;
            if (this.aZ[i] == -1) {
                dSqrt = Math.sqrt((d7 * d7) + (d8 * d8));
                d = this.e.k - dSqrt;
                d2 = d7 / dSqrt;
                d3 = d8 / dSqrt;
                d4 = d * d2;
                d5 = d * d3;
            } else {
                cell2 = this.x[this.aZ[i]];
                double d12 = cell2.b;
                double d13 = cell2.c;
                double d14 = cell2.d;
                dSqrt = Math.sqrt(((d7 - d12) * (d7 - d12)) + ((d8 - d13) * (d8 - d13)));
                d = ((d9 * d9) + ((dSqrt * dSqrt) - (d14 * d14))) / (2.0d * dSqrt);
                d2 = (d12 - d7) / dSqrt;
                d3 = (d13 - d8) / dSqrt;
                d4 = d * d2;
                d5 = d * d3;
                d10 = cell2.g - (((d8 + d5) - d13) * cell2.j);
                d11 = (((d7 + d4) - d12) * cell2.j) + cell2.h;
            }
            double d15 = (cell.g - (d5 * cell.j)) - d10;
            double d16 = ((d4 * cell.j) + cell.h) - d11;
            double d17 = (d2 * d15) + (d3 * d16);
            double d18 = d15 - (d2 * d17);
            double d19 = d16 - (d3 * d17);
            double dA = 0.0d;
            if (cell.I[cell.D].s == com.saterskog.cell_lab.h.CILIOCYTE) {
                double dCos = (Math.cos(cell.k) * d3) - (Math.sin(cell.k) * d2);
                if (dCos < -0.2d || dCos > 0.2d) {
                    dA = ((0.0d > dCos ? 1 : (0.0d == dCos ? 0 : -1)) < 0) != cell.y ? 0.0d + (dCos * 0.075d * cell.a(2, 0)) : 0.0d + (dCos * 0.075d * cell.a(4, 0));
                }
            }
            if (this.aZ[i] != -1 && cell2.I[cell2.D].s == com.saterskog.cell_lab.h.CILIOCYTE) {
                double dSin = (Math.sin(cell2.k) * d2) + (Math.cos(cell2.k) * (-d3));
                if (dSin < -0.2d || dSin > 0.2d) {
                    if ((0.0d < dSin) != cell2.y) {
                        dA += 0.075d * dSin * cell2.a(2, 0);
                    } else {
                        dA += 0.075d * dSin * cell2.a(4, 0);
                    }
                }
            }
            double d20 = d18 + (d3 * dA);
            double d21 = d19 - (dA * d2);
            double d22 = cell.w * cell.d * cell.d * 0.7d;
            double d23 = 0.0d;
            if (this.aZ[i] == -1) {
                d6 = ((1.0d / ((1.0d / cell.w) + (1.0d * ((d * d) / d22)))) / 0.02d) * 0.9d;
            } else {
                d23 = cell2.w * cell2.d * cell2.d * 0.7d;
                d6 = ((1.0d / (((1.0d / cell.w) + (1.0d / cell2.w)) + (1.0d * (((d * d) / d22) + (((dSqrt - d) * (dSqrt - d)) / d23))))) / 0.02d) * 0.9d;
            }
            double d24 = (-d20) * d6;
            double d25 = d6 * (-d21);
            cell.e += (0.02d * d24) / cell.w;
            cell.f += (0.02d * d25) / cell.w;
            cell.l += (((1.0d * d) * (((-d24) * d3) + (d25 * d2))) * 0.02d) / d22;
            if (this.aZ[i] != -1) {
                cell2.e -= (0.02d * d24) / cell2.w;
                cell2.f -= (0.02d * d25) / cell2.w;
                cell2.l = (((((dSqrt - d) * 1.0d) * (((-d24) * d3) + (d25 * d2))) * 0.02d) / d23) + cell2.l;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x0e20  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x10c0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x10cd  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x1160 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x1180  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x1229 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x1249  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x12f2  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x137f  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x162b  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1843 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:527:0x1b52 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
   private void d(int var1) {
      int var192i, var195i;
      boolean var209, var205, var194, var214, var186, var188;
          Cell var58 = this.x[var1];
          h var59 = var58.I[var58.D].s;
          if (var59 == com.saterskog.cell_lab.h.STEREOCYTE || var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
             double var12 = 0.0;
             double var10 = 0.0;
             if (var59 == com.saterskog.cell_lab.h.STEREOCYTE) {
                var12 = Math.cos(var58.k);
                var10 = Math.sin(var58.k);
             }

             int var54 = (int)((this.e.k + var58.b) / (2.0 * this.e.k) * this.bd + 1.0);
             int var53 = (int)((this.e.k + var58.c) / (2.0 * this.e.k) * this.bd + 1.0);
             float var44 = 0.0F;
             if (var58.I[var58.D].u[3] == 3) {
                if (var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
                   var44 = (float)(0.0 + this.c(var58.b, var58.c) * 0.2);
                } else {
                   var44 = (float)(0.0 + -(this.d(var58.b, var58.c) * var10 - this.e(var58.b, var58.c) * var12) * 0.2);
                }
             }

             float var45 = var44;
             if (var58.I[var58.D].u[3] == 4) {
                if (var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
                   var45 = (float)(var44 + Math.sqrt(var58.e * var58.e + var58.f * var58.f) * 3.0);
                } else {
                   var45 = (float)(var44 + (var58.e * var10 - var58.f * var12) * 3.0);
                }
             }

             var44 = var45;
             if (var58.I[var58.D].u[3] == 5) {
                double var4 = Math.sqrt(var58.b * var58.b + var58.c * var58.c);
                double var2 = Math.max(Math.min(1.0, 1.0 - (this.e.k - var4) / 0.27), 0.0);
                if (var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
                   var44 = (float)(var45 + var2);
                } else {
                   var44 = var45;
                   if (var4 != 0.0) {
                      var44 = (float)(var45 + -var2 * (var58.b * var10 - var58.c * var12) / var4);
                   }
                }
             }

             label737: {
                if (var58.I[var58.D].u[3] != 0 && var58.I[var58.D].u[3] != 1 && var58.I[var58.D].u[3] != 2 && var58.I[var58.D].u[3] != 3) {
                   var45 = var44;
                   if (var58.I[var58.D].u[3] != 5) {
                      break label737;
                   }
                }

                int var50 = -1;

                while (true) {
                   var45 = var44;
                   if (var50 >= 2) {
                      break;
                   }

                   int var51 = -1;

                   while (var51 < 2) {
                      int var55 = var54 + var50;
                      int var52 = var53 + var51;
                      float var46 = var44;
                      if (var55 >= 0) {
                         var46 = var44;
                         if (var55 < this.bd + 2) {
                            var46 = var44;
                            if (var52 >= 0) {
                               var46 = var44;
                               if (var52 < this.bd + 2) {
                                  var55 += var52 * (this.bd + 2);
                                  var52 = 0;
                                  var45 = var44;

                                  while (true) {
                                     var46 = var45;
                                     if (var52 >= this.bc[var55]) {
                                        break;
                                     }

                                     var44 = var45;
                                     if (this.bb[var55][var52] == var58.I[var58.D].u[3]) {
                                        var44 = var45;
                                        if (this.ba[var55][var52] != var1) {
                                           if (var58.I[var58.D].u[3] == 0) {
                                              Cell var60 = this.x[this.ba[var55][var52]];
                                              float var49 = var58.I[var58.D].v[1] - var60.J[0];
                                              var46 = var58.I[var58.D].v[2] - var60.J[1];
                                              float var47 = var58.I[var58.D].v[3] - var60.J[2];
                                              float var48 = var58.I[var58.D].v[4];
                                              var44 = var45;
                                              if (var49 * var49 + var46 * var46 + var47 * var47 < var48 * var48) {
                                                 double var8 = var58.b - var60.b;
                                                 double var6 = var58.c - var60.c;
                                                 double var64 = Math.sqrt(var8 * var8 + var6 * var6);
                                                 var44 = var45;
                                                 if (var64 > 0.0) {
                                                    if (var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
                                                       double var88 = var45;
                                                       var44 = (float)(var60.w * com.saterskog.b.b.a(var64 / 0.09) * 10.0 + var88);
                                                    } else {
                                                       double var89 = var45;
                                                       var44 = (float)(
                                                          var60.w * com.saterskog.b.b.b(var64 / 0.09) * (var8 * var10 - var6 * var12) / var64 * 10.0 + var89
                                                       );
                                                    }
                                                 }
                                              }
                                           } else {
                                              double var65;
                                              double var90;
                                              double var107;
                                              double var117;
                                              if (this.ba[var55][var52] < 0) {
                                                 Cell var228 = this.x[-(this.ba[var55][var52] + 1)];
                                                 var107 = 0.25 * (var58.b - var228.b);
                                                 var117 = (var58.c - var228.c) * 0.25;
                                                 var65 = Math.sqrt(var107 * var107 + var117 * var117);
                                                 var90 = var228.w * 10.0;
                                              } else {
                                                 label816: {
                                                    Food var227 = this.A[this.ba[var55][var52]];
                                                    double var14 = 0.0;
                                                    double var18 = 0.0;
                                                    double var16 = 0.0;
                                                    double var20 = 0.0;
                                                    if (!(var227.f <= 0.0F) || var58.I[var58.D].u[3] != 1) {
                                                       var90 = var14;
                                                       var117 = var20;
                                                       var107 = var16;
                                                       var65 = var18;
                                                       if (!(var227.f > 0.0F)) {
                                                          break label816;
                                                       }

                                                       var90 = var14;
                                                       var117 = var20;
                                                       var107 = var16;
                                                       var65 = var18;
                                                       if (var58.I[var58.D].u[3] != 2) {
                                                          break label816;
                                                       }
                                                    }

                                                    var107 = var58.b - var227.a;
                                                    var117 = var58.c - var227.b;
                                                    var65 = Math.sqrt(var107 * var107 + var117 * var117);
                                                    var90 = var227.c * 10.0F;
                                                 }
                                              }

                                              var44 = var45;
                                              if (var65 > 0.0) {
                                                 if (var59 == com.saterskog.cell_lab.h.SENSEOCYTE) {
                                                    var107 = var45;
                                                    var44 = (float)(var90 * com.saterskog.b.b.a(var65 / 0.09) + var107);
                                                 } else {
                                                    double var138 = var45;
                                                    var44 = (float)(var90 * com.saterskog.b.b.b(var65 / 0.09) * (var107 * var10 - var117 * var12) / var65 + var138);
                                                 }
                                              }
                                           }
                                        }
                                     }

                                     var52++;
                                     var45 = var44;
                                  }
                               }
                            }
                         }
                      }

                      var51++;
                      var44 = var46;
                   }

                   var50++;
                }
             }

             var44 = var45;
             if (var59 == com.saterskog.cell_lab.h.STEREOCYTE) {
                byte var181;
                if (var58.y) {
                   var181 = -1;
                } else {
                   var181 = 1;
                }

                var44 = var45 * var181;
             }

             float[] var229 = var58.W;
             int var182 = var58.b(2);
             var229[var182] += Math.max(Math.min(var58.I[var58.D].v[0] * var44, 20.0F), -20.0F);
          }

          int var183 = 0;

          while (var183 < var58.C) {
             Link var230 = var58.H[var183];
             int var189 = var183;
             if (var230.a <= var1) {
                if (var230.a == -1) {
                   double var73 = Math.cos(var58.k + var58.H[var183].c);
                   double var96 = Math.sin(var58.k + var58.H[var183].c);
                   var230.g = (float)((var58.d - Cell.a) * var73 * 0.8);
                   var230.h = (float)((var58.d - Cell.a) * var96 * 0.8);
                   var73 *= var58.d * 0.6;
                   var96 *= var58.d * 0.6;
                   if ((var230.e - var73 - var58.b) * (var230.e - var73 - var58.b) + (var230.f - var96 - var58.c) * (var230.f - var96 - var58.c)
                      > var58.d * var58.d * 2.0 * 2.0) {
                      var58.H[var183].a(var58.H[var58.C - 1]);
                      var58.C--;
                      var189 = var183 - 1;
                   } else {
                      double var143 = var58.e;
                      double var134 = var58.l;
                      double var128 = -var96;
                      double var113 = var58.f;
                      double var122 = var58.l;
                      double var151 = 50.0 * var58.d;
                      var151 *= 1.0 - 1.0 * this.T * var151 * 0.5 / var58.w;
                      var128 = (0.0 - (var143 + var134 * var128)) * var151 + (var230.e - var73 - var58.b) * 30.0 * 3.0;
                      var122 = (0.0 - (var113 + var122 * var73)) * var151 + (var230.f - var96 - var58.c) * 30.0 * 3.0;
                      var58.g += var128;
                      var58.h += var122;
                      var113 = var58.j;
                      var58.j = var73 * var122 + var96 * -var128 + var113;
                      var189 = var183;
                   }
                } else {
                   Cell var61 = this.x[var230.a];
                   double var133 = Math.min(var58.d, var61.d);
                   double var155 = Math.max(var58.d, var61.d);
                   double var139 = var133 * 0.4;
                   double var109 = var58.H[var183].c;
                   double var126 = var58.H[var183].d;
                   double var146 = -var58.q + var61.q;
                   double var91 = var146;
                   double var118 = var109;
                   double var66 = var139;
                   if (var58.I[var58.D].s == com.saterskog.cell_lab.h.MYOCYTE) {
                      var118 = Math.cos(var109);
                      var91 = var146 - var58.ac * var118;
                      var66 = var139 + var118 * var118 * var58.d * var58.aa;
                      var118 = var109 + var118 * var58.ab;
                   }

                   if (var61.I[var61.D].s == com.saterskog.cell_lab.h.MYOCYTE) {
                      var146 = Math.cos(var126);
                      var109 = var61.ac;
                      var139 = var61.d;
                      double var161 = var61.aa;
                      var126 += var61.ab * var146;
                      var109 = var91 + var109 * var146;
                      var66 += var146 * var146 * var139 * var161;
                   } else {
                      var109 = var91;
                   }

                   var91 = var66;
                   if (var66 < 0.0 * var133 * 0.4) {
                      var91 = 0.0 * var133 * 0.4;
                   }

                   var66 = var91;
                   if (var91 > var133) {
                      var66 = var133;
                   }

                   var91 = Math.cos(var58.k + var118);
                   var118 = Math.sin(var118 + var58.k);
                   var139 = Math.cos(var61.k + var126);
                   var146 = Math.sin(var126 + var61.k);
                   var58.H[var183].g = (float)((var58.d - Cell.a) * var91 * 0.8);
                   var58.H[var183].h = (float)((var58.d - Cell.a) * var118 * 0.8);
                   var58.H[var183].i = (float)((var61.d - Cell.a) * var139 * 0.8);
                   var58.H[var183].j = (float)((var61.d - Cell.a) * var146 * 0.8);
                   var91 *= var58.d - var66 + var230.l;
                   var118 *= var58.d - var66 + var230.l;
                   var126 = var139 * (var61.d - var66 + var230.l);
                   var139 = var146 * (var61.d - var66 + var230.l);
                   if (!(
                      (var61.b + var126 - var58.b - var91) * (var61.b + var126 - var58.b - var91)
                            + (var61.c + var139 - var58.c - var118) * (var61.c + var139 - var58.c - var118)
                         > var155 * var155 * 2.0 * 2.0
                   )) {
                      double var34 = var58.e;
                      double var24 = var58.l;
                      double var32 = -var118;
                      var146 = var58.f;
                      var155 = var58.l;
                      double var28 = var61.e;
                      double var30 = var61.l;
                      double var26 = -var139;
                      double var162 = var61.f;
                      double var22 = var61.l;
                      var66 = 25.0 * var58.w * var61.w / (var58.w + var61.w);
                      if (var58.C > var61.C) {
                         var66 /= var58.C;
                      } else {
                         var66 /= var61.C;
                      }

                      double var42 = var61.b + var126 - var91 - var58.b;
                      double var36 = var61.c + var139 - var118 - var58.c;
                      double var38 = 1.0 + 2.0 * (var42 * var42 + var36 * var36) / 0.0036;
                      double var40 = 30.0 * Cell.a / (Cell.a + var230.l * 2.0F);
                      var24 = (var30 * var26 + var28 - (var24 * var32 + var34)) * var66 + var42 * var38 * var40;
                      var66 = var66 * (var22 * var126 + var162 - (var155 * var91 + var146)) + var36 * var38 * var40;
                      var58.g += var24;
                      var58.h += var66;
                      var58.i += var109;
                      var61.g -= var24;
                      var61.h -= var66;
                      var61.i -= var109;
                      var146 = 0.5 * (var58.b + var91 + var61.b + var126);
                      var109 = 0.5 * (var58.c + var118 + var61.c + var139);
                      var58.j = var58.j + (-var24 * (var109 - var58.c) + (var146 - var58.b) * var66);
                      var155 = var61.j;
                      var162 = -var24;
                      var22 = var61.c;
                      var61.j = var155 - (var66 * (var146 - var61.b) + var162 * (var109 - var22));
                      var66 = var118 * var126 - var91 * var139;
                      var91 = Math.signum(var66);
                      var66 = Math.sqrt(Math.abs(var66)) * var91 * var133 * var58.H[var183].k;
                      var58.j += var66;
                      var61.j -= var66;
                      var189 = var183;
                   } else {
                      for (int var190 = 0; var190 < var61.C; var190++) {
                         if (var61.H[var190].a == var1) {
                            var61.H[var190].a(var61.H[var61.C - 1]);
                            var61.C--;
                            break;
                         }
                      }

                      var58.H[var183].a(var58.H[var58.C - 1]);
                      var58.C--;
                      var189 = var183 - 1;
                   }
                }
             }

             var183 = var189 + 1;
          }

          var183 = 0;
          int var203 = 0;

          while (var203 < 4) {
             int var191 = -1;
             if (var203 == 0) {
                var191 = var58.K;
             }

             if (var203 == 1) {
                var191 = var58.L;
             }

             if (var203 == 2) {
                var191 = var58.M;
             }

             if (var203 == 3) {
                var191 = var58.N;
             }

             int var208 = var183;
             if (var191 != -1) {
                int[] var231 = this.aV[var191];
                int var206 = 0;

                while (true) {
                   var208 = var183;
                   if (var206 >= this.aW[var191]) {
                      break;
                   }

                   int var57 = var231[var206];
                   int var220 = var183;
                   if (var57 > var1) {
                      boolean var56 = true;
                      var220 = 0;

                      while (true) {
                         var209 = var56;
                         if (var220 >= var183) {
                            break;
                         }

                         if (this.K[var220] == var57) {
                            var209 = false;
                            break;
                         }

                         var220++;
                      }

                      var220 = var183;
                      if (var209) {
                         this.K[var183] = var57;
                         var220 = var183 + 1;
                      }
                   }

                   var206++;
                   var183 = var220;
                }
             }

             var203++;
             var183 = var208;
          }

          double var124 = var58.b;
          double var115 = var58.c;
          boolean var192b;
          if (var59 == com.saterskog.cell_lab.h.KERATINOCYTE) {
             var192b = true;
          } else {
             var192b = false;
          }

          label612: {
             if (!var192b) {
                for (int var204 = 0; var204 < var58.C; var204++) {
                   if (var58.H[var204].a >= 0) {
                      Cell var232 = this.x[var58.H[var204].a];
                      if (var232.I[var232.D].s == com.saterskog.cell_lab.h.KERATINOCYTE) {
                         var205 = true;
                         break label612;
                      }
                   }
                }
             }

             var205 = var192b;
          }

          for (int var207 = 0; var207 < var183; var207++) {
             int var222 = this.K[var207];
             Cell var233 = this.x[var222];
             h var238 = var233.I[var233.D].s;
             double var135 = var233.b;
             double var130 = var233.c;
             double var164 = (var115 - var130) * (var115 - var130) + (var124 - var135) * (var124 - var135);
             double var167 = var58.d;
             double var158 = var233.d;
             double var75 = var167 + var158;
             if (var164 < var75 * var75 && var164 != 0.0 && !var58.x && !var233.x) {
                double var98 = Math.sqrt(var164);
                var75 = (-var98 + var167 - var158) * (-var98 - var167 + var158) * (-var98 + var167 + var158) * (var98 + var167 + var158) / var164;
                double var170 = (var98 * var98 - var158 * var158 + var167 * var167) / (2.0 * var98);
                double var153 = (var135 - var124) / var98;
                double var144 = (var130 - var115) / var98;
                double var169 = var170 * var153;
                var170 *= var144;
                if (this.U) {
                   if (var58.B < 20 && var233.B < 20) {
                      double var172 = Math.sqrt(var75);
                      u var62 = var58.A[var58.B];
                      var58.B++;
                      u var63 = var233.A[var233.B];
                      var233.B++;
                      var172 /= 2.0 * var98;
                      var62.a = (var130 - var115) * var172 + var169;
                      var62.b = var170 - (var135 - var124) * var172;
                      var62.c = var169 - (var130 - var115) * var172;
                      var62.d = var170 + (var135 - var124) * var172;
                      var62.g = var222;
                      var63.g = var1;
                      var62.e = false;
                      var62.f = false;
                      var63.a = var62.c + var124 - var135;
                      var63.b = var62.d + var115 - var130;
                      var63.c = var62.a + var124 - var135;
                      var63.d = var62.b + var115 - var130;
                      var63.e = false;
                      var63.f = false;
                   } else {
                      com.saterskog.b.a.a(
                         "skit: Cell touches too many neighbors (>"
                            + Integer.toString(20)
                            + "), not supposed to normally happen and programmer was lazy enough to not gracefully handle this case."
                      );
                   }
                }

                if (var59 == com.saterskog.cell_lab.h.CILIOCYTE || var238 == com.saterskog.cell_lab.h.CILIOCYTE) {
                   var75 = (-var98 + var167 - var158) * (-var98 - var167 + var158) * (-var98 + var167 + var158) * (var167 + var98 + var158) / var164;
                   var158 = var58.w * var233.w / (var58.w + var233.w);
                   var164 = (var233.e - var58.e) * var158 / 0.02;
                   var158 = var158 * (var233.f - var58.f) / 0.02 * 0.2 * var144 + var164 * 0.2 * var153;
                   var153 *= var158;
                   var144 = var158 * var144;
                   var58.g += var153;
                   var58.h += var144;
                   var233.g -= var153;
                   var233.h -= var144;
                   var192i = 0;

                   while (true) {
                      if (var192i >= var58.C) {
                         var194 = true;
                         break;
                      }

                      if (var58.H[var192i].a == var222) {
                         var194 = false;
                         break;
                      }

                      var192i++;
                   }

                   if (var194) {
                      this.aY[this.aX] = var1;
                      this.aZ[this.aX] = var222;
                      this.aX++;
                   }
                }

                var98 = var75 * 500.0 / (0.5 / var58.a(6) + 0.5 / var233.a(6)) / var98;
                var75 = var98;
                if (var59 == com.saterskog.cell_lab.h.GAMETE) {
                   var75 = var98;
                   if (var238 == com.saterskog.cell_lab.h.GAMETE) {
                      var75 = var98;
                      if (var58.o > 0.5) {
                         var75 = var98;
                         if (var233.o > 0.5) {
                            if (var58.D == var233.b(1) && var58.b(1) == var233.D) {
                               var75 = var98 * -0.6;
                            } else {
                               label815: {
                                  if (var58.D != var233.b(1)) {
                                     var75 = var98;
                                     if (var58.b(1) != var233.D) {
                                        break label815;
                                     }
                                  }

                                  var75 = var98 * 0.0;
                               }
                            }
                         }
                      }
                   }
                }

                var98 = (var124 - var135) * var75;
                var75 *= var115 - var130;
                var58.g += var98;
                var58.h += var75;
                var233.g -= var98;
                var233.h -= var75;
                boolean var195b;
                if (var238 == com.saterskog.cell_lab.h.KERATINOCYTE) {
                   var195b = true;
                } else {
                   var195b = false;
                }

                if (!var195b) {
                   for (int var210 = 0; var210 < var233.C; var210++) {
                      if (var233.H[var210].a >= 0) {
                         Cell var240 = this.x[var233.H[var210].a];
                         if (var240.I[var240.D].s == com.saterskog.cell_lab.h.KERATINOCYTE) {
                            var195b = true;
                            break;
                         }
                      }
                   }
                }

                if (!this.bg) {
                   if (var59 == com.saterskog.cell_lab.h.VIROCYTE && !var195b && this.Y.a() < this.T * 5.0) {
                      if (var233.E == 1) {
                         var233.E = 4;
                      }

                      if (var233.E == 0) {
                         var233.E = 3;
                      }

                      if (var233.E == 2) {
                         var233.E = 5;
                      }

                      int var224 = var58.b(0);
                      int var211 = var224 - var224 + 40;
                      Gene var241 = var58.I[var224];
                      var233.I[var224].a(var241);
                      var233.I[(var241.i + var211) % 40].a(var58.I[var241.i]);
                      var233.I[(var241.j + var211) % 40].a(var58.I[var241.j]);
                      Gene var249 = var58.I[var241.i];
                      var233.I[(var249.i + var211) % 40].a(var58.I[var249.i]);
                      var233.I[(var249.j + var211) % 40].a(var58.I[var249.j]);
                      var241 = var58.I[var241.j];
                      var233.I[(var241.i + var211) % 40].a(var58.I[var241.i]);
                      var233.I[(var211 + var241.j) % 40].a(var58.I[var241.j]);
                   }

                   if (var238 == com.saterskog.cell_lab.h.VIROCYTE && !var205 && this.Y.a() < this.T * 5.0) {
                      if (var58.E == 1) {
                         var58.E = 4;
                      }

                      if (var58.E == 0) {
                         var58.E = 3;
                      }

                      if (var58.E == 2) {
                         var58.E = 5;
                      }

                      int var212 = var233.b(0);
                      int var225 = var212 - var212 + 40;
                      Gene var243 = var233.I[var212];
                      var58.I[var212].a(var243);
                      var58.I[(var243.i + var225) % 40].a(var233.I[var243.i]);
                      var58.I[(var243.j + var225) % 40].a(var233.I[var243.j]);
                      Gene var250 = var233.I[var243.i];
                      var58.I[(var250.i + var225) % 40].a(var233.I[var250.i]);
                      var58.I[(var250.j + var225) % 40].a(var233.I[var250.j]);
                      var243 = var233.I[var243.j];
                      var58.I[(var243.i + var225) % 40].a(var233.I[var243.i]);
                      var58.I[(var225 + var243.j) % 40].a(var233.I[var243.j]);
                   }
                }

                if ((var59 == com.saterskog.cell_lab.h.GLUEOCYTE && var58.C < 5 && !var195b || var233.I[var233.D].s == com.saterskog.cell_lab.h.GLUEOCYTE && var233.C < 5 && !var205)
                   && var58.C < 20
                   && var233.C < 20
                   && var58.o >= 0.1
                   && var233.o >= 0.1) {
                   int var213 = 0;

                   while (true) {
                      if (var213 >= var58.C) {
                         var214 = true;
                         break;
                      }

                      if (var58.H[var213].a == var222) {
                         var214 = false;
                         break;
                      }

                      var213++;
                   }

                   if (var214) {
                      Link var251 = var58.H[var58.C];
                      Link var245 = var233.H[var233.C];
                      var251.b = false;
                      var245.b = false;
                      var251.a = var222;
                      var245.a = var1;
                      var75 = Math.atan2(var233.c - var58.c, var233.b - var58.b);
                      var98 = var75 - var58.k;
                      var245.d = var98;
                      var251.c = var98;
                      var75 = var75 + Math.PI - var233.k;
                      var251.d = var75;
                      var245.c = var75;
                      var251.k = 0.5F;
                      var245.k = 0.5F;
                      var251.l = 0.0F;
                      var245.l = 0.0F;
                      var58.C++;
                      var233.C++;
                   }
                }

                if (var59 == com.saterskog.cell_lab.h.DEVOROCYTE && !var195b) {
                   var98 = 0.72 * this.T;
                   var75 = var98;
                   if (var98 > var233.w - 0.036) {
                      var75 = var233.w - 0.036;
                   }

                   var58.w += var75;
                   var233.w -= var75;
                   var58.p = var58.p + var233.p * var75 / var233.w;
                   var233.p = var233.p - var233.p * var75 / var233.w;
                   var58.X = (float)(var58.X + var233.X * var75 / var233.w);
                   var233.X = (float)(var233.X - var75 * var233.X / var233.w);
                }

                if (var238 == com.saterskog.cell_lab.h.DEVOROCYTE && !var205) {
                   var98 = 0.72 * this.T;
                   var75 = var98;
                   if (var98 > var58.w - 0.036) {
                      var75 = var58.w - 0.036;
                   }

                   var233.w += var75;
                   var58.w -= var75;
                   var233.p = var233.p + var58.p * var75 / var58.w;
                   var58.p = var58.p - var58.p * var75 / var58.w;
                   var233.X = (float)(var233.X + var58.X * var75 / var58.w);
                   var58.X = (float)(var58.X - var75 * var58.X / var58.w);
                }

                if (var59 == com.saterskog.cell_lab.h.SECROCYTE && var58.p >= 0.2) {
                   int var226 = var58.I[var58.D].u[4];
                   if (var226 == 1 && !var195b && (var238 != com.saterskog.cell_lab.h.SECROCYTE || var233.b(4) != 1)) {
                      var233.X = (float)(var233.X + 60.0 * this.T);
                   }

                   if (var226 == 2 && var238 != com.saterskog.cell_lab.h.KERATINOCYTE && (var238 != com.saterskog.cell_lab.h.SECROCYTE || var233.b(4) != 2)) {
                      var233.Y = (float)(var233.Y + 0.1F * this.T);
                   }

                   if (var226 == 3 && var58.o > 0.5) {
                      var195i = 0;

                      while (var195i < var233.C) {
                         int var215;
                         label499: {
                            if (var233.H[var195i].a == -1) {
                               var215 = var195i;
                               if (!((var58.b - 0.0) * (var58.b - 0.0) + (var58.c - 0.0) * (var58.c - 0.0) >= (this.e.k - var58.d) * (this.e.k - var58.d))) {
                                  break label499;
                               }

                               var233.C--;
                               var233.H[var195i].a(var233.H[var233.C]);
                            } else {
                               Cell var246 = this.x[var233.H[var195i].a];
                               var215 = var195i;
                               if (!(
                                  (var58.b - var246.b) * (var58.b - var246.b) + (var58.c - var246.c) * (var58.c - var246.c)
                                     <= (var58.d + var246.d) * (var58.d + var246.d)
                               )) {
                                  break label499;
                               }

                               var233.C--;
                               var233.H[var195i].a(var233.H[var233.C]);

                               for (int var216 = 0; var216 < var246.C; var216++) {
                                  if (var246.H[var216].a == var222) {
                                     var246.C--;
                                     var246.H[var216].a(var246.H[var246.C]);
                                  }
                               }
                            }

                            var215 = var195i - 1;
                         }

                         var195i = var215 + 1;
                      }
                   }

                   if (7 <= var226 && var226 < 11 && var238 != com.saterskog.cell_lab.h.LIPOCYTE) {
                      float[] var247 = var233.U;
                      var195i = var226 - 7;
                      var247[var195i] = (float)(var247[var195i] - 60.0 * this.T);
                   }

                   if (11 <= var226 && var226 < 15 && var238 != com.saterskog.cell_lab.h.LIPOCYTE) {
                      float[] var248 = var233.U;
                      var195i = var226 - 7 - 4;
                      var248[var195i] = (float)(var248[var195i] + 60.0 * this.T);
                   }
                }

                if (var238 == com.saterskog.cell_lab.h.SECROCYTE && var233.p >= 0.2) {
                   var222 = var233.I[var233.D].u[4];
                   if (var222 == 1 && !var205 && (var59 != com.saterskog.cell_lab.h.SECROCYTE || var58.b(4) != 1)) {
                      var58.X = (float)(var58.X + 60.0 * this.T);
                   }

                   if (var222 == 2 && var59 != com.saterskog.cell_lab.h.KERATINOCYTE && (var59 != com.saterskog.cell_lab.h.SECROCYTE || var58.b(4) != 2)) {
                      var58.Y = (float)(var58.Y + 0.1F * this.T);
                   }

                   if (var222 == 3 && var233.o > 0.5) {
                      var195i = 0;

                      while (var195i < var58.C) {
                         int var217;
                         label459: {
                            if (var58.H[var195i].a == -1) {
                               var217 = var195i;
                               if (!((var233.b - 0.0) * (var233.b - 0.0) + (var233.c - 0.0) * (var233.c - 0.0) >= (this.e.k - var233.d) * (this.e.k - var233.d))) {
                                  break label459;
                               }

                               var58.C--;
                               var58.H[var195i].a(var58.H[var58.C]);
                            } else {
                               Cell var239 = this.x[var58.H[var195i].a];
                               var217 = var195i;
                               if (var58.H[var195i].a == var1) {
                                  break label459;
                               }

                               var217 = var195i;
                               if (!(
                                  (var233.b - var239.b) * (var233.b - var239.b) + (var233.c - var239.c) * (var233.c - var239.c)
                                     <= (var233.d + var239.d) * (var233.d + var239.d)
                               )) {
                                  break label459;
                               }

                               var58.C--;
                               var58.H[var195i].a(var58.H[var58.C]);

                               for (int var218 = 0; var218 < var239.C; var218++) {
                                  if (var239.H[var218].a == var1) {
                                     var239.C--;
                                     var239.H[var218].a(var239.H[var239.C]);
                                  }
                               }
                            }

                            var217 = var195i - 1;
                         }

                         var195i = var217 + 1;
                      }
                   }

                   if (7 <= var222 && var222 < 11 && var59 != com.saterskog.cell_lab.h.LIPOCYTE) {
                      float[] var234 = var58.U;
                      var195i = var222 - 7;
                      var234[var195i] = (float)(var234[var195i] - 60.0 * this.T);
                   }

                   if (11 <= var222 && var222 < 15 && var59 != com.saterskog.cell_lab.h.LIPOCYTE) {
                      float[] var235 = var58.U;
                      var195i = var222 - 7 - 4;
                      var235[var195i] = (float)(var235[var195i] + 60.0 * this.T);
                   }
                }
             }
          }

          double var83 = var58.b * var58.b + var58.c * var58.c;
          if (var83 >= (this.e.k - var58.d) * (this.e.k - var58.d)) {
             var83 = Math.sqrt(var83);
             double var131 = var58.d;
             double var104 = Math.sqrt((-var83 + var131 - this.e.k) * (-var83 - var131 + this.e.k) * (-var83 + var131 + this.e.k) * (var83 + var131 + this.e.k))
                / var83;
             if (this.U) {
                if (var58.B >= 20) {
                   com.saterskog.b.a.a(
                      "skit: Cell touches too many neighbors (border in this case) (>"
                         + Integer.toString(20)
                         + "), not supposed to normally happen and programmer was lazy enough to not gracefully handle this case."
                   );
                } else {
                   double var136 = (var131 * var131 + (var83 * var83 - this.e.k * this.e.k)) / (2.0 * var83);
                   var131 = (0.0 - var124) * var136 / var83;
                   var136 = var136 * (0.0 - var115) / var83;
                   u var236 = var58.A[var58.B];
                   var58.B++;
                   var236.c = (0.0 - var115) * var104 / (2.0 * var83) + var131;
                   var236.d = var136 - (0.0 - var124) * var104 / (2.0 * var83);
                   var236.a = var131 - (0.0 - var115) * var104 / (2.0 * var83);
                   var236.b = var136 + (0.0 - var124) * var104 / (2.0 * var83);
                   var236.g = -1;
                   var236.e = false;
                   var236.f = false;
                }
             }

             if (!this.e.x) {
                var104 = 500.0 / var83 * var104 * var104 * 2.0 * var58.a(6);
                var58.g = var58.g - var58.b * var104;
                var58.h = var58.h - var104 * var58.c;
                if (var59 == com.saterskog.cell_lab.h.GLUEOCYTE && var58.C < 5 && var58.C < 20) {
                   var183 = 0;

                   while (true) {
                      if (var183 >= var58.C) {
                         var186 = true;
                         break;
                      }

                      if (var58.H[var183].a == -1) {
                         var186 = false;
                         break;
                      }

                      var183++;
                   }

                   if (var186) {
                      Link var237 = var58.H[var58.C];
                      var237.b = false;
                      var237.a = -1;
                      var237.c = Math.atan2(var58.c, var58.b) - var58.k;
                      var237.e = var58.b / var83 * (this.e.k + Cell.a * 0.4);
                      var237.f = var58.c / var83 * (this.e.k + Cell.a * 0.4);
                      var237.k = 0.5F;
                      var237.l = 0.0F;
                      var58.C++;
                   }
                }

                if (var59 == com.saterskog.cell_lab.h.CILIOCYTE) {
                   var183 = 0;

                   while (true) {
                      if (var183 >= var58.C) {
                         var188 = true;
                         break;
                      }

                      if (var58.H[var183].a == -1) {
                         var188 = false;
                         break;
                      }

                      var183++;
                   }

                   if (var188) {
                      this.aY[this.aX] = var1;
                      this.aZ[this.aX] = -1;
                      this.aX++;
                   }
                }
             }
          }

          var83 = var58.d * this.e.g;
          var83 *= 1.0 - 1.0 * this.T * var83 * 0.5 / var58.w;
          var58.g = var58.g - var58.e * var83;
          var58.h = var58.h - var83 * var58.f;
          if (!this.bg) {
             var115 = this.e.h;
             double var106 = this.e.j * var58.c / this.e.k;
             var83 = var58.h;
             var124 = var58.w;
             float var177;
             if (var58.I[var58.D].s == com.saterskog.cell_lab.h.BUOYOCYTE) {
                var177 = var58.a(1, 0);
             } else {
                var177 = 0.0F;
             }

             var58.h = var83 - (var177 - (var106 + var115)) * var124 * this.e.i;
          }

          var58.j = var58.j - var58.l * var58.d * var58.d * var58.d * this.e.g * 0.5;
       }

    private void c(boolean z, double d) {
        this.T = d;
        this.U = z;
        this.aX = 0;
        for (int i = 0; i < this.z; i++) {
            d(i);
        }
    }

    private void i() {
        for (int i = 0; i < this.z; i++) {
            Cell cell = this.x[i];
            cell.B = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = i2;
                    int i4 = -1;
                    if (i3 == 0) {
                        i4 = cell.K;
                    }
                    if (i3 == 1) {
                        i4 = cell.L;
                    }
                    if (i3 == 2) {
                        i4 = cell.M;
                    }
                    int i5 = i3 == 3 ? cell.N : i4;
                    if (i5 != -1) {
                        for (int i6 = 0; i6 < this.aW[i5]; i6++) {
                            int i7 = this.aV[i5][i6];
                            if (i7 > i) {
                                Cell cell2 = this.x[i7];
                                double d = ((cell.b - cell2.b) * (cell.b - cell2.b)) + ((cell.c - cell2.c) * (cell.c - cell2.c));
                                double d2 = cell.d;
                                double d3 = cell2.d;
                                double d4 = d2 + d3;
                                if (d < d4 * d4 && d != 0.0d) {
                                    double d5 = (d2 * d2) - (d3 * d3);
                                    if (d5 > d) {
                                        cell2.x = true;
                                    }
                                    if ((-d5) > d) {
                                        cell.x = true;
                                    }
                                    boolean z = false;
                                    Cell cell3 = null;
                                    Cell cell4 = null;
                                    if (d5 > d - ((Cell.a * Cell.a) * 0.01d) && cell.I[cell.D].s == com.saterskog.cell_lab.h.GAMETE && cell2.I[cell2.D].s == com.saterskog.cell_lab.h.GAMETE && cell.o > 0.5d && cell2.o > 0.5d) {
                                        if (d5 > d || this.Y.nextInt(2) == 0) {
                                            cell3 = cell2;
                                            z = true;
                                            cell4 = cell;
                                        } else {
                                            cell3 = cell;
                                            z = true;
                                            cell4 = cell2;
                                        }
                                    }
                                    if ((-d5) <= d - ((Cell.a * Cell.a) * 0.01d) || cell.I[cell.D].s != com.saterskog.cell_lab.h.GAMETE || cell2.I[cell2.D].s != com.saterskog.cell_lab.h.GAMETE || cell.o <= 0.5d || cell2.o <= 0.5d) {
                                        cell2 = cell4;
                                    } else {
                                        z = true;
                                        if ((-d5) > d || this.Y.nextInt(2) == 0) {
                                            cell3 = cell;
                                        } else {
                                            cell3 = cell2;
                                            cell2 = cell;
                                        }
                                    }
                                    if (z) {
                                        cell3.x = true;
                                        cell2.o = 0.0d;
                                        cell2.w += cell3.w;
                                        cell3.w = 0.0d;
                                        cell2.T = Gene.B[cell2.b(10)];
                                        cell2.p += cell3.p;
                                        cell2.D = cell2.b(0);
                                        if (cell3.E != cell2.E) {
                                            cell2.E = 6;
                                        }
                                        if (cell2.w > 0.36d) {
                                            cell2.w = 0.36d;
                                        }
                                        if (cell2.p > 1.0d) {
                                            cell2.p = 1.0d;
                                        }
                                        for (int i8 = 0; i8 < 40; i8++) {
                                            if (this.Y.nextInt(2) == 1) {
                                                cell2.I[i8].a(cell3.I[i8]);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
            }
        }
    }

    private void d(double d) {
        int i;
        double dA;
        for (int i2 = 0; i2 < this.B; i2 = i + 1) {
            Food food = this.A[i2];
            float f = food.d;
            float f2 = food.e;
            food.c = (float) (food.c - (0.006d * d));
            if (food.c < 0.0f) {
                food.a(this.A[this.B - 1]);
                this.B--;
                i = i2 - 1;
            } else {
                int i3 = ((int) ((((this.e.k + food.a) / (2.0d * this.e.k)) * this.bd) + 1.0d)) + (((int) ((((this.e.k + food.b) / (2.0d * this.e.k)) * this.bd) + 1.0d)) * (this.bd + 2));
                if (i3 >= 0 && i3 < this.bc.length) {
                    int i4 = this.bc[i3];
                    if (i4 < 404) {
                        this.ba[i3][i4] = i2;
                        if (food.f <= 0.0f) {
                            this.bb[i3][i4] = 1;
                        } else {
                            this.bb[i3][i4] = 2;
                        }
                        int[] iArr = this.bc;
                        iArr[i3] = iArr[i3] + 1;
                    } else {
                        com.saterskog.b.a.a("smellGridnMAX exhausted, food");
                    }
                }
                int i5 = ((int) (((food.a + this.e.k) / (2.0d * this.e.k)) * this.Z)) + 1 + ((((int) (((this.e.k + food.b) / (2.0d * this.e.k)) * this.Z)) + 1) * (this.Z + 2));
                if (i5 < 0 || i5 >= this.aW.length) {
                    com.saterskog.b.a.b("x:" + food.a + " y:" + food.b + " r:" + this.e.k);
                    throw new RuntimeException("sadfae");
                }
                boolean z = false;
                float f3 = f2;
                float f4 = f;
                i = i2;
                int i6 = 0;
                while (i6 < this.aW[i5]) {
                    Cell cell = this.x[this.aV[i5][i6]];
                    double d2 = ((cell.c - food.b) * (cell.c - food.b)) + ((cell.b - food.a) * (cell.b - food.a));
                    if (d2 < (cell.d + 0.007000000216066837d) * (cell.d + 0.007000000216066837d)) {
                        h hVar = cell.I[cell.D].s;
                        if (this.e.y) {
                            if (hVar == com.saterskog.cell_lab.h.CILIOCYTE) {
                                double dSqrt = Math.sqrt(d2);
                                double d3 = (food.a - cell.b) / dSqrt;
                                double d4 = (food.b - cell.c) / dSqrt;
                                double dCos = (Math.cos(cell.k) * d4) - (Math.sin(cell.k) * d3);
                                if ((0.0d < dCos) != cell.y) {
                                    dA = dCos * 0.075d * cell.a(2, 0);
                                } else {
                                    dA = dCos * 0.075d * cell.a(4, 0);
                                }
                                double d5 = (((dA - ((food.d - cell.e) * d4)) + ((food.e - cell.f) * d3)) - (cell.l * cell.d)) * 40.0d;
                                f4 = (float) (f4 + ((((-0.12d) * d3) + (d4 * d5)) * d));
                                f3 = (float) ((((d4 * (-0.12d)) - (d5 * d3)) * d) + f3);
                            }
                            if (d2 < cell.d * cell.d) {
                                double dSqrt2 = Math.sqrt(d2);
                                double d6 = ((500.0d * (cell.d - dSqrt2)) * 3.0d) / dSqrt2;
                                f4 = (float) (((food.a - cell.b) * d6 * d) + f4);
                                f3 = (float) ((d6 * (food.b - cell.c) * d) + f3);
                            }
                        }
                        if (hVar == com.saterskog.cell_lab.h.SECROCYTE && cell.b(4) == 2) {
                            food.f = (float) (food.f - d);
                        }
                        if (food.f <= 0.0f && hVar == com.saterskog.cell_lab.h.PHAGOCYTE) {
                            double dMin = Math.min(food.c, 0.36d - cell.w);
                            double d7 = 1.0d * d;
                            if (d7 < dMin) {
                                cell.e *= cell.w;
                                cell.f *= cell.w;
                                cell.w += d7;
                                cell.e /= cell.w;
                                cell.f /= cell.w;
                                food.c = (float) (food.c - d7);
                            } else {
                                cell.e *= cell.w;
                                cell.f *= cell.w;
                                cell.w += dMin;
                                cell.e /= cell.w;
                                cell.f /= cell.w;
                                food.c = (float) (food.c - dMin);
                                if (food.c <= 0.0d) {
                                    food.a(this.A[this.B - 1]);
                                    this.B--;
                                    i--;
                                    i6 = this.aW[i5];
                                    z = true;
                                }
                            }
                        }
                    }
                    i6++;
                }
                if (!z && this.e.y) {
                    float f5 = (float) (f4 - (((0.2d * food.d) * this.e.g) * d));
                    float f6 = (float) (f3 - (((0.2d * food.e) * this.e.g) * d));
                    food.a = (float) (food.a + (f5 * d));
                    food.b = (float) (food.b + (f6 * d));
                    if ((food.a * food.a) + (food.b * food.b) >= this.e.k * this.e.k) {
                        if (this.e.x) {
                            food.a(this.A[this.B - 1]);
                            this.B--;
                            i--;
                        } else {
                            float fSqrt = (float) Math.sqrt((food.a * food.a) + (food.b * food.b));
                            food.a = (((float) this.e.k) * food.a) / fSqrt;
                            food.b = (((float) this.e.k) * food.b) / fSqrt;
                            float f7 = (2.0f * ((food.a * f5) + (food.b * f6))) / (fSqrt * fSqrt);
                            f5 -= food.a * f7;
                            f6 -= f7 * food.b;
                            food.d = f5;
                            food.e = f6;
                        }
                    } else {
                        food.d = f5;
                        food.e = f6;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0b70 A[PHI: r8 r12 r15 r17
      0x0b70: PHI (r8v99 double) = (r8v28 double), (r8v28 double), (r8v28 double), (r8v103 double), (r8v28 double) binds: [B:84:0x0541, B:86:0x0585, B:88:0x058e, B:102:0x060c, B:95:0x05ec] A[DONT_GENERATE, DONT_INLINE]
      0x0b70: PHI (r12v12 double) = (r12v10 double), (r12v10 double), (r12v10 double), (r12v10 double), (r12v17 double) binds: [B:84:0x0541, B:86:0x0585, B:88:0x058e, B:102:0x060c, B:95:0x05ec] A[DONT_GENERATE, DONT_INLINE]
      0x0b70: PHI (r15v2 int) = (r15v1 int), (r15v1 int), (r15v1 int), (r15v6 int), (r15v1 int) binds: [B:84:0x0541, B:86:0x0585, B:88:0x058e, B:102:0x060c, B:95:0x05ec] A[DONT_GENERATE, DONT_INLINE]
      0x0b70: PHI (r17v2 int) = (r17v1 int), (r17v1 int), (r17v1 int), (r17v1 int), (r17v4 int) binds: [B:84:0x0541, B:86:0x0585, B:88:0x058e, B:102:0x060c, B:95:0x05ec] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
   private void e(double var1) {
          int var35 = 0;

          while (var35 < this.z) {
             Cell var42 = this.x[var35];
             double var3 = var42.w;
             if (var42.I[var42.D].s == com.saterskog.cell_lab.h.LIPOCYTE) {
                var3 = 0.072 + (var42.w + var42.S - 0.072) / 2.088 * 0.288;
             }

             int var31 = var35;
             if (var3 > var42.I[var42.D].b) {
                var31 = var35;
                if (var42.o > 0.5) {
                   var31 = var35;
                   if (var42.P <= var42.I[var42.D].u[9]) {
                      var31 = var35;
                      if (var42.p > 0.2) {
                         var31 = var35;
                         if (!var42.x) {
                            var31 = var35;
                            if (var42.I[var42.D].s != com.saterskog.cell_lab.h.GAMETE) {
                               var31 = var35;
                               if (this.a((Cell) null)) {
                                  this.S++;
                                  Cell var41 = this.x[this.z - 1];
                                  if (!this.bg && this.I) {
                                     float var30 = (float)var42.b - this.F;
                                     float var29 = (float)var42.c - this.G;
                                     var29 = var30 * var30 + var29 * var29;
                                     if (this.H < 0.0F || var29 < this.H) {
                                        this.H = var29;
                                     }
                                  }

                                  var42.O = 0;
                                  var41.O = 0;
                                  var41.B = 0;
                                  var41.a(var42);
                                  var41.F = 0;
                                  double var19 = var42.k;
                                  double var5 = var42.I[var42.D].d;
                                  if (var42.y) {
                                     var3 = -1.0;
                                  } else {
                                     var3 = 1.0;
                                  }

                                  double var21 = var19 + var3 * var5;
                                  var3 = var42.d * 0.05 * 2.0;
                                  double var25 = Math.cos(var21);
                                  double var23 = Math.sin(var21);
                                  var42.e -= 0.0 * var25;
                                  var42.f -= 0.0 * var23;
                                  var42.b = var42.b - (var25 * var3 + Math.sin(this.z * 10.34 + 43.0) * 1.0E-7);
                                  var42.c = var42.c - (var23 * var3 + Math.sin(this.z * 17.34 + 137.0) * 1.0E-7);
                                  var41.e += 0.0 * var25;
                                  var41.f += 0.0 * var23;
                                  var41.b = var41.b + (var25 * var3 + Math.sin(this.z * 12.34 + 13.4) * 1.0E-7);
                                  var5 = var41.c;
                                  var41.c = var3 * var23 + Math.sin(this.z * 19.34 + 63.0) * 1.0E-7 + var5;
                                  var5 = var42.w;
                                  var3 = var5;
                                  if (var42.I[var42.D].s == com.saterskog.cell_lab.h.LIPOCYTE) {
                                     var3 = var5 + var42.S;
                                  }

                                  var41.w = var42.I[var42.D].c * var3 - var42.I[var42.I[var42.D].j].s.v;
                                  var42.w = var3 * (1.0F - var42.I[var42.D].c) - var42.I[var42.I[var42.D].i].s.v;
                                  var42.w = var42.w - Math.max(0.0F, var42.I[var42.I[var42.D].i].v[6] - 1.0F) * 0.054000005F;
                                  var41.w = var41.w - Math.max(0.0F, var42.I[var42.I[var42.D].j].v[6] - 1.0F) * 0.054000005F;

                                  for (int var71 = 0; var71 < 4; var71++) {
                                     float var67 = var42.U[var71];
                                     var42.U[var71] = var42.I[var42.D].c * var67 + 1.0E-4F;
                                     var41.U[var71] = var67 * (1.0F - var42.I[var42.D].c) + 1.0E-4F;
                                  }

                                  var42.S = 0.0F;
                                  var41.S = 0.0F;
                                  var41.X = var42.X * (1.0F - var42.I[var42.D].c);
                                  var42.X = var42.X * var42.I[var42.D].c;
                                  var41.Y = var42.Y * (1.0F - var42.I[var42.D].c);
                                  var42.Y = var42.Y * var42.I[var42.D].c;
                                  var41.p = 0.5 * var42.p;
                                  var42.p = 0.5 * var42.p;
                                  var41.o = 0.0;
                                  var42.o = 0.0;
                                  var5 = var42.I[var42.D].e;
                                  if (var42.y) {
                                     var3 = -1.0;
                                  } else {
                                     var3 = 1.0;
                                  }

                                  var42.k = var3 * var5 + var21;
                                  var5 = var42.I[var42.D].f;
                                  if (var42.y) {
                                     var3 = -1.0;
                                  } else {
                                     var3 = 1.0;
                                  }

                                  var41.k = var3 * var5 + var21;
                                  boolean var40;
                                  if (var42.y != var42.I[var42.D].r) {
                                     var40 = true;
                                  } else {
                                     var40 = false;
                                  }

                                  var41.y = var40;
                                  if (var42.y != var42.I[var42.D].q) {
                                     var40 = true;
                                  } else {
                                     var40 = false;
                                  }

                                  var42.y = var40;
                                  var42.m++;
                                  var41.m--;

                                  for (int var72 = 0; var72 < var42.C; var72++) {
                                     if (var42.H[var72].a != -1) {
                                        for (int var32 = 0; var32 < this.x[var42.H[var72].a].C; var32++) {
                                           if (this.x[var42.H[var72].a].H[var32].a == var35) {
                                              this.x[var42.H[var72].a].H[var32].a(this.x[var42.H[var72].a].H[this.x[var42.H[var72].a].C - 1]);
                                              Cell var43 = this.x[var42.H[var72].a];
                                              var43.C--;
                                              break;
                                           }
                                        }
                                     }

                                     this.J[var72].a(var42.H[var72]);
                                  }

                                  int var39 = var42.C;
                                  var42.C = 0;
                                  var41.C = 0;
                                  var42.x = false;
                                  var41.x = false;
                                  if (var42.T != -1) {
                                     var42.T--;
                                     var41.T--;
                                     if (var42.T <= 0) {
                                        var42.x = true;
                                        var41.x = true;
                                     }
                                  }

                                  int var38 = -1;
                                  double var17 = -1.0;
                                  var5 = 1.0;
                                  if (var42.I[var42.D].m || var42.I[var42.D].n) {
                                     var31 = 0;
                                     double var7 = 1.0;
                                     var3 = -1.0;
                                     int var33 = -1;
                                     int var34 = -1;
                                     int var77 = -1;

                                     while (var31 < var39) {
                                        label236: {
                                           double var15 = var5;
                                           double var13 = var3;
                                           int var37 = var33;
                                           int var36 = var77;
                                           if (this.J[var31].a != -1) {
                                              double var27 = Math.cos(this.J[var31].c + var19);
                                              double var11 = Math.sin(this.J[var31].c + var19);
                                              double var9 = var25 * var27 + var23 * var11 - 2.0 * (0.5 - var42.b().c);
                                              var15 = var5;
                                              var13 = var3;
                                              var37 = var33;
                                              var36 = var77;
                                              if (!(var9 > 0.2)) {
                                                 var15 = var5;
                                                 var13 = var3;
                                                 var37 = var33;
                                                 var36 = var77;
                                                 if (!(var9 < -0.2)) {
                                                    var9 = (this.x[this.J[var31].a].b - var42.b) * var25 + (this.x[this.J[var31].a].c - var42.c) * var23;
                                                    if (var27 * -var23 + var11 * var25 > 0.0) {
                                                       var11 = var3;
                                                       if (var9 > var3) {
                                                          var11 = var9;
                                                          var77 = var31;
                                                       }

                                                       var15 = var5;
                                                       var13 = var11;
                                                       var37 = var33;
                                                       var36 = var77;
                                                       if (var9 < var7) {
                                                          var7 = var11;
                                                          var34 = var31;
                                                          var3 = var5;
                                                          var33 = var77;
                                                          var77 = var33;
                                                          var5 = var9;
                                                          break label236;
                                                       }
                                                    } else {
                                                       var11 = var5;
                                                       if (var9 < var5) {
                                                          var11 = var9;
                                                          var33 = var31;
                                                       }

                                                       var15 = var11;
                                                       var13 = var3;
                                                       var37 = var33;
                                                       var36 = var77;
                                                       if (var9 > var17) {
                                                          var38 = var31;
                                                          var5 = var7;
                                                          var7 = var3;
                                                          var17 = var9;
                                                          var3 = var11;
                                                          var77 = var33;
                                                          var33 = var77;
                                                          break label236;
                                                       }
                                                    }
                                                 }
                                              }
                                           }

                                           var3 = var15;
                                           var5 = var7;
                                           var7 = var13;
                                           var77 = var37;
                                           var33 = var36;
                                        }

                                        var31++;
                                        var7 = var5;
                                        var5 = var3;
                                        var3 = var7;
                                        var33 = var77;
                                        var77 = var33;
                                     }

                                     for (int var74 = 0; var74 < var39; var74++) {
                                        if (this.J[var74].a != -1) {
                                           var3 = Math.cos(this.J[var74].c + var19) * var25 + Math.sin(this.J[var74].c + var19) * var23 - 2.0 * (0.5 - var42.b().c);
                                           if (var42.I[var42.D].n
                                              && (var3 > 0.2 || var3 > -0.2 && (var74 == var77 || var74 == var38))
                                              && var41.C < 20
                                              && this.x[this.J[var74].a].C < 20) {
                                              var41.H[var41.C].a(this.J[var74]);
                                              var41.H[var41.C].c = this.J[var74].c + var19 - var41.k;
                                              var41.H[var41.C].d = this.J[var74].d;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].a(this.J[var74]);
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].a = this.z - 1;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].c = var41.H[var41.C].d;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].d = var41.H[var41.C].c;
                                              Cell var84 = this.x[this.J[var74].a];
                                              var84.C++;
                                              var41.C++;
                                           }

                                           if (var42.I[var42.D].m
                                              && (var3 < -0.2 || var3 < 0.2 && (var74 == var34 || var74 == var33))
                                              && var42.C < 20
                                              && this.x[this.J[var74].a].C < 20) {
                                              var42.H[var42.C].a(this.J[var74]);
                                              var42.H[var42.C].c = this.J[var74].c + var19 - var42.k;
                                              var42.H[var42.C].d = this.J[var74].d;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].a(this.J[var74]);
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].a = var35;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].c = var42.H[var42.C].d;
                                              this.x[this.J[var74].a].H[this.x[this.J[var74].a].C].d = var42.H[var42.C].c;
                                              Cell var85 = this.x[this.J[var74].a];
                                              var85.C++;
                                              var42.C++;
                                           }
                                        }
                                     }
                                  }

                                  if (var42.I[var42.D].l && 20 > var42.C && 20 > var41.C) {
                                     Link var86 = var42.H[var42.C];
                                     Link var44 = var41.H[var41.C];
                                     var86.b = true;
                                     var44.b = true;
                                     var86.a = this.z - 1;
                                     var44.a = var35;
                                     var3 = var21 - var42.k;
                                     var86.c = var3;
                                     var44.d = var3;
                                     var3 = Math.PI + var21 - var41.k;
                                     var44.c = var3;
                                     var86.d = var3;
                                     float var68 = var42.I[var42.D].h;
                                     var86.k = var68;
                                     var44.k = var68;
                                     var68 = var42.a(5);
                                     var86.l = var68;
                                     var44.l = var68;
                                     var42.C++;
                                     var41.C++;
                                  }

                                  var41.D = var42.I[var42.D].j;
                                  var42.D = var42.I[var42.D].i;
                                  if (var42.I[var42.D].s == com.saterskog.cell_lab.h.LIPOCYTE) {
                                     if (var42.w > 0.36) {
                                        var42.S = (float)(var42.w - 0.36);
                                        var42.w = 0.36;
                                     }
                                  } else if (var42.w > 0.36) {
                                     var42.w = 0.36;
                                  }

                                  if (var41.I[var41.D].s == com.saterskog.cell_lab.h.LIPOCYTE) {
                                     if (var41.w > 0.36) {
                                        var41.S = (float)(var41.w - 0.36);
                                        var41.w = 0.36;
                                     }
                                  } else if (var41.w > 0.36) {
                                     var41.w = 0.36;
                                  }

                                  if (var42.I[var42.D].s == com.saterskog.cell_lab.h.FLAGELLOCYTE) {
                                     for (int var75 = 0; var75 < var42.C; var75++) {
                                        if (Math.cos(var42.H[var75].c) < -0.8) {
                                           var42.x = true;
                                        }
                                     }
                                  }

                                  if (var41.I[var41.D].s == com.saterskog.cell_lab.h.FLAGELLOCYTE) {
                                     for (int var76 = 0; var76 < var41.C; var76++) {
                                        if (Math.cos(var41.H[var76].c) < -0.8) {
                                           var41.x = true;
                                        }
                                     }
                                  }

                                  if (var41.w <= 0.0) {
                                     this.a(this.z - 1, false);
                                  }

                                  var31 = var35;
                                  if (var42.w <= 0.0) {
                                     this.a(var35, false);
                                     var31 = var35 - 1;
                                  }
                               }
                            }
                         }
                      }
                   }
                }
             }

             var42.j = 0.0;
             var42.h = 0.0;
             var42.g = 0.0;
             var42.i = -var42.q * 0.3F;
             if (var42.I[var42.D].s == com.saterskog.cell_lab.h.FLAGELLOCYTE) {
                float var70 = var42.a(0, 0);
                var42.r = (float)(var42.r + var70 * var1);

                while (var42.r * 112.5 > Math.PI * 20) {
                   var42.r = (float)(var42.r - 0.5585053606381855);
                }

                if (!this.bg) {
                   var42.g = var42.g + Math.cos(var42.k) * var70;
                   var42.h = var42.h + Math.sin(var42.k) * var70;
                }
             }

             var35 = var31 + 1;
          }
       }

    private void j() {
        boolean z;
        int i = 0;
        while (i < this.z) {
            Cell cell = this.x[i];
            if ((cell.b * cell.b) + (cell.c * cell.c) >= this.e.k * this.e.k) {
                cell.x = true;
                z = true;
            } else {
                z = false;
            }
            if (cell.x) {
                a(i, (z || this.bg) ? false : true);
                i--;
            }
            i++;
        }
    }

    private void f(double d) {
        for (int i = 0; i < this.z; i++) {
            Cell cell = this.x[i];
            if (cell.o > 5.0d * d) {
                cell.d += (((cell.w / 400.0d) / cell.d) - cell.d) * 0.5d * 10.0d * d;
                if (cell.d > 0.03d) {
                    cell.d = 0.03d;
                }
            }
            if (cell.d > 0.03d || cell.d < Cell.a || cell.w < 0.072d || cell.Y > 1.0f) {
                cell.x = true;
            }
            if (cell.F < 100) {
                cell.b += cell.e * d;
                cell.c += cell.f * d;
                cell.k += cell.l * d;
            }
            cell.m += cell.n * d;
            if (cell.k > 3.141592653589793d) {
                cell.k -= 6.283185307179586d;
            }
            if (cell.k < -3.141592653589793d) {
                cell.k += 6.283185307179586d;
            }
            if (cell.m > 6.283185307179586d) {
                cell.m -= 12.566370614359172d;
            }
            if (cell.m < -6.283185307179586d) {
                cell.m += 12.566370614359172d;
            }
            cell.B = 0;
            cell.P = cell.C;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
   private void g(double var1) {
          for (int var16 = 0; var16 < this.z; var16++) {
             Cell var26 = this.x[var16];
             Gene var25 = var26.b();
             var26.Q = var26.w;
             var26.Z = var26.X - 0.05F * var26.X * (float)var1;
             var26.Y = (float)(var26.Y + (Math.min(var26.X, 10.0F) - var26.Y) * 0.05F * var1);
             var26.R = var26.p;
             if (var26.p < this.e.z) {
                var26.R = var26.R + 1.2 * (this.e.z - var26.p) * var1;
             }

             if (this.bg && var25.s.s) {
                var26.Q = var26.Q + 280.0 * var26.d * var26.d * var1;
             }

             Environment var27 = this.e;
             Gene var28 = var26.b();
             h var24 = var28.s;
             var26.o += var1;
             switch (Cell.AnonymousClass2.a[var24.ordinal()]) {
                case 1:
                   float var44 = var26.a(0, 0);
                   var26.Q -= var44 * (0.008 + var44 * 0.0409756) * var1;
                   break;
                case 2:
                   if (var26.o > 0.5) {
                      if (var26.a(5, 0) > 0.5F) {
                         var26.D = var26.b(0);
                         var24 = var28.s;
                         var26.o = 0.0;
                      } else if (var26.a(6, 0) > 0.5F) {
                         var26.D = var26.b(1);
                         var24 = var28.s;
                         var26.o = 0.0;
                      }
                   }
                   break;
                case 3:
                   if (var1 != 0.0) {
                      float var13 = var26.a(3, 0);
                      float var14 = var26.a(2, 0);
                      byte var17;
                      if (var26.y) {
                         var17 = -1;
                      } else {
                         var17 = 1;
                      }

                      var14 = var17 * var14;
                      float var15 = var26.a(4, 0);
                      var26.Q = var26.Q
                         - 8.0E-5F
                            / var1
                            * ((var13 - var26.aa) * (var13 - var26.aa) + (var14 - var26.ab) * (var14 - var26.ab) + (var15 - var26.ac) * (var15 - var26.ac));
                      var26.aa = var13;
                      var26.ab = var14;
                      var26.ac = var15;
                   }
                   break;
                case 4:
                   var26.R = 1.0;
                   break;
                case 5:
                   var26.Q = var26.Q + 400.0 * this.c(var26.b, var26.c) * var26.d * var26.d * var1;
                case 6:
                case 7:
                   var26.n = var26.n + (var26.l - var26.n) * Math.abs(var26.l - var26.n) * 1.0 * var1;
                case 8:
                default:
                   break;
                case 9:
                   var26.t = var26.t + (-var26.l * var26.d - var26.t * 100.0 * Math.abs(var26.t)) * var1;
                   double var36 = Math.sqrt(var26.u * var26.u + var26.v * var26.v);
                   var26.u = var26.u + (-var26.e - var26.u * 100.0 * var36) * var1;
                   double var30 = var26.v;
                   var26.v = (-var26.f - var36 * (var26.v * 100.0)) * var1 + var30;
                   break;
                case 10:
                   double var3 = var26.a(2, 0) * var1;
                   double var5 = var26.a(4, 0) * var1;
                   var26.Q = var26.Q - (Math.abs(var3) + Math.abs(var5)) * 0.001;
                   var26.r = (float)(var3 * 0.3 + var26.r);
                   var26.s = (float)(var26.s + var5 * 0.3);

                   while (var26.r * 112.5 > Math.PI * 20) {
                      var26.r = (float)(var26.r - 0.5585053606381855);
                   }

                   while (var26.r * 112.5 < -Math.PI * 20) {
                      var26.r = (float)(var26.r + 0.5585053606381855);
                   }

                   while (var26.s * 112.5 > Math.PI * 20) {
                      var26.s = (float)(var26.s - 0.5585053606381855);
                   }

                   while (var26.s * 112.5 < -Math.PI * 20) {
                      var26.s = (float)(var26.s + 0.5585053606381855);
                   }
                   break;
                case 11:
                   if (var26.R > 0.25) {
                      var26.R -= 0.44999999999999996 * var1;
                      if (var26.R < 0.25) {
                         var26.R = 0.25;
                      }
                   }

                   if (var26.R >= 0.2) {
                      var26.r = (float)(var26.r + var1);
                   }
             }

             var26.Q = var26.Q - var24.u * (1.38571428571 - 1.28571428571 * var27.n) * 400.0 * (var26.d + 0.0075) * var26.d * var1;
             if (var27.v && var26.o > 240.0) {
                var26.x = true;
             }

             if (var26.b != var26.b || var26.c != var26.c || var26.w != var26.w) {
                var26.x = true;
             }

             var26.O++;
             if (var26.O == 15) {
                var26.O = 0;
                if (this.Y.nextDouble() < var27.c * var1 * 40.0 * 15.0 / 3.0) {
                   for (int var46 = 0; var46 < 3; var46++) {
                      if (this.Y.nextInt(5) != 0) {
                         var26.G++;
                         Gene var63 = var26.I[this.Y.nextInt(40)];
                         com.saterskog.b.d var29 = this.Y;
                         boolean var23 = var27.u;
                         int var55 = var29.nextInt(95);
                         switch (var55) {
                            case 0:
                               for (int var49 = 0; var49 < 3; var49++) {
                                  float[] var66 = var63.a;
                                  var66[var49] = (float)(var66[var49] + var29.nextGaussian() * 0.15);
                                  if (var63.a[var49] < 0.0F) {
                                     var63.a[var49] = 0.0F;
                                  }

                                  if (var63.a[var49] > 1.0F) {
                                     var63.a[var49] = 1.0F;
                                  }
                               }
                               break;
                            case 1:
                               var63.d = (float)(var63.d + var29.nextGaussian());

                               while (var63.d < 0.0F) {
                                  var63.d = (float)(var63.d + (Math.PI * 2));
                               }

                               while (var63.d > Math.PI * 2) {
                                  var63.d = (float)(var63.d - (Math.PI * 2));
                               }
                               break;
                            case 2:
                               var63.e = (float)(var63.e + var29.nextGaussian());

                               while (var63.e < 0.0F) {
                                  var63.e = (float)(var63.e + (Math.PI * 2));
                               }

                               while (var63.e > Math.PI * 2) {
                                  var63.e = (float)(var63.e - (Math.PI * 2));
                               }
                               break;
                            case 3:
                               var63.f = (float)(var63.f + var29.nextGaussian());

                               while (var63.f < 0.0F) {
                                  var63.f = (float)(var63.f + (Math.PI * 2));
                               }

                               while (var63.f > Math.PI * 2) {
                                  var63.f = (float)(var63.f - (Math.PI * 2));
                               }
                               break;
                            case 4:
                               var63.g = (float)(var63.g * Math.exp(var29.nextGaussian() / 2.0));
                               if (var63.g > 10.0F) {
                                  var63.g = 10.0F;
                               }

                               if (var63.g < 0.1F) {
                                  var63.g = 0.1F;
                               }
                               break;
                            case 5:
                               var63.b = (float)(var63.b * Math.exp(var29.nextGaussian() / 2.0));
                               if (var63.b > 0.3672F) {
                                  var63.b = 0.3672F;
                               }

                               if (var63.b < 0.0648F) {
                                  var63.b = 0.0648F;
                               }
                               break;
                            case 6:
                               var63.c = (float)(var63.c + var29.nextGaussian() * 0.2);
                               if (var63.c < 0.1F) {
                                  var63.c = 0.1F;
                               }

                               if (var63.c > 0.9F) {
                                  var63.c = 0.9F;
                               }
                               break;
                            case 7:
                               if (!var23) {
                                  var63.i = var29.nextInt(40);
                               }
                               break;
                            case 8:
                               if (!var23) {
                                  var63.j = var29.nextInt(40);
                               }
                               break;
                            case 9:
                               if (!var23) {
                                  boolean var62;
                                  if (!var63.l) {
                                     var62 = true;
                                  } else {
                                     var62 = false;
                                  }

                                  var63.l = var62;
                               }
                               break;
                            case 10:
                               if (!var23) {
                                  boolean var61;
                                  if (!var63.m) {
                                     var61 = true;
                                  } else {
                                     var61 = false;
                                  }

                                  var63.m = var61;
                               }
                               break;
                            case 11:
                               if (!var23) {
                                  boolean var60;
                                  if (!var63.n) {
                                     var60 = true;
                                  } else {
                                     var60 = false;
                                  }

                                  var63.n = var60;
                               }
                               break;
                            case 12:
                               if (!var23) {
                                  do {
                                     var63.s = com.saterskog.cell_lab.h.B[var29.nextInt(com.saterskog.cell_lab.h.B.length)];
                                  } while (!var27.t[var63.s.ordinal()]);
                               }
                            case 13:
                            case 15:
                            case 16:
                            case 17:
                            default:
                               break;
                            case 14:
                               boolean var59;
                               if (!var63.o) {
                                  var59 = true;
                               } else {
                                  var59 = false;
                               }

                               var63.o = var59;
                               break;
                            case 18:
                               boolean var58;
                               if (!var63.q) {
                                  var58 = true;
                               } else {
                                  var58 = false;
                               }

                               var63.q = var58;
                               break;
                            case 19:
                               boolean var22;
                               if (!var63.r) {
                                  var22 = true;
                               } else {
                                  var22 = false;
                               }

                               var63.r = var22;
                               break;
                            case 20:
                               var63.h = Gene.a(0.0F, 35.0F, var63.h, var29);
                         }

                         if (var55 >= 22 && var55 < 33) {
                            int var50 = var55 - 22;
                            if (!var23 && var50 != 10) {
                               var63.u[var50] = var29.nextInt(Gene.w[var50]);
                            }
                         }

                         if (var55 >= 33 && var55 < 44 && !var23) {
                            var63.t[var55 - 33].d = (short)var29.nextInt(8);
                         }

                         if (var55 >= 44 && var55 < 55 && !var23) {
                            var63.t[var55 - 44].e = (short)var29.nextInt(3);
                         }

                         if (var55 >= 55 && var55 < 66) {
                            int var51 = var55 - 55;
                            var63.t[var51].a = Gene.a(-8.0F, 8.0F, var63.t[var51].a, var29);
                         }

                         if (var55 >= 66 && var55 < 77) {
                            int var52 = var55 - 66;
                            var63.t[var52].b = Gene.a(-8.0F, 8.0F, var63.t[var52].b, var29);
                         }

                         if (var55 >= 77 && var55 < 88) {
                            int var53 = var55 - 77;
                            var63.t[var53].c = Gene.a(-8.0F, 8.0F, var63.t[var53].c, var29);
                         }

                         if (var55 >= 88 && var55 < 95) {
                            int var54 = var55 - 88;
                            var63.v[var54] = Gene.a(Gene.z[var54], Gene.A[var54], var63.v[var54], var29);
                         }
                      } else if (!var27.u) {
                         var26.G++;
                         int var18 = this.Y.nextInt(40);
                         int var19 = var18;

                         while (var18 == var19) {
                            var19 = this.Y.nextInt(40);
                         }

                         int var20 = this.Y.nextInt(3);
                         if (var20 == 0) {
                            if (this.Y.nextInt(2) == 0) {
                               var26.I[var19].a(var26.I[var26.I[var18].i]);
                               var26.I[var18].i = var19;
                            } else {
                               var26.I[var19].a(var26.I[var26.I[var18].j]);
                               var26.I[var18].j = var19;
                            }
                         }

                         if (var20 == 1) {
                            var26.I[var19].l = true;
                            if (this.Y.nextInt(2) == 0) {
                               var26.I[var19].i = var26.I[var18].i;
                               var26.I[var19].j = var26.I[var18].i;
                               var26.I[var18].i = var19;
                            } else {
                               var26.I[var19].i = var26.I[var18].j;
                               var26.I[var19].j = var26.I[var18].j;
                               var26.I[var18].j = var19;
                            }
                         }

                         if (var20 == 2) {
                            var20 = var18;

                            while (var20 == var18 || var20 == var19) {
                               var20 = this.Y.nextInt(40);
                            }

                            if (this.Y.nextInt(2) == 0) {
                               int var21 = var26.I[var18].j;
                               var26.I[var18].j = var19;
                               if (this.Y.nextInt(2) == 0) {
                                  var26.I[var19].i = var20;
                                  var26.I[var19].j = var21;
                               } else {
                                  var26.I[var19].i = var21;
                                  var26.I[var19].j = var20;
                               }
                            } else {
                               int var57 = var26.I[var18].i;
                               var26.I[var18].i = var19;
                               if (this.Y.nextInt(2) == 0) {
                                  var26.I[var19].i = var20;
                                  var26.I[var19].j = var57;
                               } else {
                                  var26.I[var19].i = var57;
                                  var26.I[var19].j = var20;
                               }
                            }
                         }
                      }
                   }
                }
             }

             for (int var47 = 0; var47 < 3; var47++) {
                float[] var64 = var26.J;
                var64[var47] = (float)(var64[var47] + (var26.I[var26.D].a[var47] - var26.J[var47]) * 8.0 * var1);
             }

             double var9 = var26.a();
             double var37 = var25.g;
             double var31 = var37;
             if (var25.b > 0.36) {
                var31 = var37;
                if (var9 > 0.34559999999999996) {
                   var31 = 0.0;
                }
             }

             var37 = var31;
             if (var25.o) {
                var37 = var31;
                if (var26.w < 0.0936) {
                   var37 = var31 + 462.96296296296276 * (0.0936 - var26.w);
                }
             }

             for (int var48 = 0; var48 < var26.C; var48++) {
                if (var26.H[var48].a != -1) {
                   Cell var65 = this.x[var26.H[var48].a];
                   double var7 = var65.I[var65.D].g;
                   double var11 = var65.a();
                   var31 = var7;
                   if (var65.I[var65.D].b > 0.36) {
                      var31 = var7;
                      if (var11 > 0.34559999999999996) {
                         var31 = 0.0;
                      }
                   }

                   var7 = var31;
                   if (var65.I[var65.D].o) {
                      var7 = var31;
                      if (var65.w < 0.0936) {
                         var7 = var31 + 462.96296296296276 * (0.0936 - var65.w);
                      }
                   }

                   var7 = var7 * var9 - var11 * var37;
                   var31 = var7;
                   if (var7 > 0.1) {
                      var31 = 0.1;
                   }

                   var7 = var31;
                   if (var31 < -0.1) {
                      var7 = -0.1;
                   }

                   var26.Q -= var7 * var1;
                   var7 = var26.p - var65.p;
                   var31 = var7;
                   if (var7 > 0.6) {
                      var31 = 0.6;
                   }

                   var7 = var31;
                   if (var31 < -0.6) {
                      var7 = -0.6;
                   }

                   var26.R -= var7 * var1;
                   var26.Z = (float)(var26.Z + (var65.X - var26.X) * 3.0F * var1);
                }
             }

             if (var25.s == com.saterskog.cell_lab.h.LIPOCYTE) {
                if (var26.Q > 0.36) {
                   var26.S = (float)(var26.S + (var26.Q - 0.36));
                   var26.Q = 0.36;
                   if (var26.S > 1.8F) {
                      var26.S = 1.8F;
                   }
                } else if (var26.S > 0.0F) {
                   var31 = Math.min((double)var26.S, 0.36 - var26.Q);
                   var26.Q += var31;
                   var26.S = (float)(var26.S - var31);
                }
             } else if (var26.Q > 0.36) {
                var26.Q = 0.36;
             }

             if (var26.R > 1.0) {
                var26.R = 1.0;
             }

             if (var26.p < 0.1) {
                var26.x = true;
             }
          }
       }

    private void h(double d) {
        int i = 0;
        while (i < this.C) {
            this.y[i].d += 0.5d * d;
            double d2 = this.y[i].c / 0.03d;
            if (this.y[i].d > d2 * 1.0d * d2) {
                e eVar = this.y[i];
                e eVar2 = this.y[this.C - 1];
                eVar.a = eVar2.a;
                eVar.b = eVar2.b;
                eVar.c = eVar2.c;
                eVar.d = eVar2.d;
                eVar.e[0] = eVar2.e[0];
                eVar.e[1] = eVar2.e[1];
                eVar.e[2] = eVar2.e[2];
                eVar.e[3] = eVar2.e[3];
                this.C--;
                i--;
            }
            i++;
        }
    }

    private void k() {
        double dB;
        double dB2;
        double dB3;
        double dB4;
        boolean z = false;
        if (this.e.w) {
            boolean[] zArr = this.e.t;
            int length = zArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (zArr[i]) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                while (this.z < this.ab) {
                    do {
                        dB3 = this.Y.b() * this.e.k;
                        dB4 = this.Y.b() * this.e.k;
                    } while ((dB3 * dB3) + (dB4 * dB4) > this.e.k * this.e.k);
                    b(dB3, dB4);
                }
                if (this.Y.nextInt(15) == 0) {
                    do {
                        dB = this.Y.b() * this.e.k;
                        dB2 = this.Y.b() * this.e.k;
                    } while ((dB * dB) + (dB2 * dB2) > this.e.k * this.e.k);
                    b(dB, dB2);
                }
            }
        }
    }

    private void i(double d) {
        double dB;
        double dB2;
        int iA = this.Y.a(((((this.e.a * this.e.k) * this.e.k) / this.e.b) / (1.0d + this.e.p)) * d);
        for (int i = 0; i < iA; i++) {
            do {
                dB = this.Y.b() * this.e.k;
                dB2 = this.Y.b() * this.e.k;
            } while ((dB * dB) + (dB2 * dB2) > this.e.k * this.e.k);
            int iA2 = 1;
            if (this.e.p > 0.0d) {
                iA2 = this.Y.a(1.0d + this.e.p);
            }
            for (int i2 = 0; i2 < iA2; i2++) {
                a((this.Y.nextGaussian() * this.e.q) + dB, (this.Y.nextGaussian() * this.e.q) + dB2, this.e.b, this.e.o);
            }
        }
    }

    private void l() {
        float f;
        float f2;
        if (!this.L) {
            com.saterskog.b.a.b("ctdextras:Tried to construct primitives for not yet calculated geometry");
            return;
        }
        int length = com.saterskog.cell_lab.h.B.length;
        int i = length + (this.bg ? 1 : 0);
        int i2 = this.av[i - 1] + this.aw[i - 1];
        for (int i3 = 0; i3 < length; i3++) {
            int[] iArr = this.D[i3];
            h hVar = com.saterskog.cell_lab.h.B[i3];
            if (hVar.y == -1) {
                this.aw[i + i3] = i2;
                this.av[i + i3] = 0;
            } else {
                this.aw[i + i3] = i2;
                if (hVar.t) {
                    double d = 1.0d / (hVar.A * 33.333333333333336d);
                    double dSqrt = Math.sqrt(1.0d - (d * d));
                    for (int i4 = 0; i4 < this.E[i3]; i4++) {
                        Cell cell = this.x[iArr[i4]];
                        float f3 = cell.J[0] + (cell.X * 0.1f);
                        float f4 = cell.J[1] + cell.Y;
                        float f5 = cell.J[2];
                        double dSin = Math.sin(cell.k) * cell.d;
                        double dCos = Math.cos(cell.k) * cell.d;
                        this.ad[i2 * 2] = (float) (((-dSin) * dSqrt) - (dCos * d));
                        this.ad[(i2 * 2) + 1] = (float) ((dCos * dSqrt) - (dSin * d));
                        this.ad[(i2 * 2) + 2] = (float) ((dSin * dSqrt) - (dCos * d));
                        this.ad[(i2 * 2) + 3] = (float) (((-dCos) * dSqrt) - (dSin * d));
                        this.ad[(i2 * 2) + 4] = (float) (dCos * (-hVar.A) * 33.333333333333336d);
                        this.ad[(i2 * 2) + 5] = (float) (dSin * (-hVar.A) * 33.333333333333336d);
                        float f6 = cell.r;
                        this.ae[i2 * 4] = (float) d;
                        this.ae[(i2 * 4) + 1] = (float) dSqrt;
                        this.ae[(i2 * 4) + 2] = f6;
                        this.ae[(i2 * 4) + 3] = 0.0f;
                        this.ae[(i2 * 4) + 4] = (float) d;
                        this.ae[(i2 * 4) + 5] = (float) (-dSqrt);
                        this.ae[(i2 * 4) + 6] = f6;
                        this.ae[(i2 * 4) + 7] = 0.0f;
                        this.ae[(i2 * 4) + 8] = (float) (hVar.A * 33.333333333333336d);
                        this.ae[(i2 * 4) + 9] = 0.0f;
                        this.ae[(i2 * 4) + 10] = f6;
                        this.ae[(i2 * 4) + 11] = 0.0f;
                        this.ag[i2 * 4] = f3;
                        this.ag[(i2 * 4) + 1] = f4;
                        this.ag[(i2 * 4) + 2] = f5;
                        this.ag[(i2 * 4) + 3] = (float) cell.d;
                        this.ag[(i2 * 4) + 4] = f3;
                        this.ag[(i2 * 4) + 5] = f4;
                        this.ag[(i2 * 4) + 6] = f5;
                        this.ag[(i2 * 4) + 7] = (float) cell.d;
                        this.ag[(i2 * 4) + 8] = f3;
                        this.ag[(i2 * 4) + 9] = f4;
                        this.ag[(i2 * 4) + 10] = f5;
                        this.ag[(i2 * 4) + 11] = (float) cell.d;
                        this.af[i2 * 4] = (float) cell.b;
                        this.af[(i2 * 4) + 1] = (float) cell.c;
                        this.af[(i2 * 4) + 2] = 0.0f;
                        this.af[(i2 * 4) + 3] = 0.0f;
                        this.af[(i2 * 4) + 4] = (float) cell.b;
                        this.af[(i2 * 4) + 5] = (float) cell.c;
                        this.af[(i2 * 4) + 6] = 0.0f;
                        this.af[(i2 * 4) + 7] = 0.0f;
                        this.af[(i2 * 4) + 8] = (float) cell.b;
                        this.af[(i2 * 4) + 9] = (float) cell.c;
                        this.af[(i2 * 4) + 10] = 0.0f;
                        this.af[(i2 * 4) + 11] = 0.0f;
                        i2 += 3;
                    }
                } else {
                    for (int i5 = 0; i5 < this.E[i3]; i5++) {
                        Cell cell2 = this.x[iArr[i5]];
                        float f7 = cell2.J[0] + (cell2.X * 0.1f);
                        float f8 = cell2.J[1] + cell2.Y;
                        float f9 = cell2.J[2];
                        float fCos = (float) (Math.cos(cell2.k) * (cell2.d + hVar.A));
                        float fSin = (float) (Math.sin(cell2.k) * (cell2.d + hVar.A));
                        float f10 = -fSin;
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        float f13 = (hVar == com.saterskog.cell_lab.h.STEREOCYTE || hVar == com.saterskog.cell_lab.h.SENSEOCYTE || hVar == com.saterskog.cell_lab.h.SECROCYTE) ? (float) cell2.k : 0.0f;
                        if (hVar == com.saterskog.cell_lab.h.GLUEOCYTE) {
                            f11 = (float) cell2.u;
                            f12 = (float) cell2.v;
                        }
                        if (hVar == com.saterskog.cell_lab.h.CILIOCYTE) {
                            f = cell2.y ? cell2.s : cell2.r;
                            f2 = cell2.y ? cell2.r : cell2.s;
                        } else {
                            float f14 = f12;
                            f = f11;
                            f2 = f14;
                        }
                        this.ad[(i2 * 2) + 0] = (-fCos) + f10;
                        this.ad[(i2 * 2) + 1] = (-fSin) + fCos;
                        this.ad[(i2 * 2) + 2] = fCos - f10;
                        this.ad[(i2 * 2) + 3] = fSin - fCos;
                        this.ad[(i2 * 2) + 4] = fCos + f10;
                        this.ad[(i2 * 2) + 5] = fSin + fCos;
                        this.ad[(i2 * 2) + 6] = (-fCos) + f10;
                        this.ad[(i2 * 2) + 7] = (-fSin) + fCos;
                        this.ad[(i2 * 2) + 8] = (-fCos) - f10;
                        this.ad[(i2 * 2) + 9] = (-fSin) - fCos;
                        this.ad[(i2 * 2) + 10] = fCos - f10;
                        this.ad[(i2 * 2) + 11] = fSin - fCos;
                        this.ae[i2 * 4] = -1.0f;
                        this.ae[(i2 * 4) + 1] = 1.0f;
                        this.ae[(i2 * 4) + 2] = f;
                        this.ae[(i2 * 4) + 3] = f2;
                        this.ae[(i2 * 4) + 4] = 1.0f;
                        this.ae[(i2 * 4) + 5] = -1.0f;
                        this.ae[(i2 * 4) + 6] = f;
                        this.ae[(i2 * 4) + 7] = f2;
                        this.ae[(i2 * 4) + 8] = 1.0f;
                        this.ae[(i2 * 4) + 9] = 1.0f;
                        this.ae[(i2 * 4) + 10] = f;
                        this.ae[(i2 * 4) + 11] = f2;
                        this.ae[(i2 * 4) + 12] = -1.0f;
                        this.ae[(i2 * 4) + 13] = 1.0f;
                        this.ae[(i2 * 4) + 14] = f;
                        this.ae[(i2 * 4) + 15] = f2;
                        this.ae[(i2 * 4) + 16] = -1.0f;
                        this.ae[(i2 * 4) + 17] = -1.0f;
                        this.ae[(i2 * 4) + 18] = f;
                        this.ae[(i2 * 4) + 19] = f2;
                        this.ae[(i2 * 4) + 20] = 1.0f;
                        this.ae[(i2 * 4) + 21] = -1.0f;
                        this.ae[(i2 * 4) + 22] = f;
                        this.ae[(i2 * 4) + 23] = f2;
                        this.ag[i2 * 4] = f7;
                        this.ag[(i2 * 4) + 1] = f8;
                        this.ag[(i2 * 4) + 2] = f9;
                        this.ag[(i2 * 4) + 3] = (float) cell2.d;
                        this.ag[(i2 * 4) + 4] = f7;
                        this.ag[(i2 * 4) + 5] = f8;
                        this.ag[(i2 * 4) + 6] = f9;
                        this.ag[(i2 * 4) + 7] = (float) cell2.d;
                        this.ag[(i2 * 4) + 8] = f7;
                        this.ag[(i2 * 4) + 9] = f8;
                        this.ag[(i2 * 4) + 10] = f9;
                        this.ag[(i2 * 4) + 11] = (float) cell2.d;
                        this.ag[(i2 * 4) + 12] = f7;
                        this.ag[(i2 * 4) + 13] = f8;
                        this.ag[(i2 * 4) + 14] = f9;
                        this.ag[(i2 * 4) + 15] = (float) cell2.d;
                        this.ag[(i2 * 4) + 16] = f7;
                        this.ag[(i2 * 4) + 17] = f8;
                        this.ag[(i2 * 4) + 18] = f9;
                        this.ag[(i2 * 4) + 19] = (float) cell2.d;
                        this.ag[(i2 * 4) + 20] = f7;
                        this.ag[(i2 * 4) + 21] = f8;
                        this.ag[(i2 * 4) + 22] = f9;
                        this.ag[(i2 * 4) + 23] = (float) cell2.d;
                        float f15 = (float) cell2.t;
                        if (hVar == com.saterskog.cell_lab.h.SECROCYTE) {
                            f15 = cell2.r;
                        }
                        this.af[i2 * 4] = (float) cell2.b;
                        this.af[(i2 * 4) + 1] = (float) cell2.c;
                        this.af[(i2 * 4) + 2] = f15;
                        this.af[(i2 * 4) + 3] = f13;
                        this.af[(i2 * 4) + 4] = (float) cell2.b;
                        this.af[(i2 * 4) + 5] = (float) cell2.c;
                        this.af[(i2 * 4) + 6] = f15;
                        this.af[(i2 * 4) + 7] = f13;
                        this.af[(i2 * 4) + 8] = (float) cell2.b;
                        this.af[(i2 * 4) + 9] = (float) cell2.c;
                        this.af[(i2 * 4) + 10] = f15;
                        this.af[(i2 * 4) + 11] = f13;
                        this.af[(i2 * 4) + 12] = (float) cell2.b;
                        this.af[(i2 * 4) + 13] = (float) cell2.c;
                        this.af[(i2 * 4) + 14] = f15;
                        this.af[(i2 * 4) + 15] = f13;
                        this.af[(i2 * 4) + 16] = (float) cell2.b;
                        this.af[(i2 * 4) + 17] = (float) cell2.c;
                        this.af[(i2 * 4) + 18] = f15;
                        this.af[(i2 * 4) + 19] = f13;
                        this.af[(i2 * 4) + 20] = (float) cell2.b;
                        this.af[(i2 * 4) + 21] = (float) cell2.c;
                        this.af[(i2 * 4) + 22] = f15;
                        this.af[(i2 * 4) + 23] = f13;
                        i2 += 6;
                    }
                }
                this.av[i + i3] = i2 - this.aw[i + i3];
            }
        }
    }

    public final void a(float var1, float var2, float var3, float var4) {
          com.saterskog.b.a.b();
          if (!this.L) {
             com.saterskog.b.a.b("ctd:Tried to construct primitives for not yet calculated geometry");
          } else {
             for (int var33 = 0; var33 < com.saterskog.cell_lab.h.B.length + 1; var33++) {
                this.E[var33] = 0;
             }

             for (int var104 = 0; var104 < this.z; var104++) {
                Cell var42 = this.x[var104];
                if (!(var42.b < var1 - 0.12F) && !(var42.b > var2 + 0.12F) && !(var42.c < var3 - 0.12F) && !(var42.c > var4 + 0.12F) && !var42.x) {
                   int var34 = var42.I[var42.D].s.ordinal();
                   this.D[var34][this.E[var34]] = var104;
                   int[] var140 = this.E;
                   var140[var34]++;
                }
             }

             if (this.bg) {
                for (int var105 = 0; var105 < this.z; var105++) {
                   this.D[com.saterskog.cell_lab.h.B.length][this.E[com.saterskog.cell_lab.h.B.length]] = var105;
                   int[] var141 = this.E;
                   int var111 = com.saterskog.cell_lab.h.B.length;
                   var141[var111]++;
                }
             }

             com.saterskog.b.a.b();
             int var106 = 0;
             int var35 = 0;
             int var36 = 0;

             while (true) {
                int var37 = com.saterskog.cell_lab.h.B.length;
                int var112;
                if (this.bg) {
                   var112 = 1;
                } else {
                   var112 = 0;
                }

                if (var36 >= var112 + var37) {
                   com.saterskog.b.a.b();
                   this.ap = 0;

                   for (int var110 = 0; var110 < this.z; var110++) {
                      Cell var144 = this.x[var110];
                      if (!(var144.b < var1 - 0.06F) && !(var144.b > var2 + 0.06F) && !(var144.c < var3 - 0.06F) && !(var144.c > var4 + 0.06F) && var144.C != 0) {
                         for (int var118 = 0; var118 < var144.C; var118++) {
                            Link var143 = var144.H[var118];
                            if (var143.a <= var110) {
                               var35 = 0;

                               while (var35 < var144.B && var143.a != var144.A[var35].g) {
                                  var35++;
                               }

                               float var102 = (float)Cell.a * 0.7F;
                               float var89;
                               float var92;
                               float var94;
                               float var96;
                               if (var35 == var144.B) {
                                  if (var143.a == -1) {
                                     double var68 = Math.sqrt(var144.b * var144.b + var144.c * var144.c);
                                     double var58 = var144.b;
                                     var58 = var143.e * 0.5 + var58 * 0.5;
                                     double var77 = var144.c;
                                     var77 = var143.f * 0.5 + var77 * 0.5;
                                     var68 = 0.5F * var102 / var68;
                                     var96 = (float)(var144.c * var68 + var58);
                                     var94 = (float)(var58 - var144.c * var68);
                                     var92 = (float)(var77 - var144.b * var68);
                                     var89 = (float)(var68 * var144.b + var77);
                                  } else {
                                     Cell var157 = this.x[var143.a];
                                     double var70 = Math.sqrt((var144.b - var157.b) * (var144.b - var157.b) + (var144.c - var157.c) * (var144.c - var157.c));
                                     double var83 = (var144.d + 0.5 * (var70 - var144.d - var157.d)) / var70;
                                     double var60 = var144.b * var83 + var157.b * (1.0 - var83);
                                     double var79 = var144.c;
                                     var79 = (1.0 - var83) * var157.c + var79 * var83;
                                     var70 = 0.5F * var102 / var70;
                                     var96 = (float)(var60 - (var157.c - var144.c) * var70);
                                     var94 = (float)(var60 + (var157.c - var144.c) * var70);
                                     var92 = (float)((var157.b - var144.b) * var70 + var79);
                                     var89 = (float)(var79 - var70 * (var157.b - var144.b));
                                  }
                               } else {
                                  u var158 = var144.A[var35];
                                  if (var158.e) {
                                     continue;
                                  }

                                  float var100 = (float)(var158.a + var144.b);
                                  float var101 = (float)(var158.c + var144.b);
                                  float var97 = (float)(var158.b + var144.c);
                                  float var98 = (float)(var158.d + var144.c);
                                  float var32 = (var101 - var100) * (var101 - var100) + (var98 - var97) * (var98 - var97);
                                  var89 = var98;
                                  var92 = var97;
                                  var94 = var101;
                                  var96 = var100;
                                  if (var32 < var102 * var102) {
                                     var94 = (float)Math.sqrt(var32);
                                     var89 = 0.5F * (var100 + var101);
                                     var92 = 0.5F * (var97 + var98);
                                     var102 /= var94;
                                     var94 = (var101 - var89) * var102 + var89;
                                     var96 = (var100 - var89) * var102 + var89;
                                     var89 = (var98 - var92) * var102 + var92;
                                     var92 = (var97 - var92) * var102 + var92;
                                  }
                               }

                               this.an[this.ap * 4] = (float)(var143.g + var144.b);
                               this.an[this.ap * 4 + 1] = (float)(var143.h + var144.c);
                               this.an[this.ap * 4 + 2] = 0.0F;
                               this.an[this.ap * 4 + 3] = 1.0F;
                               this.an[this.ap * 4 + 4] = var96;
                               this.an[this.ap * 4 + 5] = var92;
                               this.an[this.ap * 4 + 6] = -1.0F;
                               this.an[this.ap * 4 + 7] = 0.0F;
                               this.an[this.ap * 4 + 8] = var94;
                               this.an[this.ap * 4 + 9] = var89;
                               this.an[this.ap * 4 + 10] = 1.0F;
                               this.an[this.ap * 4 + 11] = 0.0F;
                               this.ao[this.ap] = (float)(
                                  -1.0
                                     + 2.0
                                        * ((var143.g + var144.b - var96) * (var94 - var96) + (var143.h + var144.c - var92) * (var89 - var92))
                                        / ((var94 - var96) * (var94 - var96) + (var89 - var92) * (var89 - var92))
                               );
                               this.ao[this.ap + 1] = -1.0F;
                               this.ao[this.ap + 2] = 1.0F;
                               this.ap += 3;
                               if (var143.a == -1) {
                                  this.an[this.ap * 4] = (float)var143.e;
                                  this.an[this.ap * 4 + 1] = (float)var143.f;
                                  this.an[this.ap * 4 + 2] = 0.0F;
                                  this.an[this.ap * 4 + 3] = 1.0F;
                                  this.an[this.ap * 4 + 4] = var96;
                                  this.an[this.ap * 4 + 5] = var92;
                                  this.an[this.ap * 4 + 6] = -1.0F;
                                  this.an[this.ap * 4 + 7] = 0.0F;
                                  this.an[this.ap * 4 + 8] = var94;
                                  this.an[this.ap * 4 + 9] = var89;
                                  this.an[this.ap * 4 + 10] = 1.0F;
                                  this.an[this.ap * 4 + 11] = 0.0F;
                                  this.ao[this.ap] = (float)(
                                     2.0
                                           * ((var143.e - var96) * (var94 - var96) + (var143.f - var92) * (var89 - var92))
                                           / ((var89 - var92) * (var89 - var92) + (var94 - var96) * (var94 - var96))
                                        - 1.0
                                  );
                                  this.ao[this.ap + 1] = -1.0F;
                                  this.ao[this.ap + 2] = 1.0F;
                               } else {
                                  Cell var159 = this.x[var143.a];
                                  this.an[this.ap * 4] = (float)(var143.i + var159.b);
                                  this.an[this.ap * 4 + 1] = (float)(var143.j + var159.c);
                                  this.an[this.ap * 4 + 2] = 0.0F;
                                  this.an[this.ap * 4 + 3] = 1.0F;
                                  this.an[this.ap * 4 + 4] = var96;
                                  this.an[this.ap * 4 + 5] = var92;
                                  this.an[this.ap * 4 + 6] = -1.0F;
                                  this.an[this.ap * 4 + 7] = 0.0F;
                                  this.an[this.ap * 4 + 8] = var94;
                                  this.an[this.ap * 4 + 9] = var89;
                                  this.an[this.ap * 4 + 10] = 1.0F;
                                  this.an[this.ap * 4 + 11] = 0.0F;
                                  this.ao[this.ap] = (float)(
                                     2.0
                                           * ((var143.i + var159.b - var96) * (var94 - var96) + (var143.j + var159.c - var92) * (var89 - var92))
                                           / ((var89 - var92) * (var89 - var92) + (var94 - var96) * (var94 - var96))
                                        - 1.0
                                  );
                                  this.ao[this.ap + 1] = -1.0F;
                                  this.ao[this.ap + 2] = 1.0F;
                               }

                               this.ap += 3;
                            }
                         }
                      }
                   }

                   com.saterskog.b.a.b();
                   this.l();
                   com.saterskog.b.a.b();
                   this.b(var1, var2, var3, var4);
                   com.saterskog.b.a.b();
                   this.c(var1, var2, var3, var4);
                   com.saterskog.b.a.b();
                   break;
                }

                h var142;
                if (var36 < com.saterskog.cell_lab.h.B.length) {
                   var142 = com.saterskog.cell_lab.h.B[var36];
                } else {
                   var142 = null;
                }

                this.aw[var36] = var106;
                if (var142 != null && var142.w == -1) {
                   this.av[var36] = 0;
                   var112 = var106;
                   var106 = var35;
                } else {
                   int var38 = 0;
                   this.q[var36][0] = var106;
                   this.r[var36][0] = var35;
                   int[] var43 = this.D[var36];
                   var37 = 0;
                   var112 = var106;
                   int var40 = var106;
                   var106 = var35;
                   var35 = var38;

                   while (var37 < this.E[var36]) {
                      var38 = var43[var37];
                      Cell var44 = this.x[var38];
                      Gene var45 = var44.b();

                      for (int var129 = 0; var129 < var44.B; var129++) {
                         for (int var39 = 1; var39 < var44.B; var39++) {
                            int var41 = (var129 + var39) % var44.B;
                            if (!var44.A[var41].e) {
                               double var21 = var44.A[var129].c - var44.A[var129].a;
                               double var11 = var44.A[var41].a - var44.A[var41].c;
                               double var13 = var44.A[var129].d - var44.A[var129].b;
                               double var9 = var44.A[var41].b - var44.A[var41].d;
                               double var15 = var44.A[var41].a - var44.A[var129].a;
                               double var17 = var44.A[var41].b - var44.A[var129].b;
                               double var19 = var21 * var9 - var11 * var13;
                               double var7 = (var9 * var15 - var11 * var17) / var19;
                               var15 = (var21 * var17 + -var13 * var15) / var19;
                               var21 = var44.A[var129].c;
                               var13 = var44.A[var41].a;
                               var17 = var44.A[var129].d;
                               var19 = var44.A[var41].b;
                               if (0.0 < var7 && var7 < 1.0 && 1.0 > var15 && var15 > 0.0) {
                                  if ((var21 - var13) * var9 - var11 * (var17 - var19) < 0.0) {
                                     u var46 = var44.A[var41];
                                     u var47 = var44.A[var129];
                                     var9 = var44.A[var129].a + (var44.A[var129].c - var44.A[var129].a) * var7;
                                     var47.c = var9;
                                     var46.a = var9;
                                     var47 = var44.A[var41];
                                     var46 = var44.A[var129];
                                     var7 = var44.A[var129].b + (var44.A[var129].d - var44.A[var129].b) * var7;
                                     var46.d = var7;
                                     var47.b = var7;
                                     var44.A[var129].f = true;
                                  } else {
                                     u var167 = var44.A[var41];
                                     u var163 = var44.A[var129];
                                     var9 = var44.A[var129].a + (var44.A[var129].c - var44.A[var129].a) * var7;
                                     var163.a = var9;
                                     var167.c = var9;
                                     var167 = var44.A[var41];
                                     var163 = var44.A[var129];
                                     var7 = var44.A[var129].b + (var44.A[var129].d - var44.A[var129].b) * var7;
                                     var163.b = var7;
                                     var167.d = var7;
                                     var44.A[var41].f = true;
                                  }

                                  if (var44.A[var129].a * var44.A[var129].d - var44.A[var129].b * var44.A[var129].c < 0.0) {
                                     var44.A[var129].e = true;
                                  }

                                  if (var44.A[var41].a * var44.A[var41].d - var44.A[var41].b * var44.A[var41].c < 0.0) {
                                     var44.A[var41].e = true;
                                  }
                               }
                            }
                         }
                      }

                      for (int var130 = 0; var130 < var44.B; var130++) {
                         if (!var44.A[var130].e) {
                            for (int var132 = 0; var132 < var44.B; var132++) {
                               if (var132 != var130
                                  && (var44.A[var130].a != var44.A[var132].c || var44.A[var130].b != var44.A[var132].d)
                                  && (var44.A[var130].c != var44.A[var132].a || var44.A[var130].d != var44.A[var132].b)) {
                                  double var82 = var44.A[var130].a;
                                  double var63 = var44.A[var132].a - var44.A[var132].c;
                                  double var50 = var44.A[var130].b;
                                  double var72 = var44.A[var132].b - var44.A[var132].d;
                                  var50 = (var72 * (var44.A[var132].a - 0.0) - var63 * (var44.A[var132].b - 0.0)) / ((var82 - 0.0) * var72 - (var50 - 0.0) * var63);
                                  if (var50 > 0.0 && 1.0 > var50) {
                                     var44.A[var130].e = true;
                                  }
                               }
                            }
                         }
                      }

                      if (var44.B > 1) {
                         if (var44.B == 2) {
                            if (var44.A[0].compareTo(var44.A[1]) == 1) {
                               u var165 = var44.A[0];
                               var44.A[0] = var44.A[1];
                               var44.A[1] = var165;
                            }
                         } else {
                            Arrays.sort(var44.A, 0, var44.B);
                         }
                      }

                      float var28 = var44.J[0] + var44.X * 0.1F;
                      float var26 = var44.J[1] + var44.Y;
                      float var27 = var44.J[2];
                      int var133 = var35;
                      var38 = var40;
                      if (var112 - var40 > 32557) {
                         this.s[var36][var35] = var112 - this.q[var36][var35];
                         this.t[var36][var35] = var106 - this.r[var36][var35];
                         if (var35 >= 201) {
                            com.saterskog.b.a.a("Too many bunches..");
                            break;
                         }

                         var133 = var35 + 1;
                         this.q[var36][var133] = var112;
                         this.r[var36][var133] = var106;
                         var38 = var112;
                      }

                      float var23 = 0.0F;
                      float var24 = 0.0F;
                      float var25 = (float)var44.k;
                      if (var142 == null) {
                         double var52 = var44.k;
                         var23 = var45.d;
                         byte var120;
                         if (var44.y) {
                            var120 = -1;
                         } else {
                            var120 = 1;
                         }

                         var23 = (float)(var52 + var120 * var23);
                         var24 = (float)(var44.d * 2.0 * (0.5 - var45.c));
                      } else {
                         switch (CW_SWITCH_2[var142.ordinal()]) {
                            case 1:
                               var23 = var44.S / 1.8F;
                               break;
                            case 2:
                               var23 = var44.r;
                               break;
                            case 3:
                            case 4:
                               var24 = (float)var44.m;
                               break;
                            case 5:
                            case 6:
                            case 7:
                               var23 = 0.05F * var44.V[0];
                               var24 = var44.V[1] * 0.05F;
                               break;
                            case 8:
                               var23 = -var44.aa;
                               var24 = var44.ab;
                               break;
                            case 9:
                               float var29 = Math.max(0.0F, var44.a(5, 0) + 0.5F);
                               var24 = Math.max(0.0F, var44.a(6, 0) + 0.5F);
                               var23 = var29 / (1.0F + var24 * var24) * (float) Math.PI;
                               var24 = var24 / (var29 * var29 + 1.0F) * (float) Math.PI;
                         }
                      }

                      float var31 = (float)var44.b;
                      float var99 = (float)var44.c;
                      float var30 = (float)var44.d;
                      if (var44.B == 0) {
                         this.ad[var112 * 2] = var30;
                         this.ad[var112 * 2 + 1] = var30;
                         this.ad[var112 * 2 + 2] = var30;
                         this.ad[var112 * 2 + 3] = -var30;
                         this.ad[var112 * 2 + 4] = -var30;
                         this.ad[var112 * 2 + 5] = -var30;
                         this.ad[var112 * 2 + 6] = -var30;
                         this.ad[var112 * 2 + 7] = var30;
                         this.ae[var112 * 4] = var23;
                         this.ae[var112 * 4 + 1] = 0.0F;
                         this.ae[var112 * 4 + 2] = var25;
                         this.ae[var112 * 4 + 3] = var24;
                         this.ae[var112 * 4 + 4] = var23;
                         this.ae[var112 * 4 + 5] = 0.0F;
                         this.ae[var112 * 4 + 6] = var25;
                         this.ae[var112 * 4 + 7] = var24;
                         this.ae[var112 * 4 + 8] = var23;
                         this.ae[var112 * 4 + 9] = 0.0F;
                         this.ae[var112 * 4 + 10] = var25;
                         this.ae[var112 * 4 + 11] = var24;
                         this.ae[var112 * 4 + 12] = var23;
                         this.ae[var112 * 4 + 13] = 0.0F;
                         this.ae[var112 * 4 + 14] = var25;
                         this.ae[var112 * 4 + 15] = var24;
                         this.af[var112 * 2 + 0] = var31;
                         this.af[var112 * 2 + 1] = var99;
                         this.af[var112 * 2 + 2] = var31;
                         this.af[var112 * 2 + 3] = var99;
                         this.af[var112 * 2 + 4] = var31;
                         this.af[var112 * 2 + 5] = var99;
                         this.af[var112 * 2 + 6] = var31;
                         this.af[var112 * 2 + 7] = var99;
                         this.ag[var112 * 4] = var28;
                         this.ag[var112 * 4 + 1] = var26;
                         this.ag[var112 * 4 + 2] = var27;
                         this.ag[var112 * 4 + 3] = var30;
                         this.ag[var112 * 4 + 4] = var28;
                         this.ag[var112 * 4 + 5] = var26;
                         this.ag[var112 * 4 + 6] = var27;
                         this.ag[var112 * 4 + 7] = var30;
                         this.ag[var112 * 4 + 8] = var28;
                         this.ag[var112 * 4 + 9] = var26;
                         this.ag[var112 * 4 + 10] = var27;
                         this.ag[var112 * 4 + 11] = var30;
                         this.ag[var112 * 4 + 12] = var28;
                         this.ag[var112 * 4 + 13] = var26;
                         this.ag[var112 * 4 + 14] = var27;
                         this.ag[var112 * 4 + 15] = var30;
                         short[] var145 = this.aq;
                         var35 = var106 + 1;
                         var145[var106] = (short)(var112 - var38 + 0);
                         short[] var146 = this.aq;
                         var106 = var35 + 1;
                         var146[var35] = (short)(var112 - var38 + 1);
                         short[] var147 = this.aq;
                         var35 = var106 + 1;
                         var147[var106] = (short)(var112 - var38 + 2);
                         short[] var148 = this.aq;
                         var106 = var35 + 1;
                         var148[var35] = (short)(var112 - var38 + 0);
                         short[] var149 = this.aq;
                         var35 = var106 + 1;
                         var149[var106] = (short)(var112 - var38 + 2);
                         short[] var150 = this.aq;
                         var106 = var35 + 1;
                         var150[var35] = (short)(var112 - var38 + 3);
                         var112 += 4;
                      } else {
                         short var6 = (short)(var112 - var38);
                         this.ad[var112 * 2] = 0.0F;
                         this.ad[var112 * 2 + 1] = 0.0F;
                         this.ae[var112 * 4] = var23;
                         this.ae[var112 * 4 + 1] = 0.0F;
                         this.ae[var112 * 4 + 2] = var25;
                         this.ae[var112 * 4 + 3] = var24;
                         this.af[var112 * 2 + 0] = var31;
                         this.af[var112 * 2 + 1] = var99;
                         this.ag[var112 * 4] = var28;
                         this.ag[var112 * 4 + 1] = var26;
                         this.ag[var112 * 4 + 2] = var27;
                         this.ag[var112 * 4 + 3] = var30;
                         var35 = var112 + 1;
                         var40 = 0;

                         while (var40 < var44.B) {
                            var112 = var35;
                            if (!var44.A[var40].e) {
                               this.ad[var35 * 2 + 0] = (float)var44.A[var40].a;
                               this.ad[var35 * 2 + 1] = (float)var44.A[var40].b;
                               this.ae[var35 * 4 + 0] = var23;
                               if (var142 == null) {
                                  this.ae[var35 * 4 + 1] = 0.0F;
                               } else {
                                  this.ae[var35 * 4 + 1] = var30;
                               }

                               this.ae[var35 * 4 + 2] = var25;
                               this.ae[var35 * 4 + 3] = var24;
                               this.af[var35 * 2 + 0] = var31;
                               this.af[var35 * 2 + 1] = var99;
                               this.ag[var35 * 4 + 0] = var28;
                               this.ag[var35 * 4 + 1] = var26;
                               this.ag[var35 * 4 + 2] = var27;
                               this.ag[var35 * 4 + 3] = var30;
                               var112 = ++var35;
                               if (!var44.A[var40].f) {
                                  int var137 = (var40 + 1) % var44.B;
                                  var112 = var137;
                                  if (var44.A[var137].e) {
                                     var112 = 0;
                                  }

                                  if (var44.A[var40].c * var44.A[var112].b - var44.A[var112].a * var44.A[var40].d > 0.0) {
                                     this.v[0] = var44.A[var40].c;
                                     this.v[3] = var44.A[var112].a;
                                     this.w[0] = var44.A[var40].d;
                                     this.w[3] = var44.A[var112].b;
                                     double var56 = this.v[0] + this.v[3];
                                     double var66 = this.w[0] + this.w[3];
                                     double var75 = var44.d / Math.sqrt(var56 * var56 + var66 * var66);
                                     var56 *= var75;
                                     var75 = var66 * var75;
                                     var66 = var44.d * var44.d / (this.w[0] * var56 - this.v[0] * var75);
                                     this.v[1] = (this.w[0] - var75) * var66;
                                     this.w[1] = -(this.v[0] - var56) * var66;
                                     this.v[2] = -(this.w[3] - var75) * var66;
                                     this.w[2] = (this.v[3] - var56) * var66;
                                     var137 = 0;

                                     while (true) {
                                        var112 = var35;
                                        if (var137 >= 3) {
                                           break;
                                        }

                                        this.ad[var35 * 2 + 0] = (float)this.v[var137];
                                        this.ad[var35 * 2 + 1] = (float)this.w[var137];
                                        this.ae[var35 * 4 + 0] = var23;
                                        if (var142 == null) {
                                           this.ae[var35 * 4 + 1] = 0.0F;
                                        } else {
                                           this.ae[var35 * 4 + 1] = var30;
                                        }

                                        this.ae[var35 * 4 + 2] = var25;
                                        this.ae[var35 * 4 + 3] = var24;
                                        this.af[var35 * 2 + 0] = var31;
                                        this.af[var35 * 2 + 1] = var99;
                                        this.ag[var35 * 4 + 0] = var28;
                                        this.ag[var35 * 4 + 1] = var26;
                                        this.ag[var35 * 4 + 2] = var27;
                                        this.ag[var35 * 4 + 3] = var30;
                                        var137++;
                                        var35++;
                                     }
                                  } else {
                                     this.v[0] = var44.A[var40].c;
                                     this.v[4] = var44.A[var112].a;
                                     this.w[0] = var44.A[var40].d;
                                     this.w[4] = var44.A[var112].b;
                                     this.v[2] = this.v[0] + this.v[4];
                                     this.w[2] = this.w[0] + this.w[4];
                                     double var53 = -2.0 * var44.d / Math.sqrt(this.v[2] * this.v[2] + this.w[2] * this.w[2]);
                                     double[] var160 = this.v;
                                     var160[2] *= var53;
                                     double[] var161 = this.w;
                                     var161[2] = var53 * var161[2];
                                     var53 = this.v[2] * 0.25 + this.w[2] * b;
                                     double var73 = this.w[2] * 0.25 - this.v[2] * b;
                                     double var64 = var44.d * var44.d / (this.w[0] * var53 - this.v[0] * var73);
                                     this.v[1] = (this.w[0] - var73) * var64;
                                     this.w[1] = (var53 - this.v[0]) * var64;
                                     var53 = this.v[2] * 0.25 - this.w[2] * b;
                                     var64 = this.w[2] * 0.25 + this.v[2] * b;
                                     var73 = var44.d * var44.d / (this.w[4] * var53 - this.v[4] * var64);
                                     this.v[3] = (this.w[4] - var64) * var73;
                                     this.w[3] = (var53 - this.v[4]) * var73;
                                     var137 = 0;

                                     while (true) {
                                        var112 = var35;
                                        if (var137 >= 4) {
                                           break;
                                        }

                                        this.ad[var35 * 2] = (float)this.v[var137];
                                        this.ad[var35 * 2 + 1] = (float)this.w[var137];
                                        this.ae[var35 * 4] = var23;
                                        if (var142 == null) {
                                           this.ae[var35 * 4 + 1] = 0.0F;
                                        } else {
                                           this.ae[var35 * 4 + 1] = var30;
                                        }

                                        this.ae[var35 * 4 + 2] = var25;
                                        this.ae[var35 * 4 + 3] = var24;
                                        this.af[var35 * 2] = var31;
                                        this.af[var35 * 2 + 1] = var99;
                                        this.ag[var35 * 4] = var28;
                                        this.ag[var35 * 4 + 1] = var26;
                                        this.ag[var35 * 4 + 2] = var27;
                                        this.ag[var35 * 4 + 3] = var30;
                                        var137++;
                                        var35++;
                                     }
                                  }
                               }
                            }

                            var40++;
                            var35 = var112;
                         }

                         for (short var5 = (short)(var6 + 1); var5 < (short)(var35 - var38 - 1); var5++) {
                            short[] var151 = this.aq;
                            var40 = var106 + 1;
                            var151[var106] = var6;
                            short[] var152 = this.aq;
                            var112 = var40 + 1;
                            var152[var40] = var5;
                            short[] var153 = this.aq;
                            var106 = var112 + 1;
                            var153[var112] = (short)(var5 + 1);
                         }

                         short[] var154 = this.aq;
                         var112 = var106 + 1;
                         var154[var106] = var6;
                         short[] var155 = this.aq;
                         var40 = var112 + 1;
                         var155[var112] = (short)(var35 - var38 - 1);
                         short[] var156 = this.aq;
                         var106 = var40 + 1;
                         var156[var40] = (short)(var6 + 1);
                         var112 = var35;
                      }

                      var37++;
                      var35 = var133;
                      var40 = var38;
                   }

                   this.s[var36][var35] = var112 - this.q[var36][var35];
                   this.t[var36][var35] = var106 - this.r[var36][var35];
                   this.u[var36] = var35 + 1;
                   this.av[var36] = var112 - this.aw[var36];
                }

                var36++;
                var35 = var106;
                var106 = var112;
             }
          }
       }

    private void b(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        int i = 0;
        float f8 = f - 0.007f;
        float f9 = f2 + 0.007f;
        float f10 = f3 - 0.007f;
        float f11 = f4 + 0.007f;
        for (int i2 = 0; i2 < this.B; i2++) {
            Food food = this.A[i2];
            if (food.a >= f8 && food.a <= f9 && food.b >= f10 && food.b <= f11) {
                float fSqrt = (float) (0.007000000216066837d * Math.sqrt(food.c / 1.152d));
                if (food.f <= 0.0f) {
                    f5 = 0.6f;
                    f6 = 0.4f;
                    f7 = 0.2f;
                } else {
                    f5 = 0.8f + (0.2f * food.f);
                    f6 = (1.0f - food.f) * 0.4f;
                    f7 = 0.2f * (1.0f - food.f);
                }
                this.ah[i] = 1.0f;
                this.ah[i + 1] = 1.0f;
                this.ah[i + 2] = 1.0f;
                this.ah[i + 3] = -1.0f;
                this.ah[i + 4] = -1.0f;
                this.ah[i + 5] = -1.0f;
                this.ai[i] = food.a + fSqrt;
                this.ai[i + 1] = food.b + fSqrt;
                this.ai[i + 2] = food.a + fSqrt;
                this.ai[i + 3] = food.b - fSqrt;
                this.ai[i + 4] = food.a - fSqrt;
                this.ai[i + 5] = food.b - fSqrt;
                this.aj[(i * 2) + 0] = f5;
                this.aj[(i * 2) + 1] = f6;
                this.aj[(i * 2) + 2] = f7;
                this.aj[(i * 2) + 3] = 0.4f;
                this.aj[(i * 2) + 4] = f5;
                this.aj[(i * 2) + 5] = f6;
                this.aj[(i * 2) + 6] = f7;
                this.aj[(i * 2) + 7] = 0.4f;
                this.aj[(i * 2) + 8] = f5;
                this.aj[(i * 2) + 9] = f6;
                this.aj[(i * 2) + 10] = f7;
                this.aj[(i * 2) + 11] = 0.4f;
                int i3 = i + 6;
                this.ah[i3] = -1.0f;
                this.ah[i3 + 1] = -1.0f;
                this.ah[i3 + 2] = -1.0f;
                this.ah[i3 + 3] = 1.0f;
                this.ah[i3 + 4] = 1.0f;
                this.ah[i3 + 5] = 1.0f;
                this.ai[i3] = food.a - fSqrt;
                this.ai[i3 + 1] = food.b - fSqrt;
                this.ai[i3 + 2] = food.a - fSqrt;
                this.ai[i3 + 3] = food.b + fSqrt;
                this.ai[i3 + 4] = food.a + fSqrt;
                this.ai[i3 + 5] = food.b + fSqrt;
                this.aj[(i3 * 2) + 0] = f5;
                this.aj[(i3 * 2) + 1] = f6;
                this.aj[(i3 * 2) + 2] = f7;
                this.aj[(i3 * 2) + 3] = 0.4f;
                this.aj[(i3 * 2) + 4] = f5;
                this.aj[(i3 * 2) + 5] = f6;
                this.aj[(i3 * 2) + 6] = f7;
                this.aj[(i3 * 2) + 7] = 0.4f;
                this.aj[(i3 * 2) + 8] = f5;
                this.aj[(i3 * 2) + 9] = f6;
                this.aj[(i3 * 2) + 10] = f7;
                this.aj[(i3 * 2) + 11] = 0.4f;
                i = i3 + 6;
            }
        }
        this.be = i / 2;
        if (this.be * 2 > this.ai.length) {
            com.saterskog.b.a.a("skit2centerCoordsF");
        }
        if (this.be * 2 > this.ah.length) {
            com.saterskog.b.a.a("skit2triCoordsF");
        }
        if (this.be * 4 > this.aj.length) {
            com.saterskog.b.a.a("skit2foodColor");
        }
    }

    private void c(float f, float f2, float f3, float f4) {
        int i = 0;
        float f5 = f - 0.063111f;
        float f6 = f2 + 0.063111f;
        float f7 = f3 - 0.063111f;
        float f8 = f4 + 0.063111f;
        for (int i2 = 0; i2 < this.C; i2++) {
            e eVar = this.y[i2];
            if (eVar.a >= f5 && eVar.a <= f6 && eVar.b >= f7 && eVar.b <= f8) {
                float f9 = 0.063111f * ((float) (eVar.c / 0.03d));
                float fSqrt = (float) Math.sqrt(eVar.d);
                this.ak[i * 2] = f9;
                this.ak[(i * 2) + 1] = f9;
                this.ak[(i * 2) + 2] = fSqrt;
                this.ak[(i * 2) + 3] = 0.0f;
                this.ak[(i * 2) + 4] = f9;
                this.ak[(i * 2) + 5] = -f9;
                this.ak[(i * 2) + 6] = fSqrt;
                this.ak[(i * 2) + 7] = 0.0f;
                this.ak[(i * 2) + 8] = -f9;
                this.ak[(i * 2) + 9] = -f9;
                this.ak[(i * 2) + 10] = fSqrt;
                this.ak[(i * 2) + 11] = 0.0f;
                this.al[i] = (float) eVar.a;
                this.al[i + 1] = (float) eVar.b;
                this.al[i + 2] = (float) eVar.a;
                this.al[i + 3] = (float) eVar.b;
                this.al[i + 4] = (float) eVar.a;
                this.al[i + 5] = (float) eVar.b;
                this.am[i * 2] = eVar.e[0];
                this.am[(i * 2) + 1] = eVar.e[1];
                this.am[(i * 2) + 2] = eVar.e[2];
                this.am[(i * 2) + 3] = (float) eVar.c;
                this.am[(i * 2) + 4] = eVar.e[0];
                this.am[(i * 2) + 5] = eVar.e[1];
                this.am[(i * 2) + 6] = eVar.e[2];
                this.am[(i * 2) + 7] = (float) eVar.c;
                this.am[(i * 2) + 8] = eVar.e[0];
                this.am[(i * 2) + 9] = eVar.e[1];
                this.am[(i * 2) + 10] = eVar.e[2];
                this.am[(i * 2) + 11] = (float) eVar.c;
                int i3 = i + 6;
                this.ak[i3 * 2] = -f9;
                this.ak[(i3 * 2) + 1] = -f9;
                this.ak[(i3 * 2) + 2] = fSqrt;
                this.ak[(i3 * 2) + 3] = 0.0f;
                this.ak[(i3 * 2) + 4] = -f9;
                this.ak[(i3 * 2) + 5] = f9;
                this.ak[(i3 * 2) + 6] = fSqrt;
                this.ak[(i3 * 2) + 7] = 0.0f;
                this.ak[(i3 * 2) + 8] = f9;
                this.ak[(i3 * 2) + 9] = f9;
                this.ak[(i3 * 2) + 10] = fSqrt;
                this.ak[(i3 * 2) + 11] = 0.0f;
                this.al[i3] = (float) eVar.a;
                this.al[i3 + 1] = (float) eVar.b;
                this.al[i3 + 2] = (float) eVar.a;
                this.al[i3 + 3] = (float) eVar.b;
                this.al[i3 + 4] = (float) eVar.a;
                this.al[i3 + 5] = (float) eVar.b;
                this.am[i3 * 2] = eVar.e[0];
                this.am[(i3 * 2) + 1] = eVar.e[1];
                this.am[(i3 * 2) + 2] = eVar.e[2];
                this.am[(i3 * 2) + 3] = (float) eVar.c;
                this.am[(i3 * 2) + 4] = eVar.e[0];
                this.am[(i3 * 2) + 5] = eVar.e[1];
                this.am[(i3 * 2) + 6] = eVar.e[2];
                this.am[(i3 * 2) + 7] = (float) eVar.c;
                this.am[(i3 * 2) + 8] = eVar.e[0];
                this.am[(i3 * 2) + 9] = eVar.e[1];
                this.am[(i3 * 2) + 10] = eVar.e[2];
                this.am[(i3 * 2) + 11] = (float) eVar.c;
                i = i3 + 6;
            }
        }
        this.bf = i / 2;
        if (this.bf * 2 > this.al.length) {
            com.saterskog.b.a.a("skit2centerCoordsdc");
        }
        if (this.bf * 4 > this.ak.length) {
            com.saterskog.b.a.a("skit2triCoordsdc");
        }
        if (this.bf * 4 > this.am.length) {
            com.saterskog.b.a.a("skit2colordc");
        }
    }

    public final void a(float[] fArr) {
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        GLES20.glBlendFunc(1, 770);
        GLES20.glEnable(3042);
        GLES20.glUseProgram(this.as);
        GLES20.glEnableVertexAttribArray(this.aK);
        GLES20.glVertexAttribPointer(this.aK, 2, 5126, false, 8, (Buffer) this.k);
        GLES20.glUniformMatrix4fv(this.aL, 1, false, fArr, 0);
        GLES20.glUniform4f(this.bh, (float) Math.cos(this.O), (float) Math.sin(this.O), (float) this.e.f, (float) this.e.d);
        GLES20.glUniform1f(this.bi, (float) this.e.k);
        GLES20.glDrawArrays(4, 0, 6);
        GLES20.glDisableVertexAttribArray(this.aK);
        GLES20.glBlendFunc(770, 771);
        GLES20.glUseProgram(this.ar);
        GLES20.glEnableVertexAttribArray(this.aC);
        GLES20.glEnableVertexAttribArray(this.aD);
        GLES20.glEnableVertexAttribArray(this.aE);
        for (int i = 0; this.be > i * 32766; i++) {
            int i2 = i * 32766;
            int iMin = Math.min(this.be - i2, 32766);
            this.l.put(this.ah, i2 * 2, iMin * 2);
            this.l.position(0);
            this.m.put(this.ai, i2 * 2, iMin * 2);
            this.m.position(0);
            this.o.put(this.aj, i2 * 4, iMin * 4);
            this.o.position(0);
            GLES20.glVertexAttribPointer(this.aC, 2, 5126, false, 8, (Buffer) this.l);
            GLES20.glVertexAttribPointer(this.aD, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glVertexAttribPointer(this.aE, 4, 5126, false, 16, (Buffer) this.o);
            GLES20.glUniformMatrix4fv(this.aF, 1, false, fArr, 0);
            GLES20.glDrawArrays(4, 0, iMin);
        }
        GLES20.glDisableVertexAttribArray(this.aC);
        GLES20.glDisableVertexAttribArray(this.aD);
        GLES20.glDisableVertexAttribArray(this.aE);
        c(fArr);
        GLES20.glEnable(2929);
        GLES20.glDepthFunc(519);
        b(fArr);
        GLES20.glDepthMask(true);
        d(fArr);
        GLES20.glEnable(2929);
        GLES20.glDepthFunc(513);
        GLES20.glDepthMask(false);
        e(fArr);
        GLES20.glDisable(3042);
    }

    final void b(float[] fArr) {
        GLES20.glUseProgram(this.at);
        GLES20.glEnableVertexAttribArray(this.aG);
        GLES20.glEnableVertexAttribArray(this.aI);
        GLES20.glEnableVertexAttribArray(this.aH);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.aS);
        GLES20.glUniform1i(this.aT, 0);
        for (int i = 0; this.bf > i * 32766; i++) {
            int i2 = i * 32766;
            int iMin = Math.min(this.bf - i2, 32766);
            this.l.put(this.ak, i2 * 4, iMin * 4);
            this.l.position(0);
            this.m.put(this.al, i2 * 2, iMin * 2);
            this.m.position(0);
            this.o.put(this.am, i2 * 4, iMin * 4);
            this.o.position(0);
            GLES20.glVertexAttribPointer(this.aG, 4, 5126, false, 16, (Buffer) this.l);
            GLES20.glVertexAttribPointer(this.aI, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glVertexAttribPointer(this.aH, 4, 5126, false, 16, (Buffer) this.o);
            GLES20.glUniformMatrix4fv(this.aJ, 1, false, fArr, 0);
            GLES20.glDrawArrays(4, 0, iMin);
        }
        GLES20.glDisableVertexAttribArray(this.aG);
        GLES20.glDisableVertexAttribArray(this.aI);
        GLES20.glDisableVertexAttribArray(this.aH);
    }

    final void c(float[] fArr) {
        GLES20.glUseProgram(this.aM);
        GLES20.glEnableVertexAttribArray(this.aN);
        GLES20.glEnableVertexAttribArray(this.aO);
        for (int i = 0; this.ap > i * 32766; i++) {
            int i2 = i * 32766;
            int iMin = Math.min(this.ap - i2, 32766);
            this.l.put(this.an, i2 * 4, iMin * 4);
            this.l.position(0);
            this.n.put(this.ao, i2, iMin);
            this.n.position(0);
            GLES20.glVertexAttribPointer(this.aN, 4, 5126, false, 16, (Buffer) this.l);
            GLES20.glVertexAttribPointer(this.aO, 1, 5126, false, 4, (Buffer) this.n);
            GLES20.glUniformMatrix4fv(this.aP, 1, false, fArr, 0);
            GLES20.glDrawArrays(4, 0, iMin);
        }
        GLES20.glDisableVertexAttribArray(this.aN);
        GLES20.glDisableVertexAttribArray(this.aO);
    }

    final void d(float[] fArr) {
        int length = com.saterskog.cell_lab.h.B.length;
        int i = this.bg ? length + 1 : length;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < com.saterskog.cell_lab.h.B.length) {
                if (com.saterskog.cell_lab.h.B[i2].w != -1) {
                }
            } else {
                GLES20.glEnable(3042);
            }
            GLES20.glUseProgram(this.au[i2]);
            if (this.ax[i2] != -1) {
                GLES20.glEnableVertexAttribArray(this.ax[i2]);
            }
            if (this.ay[i2] != -1) {
                GLES20.glEnableVertexAttribArray(this.ay[i2]);
            }
            if (this.aA[i2] != -1) {
                GLES20.glEnableVertexAttribArray(this.aA[i2]);
            }
            if (this.az[i2] != -1) {
                GLES20.glEnableVertexAttribArray(this.az[i2]);
            }
            if (this.aB[i2] != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.aR);
                GLES20.glUniform1i(this.aB[i2], 0);
            }
            int i3 = 0;
            while (true) {
                int i4 = i3;
                if (i4 >= this.u[i2]) {
                    break;
                }
                int i5 = this.q[i2][i4];
                int i6 = this.s[i2][i4];
                if (this.ax[i2] != -1) {
                    this.l.put(this.ad, i5 * 2, i6 * 2);
                    this.l.position(0);
                    GLES20.glVertexAttribPointer(this.ax[i2], 2, 5126, false, 8, (Buffer) this.l);
                }
                if (this.az[i2] != -1) {
                    this.m.put(this.af, i5 * 2, i6 * 2);
                    this.m.position(0);
                    GLES20.glVertexAttribPointer(this.az[i2], 2, 5126, false, 8, (Buffer) this.m);
                }
                if (this.ay[i2] != -1) {
                    this.n.put(this.ae, i5 * 4, i6 * 4);
                    this.n.position(0);
                    GLES20.glVertexAttribPointer(this.ay[i2], 4, 5126, false, 16, (Buffer) this.n);
                }
                if (this.aA[i2] != -1) {
                    this.o.put(this.ag, i5 * 4, i6 * 4);
                    this.o.position(0);
                    GLES20.glVertexAttribPointer(this.aA[i2], 4, 5126, false, 16, (Buffer) this.o);
                }
                GLES20.glUniformMatrix4fv(this.aQ[i2], 1, false, fArr, 0);
                this.p.put(this.aq, this.r[i2][i4], this.t[i2][i4]);
                this.p.position(0);
                GLES20.glDrawElements(4, this.t[i2][i4], 5123, this.p);
                i3 = i4 + 1;
            }
            if (this.ax[i2] != -1) {
                GLES20.glDisableVertexAttribArray(this.ax[i2]);
            }
            if (this.az[i2] != -1) {
                GLES20.glDisableVertexAttribArray(this.az[i2]);
            }
            if (this.ay[i2] != -1) {
                GLES20.glDisableVertexAttribArray(this.ay[i2]);
            }
            if (this.aA[i2] != -1) {
                GLES20.glDisableVertexAttribArray(this.aA[i2]);
            }
        }
    }

    final void e(float[] fArr) {
        int length = com.saterskog.cell_lab.h.B.length;
        int i = length + (this.bg ? 1 : 0);
        for (int i2 = 0; i2 < length; i2++) {
            if (com.saterskog.cell_lab.h.B[i2].y != -1) {
                GLES20.glUseProgram(this.au[i + i2]);
                if (this.ax[i + i2] != -1) {
                    GLES20.glEnableVertexAttribArray(this.ax[i + i2]);
                }
                if (this.ay[i + i2] != -1) {
                    GLES20.glEnableVertexAttribArray(this.ay[i + i2]);
                }
                if (this.aA[i + i2] != -1) {
                    GLES20.glEnableVertexAttribArray(this.aA[i + i2]);
                }
                if (this.az[i + i2] != -1) {
                    GLES20.glEnableVertexAttribArray(this.az[i + i2]);
                }
                int i3 = 0;
                while (true) {
                    int i4 = i3;
                    if (this.av[i + i2] <= i4 * 32766) {
                        break;
                    }
                    int i5 = this.aw[i + i2] + (i4 * 32766);
                    int iMin = Math.min(this.av[i + i2] - (i4 * 32766), 32766);
                    if (this.ax[i + i2] != -1) {
                        this.l.put(this.ad, i5 * 2, iMin * 2);
                        this.l.position(0);
                        GLES20.glVertexAttribPointer(this.ax[i + i2], 2, 5126, false, 8, (Buffer) this.l);
                    }
                    if (this.az[i + i2] != -1) {
                        this.m.put(this.af, i5 * 4, iMin * 4);
                        this.m.position(0);
                        GLES20.glVertexAttribPointer(this.az[i + i2], 4, 5126, false, 16, (Buffer) this.m);
                    }
                    if (this.ay[i + i2] != -1) {
                        this.n.put(this.ae, i5 * 4, iMin * 4);
                        this.n.position(0);
                        GLES20.glVertexAttribPointer(this.ay[i + i2], 4, 5126, false, 16, (Buffer) this.n);
                    }
                    if (this.aA[i + i2] != -1) {
                        this.o.put(this.ag, i5 * 4, iMin * 4);
                        this.o.position(0);
                        GLES20.glVertexAttribPointer(this.aA[i + i2], 4, 5126, false, 16, (Buffer) this.o);
                    }
                    GLES20.glUniformMatrix4fv(this.aQ[i + i2], 1, false, fArr, 0);
                    GLES20.glDrawArrays(4, 0, iMin);
                    i3 = i4 + 1;
                }
                if (this.ax[i + i2] != -1) {
                    GLES20.glDisableVertexAttribArray(this.ax[i + i2]);
                }
                if (this.az[i + i2] != -1) {
                    GLES20.glDisableVertexAttribArray(this.az[i + i2]);
                }
                if (this.ay[i + i2] != -1) {
                    GLES20.glDisableVertexAttribArray(this.ay[i + i2]);
                }
                if (this.aA[i + i2] != -1) {
                    GLES20.glDisableVertexAttribArray(this.aA[i + i2]);
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bg ? 1 : 0);
        parcel.writeParcelable(this.e, i);
        parcel.writeInt(this.z);
        parcel.writeArray(this.x);
        parcel.writeInt(this.B);
        parcel.writeArray(this.A);
        parcel.writeDouble(this.M);
        parcel.writeDouble(this.O);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.S);
        parcel.writeInt(this.R);
    }

    public final void a() {
        this.z = 0;
        this.B = 0;
        this.M = 0.0d;
        this.O = 1.5707963267948966d;
    }

    public final void b() {
        for (int i = 0; i < this.z; i++) {
            this.x[i].F = 0;
        }
    }

    public final int b(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.z; i3++) {
            if (this.x[i3].E == i) {
                i2++;
            }
        }
        return i2;
    }

    public final int c() {
        int i = 0;
        for (int i2 = 0; i2 < this.z; i2++) {
            if (this.x[i2].E == 0 && Math.abs(this.x[i2].J[0] - 0.0f) + Math.abs(this.x[i2].J[1] - 0.0f) + Math.abs(this.x[i2].J[2] - 0.0f) < 0.1f) {
                i++;
            }
        }
        return i;
    }

    public final int d() {
        int i = 0;
        for (int i2 = 0; i2 < this.z; i2++) {
            if (this.x[i2].E == 0 && this.x[i2].J[0] > 0.65f && this.x[i2].J[1] < 0.35f && this.x[i2].J[2] < 0.35f) {
                i++;
            }
        }
        return i;
    }

    public final int e() {
        int i = 0;
        for (int i2 = 0; i2 < this.z; i2++) {
            if (this.x[i2].E == 0 && this.x[i2].J[0] > 0.65f && this.x[i2].J[1] > 0.65f && this.x[i2].J[2] < 0.35f) {
                i++;
            }
        }
        return i;
    }

    public final void c(int i) {
        for (int i2 = 0; i2 < this.z; i2++) {
            this.x[i2].E = i;
        }
    }

    public final double f() {
        double d = 0.0d;
        for (int i = 0; i < this.B; i++) {
            d += this.A[i].c;
        }
        return d;
    }

    private double c(double d, double d2) {
        double d3 = ((this.P * d) + (this.Q * d2)) / this.e.k;
        double dSqrt = (((1.0d - this.e.f) * (1.0d - (Math.sqrt((d * d) + (d2 * d2)) / this.e.k))) / this.e.f) + 1.0d;
        return Math.max((((d3 * (1.0d - this.e.f)) + this.e.f) * this.e.d) / (dSqrt * dSqrt), 0.0d);
    }

    private double d(double d, double d2) {
        double d3 = ((this.P * d) + (this.Q * d2)) / this.e.k;
        double dSqrt = Math.sqrt((d * d) + (d2 * d2));
        double d4 = 1.0d + (((1.0d - this.e.f) * (1.0d - (dSqrt / this.e.k))) / this.e.f);
        if ((((d3 * (1.0d - this.e.f)) + this.e.f) * this.e.d) / (d4 * d4) < 0.0d) {
            return 0.0d;
        }
        return -((((((this.e.d * ((-1.0d) + this.e.f)) * this.e.f) * this.e.f) * this.e.k) * (((((((this.P - (this.P * this.e.f)) * dSqrt) * dSqrt) + ((this.P * dSqrt) * this.e.k)) + (((2.0d * this.e.f) * this.e.k) * d)) - ((((2.0d * ((-1.0d) + this.e.f)) * this.Q) * d) * d2)) + ((((2.0d * this.P) * ((-1.0d) + this.e.f)) * d2) * d2))) / (dSqrt * Math.pow((((-1.0d) + this.e.f) * dSqrt) + this.e.k, 3.0d)));
    }

    private double e(double d, double d2) {
        double d3 = ((this.P * d) + (this.Q * d2)) / this.e.k;
        double dSqrt = Math.sqrt((d * d) + (d2 * d2));
        double d4 = 1.0d + (((1.0d - this.e.f) * (1.0d - (dSqrt / this.e.k))) / this.e.f);
        if ((((d3 * (1.0d - this.e.f)) + this.e.f) * this.e.d) / (d4 * d4) < 0.0d) {
            return 0.0d;
        }
        return -((((((this.e.d * ((-1.0d) + this.e.f)) * this.e.f) * this.e.f) * this.e.k) * (((((((-1.0d) + this.e.f) * dSqrt) * dSqrt) * this.Q) + ((this.e.k * dSqrt) * this.Q)) + ((2.0d * d2) * (((this.P * d) + (this.Q * d2)) + (this.e.f * ((this.e.k - (this.P * d)) - (this.Q * d2))))))) / (dSqrt * Math.pow((((-1.0d) + this.e.f) * dSqrt) + this.e.k, 3.0d)));
    }
}
