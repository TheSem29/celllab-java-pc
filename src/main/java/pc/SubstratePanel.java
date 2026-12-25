package pc;

import android.content.Context;
import com.saterskog.cell_lab.*;
import imgui.ImGui;
import java.util.Locale;

public class SubstratePanel {
    private Environment edit;
    private boolean syncedOnce = false;
    private final int[] prog = new int[17];
    private final float[] ftmp = new float[1];

    // Exact o.java progress [0..1000] <-> Environment field mappings
    private static final char[] SLIDER_FIELDS = {'c', 'a', 'b', 'p', 'q', 'o', 'n', 'd', 'e', 'f', 'g', 'm', 'l', 'h', 'i', 'j', 'z'};
    private static final int[] SLIDER_LABEL_IDS = {
        R.string.substrate_radiation, R.string.substrate_nutrients, R.string.substrate_nutrient_size,
        R.string.substrate_nutrient_lump, R.string.substrate_nutrient_lump_size, R.string.nutrient_coating,
        R.string.substrate_salinity, R.string.substrate_light_amount, R.string.substrate_light_speed,
        R.string.substrate_light_range, R.string.substrate_viscosity, R.string.substrate_fricd,
        R.string.substrate_frics, R.string.substrate_density, R.string.substrate_gravity,
        R.string.substrate_density_gradient, R.string.substrate_nitrates
    };

    public void syncFrom(Environment e) {
        if (e == null) return;
        edit = PcBridge.copyEnv(e);
        for (int i = 0; i < SLIDER_FIELDS.length; i++) prog[i] = envToProg(i, edit);
        syncedOnce = true;
    }

    private static double valFromProg(int i, int p) {
        double d = p / 1000.0;
        switch (i) {
            case 0: return d * 0.09;
            case 1: return d * 14.999999999999998;
            case 2: return d * 1.1303999999999998 + 0.021599999999999998;
            case 3: return d * 100.0;
            case 4: return d * 0.19 + 0.01;
            case 5: return d;
            case 6: return d;
            case 7: return d * 2.0;
            case 8: return d;
            case 9: return d;
            case 10: return d * 150.0;
            case 11: return d * 8.0;
            case 12: return d * 8.0;
            case 13: return d * 6.6 - 3.3;
            case 14: return d;
            case 15: return -2.0 * d;
            case 16: return d;
            default: return d;
        }
    }

    private static int envToProg(int i, Environment e) {
        char f = SLIDER_FIELDS[i];
        double v = PcBridge.envGet(e, f);
        double d;
        switch (i) {
            case 0: d = v / 0.09; break;
            case 1: d = v / 14.999999999999998; break;
            case 2: d = (v - 0.021599999999999998) / 1.1303999999999998; break;
            case 3: d = v / 100.0; break;
            case 4: d = (v - 0.01) / 0.19; break;
            case 5: case 6: d = v; break;
            case 7: d = v / 2.0; break;
            case 8: case 9: d = v; break;
            case 10: d = v / 150.0; break;
            case 11: case 12: d = v / 8.0; break;
            case 13: d = (v + 3.3) / 6.6; break;
            case 14: d = v; break;
            case 15: d = v / -2.0; break;
            case 16: d = v; break;
            default: d = 0;
        }
        return Math.max(0, Math.min(1000, (int) Math.round(1000.0 * d)));
    }

