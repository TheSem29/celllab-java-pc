package com.saterskog.cell_lab;

public final class u implements Comparable<u> {
    double a;
    double b;
    double c;
    double d;
    boolean e;
    boolean f;
    int g;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(u uVar) {
        if (this.e && uVar.e) {
            return 0;
        }
        if (this.e) {
            return 1;
        }
        if (uVar.e) {
            return -1;
        }
        return uVar.b * this.b < 0.0d ? this.b > 0.0d ? -1 : 1 : uVar.b * this.a > this.b * uVar.a ? -1 : 1;
    }
}
