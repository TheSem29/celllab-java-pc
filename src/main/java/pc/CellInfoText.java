package pc;

import android.content.Context;
import com.saterskog.cell_lab.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CellInfoText {
    private static String fmt(String s, Object... args) {
        if (s == null) return "";
        try { return String.format(Locale.US, s, args); } catch (Exception e) { return s; }
    }

    public static List<String> lines(Context ctx, CellWorld w, int idx, int levelIdx) {
        List<String> out = new ArrayList<>();
        if (idx == -1 || idx < 0 || idx >= PcBridge.cellCount(w)) {
            out.add(ctx.getString(R.string.cell_info_select));
            return out;
        }
        Cell c = PcBridge.cells(w)[idx];
        out.add(fmt(ctx.getString(R.string.cell_info_age), c.o));
        out.add(fmt(ctx.getString(R.string.cell_info_mass), c.w * 10.0d));
        out.add(fmt(ctx.getString(R.string.cell_info_diameter), c.d * 1000.0d));
        out.add(fmt(ctx.getString(R.string.cell_info_nitro), c.p * 100.0d));
        out.add(fmt(ctx.getString(R.string.cell_info_toxins), c.X) + " " + ctx.getString(R.string.signal_substance_unit));
        if (c.Y != 0f) out.add(fmt(ctx.getString(R.string.cell_info_injury), 100f * c.Y));
        if (c.q != 0.0d) out.add(fmt(ctx.getString(R.string.cell_info_lift), c.q));
        if (PcBridge.featureUnlocked(ctx, 2)) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 4; i++) {
                double u = Math.min(1.0, Math.max(-1.0, c.U[i]));
                sb.append(ctx.getString(R.string.signal_substance_prefix)).append(i + 1).append(": ")
                  .append(String.format(Locale.US, "%.2f", u)).append(' ').append(ctx.getString(R.string.signal_substance_unit));
                if (i < 3) sb.append("   ");
            }
            out.add(sb.toString());
        }
        out.add("—");
        String active = ctx.getString(R.string.cell_info_active_mode) + " M" + (c.D + 1);
        out.add(active);
        out.add(ctx.getString(R.string.cell_info_type) + ctx.getResources().getStringArray(R.array.cell_type_names)[c.b().s.ordinal()]);
        out.add(ctx.getString(R.string.cell_info_mirrored) + (PcBridge.isMirrored(c) ? ctx.getString(R.string.value_true) : ctx.getString(R.string.value_false)));
        String tag;
        switch (c.E) {
            case 1: tag = ctx.getString(R.string.cell_info_tag_user); break;
            case 0: tag = ctx.getString(R.string.cell_info_tag_challenge); break;
            case 2: tag = ctx.getString(R.string.cell_info_tag_contaminate); break;
            case 4: tag = ctx.getString(R.string.cell_info_tag_infected_user); break;
            case 3: tag = ctx.getString(R.string.cell_info_tag_infected_challenge); break;
            case 5: tag = ctx.getString(R.string.cell_info_tag_infected_contaminate); break;
            case 6: tag = ctx.getString(R.string.cell_info_tag_hybrid); break;
            default: tag = String.valueOf(c.E);
        }
        out.add(ctx.getString(R.string.cell_info_tag) + tag);
        out.add(ctx.getString(R.string.cell_info_mutations) + c.G);
        if (c.T != -1) out.add(ctx.getString(R.string.cell_info_telomeres) + c.T);

        h ht = c.b().s;
        if (ht == h.BUOYOCYTE) {
            float fA = c.a(1, 0);
            out.add(ctx.getString(R.string.cell_info_density) + (fA < 0f ? "- " : "+ ") + String.format(Locale.US, "%.0f", Math.abs(fA) * 100f) + " kg/m3");
        }
        if (ht == h.FLAGELLOCYTE) {
            out.add(fmt(ctx.getString(R.string.cell_info_swim_force), c.a(0, 0) * 3.8580246f));
            out.add(fmt(ctx.getString(R.string.cell_info_speed), 500.0d * Math.sqrt(c.e * c.e + c.f * c.f)));
        }
        if (ht == h.MYOCYTE) {
            out.add(ctx.getString(R.string.muscle_contract) + String.format(Locale.US, ": %.2f", c.a(3, 0)));
            out.add(ctx.getString(R.string.muscle_bend) + String.format(Locale.US, ": %.2f", c.a(2, 0)));
            out.add(ctx.getString(R.string.muscle_lift) + String.format(Locale.US, ": %.2f", c.a(4, 0)));
        }
        if (ht == h.LIPOCYTE) out.add(fmt(ctx.getString(R.string.cell_info_lipids), c.S * 10f));
        if (ht == h.SECROCYTE) {
            int u4 = c.b(4);
            String[] opts = secretionNames(ctx);
            String s = (u4 >= 0 && u4 < opts.length) ? opts[u4] : String.valueOf(u4);
            out.add(ctx.getString(R.string.genome_editor_secretion) + ": " + s);
        }
        if (ht == h.SENSEOCYTE || ht == h.STEREOCYTE) {
            int u3 = c.b(3);
            String[] opts = smellNames(ctx);
            String s = (u3 >= 0 && u3 < opts.length) ? opts[u3] : String.valueOf(u3);
            out.add(ctx.getString(R.string.ge_smell_type) + ": " + s);
        }
        if (ht == h.NEUROCYTE || ht == h.SENSEOCYTE || ht == h.STEREOCYTE) {
            for (int i = 0; i < 4; i++) {
                out.add(ctx.getString(R.string.signal_substance_prefix) + (i + 1) + String.format(ctx.getString(R.string.cell_info_S_production), c.V[i])
                        + " " + ctx.getString(R.string.signal_substance_unit) + "/" + ctx.getString(R.string.hour_abbreviation));
            }
        }
        return out.stream().map(line -> {
            int cIdx = line.indexOf(':');
            if (cIdx > 0 && cIdx + 1 < line.length() && line.charAt(cIdx + 1) != ' ') {
                return line.substring(0, cIdx + 1) + " " + line.substring(cIdx + 1);
            }
            return line;
        }).toList();
    }

    public static String[] secretionNames(Context ctx) {
        String sp = ctx.getString(R.string.signal_substance_prefix);
        return new String[]{
            ctx.getString(R.string.secrete_food_smell), ctx.getString(R.string.secrete_cyanide),
            ctx.getString(R.string.secrete_type_lipase), ctx.getString(R.string.secrete_protease),
            ctx.getString(R.string.secrete_coated_food), ctx.getString(R.string.secrete_light),
            ctx.getString(R.string.secrete_wall),
            "-" + sp + "1", "-" + sp + "2", "-" + sp + "3", "-" + sp + "4",
            "+" + sp + "1", "+" + sp + "2", "+" + sp + "3", "+" + sp + "4"
        };
    }

    public static String[] smellNames(Context ctx) {
        return new String[]{
            ctx.getString(R.string.smell_cell), ctx.getString(R.string.smell_food),
            ctx.getString(R.string.smell_type_coated_food), ctx.getString(R.string.smell_light),
            ctx.getString(R.string.smell_velocity), ctx.getString(R.string.smell_wall)
        };
    }
}