    public void draw(Context ctx, q rq, CellWorld world, int levelIdx, boolean[] unlockedPool, Runnable onReload) {
        if (!syncedOnce || edit == null) syncFrom(PcBridge.envOf(world));
        Environment worldEnv = PcBridge.envOf(world);

        UI.txt(ctx.getString(R.string.sample_info_age) + String.format(Locale.ROOT, "%.1f", PcBridge.time(world)) + " " + ctx.getString(R.string.hour_abbreviation));
        UI.txt(ctx.getString(R.string.sample_info_cells) + PcBridge.cellCount(world));
        UI.txt(ctx.getString(R.string.sample_info_food) + String.format("%.1f", PcBridge.foodMass(world)));
        ImGui.separator();

        if (ImGui.button(ctx.getString(R.string.substrate_action_sterilize), 230, 34)) {
            PcBridge.requestSterilize(rq);
            SoundHelper.click();
        }
        ImGui.sameLine();
        if (ImGui.button(ctx.getString(R.string.substrate_action_reload), 210, 34)) {
            syncedOnce = false;
            onReload.run();
        }
        ImGui.sameLine();
        if (ImGui.smallButton("Обновить <- субстрат")) syncFrom(worldEnv);

        boolean changed = false;
        ImGui.separatorText("ru".equals(ctx.getResources().getLocale()) ? "Параметры среды" : "Substrate sliders");
        for (int i = 0; i < SLIDER_LABEL_IDS.length; i++) {
            double val = valFromProg(i, prog[i]);
            UI.txt(ctx.getString(SLIDER_LABEL_IDS[i]).replaceAll("\\s*[:：]+\\s*$", "") + ": " + String.format(Locale.ROOT, "%.3f", val));
            ftmp[0] = prog[i];
            ImGui.setNextItemWidth(-1);
            // Use sliderInt on an int[1] wrapper
            int[] ip = new int[]{prog[i]};
            if (ImGui.sliderInt("##envs_" + i, ip, 0, 1000, "")) {
                prog[i] = ip[0];
                PcBridge.envSet(edit, SLIDER_FIELDS[i], valFromProg(i, prog[i]));
                changed = true;
            }
        }

        ImGui.separatorText("Options");
        char[] bflags = {'w', 'x', 'u', 'v', 'y'};
        int[] bres = {R.string.substrate_contaminate, R.string.substrate_kill_edge, R.string.substrate_tweak_mutations,
                R.string.substrate_aging, R.string.mobile_food};
        for (int i = 0; i < bflags.length; i++) {
            boolean cur = PcBridge.envBool(edit, bflags[i]);
            if (ImGui.checkbox(ctx.getString(bres[i]) + "##envb" + i, cur)) { PcBridge.envBool(edit, bflags[i], !cur); changed = true; }
        }

        ImGui.separatorText("ru".equals(android.preference.PreferenceManager.getDefaultSharedPreferences(ctx).getString("ui_language", "ru")) ? "Генный пул среды" : "Gene pool (substrate)");
        boolean[] t = PcBridge.pool(edit);
        String[] names = ctx.getResources().getStringArray(R.array.cell_type_names);
        int checkedCount = 0;
        for (boolean b : t) if (b) checkedCount++;
        for (int i = 0; i < t.length; i++) {
            boolean unlocked = unlockedPool == null || unlockedPool[i];
            boolean allowedByLevel = levelIdx == -1 || PcBridge.cellTypeAllowed(levelIdx, h.B[i], ctx) || true;
            if (!unlocked) {
                // still display if already in substrate pool, but mark disabled visually
            }
            boolean cur = t[i];
            if (ImGui.checkbox(names[i] + "##pool" + i, cur)) {
                boolean nv = !cur;
                if (!nv && checkedCount <= 1) {
                    // Cannot uncheck last allowed cell type (exact o.java behavior)
                    continue;
                }
                t[i] = nv;
                checkedCount += nv ? 1 : -1;
                changed = true;
            }
            if (!unlocked) {
                ImGui.sameLine();
                ImGui.textDisabled("(locked in genome editor)");
            }
        }

        if (changed) {
            PcBridge.applyEnv(rq, edit);
            SoundHelper.play((short) 6);
        }
    }

    static final class SoundHelper {
        static Runnable clicker = () -> {};
        static java.util.function.Consumer<Short> player = s -> {};
        static void click() { clicker.run(); }
        static void play(short s) { player.accept(s); }
    }
}
