package pc;

import android.content.Context;
import com.saterskog.cell_lab.*;
import imgui.ImGui;
import imgui.flag.ImGuiCol;
import imgui.type.ImInt;

import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL30.*;

public class GenomeEditorPanel {
    public Gene[] genes;
    public int modeIdx = 0;
    public double previewHours = 12.0;
    public boolean snapAngles = false;
    public h[] pool = new h[0];

    private n preview;
    private boolean previewGlInit = false;
    private int fboId = 0, texId = 0, rbId = 0, fboW = 0, fboH = 0;
    private final Context ctx;
    private final float[] rgb = new float[3];
    private final float[] single = new float[1];
    private final int[] intSingle = new int[1];

    public GenomeEditorPanel(Context ctx, Gene[] genes) {
        this.ctx = ctx;
        this.genes = genes;
    }

    public void setGenes(Gene[] g) {
        this.genes = g;
        PcBridge.previewInvalidate(preview);
    }

    public void setPool(h[] pool) {
        this.pool = pool != null ? pool : new h[0];
        PcBridge.previewInvalidate(preview);
    }

    public void destroyFbo() {
        if (fboId != 0) { glDeleteFramebuffers(fboId); fboId = 0; }
        if (texId != 0) { glDeleteTextures(texId); texId = 0; }
        if (rbId != 0) { glDeleteRenderbuffers(rbId); rbId = 0; }
        previewGlInit = false;
    }

