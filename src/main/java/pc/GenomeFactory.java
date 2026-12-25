package pc;

import com.saterskog.cell_lab.Gene;
import com.saterskog.cell_lab.PcBridge;
import com.saterskog.cell_lab.h;
import java.util.Random;

public final class GenomeFactory {
    private GenomeFactory() {}

    public static Gene[] defaultGenome(h[] genePool) {
        Gene[] g = new Gene[40];
        for (int i = 0; i < 40; i++) g[i] = singleMode(i, genePool);
        g[4].a[0] = 0.1f; g[4].a[1] = 0.9f;
        g[5].a[0] = 0.1f;
        g[6].a[0] = 0.5f;
        Random rnd = new Random();
        if (rnd.nextBoolean()) { g[1].a[0] = 0.1f; g[2].a[0] = 0.9f; }
        else { g[1].a[0] = 0.9f; g[2].a[0] = 0.1f; }
        for (int i = 0; i < 40; i++) snap(g[i]);
        return g;
    }

    public static Gene singleMode(int i, h[] pool) {
        Gene g = new Gene();
        g.b = 0.25199997f;
        Random rnd = new Random(42L + i * 7919L);
        g.a[0] = rnd.nextFloat();
        g.a[1] = rnd.nextFloat();
        g.a[2] = rnd.nextFloat();
        float len = (float) Math.sqrt(g.a[0] * g.a[0] + g.a[1] * g.a[1] + g.a[2] * g.a[2]);
        if (len <= 1e-5f) len = 1f;
        g.a[0] /= len; g.a[1] /= len; g.a[2] /= len;
        g.d = 0f; g.c = 0.5f; g.e = 0f; g.f = 0f; g.g = 1f;
        g.s = (pool != null && pool.length > 0) ? pool[0] : h.PHOTOCYTE;
        g.i = i; g.j = i;
        PcBridge.setGeneFlag(g, 0, false); // l make adhesin
        PcBridge.setGeneFlag(g, 1, true);  // m keep glue1
        PcBridge.setGeneFlag(g, 2, true);  // n keep glue2
        PcBridge.setGeneFlag(g, 3, true);  // o stay alive
        PcBridge.setGeneFlag(g, 4, i == 0); // p initial
        for (int k = 0; k < 11; k++) {
            PcBridge.setTE(g.t[k], (short) 0);
            PcBridge.setTD(g.t[k], (short) 0);
            PcBridge.setTA(g.t[k], 0f);
            PcBridge.setTB(g.t[k], 0f);
            PcBridge.setTC(g.t[k], 0f);
        }
        PcBridge.setTB(g.t[0], snapFloat(-0.2f, -1f, 1f));
        for (int k = 0; k < 11; k++) g.u[k] = 0;
        g.u[0] = i; g.u[1] = i;
        g.v[6] = 1.0f;
        g.u[9] = Gene.w[9] - 1;
        return g;
    }

    public static float snapFloat(float val, float min, float max) {
        return (((max - min) * Math.round(((val - min) * 24.0f) / (max - min))) / 24.0f) + min;
    }

    public static void snap(Gene g) {
        g.d = snapFloat(g.d, 0f, 6.2831855f);
        g.e = snapFloat(g.e, 0f, 6.2831855f);
        g.f = snapFloat(g.f, 0f, 6.2831855f);
        g.a[0] = snapFloat(g.a[0], 0f, 1f);
        g.a[1] = snapFloat(g.a[1], 0f, 1f);
        g.a[2] = snapFloat(g.a[2], 0f, 1f);
        g.h = snapFloat(g.h, 0f, 35f);
        g.b = snapFloat(g.b, 0.0648f, 0.3672f);
        g.g = (float) Math.exp(snapFloat((float) Math.log(g.g), (float) Math.log(0.1d), (float) Math.log(10d)));
        g.c = snapFloat(g.c, 0.1f, 0.9f);
    }

    /** Exact i.a(int pos, boolean z) nonlinear mapping with l = sliderMax. */
    public static float swimMap(int pos, boolean z, int l) {
        if (!z) {
            if (pos == l / 2) return 0.0f;
            return (float) (Math.pow(97.00586700439453d, (Math.abs(pos - (l / 2)) - 1.0f) / ((l / 2.0f) - 1.0f)) * 0.08246923983097076d * Math.signum(pos - (l / 2)));
        }
        if (pos != 0) return (float) (Math.pow(97.00586700439453d, (pos - 1.0f) / (l - 1.0f)) * 0.08246923983097076d);
        return 0.0f;
    }

