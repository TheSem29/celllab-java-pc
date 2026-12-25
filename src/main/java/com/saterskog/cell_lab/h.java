package com.saterskog.cell_lab;

import android.content.Context;

public enum h {
    PHAGOCYTE(true, 0.1d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag),
    FLAGELLOCYTE(false, 0.1d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.tail_vert, com.saterskog.cell_lab.R.raw.tail_frag, 0.12d, true),
    PHOTOCYTE(true, 0.25d, com.saterskog.cell_lab.R.raw.photo_vert, com.saterskog.cell_lab.R.raw.photo_frag),
    DEVOROCYTE(true, 0.1d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.kill_vert, com.saterskog.cell_lab.R.raw.kill_frag, 0.009d, false),
    LIPOCYTE(false, 0.005d, com.saterskog.cell_lab.R.raw.lip_vert, com.saterskog.cell_lab.R.raw.lip_frag),
    KERATINOCYTE(false, 0.01d, com.saterskog.cell_lab.R.raw.ker_vert, com.saterskog.cell_lab.R.raw.ker_frag),
    BUOYOCYTE(false, 0.02d, com.saterskog.cell_lab.R.raw.buoy_vert, com.saterskog.cell_lab.R.raw.buoy_frag),
    GLUEOCYTE(true, 0.01d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.glue_vert, com.saterskog.cell_lab.R.raw.glue_frag, 0.012d, false),
    VIROCYTE(false, 0.2d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.virus_vert, com.saterskog.cell_lab.R.raw.virus_frag, 0.009d, false),
    NITROCYTE(false, 0.02d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.min_vert, com.saterskog.cell_lab.R.raw.min_frag, 0.0135d, false),
    STEREOCYTE(false, 0.01d, com.saterskog.cell_lab.R.raw.nerve_vert, com.saterskog.cell_lab.R.raw.nerve_frag, com.saterskog.cell_lab.R.raw.stereo_vert, com.saterskog.cell_lab.R.raw.stereo_frag, 0.012d, false),
    SENSEOCYTE(false, 0.01d, com.saterskog.cell_lab.R.raw.nerve_vert, com.saterskog.cell_lab.R.raw.nerve_frag, com.saterskog.cell_lab.R.raw.stereo_vert, com.saterskog.cell_lab.R.raw.sense_frag, 0.006d, false),
    MYOCYTE(false, 0.02d, com.saterskog.cell_lab.R.raw.muscle_vert, com.saterskog.cell_lab.R.raw.muscle_frag),
    NEUROCYTE(false, 0.02d, com.saterskog.cell_lab.R.raw.nerve_vert, com.saterskog.cell_lab.R.raw.nerve_frag),
    SECROCYTE(false, 0.03d, com.saterskog.cell_lab.R.raw.ves_vert, com.saterskog.cell_lab.R.raw.ves_frag),
    STEMOCYTE(false, 0.02d, com.saterskog.cell_lab.R.raw.stem_vert, com.saterskog.cell_lab.R.raw.stem_frag),
    GAMETE(false, 0.005d, com.saterskog.cell_lab.R.raw.gamete_vert, com.saterskog.cell_lab.R.raw.gamete_frag),
    CILIOCYTE(false, 0.005d, com.saterskog.cell_lab.R.raw.cell_vert, com.saterskog.cell_lab.R.raw.cell_frag, com.saterskog.cell_lab.R.raw.tax_vert, com.saterskog.cell_lab.R.raw.tax_frag, 0.0045d, false);

    public static h[] B = values();
    final double A;
    final boolean s;
    final boolean t;
    final double u;
    final double v;
    final int w;
    final int x;
    final int y;
    final int z;

    h(boolean z, double d, int i, int i2, int i3, int i4, double d2, boolean z2) {
        this.s = z;
        this.u = d;
        this.v = 0.0d;
        this.w = i;
        this.x = i2;
        this.y = i3;
        this.z = i4;
        this.A = d2;
        this.t = z2;
    }

    public final String a(Context context) {
        return context.getResources().getStringArray(com.saterskog.cell_lab.R.array.cell_type_names)[ordinal()];
    }

    h(boolean z, double d, int i, int i2) {
        this(z, d, i, i2, -1, -1, 1.0d, false);
    }
}