    private void ensureFbo(int w, int h) {
        if (w < 32) w = 32;
        if (h < 32) h = 32;
        if (!previewGlInit) {
            preview = new n(ctx);
            preview.onSurfaceCreated(null, null);
            PcBridge.previewInvalidate(preview);
            previewGlInit = true;
            fboId = 0;
        }
        if (fboId == 0 || fboW != w || fboH != h) {
            if (fboId != 0) { glDeleteFramebuffers(fboId); glDeleteTextures(texId); glDeleteRenderbuffers(rbId); }
            fboW = w; fboH = h;
            fboId = glGenFramebuffers();
            texId = glGenTextures();
            glBindTexture(GL_TEXTURE_2D, texId);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, w, h, 0, GL_RGBA, GL_UNSIGNED_BYTE, (java.nio.ByteBuffer) null);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
            rbId = glGenRenderbuffers();
            glBindRenderbuffer(GL_RENDERBUFFER, rbId);
            glRenderbufferStorage(GL_RENDERBUFFER, GL_DEPTH_COMPONENT24, w, h);
            glBindFramebuffer(GL_FRAMEBUFFER, fboId);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, texId, 0);
            glFramebufferRenderbuffer(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_RENDERBUFFER, rbId);
            glBindFramebuffer(GL_FRAMEBUFFER, 0);
            preview.onSurfaceChanged(null, w, h);
        }
    }

    private void renderPreview(int w, int h, int screenW, int screenH) {
        ensureFbo(w, h);
        PcBridge.setPreview(preview, genes, previewHours, modeIdx);
        // Sync pool types: ensure mode s types in pool? Keep genome types as-is.
        glBindFramebuffer(GL_FRAMEBUFFER, fboId);
        glViewport(0, 0, fboW, fboH);
        glDisable(GL_SCISSOR_TEST);
        preview.onDrawFrame(null);
        glBindFramebuffer(GL_FRAMEBUFFER, 0);
        glViewport(0, 0, screenW, screenH);
    }

    public void markDirty() {
        if (snapAngles) GenomeFactory.snap(genes[modeIdx]);
        PcBridge.previewInvalidate(preview);
    }

    public void draw(int screenW, int screenH, int levelIdx, Runnable onGenomeEdited) {
        Gene g = genes[modeIdx];
        String[] cellNames = ctx.getResources().getStringArray(R.array.cell_type_names);

        if (ImGui.beginChild("ge_left", Math.max(280, screenW * 0.52f), -1, true)) {
            UI.txt(ctx.getString(R.string.genome_editor_edit_mode) + " M" + (modeIdx + 1));
            ImGui.sameLine();
            ImGui.setNextItemWidth(110);
            ImInt msel = new ImInt(modeIdx);
            if (ImGui.inputInt("##modeidx", msel)) {
                modeIdx = Math.max(0, Math.min(39, msel.get()));
            }
            ImGui.sameLine();
            boolean initial = PcBridge.geneFlag(g, 4);
            if (ImGui.checkbox(ctx.getString(R.string.genome_editor_is_initial) + "##init", initial)) {
                for (int i = 0; i < 40; i++) PcBridge.setGeneFlag(genes[i], 4, i == modeIdx);
                PcBridge.previewInvalidate(preview);
            }

            // 8x5 mode grid
            for (int i = 0; i < 40; i++) {
                Gene gi = genes[i];
                float r = gi.a[0], gg = gi.a[1], b = gi.a[2];
                boolean sel = i == modeIdx;
                if (sel) ImGui.pushStyleColor(ImGuiCol.Button, Math.min(1f, r + 0.3f), Math.min(1f, gg + 0.3f), Math.min(1f, b + 0.3f), 1f);
                else ImGui.pushStyleColor(ImGuiCol.Button, r * 0.8f, gg * 0.8f, b * 0.8f, 1f);
                boolean isInit = PcBridge.geneFlag(gi, 4);
                if (ImGui.button("M" + (i + 1) + (isInit ? "*" : "") + "##mg" + i, 54, 24)) {
                    modeIdx = i;
                    onGenomeEdited.run();
                }
                ImGui.popStyleColor();
                if (i % 8 != 7) ImGui.sameLine();
            }

            ImGui.separator();
            // Cell type combo (only pool types)
            String[] typeLabels = new String[Math.max(1, pool.length)];
            int curTypeIdx = 0;
            for (int i = 0; i < typeLabels.length; i++) {
                typeLabels[i] = pool[i].a(ctx);
                if (pool[i] == g.s) curTypeIdx = i;
            }
            ImInt ti = new ImInt(curTypeIdx);
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo(ctx.getString(R.string.genome_editor_cell_type), ti, typeLabels) && pool.length > 0) {
                g.s = pool[Math.max(0, Math.min(pool.length - 1, ti.get()))];
                if (g.s == h.LIPOCYTE) { /* keep mass as gene default */ }
                markDirty(); onGenomeEdited.run();
            }

            // Basic sliders
            rgb[0] = g.a[0]; rgb[1] = g.a[1]; rgb[2] = g.a[2];
            if (ImGui.colorEdit3("RGB##rgbcol", rgb)) {
                g.a[0] = rgb[0]; g.a[1] = rgb[1]; g.a[2] = rgb[2];
                markDirty(); onGenomeEdited.run();
            }

            slider("split_mass", cleanLbl(ctx.getString(R.string.genome_editor_split_mass)) + ": " + splitMassText(ctx, g.b),
                    (g.b - 0.0648f) / 0.3024f, 0f, 1f, v -> { g.b = (float) (0.3024 * v + 0.0648); });

            slider("ratio", ctx.getString(R.string.genome_editor_split_ratio) + " 1:" + String.format("%.2f", 1f - g.c) + " / 2:" + String.format("%.2f", g.c),
                    (g.c - 0.1f) / 0.8f, 0f, 1f, v -> { g.c = (float) (0.8 * v + 0.1); });

            slider("sang", cleanLbl(ctx.getString(R.string.genome_editor_split_angle)) + ": " + String.format("%.0f", Math.toDegrees(g.d)) + "°",
                    g.d / (float) (2 * Math.PI), 0f, 1f, v -> { g.d = (float) (v * 2 * Math.PI); });

            slider("c1ang", cleanLbl(ctx.getString(R.string.genome_editor_child_1_angle)) + ": " + String.format("%.0f", Math.toDegrees(g.e)) + "°",
                    g.e / (float) (2 * Math.PI), 0f, 1f, v -> { g.e = (float) (v * 2 * Math.PI); });

            slider("c2ang", cleanLbl(ctx.getString(R.string.genome_editor_child_2_angle)) + ": " + String.format("%.0f", Math.toDegrees(g.f)) + "°",
                    g.f / (float) (2 * Math.PI), 0f, 1f, v -> { g.f = (float) (v * 2 * Math.PI); });

            float logp = (float) (Math.log10(Math.max(0.05f, g.g) / 0.1) / 2.0);
            slider("prio", cleanLbl(ctx.getString(R.string.genome_editor_nutrient_priority)) + ": " + String.format("%.2f", g.g),
                    Math.max(0f, Math.min(1f, logp)), 0f, 1f, v -> { g.g = (float) (0.1 * Math.pow(100.0, v)); });

            slider("stiff", ctx.getString(R.string.genome_editor_adhesin_stiffnes) + " " + String.format("%.1f", g.h),
                    g.h / 35f, 0f, 1f, v -> { g.h = (float) (35.0 * v); });

            String[] modeItems = modeLabels40();
            ImInt ci1 = new ImInt(Math.max(0, Math.min(39, g.i)));
            UI.txt(ctx.getString(R.string.genome_editor_child_1));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo("##c1combo", ci1, modeItems)) { g.i = ci1.get(); markDirty(); onGenomeEdited.run(); }
            ImInt ci2 = new ImInt(Math.max(0, Math.min(39, g.j)));
            UI.txt(ctx.getString(R.string.genome_editor_child_2));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo("##c2combo", ci2, modeItems)) { g.j = ci2.get(); markDirty(); onGenomeEdited.run(); }

            // Checkboxes
            checkFlag(g, 0, ctx.getString(R.string.genome_editor_make_adhesin));
            if (ImGui.isItemHovered()) ImGui.setTooltip(UI.esc(ctx.getString(R.string.tip_adhesin)));
            checkFlag(g, 1, ctx.getString(R.string.genome_editor_keep_adhesin) + " " + ctx.getString(R.string.genome_editor_child_1));
            checkFlag(g, 2, ctx.getString(R.string.genome_editor_keep_adhesin) + " " + ctx.getString(R.string.genome_editor_child_2));
            checkFlag(g, 3, ctx.getString(R.string.genome_editor_stay_alive));
            checkFlag(g, 5, ctx.getString(R.string.genome_editor_mirror) + " " + ctx.getString(R.string.genome_editor_child_1));
            checkFlag(g, 6, ctx.getString(R.string.genome_editor_mirror) + " " + ctx.getString(R.string.genome_editor_child_2));

            if (ImGui.checkbox(ctx.getString(R.string.genome_editor_snap_angles) + "##snap", snapAngles)) { snapAngles = !snapAngles; if (snapAngles) { GenomeFactory.snap(g); markDirty(); } }

            ImGui.separatorText(ctx.getString(R.string.cell_info_type) + " " + cellNames[g.s.ordinal()]);
            drawTypeSpecific(g, levelIdx);

            if (ImGui.collapsingHeader(tr("Все программируемые параметры", "All programmable parameters"), 0)) {
                String pref = ctx.getString(R.string.signal_substance_prefix);
                String[] sOpts = {pref + "1", pref + "2", pref + "3", pref + "4"};
                for (int ti2 = 0; ti2 < 11; ti2++) drawProgCompact(g, ti2, "t[" + ti2 + "]", sOpts);
            }
            if (ImGui.collapsingHeader(tr("Дополнительные параметры", "Advanced parameters"), 0)) {
                int[] u9 = {g.u[9]};
                UI.txt(tr("Макс. число адгезин-связей: ", "Max adhesin connections: ") + g.u[9]);
                ImGui.setNextItemWidth(-1);
                if (ImGui.sliderInt("##u9", u9, 1, 20)) { g.u[9] = u9[0]; markDirty(); }
                int[] telIdx = {telomereIndex(g.u[10])};
                UI.txt(cleanLbl(ctx.getString(R.string.gene_editor_telomeres)) + ": " + telomereLabel(g.u[10]));
                ImGui.setNextItemWidth(-1);
                if (ImGui.sliderInt("##u10", telIdx, 0, Gene.B.length - 1)) { g.u[10] = Gene.B[telIdx[0]]; markDirty(); }
                slider("v5", cleanLbl(ctx.getString(R.string.gene_editor_adhesin_length)) + ": " + String.format("%.4f", g.v[5]),
                        (g.v[5] - Gene.z[5]) / (Gene.A[5] - Gene.z[5]), 0f, 1f, v -> { g.v[5] = Gene.z[5] + (Gene.A[5] - Gene.z[5]) * (float) v; });
                slider("v6", cleanLbl(ctx.getString(R.string.gene_editor_cytoskeleton)) + ": " + String.format("%.2f", g.v[6]),
                        (g.v[6] - Gene.z[6]) / (Gene.A[6] - Gene.z[6]), 0f, 1f, v -> { g.v[6] = Gene.z[6] + (Gene.A[6] - Gene.z[6]) * (float) v; });

            }
        }
        ImGui.endChild();

        ImGui.sameLine();
        if (ImGui.beginChild("ge_right", 0, -1, true)) {
            UI.txt(ctx.getString(R.string.drag_time_1) + String.format(java.util.Locale.US, "%.1f", previewHours) + ctx.getString(R.string.drag_time_2));
            float[] ph = {(float) previewHours};
            ImGui.setNextItemWidth(-1);
            if (ImGui.sliderFloat("##prevtime", ph, 0f, 150f, "%.1f h")) {
                previewHours = ph[0];
                PcBridge.previewInvalidate(preview);
            }
            ImGui.sameLine();
            if (ImGui.smallButton("Fit")) { if (preview != null) { preview.d = 8f; preview.b = 0; preview.c = 0; } }
            ImGui.sameLine();
            if (ImGui.smallButton("+")) PcBridge.previewZoom(preview, 1.3f);
            ImGui.sameLine();
            if (ImGui.smallButton("-")) PcBridge.previewZoom(preview, 1f / 1.3f);

            float availW = ImGui.getContentRegionAvailX();
            int pw = Math.max(120, Math.min(720, (int) availW));
            int phPx = Math.max(120, (int) Math.min(screenH * 0.62f, pw * 0.85f));
            renderPreview(pw, phPx, screenW, screenH);
            ImGui.image(texId, (float) pw, (float) phPx, 0f, 1f, 1f, 0f);

            UI.wrap(tr("Превью клеточного типа. Выделен: M", "Cell type preview. Highlight: M") + (modeIdx + 1) + tr(", время: ", ", hours: ") + String.format(java.util.Locale.US, "%.1f", previewHours));
        }
        ImGui.endChild();
    }

    private void checkFlag(Gene g, int idx, String label) {
        boolean cur = PcBridge.geneFlag(g, idx);
        if (ImGui.checkbox(label + "##gf" + idx, cur)) { PcBridge.setGeneFlag(g, idx, !cur); markDirty(); }
    }
    private static String[] modeLabels40() {
        String[] m = new String[40];
        for (int i = 0; i < 40; i++) m[i] = "M" + (i + 1);
        return m;
    }

    private interface FVal { void set(double v); }

    private void slider(String id, String label, double norm, double min, double max, FVal setter) {
        single[0] = (float) norm;
        UI.txt(label);
        ImGui.setNextItemWidth(-1);
        if (ImGui.sliderFloat("##s_" + id, single, (float) min, (float) max, "")) {
            setter.set(single[0]);
            markDirty();
        }
    }

    private String tr(String ru, String en) { return "ru".equals(android.preference.PreferenceManager.getDefaultSharedPreferences(ctx).getString("ui_language", "ru")) ? ru : en; }
    private static String splitMassText(Context ctx, float b) {
        if (b > 0.36f) return ctx.getString(R.string.drag_mass_no_split);
        if (b < 0.072f) return ctx.getString(R.string.drag_mass_age_split) + "0.5 " + ctx.getString(R.string.hour_abbreviation);
        return String.format("%.2f ng", b * 10f);
    }

    private static int telomereIndex(int v) {
        for (int i = 0; i < Gene.B.length; i++) if (Gene.B[i] == v) return i;
        return 0;
    }
    private static String telomereLabel(int v) { return v < 0 ? "∞" : String.valueOf(v); }

    private void drawTypeSpecific(Gene g, int levelIdx) {
        h t = g.s;
        String s1 = ctx.getString(R.string.signal_substance_prefix);
        String[] sOpts = {s1 + "1", s1 + "2", s1 + "3", s1 + "4"};
        if (t == h.FLAGELLOCYTE) {
            prog(g, 0, ctx.getString(R.string.genome_editor_swim_force), sOpts);
        } else if (t == h.BUOYOCYTE) {
            prog(g, 1, ctx.getString(R.string.genome_editor_density), sOpts);
        } else if (t == h.MYOCYTE) {
            prog(g, 3, ctx.getString(R.string.muscle_contract), sOpts);
            prog(g, 2, ctx.getString(R.string.muscle_bend), sOpts);
            prog(g, 4, ctx.getString(R.string.muscle_lift), sOpts);
        } else if (t == h.SECROCYTE) {
            String[] opts = CellInfoText.secretionNames(ctx);
            ImInt sel = new ImInt(Math.max(0, Math.min(opts.length - 1, g.u[4])));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo(ctx.getString(R.string.genome_editor_secretion), sel, opts)) { g.u[4] = sel.get(); markDirty(); }
        } else if (t == h.SENSEOCYTE || t == h.STEREOCYTE) {
            String[] sm = CellInfoText.smellNames(ctx);
            ImInt sel = new ImInt(Math.max(0, Math.min(sm.length - 1, g.u[3])));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo(ctx.getString(R.string.ge_smell_type), sel, sm)) { g.u[3] = sel.get(); markDirty(); }
            ImInt ch = new ImInt(Math.max(0, Math.min(3, g.u[2])));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo(ctx.getString(R.string.ge_output_channel), ch, sOpts)) { g.u[2] = ch.get(); markDirty(); }
            fixedV(g, 0, ctx.getString(R.string.ge_output_amount));
            fixedV(g, 1, ctx.getString(R.string.ge_smell_red));
            fixedV(g, 2, ctx.getString(R.string.ge_smell_green));
            fixedV(g, 3, ctx.getString(R.string.ge_smell_blue));
            fixedV(g, 4, ctx.getString(R.string.ge_smell_threshold));
        } else if (t == h.NEUROCYTE) {
            for (int i = 0; i < 4; i++) {
                ImInt ch = new ImInt(Math.max(0, Math.min(3, g.u[5 + i])));
                ImGui.setNextItemWidth(160);
                if (ImGui.combo("##nch" + i, ch, sOpts)) { g.u[5 + i] = ch.get(); markDirty(); }
                ImGui.sameLine();
                drawProgCompact(g, i + 7, ctx.getString(R.string.ge_output_amount) + " " + (i + 1), sOpts);
            }
            if (ImGui.button(ctx.getString(R.string.ge_osc_preset_button))) {
                GenomeFactory.applyOscillatorPreset(g, 10f);
                markDirty();
            }
        } else if (t == h.CILIOCYTE) {
            prog(g, 2, ctx.getString(R.string.gene_editor_cilio_left_speed), sOpts);
            prog(g, 4, ctx.getString(R.string.gene_editor_cilio_right_speed), sOpts);
        } else if (t == h.STEMOCYTE) {
            prog(g, 5, ctx.getString(R.string.stem_signal1), sOpts);
            prog(g, 6, ctx.getString(R.string.stem_signal2), sOpts);
            String[] mOpts = modeLabels40();
            ImInt m1 = new ImInt(Math.max(0, Math.min(39, g.u[0])));
            ImInt m2 = new ImInt(Math.max(0, Math.min(39, g.u[1])));
            UI.txt(tr("Режим 1 стволовой клетки", "Stem mode 1"));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo("##s1u0", m1, mOpts)) { g.u[0] = m1.get(); markDirty(); }
            UI.txt(tr("Режим 2 стволовой клетки", "Stem mode 2"));
            ImGui.setNextItemWidth(-1);
            if (ImGui.combo("##s2u1", m2, mOpts)) { g.u[1] = m2.get(); markDirty(); }
        } else if (t == h.VIROCYTE) {
            ImInt sel = new ImInt(Math.max(0, Math.min(39, g.u[0])));
            UI.txt(ctx.getString(R.string.genome_editor_virus_copy_from));
            ImGui.setNextItemWidth(200);
            String[] modes = new String[40];
            for (int i = 0; i < 40; i++) modes[i] = "M" + (i + 1);
            if (ImGui.combo("##vfrom", sel, modes)) { g.u[0] = sel.get(); markDirty(); }
        }
    }

    private void fixedV(Gene g, int i, String label) {
        float norm = (g.v[i] - Gene.z[i]) / (Gene.A[i] - Gene.z[i]);
        slider("vf_" + i + "_" + label, cleanLbl(label) + ": " + String.format("%.2f", g.v[i]), norm, 0f, 1f,
                v -> { g.v[i] = Gene.z[i] + (Gene.A[i] - Gene.z[i]) * (float) v; });
    }

    private void prog(Gene g, int idx, String label, String[] sOpts) {
        ImGui.separator();
        drawProgCompact(g, idx, label, sOpts);
    }

    private void drawProgCompact(Gene g, int idx, String label, String[] sOpts) {
        Gene.a t = g.t[idx];
        int e = PcBridge.getTE(t);
        UI.txt(label + " (t[" + idx + "])");
        // Mode buttons: Fixed / Linear / Heaviside
        if (ImGui.radioButton("Fixed##m0_" + label + "_" + idx, e == 0)) PcBridge.setTE(t, (short) 0);
        ImGui.sameLine();
        if (ImGui.radioButton("Linear##m1_" + label + "_" + idx, e == 1)) PcBridge.setTE(t, (short) 1);
        ImGui.sameLine();
        if (ImGui.radioButton("Heaviside##m2_" + label + "_" + idx, e == 2)) PcBridge.setTE(t, (short) 2);

        if (e == 0) {
            float val = GenomeFactory.fixedOutput(idx, t);
            slider("fb_" + label + "_" + idx, "Value: " + String.format("%.3f", val) + " [" + Gene.x[idx] + ".." + Gene.y[idx] + "]",
                    (val - Gene.x[idx]) / (Gene.y[idx] - Gene.x[idx]), 0f, 1f,
                    v -> GenomeFactory.setFixedOutput(idx, t, (float) (Gene.x[idx] + (Gene.y[idx] - Gene.x[idx]) * v)));
        } else {
            String[] inOpts = {s1() + "1", s1() + "2", s1() + "3", s1() + "4",
                ctx.getString(R.string.val_dep_mass), ctx.getString(R.string.val_dep_age),
                ctx.getString(R.string.val_dep_nitro_reserve), ctx.getString(R.string.val_dep_connected)};
            ImInt di = new ImInt(Math.max(0, Math.min(7, PcBridge.getTD(t))));
            ImGui.setNextItemWidth(260);
            if (ImGui.combo("Input##in_" + label + "_" + idx, di, inOpts)) PcBridge.setTD(t, (short) di.get());
            slider("a_" + label + "_" + idx, (e == 2 ? "Out (<th) a: " : "Slope a: ") + String.format("%.2f", PcBridge.getTA(t)),
                    (PcBridge.getTA(t) + 1f) / 2f, 0f, 1f, v -> PcBridge.setTA(t, (float) (v * 2 - 1)));
            slider("b_" + label + "_" + idx, (e == 2 ? "Out (>=th) b: " : "Offset b: ") + String.format("%.2f", PcBridge.getTB(t)),
                    (PcBridge.getTB(t) + 1f) / 2f, 0f, 1f, v -> PcBridge.setTB(t, (float) (v * 2 - 1)));
            if (e == 2) {
                slider("c_" + label + "_" + idx, "Threshold c: " + String.format("%.2f", PcBridge.getTC(t)),
                        (PcBridge.getTC(t) + 1f) / 2f, 0f, 1f, v -> PcBridge.setTC(t, (float) (v * 2 - 1)));
            }
        }
    }

    private String s1() { return ctx.getString(R.string.signal_substance_prefix); }
    private static String cleanLbl(String s) {
        return s == null ? "" : s.replaceAll("\\s*[:：]+\\s*$", "");
    }
}