    /** Compute Gene value output for fixed t[idx] (e==0). */
    public static float fixedOutput(int idx, Gene.a t) {
        float b = PcBridge.getTB(t);
        return (b + 1f) * ((Gene.y[idx] - Gene.x[idx]) * 0.5f) + Gene.x[idx];
    }

    public static void setFixedOutput(int idx, Gene.a t, float val) {
        float b = ((val - Gene.x[idx]) / (Gene.y[idx] - Gene.x[idx])) * 2f - 1f;
        b = Math.max(-1f, Math.min(1f, b));
        PcBridge.setTB(t, b);
    }

    /** Oscillator preset from i.d inner class: 4-channel coupled oscillator with period in hours. */
    public static void applyOscillatorPreset(Gene gene, float periodHours) {
        // Find parameters producing the requested period via 1D search using original ODE model
        float f7 = 5.0f; // inner coupling gain (~ from preset scale)
        float f5 = -4.0f; // cross coupling gain
        // Bracket search on f7/f5 ratio scale for target period
        float bestScale = findOscillatorScale(periodHours);
        f7 = 5.0f * bestScale;
        f5 = -4.0f * bestScale;
        int s7 = gene.u[5]; if (s7 < 0 || s7 > 3) s7 = 2;
        int s8 = s7 == 2 ? 3 : 2;
        gene.u[5] = s8;
        PcBridge.setTE(gene.t[7], (short) 1); PcBridge.setTD(gene.t[7], (short) s7); PcBridge.setTA(gene.t[7], f7 / Gene.y[7]); PcBridge.setTB(gene.t[7], 0f);
        gene.u[6] = s7;
        PcBridge.setTE(gene.t[8], (short) 1); PcBridge.setTD(gene.t[8], (short) s8); PcBridge.setTA(gene.t[8], -f7 / Gene.y[7]); PcBridge.setTB(gene.t[8], 0f);
        gene.u[7] = s8;
        PcBridge.setTE(gene.t[9], (short) 1); PcBridge.setTD(gene.t[9], (short) s8); PcBridge.setTA(gene.t[9], f5 / Gene.y[7]); PcBridge.setTB(gene.t[9], 0f);
        gene.u[8] = s7;
        PcBridge.setTE(gene.t[10], (short) 1); PcBridge.setTD(gene.t[10], (short) s7); PcBridge.setTA(gene.t[10], f5 / Gene.y[7]); PcBridge.setTB(gene.t[10], 0f);
    }

    private static float findOscillatorScale(float targetHours) {
        float best = 1.0f, bestErr = Float.MAX_VALUE;
        for (float s = 0.2f; s <= 6.0f; s += 0.05f) {
            float p = simulatePeriod(5.0f * s, -4.0f * s);
            float err = Math.abs(p - targetHours);
            if (err < bestErr) { bestErr = err; best = s; }
        }
        return best;
    }

    private static float simulatePeriod(float f, float f2) {
        float x1 = 1f, x2 = 0f, x3 = 0f, x4 = 0f;
        int crossings = 0;
        float lastCross = 0f, periodSum = 0f, prevX2 = x2;
        for (int step = 1; step < 20000; step++) {
            float dt = 0.005f;
            float nx1 = x1 + dt * (-5f * x1 + clamp20(f * x1) + clamp20(f2 * x2));
            float nx2 = x2 + dt * (-5f * x2 + clamp20(f * x2) + clamp20(-f2 * x1));
            x1 = Math.max(-1f, Math.min(1f, nx1));
            x2 = Math.max(-1f, Math.min(1f, nx2));
            x3 = x1 * 0.5f; x4 = x2 * 0.5f;
            if (prevX2 < 0 && x2 >= 0) {
                crossings++;
                float t = step * dt;
                if (crossings > 2) periodSum += (t - lastCross);
                lastCross = t;
                if (crossings == 7) return periodSum / 4f;
            }
            prevX2 = x2;
        }
        return 10f;
    }

    private static float clamp20(float v) { return Math.max(-20f, Math.min(20f, v)); }
}
