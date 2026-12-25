package com.saterskog.b;

import java.util.Random;

public final class d extends Random {
    public static d a = new d();

    public final double a() {
        return nextDouble();
    }

    public final double b() {
        return (2.0d * nextDouble()) - 1.0d;
    }

    public final int a(double d) {
        double dExp = Math.exp(-d);
        double dNextDouble = 1.0d;
        int i = 0;
        do {
            i++;
            dNextDouble *= nextDouble();
        } while (dNextDouble > dExp);
        return i - 1;
    }
}
