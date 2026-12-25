package pc;

import imgui.ImGui;

/** Safe ImGui text helpers: ImGui's Text* APIs treat strings as printf formats, so escape '%'. */
public final class UI {
    private UI() {}
    public static String esc(String s) { return s == null ? "" : s.replace("%", "%%"); }
    public static void txt(String s) { ImGui.text(esc(s)); }
    public static void wrap(String s) { ImGui.textWrapped(esc(s)); }
    public static void bullet(String s) { ImGui.bulletText(esc(s)); }
    public static void colored(float r, float g, float b, float a, String s) { ImGui.textColored(r, g, b, a, esc(s)); }
    public static void sep(String s) { ImGui.separatorText(s == null ? "" : s); }
}
