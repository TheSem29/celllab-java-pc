package com.saterskog.cell_lab;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Cell implements Parcelable {
    public static final double a = Math.sqrt(1.7999999999999998E-4d);
    static final Parcelable.Creator<Cell> ad = new Parcelable.Creator<Cell>() { // from class: com.saterskog.cell_lab.Cell.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Cell[] newArray(int i) {
            return new Cell[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Cell createFromParcel(Parcel parcel) {
            return new Cell(parcel);
        }
    };
    public final transient u[] A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public final Link[] H;
    public Gene[] I;
    public final float[] J;
    public int K;
    public int L;
    public int M;
    public int N;
    public transient int O;
    public transient int P;
    public transient double Q;
    public transient double R;
    public float S;
    public int T;
    public final float[] U;
    public final float[] V;
    public final float[] W;
    public float X;
    public float Y;
    public float Z;
    public float aa;
    public float ab;
    public float ac;
    public double b;
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;
    public double h;
    public double i;
    public double j;
    public double k;
    public double l;
    public double m;
    public double n;
    public double o;
    public double p;
    public double q;
    public float r;
    public float s;
    public double t;
    public double u;
    public double v;
    public double w;
    boolean x;
    boolean y;
    boolean z;

    public Cell() {
        this.A = new u[20];
        this.H = new Link[20];
        this.I = new Gene[40];
        this.J = new float[4];
        this.U = new float[8];
        this.V = new float[4];
        this.W = new float[4];
        this.r = 0.0f;
        this.s = 0.0f;
        this.O = 0;
        this.C = 0;
        for (int i = 0; i < 40; i++) {
            this.I[i] = new Gene();
        }
        for (int i2 = 0; i2 < 20; i2++) {
            this.A[i2] = new u();
            this.H[i2] = new Link();
        }
        this.t = 0.0d;
        this.u = 0.0d;
        this.v = 0.0d;
        this.G = 0;
    }

    public final double a() {
        return this.I[this.D].s == com.saterskog.cell_lab.h.LIPOCYTE ? ((this.w + this.S) * 0.36d) / 2.16d : this.w;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(int i, int i2) {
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
    }

    public final float a(int i) {
        return this.I[this.D].v[i];
    }

    public final int b(int i) {
        return this.I[this.D].u[i];
    }

    /* renamed from: com.saterskog.cell_lab.Cell$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = new int[com.saterskog.cell_lab.h.values().length];

        static {
            try {
                a[com.saterskog.cell_lab.h.FLAGELLOCYTE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.saterskog.cell_lab.h.STEMOCYTE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.saterskog.cell_lab.h.MYOCYTE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[com.saterskog.cell_lab.h.NITROCYTE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[com.saterskog.cell_lab.h.PHOTOCYTE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[com.saterskog.cell_lab.h.BUOYOCYTE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[com.saterskog.cell_lab.h.GAMETE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[com.saterskog.cell_lab.h.NEUROCYTE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[com.saterskog.cell_lab.h.GLUEOCYTE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[com.saterskog.cell_lab.h.CILIOCYTE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[com.saterskog.cell_lab.h.SECROCYTE.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    public Cell(Parcel parcel) {
        this.A = new u[20];
        this.H = new Link[20];
        this.I = new Gene[40];
        this.J = new float[4];
        this.U = new float[8];
        this.V = new float[4];
        this.W = new float[4];
        for (int i = 0; i < 20; i++) {
            this.A[i] = new u();
        }
        this.b = parcel.readDouble();
        this.c = parcel.readDouble();
        this.k = parcel.readDouble();
        this.m = parcel.readDouble();
        this.e = parcel.readDouble();
        this.f = parcel.readDouble();
        this.l = parcel.readDouble();
        this.n = parcel.readDouble();
        this.d = parcel.readDouble();
        this.w = parcel.readDouble();
        this.o = parcel.readDouble();
        for (int i2 = 0; i2 < 20; i2++) {
            this.H[i2] = (Link) parcel.readParcelable(Link.class.getClassLoader());
        }
        this.C = parcel.readInt();
        this.x = parcel.readByte() != 0;
        parcel.readFloatArray(this.J);
        for (int i3 = 0; i3 < 40; i3++) {
            this.I[i3] = (Gene) parcel.readParcelable(Gene.class.getClassLoader());
        }
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.t = parcel.readDouble();
        this.u = parcel.readDouble();
        this.v = parcel.readDouble();
        this.p = parcel.readDouble();
        this.y = parcel.readByte() != 0;
        for (int i4 = 0; i4 < 4; i4++) {
            this.U[i4] = parcel.readFloat();
            this.W[i4] = parcel.readFloat();
        }
        this.X = parcel.readFloat();
        this.Y = parcel.readFloat();
        this.aa = parcel.readFloat();
        this.ab = parcel.readFloat();
        this.ac = parcel.readFloat();
        this.S = parcel.readFloat();
        this.G = parcel.readInt();
        this.T = parcel.readInt();
        this.q = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.b);
        parcel.writeDouble(this.c);
        parcel.writeDouble(this.k);
        parcel.writeDouble(this.m);
        parcel.writeDouble(this.e);
        parcel.writeDouble(this.f);
        parcel.writeDouble(this.l);
        parcel.writeDouble(this.n);
        parcel.writeDouble(this.d);
        parcel.writeDouble(this.w);
        parcel.writeDouble(this.o);
        for (int i2 = 0; i2 < 20; i2++) {
            parcel.writeParcelable(this.H[i2], 0);
        }
        parcel.writeInt(this.C);
        parcel.writeByte((byte) (this.x ? 1 : 0));
        parcel.writeFloatArray(this.J);
        for (int i3 = 0; i3 < 40; i3++) {
            parcel.writeParcelable(this.I[i3], 0);
        }
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeDouble(this.t);
        parcel.writeDouble(this.u);
        parcel.writeDouble(this.v);
        parcel.writeDouble(this.p);
        parcel.writeByte((byte) (this.y ? 1 : 0));
        for (int i4 = 0; i4 < 4; i4++) {
            parcel.writeFloat(this.U[i4]);
            parcel.writeFloat(this.W[i4]);
        }
        parcel.writeFloat(this.X);
        parcel.writeFloat(this.Y);
        parcel.writeFloat(this.aa);
        parcel.writeFloat(this.ab);
        parcel.writeFloat(this.ac);
        parcel.writeFloat(this.S);
        parcel.writeInt(this.G);
        parcel.writeInt(this.T);
        parcel.writeDouble(this.q);
    }

    public final void a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(95);
        objectOutputStream.writeDouble(this.b);
        objectOutputStream.writeDouble(this.c);
        objectOutputStream.writeDouble(this.k);
        objectOutputStream.writeDouble(this.m);
        objectOutputStream.writeDouble(this.e);
        objectOutputStream.writeDouble(this.f);
        objectOutputStream.writeDouble(this.l);
        objectOutputStream.writeDouble(this.n);
        objectOutputStream.writeDouble(this.d);
        objectOutputStream.writeDouble(this.w);
        objectOutputStream.writeDouble(this.o);
        objectOutputStream.writeInt(20);
        for (int i = 0; i < 20; i++) {
            Link link = this.H[i];
            objectOutputStream.writeInt(link.a);
            objectOutputStream.writeDouble(link.c);
            objectOutputStream.writeDouble(link.d);
            objectOutputStream.writeBoolean(link.b);
            objectOutputStream.writeDouble(link.e);
            objectOutputStream.writeDouble(link.f);
            objectOutputStream.writeFloat(link.k);
            objectOutputStream.writeFloat(link.l);
        }
        objectOutputStream.writeInt(this.C);
        objectOutputStream.writeBoolean(this.x);
        objectOutputStream.writeFloat(this.J[0]);
        objectOutputStream.writeFloat(this.J[1]);
        objectOutputStream.writeFloat(this.J[2]);
        objectOutputStream.writeInt(40);
        for (int i2 = 0; i2 < 40; i2++) {
            this.I[i2].a(objectOutputStream);
        }
        objectOutputStream.writeInt(this.D);
        objectOutputStream.writeInt(this.E);
        objectOutputStream.writeInt(this.F);
        objectOutputStream.writeDouble(this.t);
        objectOutputStream.writeDouble(this.u);
        objectOutputStream.writeDouble(this.v);
        objectOutputStream.writeDouble(this.p);
        objectOutputStream.writeBoolean(this.y);
        for (int i3 = 0; i3 < 4; i3++) {
            objectOutputStream.writeFloat(this.U[i3]);
            objectOutputStream.writeFloat(this.W[i3]);
        }
        objectOutputStream.writeFloat(this.X);
        objectOutputStream.writeFloat(this.Y);
        objectOutputStream.writeFloat(this.aa);
        objectOutputStream.writeFloat(this.ab);
        objectOutputStream.writeFloat(this.ac);
        objectOutputStream.writeFloat(this.S);
        objectOutputStream.writeInt(this.G);
        objectOutputStream.writeInt(this.T);
        objectOutputStream.writeDouble(this.q);
    }

    public final void a(ObjectInputStream objectInputStream) throws IOException {
        int i = 0;
        int i2 = objectInputStream.readInt();
        if (i2 < 2 || i2 > 95) {
            throw new RuntimeException("bad cell format version " + i2);
        }
        this.b = objectInputStream.readDouble();
        this.c = objectInputStream.readDouble();
        this.k = objectInputStream.readDouble();
        this.m = objectInputStream.readDouble();
        this.e = objectInputStream.readDouble();
        this.f = objectInputStream.readDouble();
        this.l = objectInputStream.readDouble();
        this.n = objectInputStream.readDouble();
        this.d = objectInputStream.readDouble();
        this.w = objectInputStream.readDouble();
        this.o = objectInputStream.readDouble();
        int i3 = objectInputStream.readInt();
        for (int i4 = 0; i4 < Math.min(i3, 20); i4++) {
            this.H[i4].a(objectInputStream, i2);
        }
        for (int i5 = 0; i5 < i3 - Math.min(i3, 20); i5++) {
            new Link().a(objectInputStream, i2);
        }
        this.C = objectInputStream.readInt();
        this.x = objectInputStream.readBoolean();
        this.J[0] = objectInputStream.readFloat();
        this.J[1] = objectInputStream.readFloat();
        this.J[2] = objectInputStream.readFloat();
        int i6 = objectInputStream.readInt();
        for (int i7 = 0; i7 < Math.min(i6, 40); i7++) {
            this.I[i7].a(objectInputStream, i2);
        }
        for (int i8 = 0; i8 < i6 - Math.min(i6, 40); i8++) {
            new Gene().a(objectInputStream, i2);
        }
        for (int i9 = 0; i9 < Math.max(i6, 40) - i6; i9++) {
            this.I[i6 + i9].a(this.I[0]);
            this.I[i6 + i9].p = false;
        }
        this.D = objectInputStream.readInt();
        this.E = objectInputStream.readInt();
        this.F = objectInputStream.readInt();
        this.t = objectInputStream.readDouble();
        this.u = objectInputStream.readDouble();
        this.v = objectInputStream.readDouble();
        this.p = objectInputStream.readDouble();
        if (i2 >= 4) {
            this.y = objectInputStream.readBoolean();
        }
        this.O = com.saterskog.b.d.a.nextInt(15);
        if (i2 >= 9) {
            while (i < 4) {
                this.U[i] = objectInputStream.readFloat();
                this.W[i] = objectInputStream.readFloat();
                i++;
            }
            this.X = objectInputStream.readFloat();
            this.Y = objectInputStream.readFloat();
            this.aa = objectInputStream.readFloat();
            this.ab = objectInputStream.readFloat();
            this.ac = objectInputStream.readFloat();
            if (i2 > 11) {
                this.S = objectInputStream.readFloat();
            } else {
                this.S = 0.0f;
            }
        } else {
            while (i < 4) {
                this.U[i] = 0.01f;
                this.W[i] = 0.01f;
                i++;
            }
            this.S = 0.0f;
        }
        if (i2 >= 15) {
            this.G = objectInputStream.readInt();
        }
        if (i2 >= 19) {
            this.T = objectInputStream.readInt();
        } else {
            this.T = -1;
        }
        if (i2 >= 23) {
            this.q = objectInputStream.readDouble();
        } else {
            this.q = 0.0d;
        }
        c();
    }

    private void c() {
        boolean z = false;
        for (int i = 0; i < 40; i++) {
            if (z) {
                this.I[i].p = false;
            }
            if (this.I[i].p) {
                z = true;
            }
        }
        if (!z) {
            this.I[0].p = true;
        }
    }

    public final void a(Cell cell) {
        this.b = cell.b;
        this.c = cell.c;
        this.e = cell.e;
        this.f = cell.f;
        this.k = cell.k;
        this.l = cell.l;
        this.m = cell.m;
        this.n = cell.n;
        this.d = cell.d;
        this.w = cell.w;
        this.o = cell.o;
        for (int i = 0; i < 20; i++) {
            this.H[i].a(cell.H[i]);
        }
        this.C = cell.C;
        for (int i2 = 0; i2 < 4; i2++) {
            this.J[i2] = cell.J[i2];
        }
        this.x = cell.x;
        for (int i3 = 0; i3 < 40; i3++) {
            this.I[i3].a(cell.I[i3]);
        }
        this.D = cell.D;
        this.E = cell.E;
        this.F = cell.F;
        this.O = cell.O;
        this.t = cell.t;
        this.u = cell.u;
        this.v = cell.v;
        this.p = cell.p;
        this.B = cell.B;
        for (int i4 = 0; i4 < this.B; i4++) {
            u uVar = this.A[i4];
            u uVar2 = cell.A[i4];
            uVar.a = uVar2.a;
            uVar.c = uVar2.c;
            uVar.b = uVar2.b;
            uVar.d = uVar2.d;
            uVar.g = uVar2.g;
            uVar.e = uVar2.e;
            uVar.f = uVar2.f;
        }
        this.y = cell.y;
        for (int i5 = 0; i5 < 4; i5++) {
            this.U[i5] = cell.U[i5];
            this.W[i5] = cell.W[i5];
        }
        this.z = cell.z;
        this.X = cell.X;
        this.Y = cell.Y;
        this.aa = cell.aa;
        this.ab = cell.ab;
        this.ac = cell.ac;
        this.S = cell.S;
        this.r = cell.r;
        this.s = cell.s;
        this.g = cell.g;
        this.h = cell.h;
        this.i = cell.i;
        this.G = cell.G;
        this.T = cell.T;
        this.q = cell.q;
    }

    public final Gene b() {
        return this.I[this.D];
    }
}
