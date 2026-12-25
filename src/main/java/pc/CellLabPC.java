package pc;

import android.content.Context;
import android.widget.Toast;
import com.saterskog.cell_lab.*;
import imgui.ImFont;
import imgui.ImFontConfig;
import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.flag.ImGuiCol;
import imgui.flag.ImGuiCond;
import imgui.flag.ImGuiWindowFlags;
import imgui.gl3.ImGuiImplGl3;
import imgui.glfw.ImGuiImplGlfw;
import imgui.type.ImBoolean;
import imgui.type.ImInt;
import imgui.type.ImString;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public class CellLabPC {
    public static class PcPlayActivity extends PlayActivity {
        Runnable onWin;
        @Override public void h() {
            super.h();
            E = true;
            if (onWin != null) onWin.run();
        }
    }

    private long window;
    private int winW = 1280, winH = 800, fbWidth = 1280, fbHeight = 800;
    private org.lwjgl.opengl.GLCapabilities caps;
    private ImGuiImplGlfw imGuiGlfw;
    private ImGuiImplGl3 imGuiGl3;
    private short[] glyphRanges;

    private Context ctx;
    private SoundManager sound;
    private Icons icons;
    private PcPlayActivity activity;

    private Gene[] genome;
    private CellWorld world;
    private q rq;
    private boolean inGame = false;
    private int levelIdx = -1;         // -1 sandbox, else challenge index
    private boolean studyMode = false; // opened challenge substrate as sandbox
    private String sessionTitle = "";
    private byte[] currentSubstrateBytes = null; // for reload (null for blank sandbox)
    private Environment defaultSandboxEnvTemplate = null;

    private GenomeEditorPanel editor;
    private SubstratePanel substratePanel;
    private boolean[] poolAllowed = new boolean[18];
    private h[] poolTypes = new h[0];

    // Windows / dialogs
    private boolean showGenomeWin = false, showSubstrateWin = false, showObjectiveWin = false;
    private boolean showInfoWin = true, showHelpWin = false;
    private boolean showSavePlate = false, showLoadPlate = false;
    private boolean showSaveGenome = false, showLoadGenome = false, showNewPlate = false;
    private int selectedLevelIdx = -1;
    private boolean onlyUnlockedLevels = false;
    private boolean showAllChallengesTab = false;

    private final ImString plateSaveName = new ImString("plate1", 64);
    private final ImString genomeSaveName = new ImString("genome1", 64);
    private final ImString levelSearch = new ImString("", 128);
    private final ImString customLoadPath = new ImString("", 512);
    private final ImString newPlateName = new ImString("plate1", 64);
    private float newPlateDiameter = 2.0f;
    private int newPlateMaxCells = 1000, newPlateMaxFood = 3500;
    private boolean newPlateLight = true, newPlateAging = true;

    // Save deferred until world frozen
    private File pendingSaveFile = null;
    private String pendingSaveLabel = null;
    private long toastPlaceholder = 0;

    // Settings
    private String language = "ru";
    private int aaModeIdx = 0;
    private boolean musicEnabled = true, soundEnabled = true;

    // Win handling
    private boolean winHandled = false, winPopup = false;
    private long challengeStartMs = 0L;

    // Input state
    private double mx = 0, my = 0, lastMx = 0, lastMy = 0, downX = 0, downY = 0;
    private boolean leftDown = false, dragMoved = false, mouseCapturedByGame = false;
    private boolean panButtonDown = false, panCapturedByGame = false;
    private double scrollAcc = 0;
    private final boolean[] keyPressed = new boolean[512];

    private final List<String[]> toasts = new ArrayList<>();

    private final p.a provider = new p.a() {
        @Override public void a(float f) {}
        @Override public void a(CellWorld cellWorld) {}
        @Override public void a(CellWorld cellWorld, boolean z) {
            if (z && !winHandled) onChallengeWon();
        }
        @Override public void a(short s) { sound.play(s); }
        @Override public Environment c() { return world != null ? PcBridge.envOf(world) : new Environment(); }
        @Override public Gene[] f() { return genome; }
        @Override public boolean g() { return false; }
    };

    private final q.a qCallback = new q.a() {
        @Override public void a(float f) {}
        @Override public void a(CellWorld cellWorld) {}
        @Override public void a(CellWorld cellWorld, int i) { inspectedCellIndex = i; if (i >= 0) showInfoWin = true; }
    };

    public static void main(String[] args) {
        new CellLabPC().run(args);
    }

    private void run(String[] args) {
        for (String a : args) if (a.equals("--visual-test")) visualTest = true;
        vtDir.mkdirs();
        File home = locateProjectRoot();
        System.setProperty("celllab.assets", new File(home, "assets").getAbsolutePath());
        System.setProperty("celllab.res", new File(home, "res").getAbsolutePath());
        System.out.println("CellLab PC home: " + home.getAbsolutePath());

        ctx = new Context();
        android.content.SharedPreferences prefs = android.preference.PreferenceManager.getDefaultSharedPreferences(ctx);
        language = prefs.getString("ui_language", "ru");
        soundEnabled = prefs.getBoolean("sound_enabled", true);
        musicEnabled = prefs.getBoolean("music_enabled", true);
        ctx.getResources().setLocale(language);
        Toast.handler = msg -> {
            synchronized (toasts) {
                toasts.add(new String[]{String.valueOf(msg), String.valueOf(System.currentTimeMillis() + 4200)});
            }
        };
        sound = new SoundManager(new File(home, "res/sounds"));
        sound.setMusicEnabled(musicEnabled);
        sound.setSoundEnabled(soundEnabled);
        activity = new PcPlayActivity();
        activity.onWin = () -> activity.runOnUiThread(this::onChallengeWon);

        genome = GenomeFactory.defaultGenome(h.values());
        poolAllowed = PcBridge.genePool(-1, ctx);
        rebuildPoolTypes(-1);
        editor = new GenomeEditorPanel(ctx, genome);
        editor.setPool(poolTypes);
        substratePanel = new SubstratePanel();

        initGlfwAndImGui();

        String auto = System.getenv("CELLLAB_AUTOSTART");
        if (auto != null && !auto.isEmpty()) {
            if (auto.equalsIgnoreCase("sandbox")) startNewSandbox(newPlateDiameter, newPlateMaxCells, newPlateMaxFood, true, true);
            else {
                try { startChallenge(Integer.parseInt(auto), false); } catch (Exception e) { e.printStackTrace(); startNewSandbox(2f, 1000, 3500, true, true); }
            }
        } else {
            sound.playMusic("menu");
        }

        mainLoop();
        cleanup();
    }

    private File locateProjectRoot() {
        String prop = System.getProperty("celllab.home");
        if (prop != null && new File(prop, "assets").isDirectory()) return new File(prop);
        File cwd = new File(System.getProperty("user.dir"));
        if (new File(cwd, "assets").isDirectory()) return cwd;
        try {
            File code = new File(CellLabPC.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            for (File f = code; f != null; f = f.getParentFile()) {
                if (new File(f, "assets").isDirectory() && new File(f, "res").isDirectory()) return f;
            }
        } catch (Exception ignored) {}
        return cwd;
    }

    private void initGlfwAndImGui() {
        GLFWErrorCallback.createPrint(System.err).set();
        glfwInitHint(GLFW_PLATFORM, GLFW_PLATFORM_X11);
        if (!glfwInit()) throw new RuntimeException("Failed to initialize GLFW");
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);
        glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        window = glfwCreateWindow(winW, winH, "Cell Lab: Evolution Sandbox — PC", NULL, NULL);
        if (window == NULL) throw new RuntimeException("Failed to create GLFW window");
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1);
        caps = GL.createCapabilities();
        glViewport(0, 0, winW, winH);
        glfwShowWindow(window);

        ImGui.createContext();
        ImGuiIO io = ImGui.getIO();
        io.setIniFilename(System.getProperty("user.home") + "/.celllab-pc/imgui.ini");
        io.setConfigFlags(0);

        ImFontConfig cfg = new ImFontConfig();
        cfg.setOversampleH(2); cfg.setOversampleV(2);
        String fontPath = findFont("LiberationSans-Regular.ttf");
        glyphRanges = buildRanges();
        ImFont font = io.getFonts().addFontFromFileTTF(fontPath, 18.0f, cfg, glyphRanges);
        io.getFonts().addFontDefault();
        
        if (font != null) io.setFontDefault(font);
        io.getFonts().build();
        ImGui.styleColorsDark();

        // Set user GLFW callbacks BEFORE ImGui init so ImGui chains them
        glfwSetWindowSizeCallback(window, (w, width, height) -> {
            if (width > 0 && height > 0) {
                winW = width; winH = height;
                glViewport(0, 0, winW, winH);
                if (inGame && rq != null) {
                    try { rq.onSurfaceChanged(null, winW, winH); } catch (Exception e) { e.printStackTrace(); }
                }
            }
        });
        glfwSetCursorPosCallback(window, (w, x, y) -> {
            if (Boolean.getBoolean("celllab.debugInput")) System.out.println("DBG cursor " + x + "," + y);
            mx = x; my = y;
            onCursorMoved(x, y);
        });
        glfwSetMouseButtonCallback(window, (w, button, action, mods) -> onMouseButton(button, action));
        glfwSetScrollCallback(window, (w, xoff, yoff) -> scrollAcc += yoff);
        glfwSetKeyCallback(window, (w, key, scancode, action, mods) -> {
            if (key >= 0 && key < keyPressed.length && action == GLFW_PRESS) keyPressed[key] = true;
            if (key == GLFW_KEY_ESCAPE && action == GLFW_PRESS && ImGui.getIO().getWantCaptureKeyboard()) keyPressed[key] = false;
        });

        imGuiGl3 = new ImGuiImplGl3();
        imGuiGlfw = new ImGuiImplGlfw();
        imGuiGlfw.init(window, true);
        imGuiGl3.init("#version 120");

        icons = new Icons(new java.io.File("res/drawable"));
    }

    private String findFont(String fileName) {
        String[] candidates = {
            "/usr/share/fonts/liberation-sans-fonts/" + fileName,
            "/usr/share/fonts/liberation/" + fileName,
            "/usr/share/fonts/dejavu-sans-fonts/DejaVuSans.ttf",
            "/usr/share/fonts/TTF/DejaVuSans.ttf",
            "/usr/share/fonts/google-noto-sans-fonts/NotoSans-Regular.ttf"
        };
        for (String p : candidates) if (new File(p).isFile()) return p;
        throw new RuntimeException("No system font with Cyrillic support found");
    }

    private short[] buildRanges() {
        return new short[]{
            0x0020, 0x00FF,
            0x2000, 0x206F,
            0x20AC, 0x20AC,
            0x2190, 0x21FF,
            0x2200, 0x22FF,
            0x0391, 0x03C9,
            0x0400, 0x052F,
            0
        };
    }

    private void mainLoop() {
        long lastTime = System.nanoTime();
        java.nio.IntBuffer fbwb = org.lwjgl.BufferUtils.createIntBuffer(1), fbhb = org.lwjgl.BufferUtils.createIntBuffer(1);
        java.nio.IntBuffer wwb = org.lwjgl.BufferUtils.createIntBuffer(1), whb = org.lwjgl.BufferUtils.createIntBuffer(1);
        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();
            org.lwjgl.glfw.GLFW.glfwGetFramebufferSize(window, fbwb, fbhb);
            org.lwjgl.glfw.GLFW.glfwGetWindowSize(window, wwb, whb);
            int fw0 = fbwb.get(0), fh0 = fbhb.get(0), ww0 = wwb.get(0), wh0 = whb.get(0);
            if (ww0 > 0 && wh0 > 0) { winW = ww0; winH = wh0; }
            if (fw0 > 0 && fh0 > 0 && (fw0 != fbWidth || fh0 != fbHeight)) {
                fbWidth = fw0; fbHeight = fh0;
                glViewport(0, 0, fbWidth, fbHeight);
                if (inGame && rq != null) try { rq.onSurfaceChanged(null, fbWidth, fbHeight); } catch (Exception ignored) {}
            }
            Context.drainUiQueue();
            handlePendingSave();
            handleKeys();

            if (inGame && rq != null) {
                double scroll = scrollAcc; scrollAcc = 0;
                if (scroll != 0 && !ImGui.getIO().getWantCaptureMouse()) {
                    float factor = (float) Math.pow(1.18, scroll);
                    rq.a(factor, (float) mx, (float) my);
                    PcBridge.clampView(rq);
                }
                // Continuous pan via arrow keys
                float panStep = Math.min(40f, 10f * ((float) (System.nanoTime() - lastTime) / 1_000_000f)) * 2f;
                if (!ImGui.getIO().getWantCaptureKeyboard()) {
                    float dx = 0, dy = 0;
                    if (keyDown(GLFW_KEY_LEFT)) dx -= panStep;
                    if (keyDown(GLFW_KEY_RIGHT)) dx += panStep;
                    if (keyDown(GLFW_KEY_UP)) dy -= panStep;
                    if (keyDown(GLFW_KEY_DOWN)) dy += panStep;
                    if (dx != 0 || dy != 0) { rq.a(dx, dy); PcBridge.clampView(rq); }
                }
                if (fbWidth > 0 && fbHeight > 0) glViewport(0, 0, fbWidth, fbHeight);
                rq.onDrawFrame(null);
            } else {
                scrollAcc = 0;
                glClearColor(0.05f, 0.08f, 0.14f, 1f);
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            }

            imGuiGl3.newFrame();
            imGuiGlfw.newFrame();
            ImGui.newFrame();

            try {
                if (!inGame) drawMainMenu();
                else drawGameUi();
                drawFloatingDialogs();
                drawToastOverlay();
            } catch (Throwable t) {
                t.printStackTrace();
                toast("UI error: " + t.getMessage());
            }

            ImGui.render();
            imGuiGl3.renderDrawData(ImGui.getDrawData());
            if (visualTest) runVisualTestStep();
            glfwSwapBuffers(window);
            lastTime = System.nanoTime();
        }
    }

    private boolean keyDown(int key) {
        return glfwGetKey(window, key) == GLFW_PRESS;
    }

    private void handleKeys() {
        if (inGame && rq != null) {
            boolean kbCaptured = ImGui.getIO().getWantCaptureKeyboard();
            for (int k = 0; k < keyPressed.length; k++) {
                if (!keyPressed[k]) continue;
                keyPressed[k] = false;
                if (k == GLFW_KEY_ESCAPE) {
                    if (showGenomeWin) showGenomeWin = false;
                    else if (showSubstrateWin) showSubstrateWin = false;
                    else if (showObjectiveWin) showObjectiveWin = false;
                    else if (showHelpWin) showHelpWin = false;
                    else if (showSavePlate) showSavePlate = false;
                    else if (showLoadPlate) showLoadPlate = false;
                    else if (showNewPlate) showNewPlate = false;
                    else returnToMenu();
                    continue;
                }
                if (kbCaptured) continue;
                switch (k) {
                    case GLFW_KEY_SPACE:
                        rq.O = (rq.z == 0) ? 1 : 0;
                        sound.click();
                        break;
                    case GLFW_KEY_1: rq.O = 0; sound.click(); break;
                    case GLFW_KEY_2: rq.O = 1; sound.click(); break;
                    case GLFW_KEY_3: rq.O = 2; sound.click(); break;
                    case GLFW_KEY_4: rq.O = 3; sound.click(); break;
                    case GLFW_KEY_Q: setTool(0); break;
                    case GLFW_KEY_W: setTool(1); break;
                    case GLFW_KEY_E: setTool(2); break;
                    case GLFW_KEY_R: setTool(3); break;
                    case GLFW_KEY_T: setTool(4); break;
                    case GLFW_KEY_G: showGenomeWin = !showGenomeWin; sound.click(); break;
                    case GLFW_KEY_U: showSubstrateWin = !showSubstrateWin; sound.click(); break;
                    case GLFW_KEY_O: showObjectiveWin = !showObjectiveWin; sound.click(); break;
                    case GLFW_KEY_F:
                        PcBridge.center(rq, 0f, 0f);
                        PcBridge.clampView(rq);
                        break;
                    default: break;
                }
            }
        } else {
            for (int k = 0; k < keyPressed.length; k++) {
                if (keyPressed[k] && k == GLFW_KEY_ESCAPE) {
                    if (showAllChallengesTab || selectedLevelIdx != -1) {
                        if (selectedLevelIdx != -1) selectedLevelIdx = -1;
                        else showAllChallengesTab = false;
                    }
                }
                keyPressed[k] = false;
            }
        }
    }

    private void setTool(int t) {
        if (rq == null) return;
        boolean[] tools = toolsAllowed();
        if (t < tools.length && !tools[t]) {
            toast("This tool is locked in this challenge");
            sound.play((short) 1);
            return;
        }
        rq.A = t;
        if (t != 4) PcBridge.setFollow(rq, false);
        sound.click();
    }

    private boolean[] toolsAllowed() {
        if (levelIdx >= 0 && !studyMode) return PcBridge.toolsFor(levelIdx);
        return new boolean[]{true, true, true, true, true};
    }

    private double worldX(double screenX) { return PcBridge.screenToWorldX(rq, (float) screenX); }
    private double worldY(double screenY) { return PcBridge.screenToWorldY(rq, (float) screenY); }

    private void onMouseButton(int button, int action) {
        if (Boolean.getBoolean("celllab.debugInput")) {
            int[] wx = new int[1], wy = new int[1];
            org.lwjgl.glfw.GLFW.glfwGetWindowPos(window, wx, wy);
            int[] fbw = new int[1], fbh = new int[1];
            org.lwjgl.glfw.GLFW.glfwGetFramebufferSize(window, fbw, fbh);
            System.out.println("DBG mouse btn=" + button + " act=" + action + " mx=" + mx + " my=" + my + " winPos=" + wx[0] + "," + wy[0] + " fb=" + fbw[0] + "x" + fbh[0] + " capMouse=" + ImGui.getIO().getWantCaptureMouse() + " inGame=" + inGame);
        }
        ImGuiIO io = ImGui.getIO();
        if (!inGame || rq == null) return;
        if (button == GLFW_MOUSE_BUTTON_LEFT) {
            if (action == GLFW_PRESS) {
                leftDown = true; dragMoved = false;
                downX = mx; downY = my;
                mouseCapturedByGame = !io.getWantCaptureMouse();
                if (mouseCapturedByGame) PcBridge.pointerDown(rq, 0, worldX(mx), worldY(my));
            } else if (action == GLFW_RELEASE) {
                if (mouseCapturedByGame) {
                    PcBridge.pointerUp(rq, 0);
                    if (!dragMoved) PcBridge.tap(rq, worldX(mx), worldY(my));
                }
                leftDown = false; mouseCapturedByGame = false; dragMoved = false;
            }
        } else if (button == GLFW_MOUSE_BUTTON_RIGHT || button == GLFW_MOUSE_BUTTON_MIDDLE) {
            if (action == GLFW_PRESS) {
                panButtonDown = true;
                panCapturedByGame = !io.getWantCaptureMouse();
            } else if (action == GLFW_RELEASE) {
                panButtonDown = false; panCapturedByGame = false;
            }
        }
    }

    private void onCursorMoved(double x, double y) {
        double dx = x - lastMx, dy = y - lastMy;
        lastMx = x; lastMy = y;
        if (!inGame || rq == null) return;
        if (leftDown && mouseCapturedByGame) {
            if (Math.hypot(x - downX, y - downY) > 7) dragMoved = true;
            if (dragMoved) {
                PcBridge.pointerMove(rq, 0, worldX(x), worldY(y));
                rq.a((float) dx, (float) dy);
                PcBridge.clampView(rq);
            }
        } else if (panButtonDown && panCapturedByGame) {
            rq.a((float) dx, (float) dy);
            PcBridge.clampView(rq);
        }
    }

    // ---------------- Session management ----------------

    private Environment newDefaultSandboxEnv(float diameterMm, int maxCells, int maxFood, boolean light, boolean aging) {
        Environment env = new Environment();
        PcBridge.setCaps(env, Math.max(50, maxCells), Math.max(100, maxFood));
        PcBridge.envSet(env, 'k', diameterMm / 2.0);
        PcBridge.envSet(env, 'g', 60.0);
        PcBridge.envSet(env, 'a', 10.5);
        PcBridge.envSet(env, 'b', 0.25);
        PcBridge.envSet(env, 'q', 0.03);
        PcBridge.envSet(env, 'z', 1.0);
        PcBridge.envSet(env, 'n', 0.3);
        PcBridge.envSet(env, 'h', 0.0);
        PcBridge.envSet(env, 'i', 0.0);
        PcBridge.envSet(env, 'j', 0.0);
        PcBridge.envSet(env, 'd', light ? 1.0 : 0.0);
        PcBridge.envSet(env, 'e', 0.3);
        PcBridge.envSet(env, 'f', light ? 0.5 : 0.0);
        PcBridge.envBool(env, 'v', aging);
        PcBridge.envBool(env, 'x', false);
        PcBridge.envBool(env, 'w', false);
        boolean[] pool = PcBridge.pool(env);
        boolean[] allowed = PcBridge.genePool(-1, ctx);
        for (int i = 0; i < 18; i++) pool[i] = allowed[i] || i == 0 || i == 1 || i == 2;
        pool[0] = true;
        return env;
    }

    public void startNewSandbox(float diameterMm, int maxCells, int maxFood, boolean light, boolean aging) {
        Environment env = newDefaultSandboxEnv(diameterMm, maxCells, maxFood, light, aging);
        CellWorld cw = new CellWorld(false, env);
        java.util.Random rnd = new java.util.Random(42L);
        double kr = PcBridge.radius(cw);
        double rad = Math.min(kr * 0.88, Math.max(0.1, kr - 0.05));
        for (int i = 0; i < Math.min(900, maxFood / 2); i++) {
            double fx, fy;
            do { fx = (rnd.nextDouble() * 2.0 - 1.0) * rad; fy = (rnd.nextDouble() * 2.0 - 1.0) * rad; } while (fx * fx + fy * fy > rad * rad);
            cw.a(fx, fy, 1.152d, 0.0f);
        }
        levelIdx = -1; studyMode = false; currentSubstrateBytes = null;
        sessionTitle = "Sandbox";
        startSession(cw, -1, false);
    }

    public void startChallenge(int idx, boolean study) {
        try {
            String asset = PcBridge.assetFile(idx, ctx);
            byte[] data = ctx.getAssets().open(asset).readAllBytes();
            CellWorld cw = loadCellWorldFromBytes(data);
            levelIdx = study ? -1 : idx;
            studyMode = study;
            currentSubstrateBytes = data;
            List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
            sessionTitle = (study ? "Study: " : (idx >= 0 ? ("Challenge " + PcBridge.challengeNumber(idx, ctx) + ": ") : ""))
                    + (idx >= 0 && idx < lv.size() ? lv.get(idx).title : sessionTitle);
            startSession(cw, study ? -1 : idx, false);
        } catch (Exception e) {
            e.printStackTrace();
            toast("Failed to load challenge: " + e.getMessage());
        }
    }

    public void loadPlateBytes(byte[] data, int keepChallengeIdx, String label) {
        try {
            CellWorld cw = loadCellWorldFromBytes(data);
            levelIdx = keepChallengeIdx;
            studyMode = keepChallengeIdx < 0;
            currentSubstrateBytes = data;
            sessionTitle = label;
            startSession(cw, keepChallengeIdx, true);
        } catch (Exception e) {
            e.printStackTrace();
            toast("Failed to load substrate: " + e.getMessage());
        }
    }

    private CellWorld loadCellWorldFromBytes(byte[] data) throws IOException {
        Environment headerEnv = new Environment();
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            int ver = ois.readInt();
            if (ver > 95) throw new IOException("Substrate version too new: " + ver);
            ois.readDouble(); ois.readInt();
            headerEnv.a(ois);
        }
        CellWorld cw = new CellWorld(false, headerEnv);
        cw.a(new ByteArrayInputStream(data));
        return cw;
    }

    private void startSession(CellWorld cw, int qChallengeIdx, boolean keepGenome) {
        PcBridge.shutdownRenderer(rq);
        try {
            world = cw;
            Environment env = PcBridge.envOf(world);
            int rIdx = levelIdx;
            boolean[] allowedPool = PcBridge.genePool(rIdx, ctx);
            rebuildPoolTypes(rIdx);
            // Sandbox genome uses allowed pool types by default
            if (!keepGenome || genome == null) {
                genome = GenomeFactory.defaultGenome(poolTypes.length > 0 ? poolTypes : h.values());
            }
            PcBridge.pool(env); // substrate gene pool comes from substrate itself

            rq = new q(world, activity, provider, qCallback, qChallengeIdx, PcBridge.radius(world));
            rq.onSurfaceCreated(null, null);
            rq.onSurfaceChanged(null, winW, winH);
            rq.O = 0; // start frozen so user can place organisms first

            editor.setGenes(genome);
            editor.setPool(poolTypes);
            substratePanel.syncFrom(env);

            inGame = true;
            selectedLevelIdx = -1;
            showGenomeWin = false; showSubstrateWin = false;
            showObjectiveWin = levelIdx >= 0;
            showInfoWin = false; winPopup = false; winHandled = false;
            challengeStartMs = System.currentTimeMillis();
            sound.playMusic(levelIdx >= 0 ? "challenge_song" : "experiment_song");
        } catch (Exception e) {
            e.printStackTrace();
            toast("Session error: " + e.getMessage());
        }
    }

    private void rebuildPoolTypes(int idx) {
        boolean[] b = (world != null) ? PcBridge.pool(PcBridge.envOf(world)).clone() : PcBridge.genePool(idx, ctx);
        if (world == null && idx < 0) { b[0] = true; b[1] = true; b[2] = true; }
        poolAllowed = b;
        List<h> list = new ArrayList<>();
        h[] all = h.values();
        for (int i = 0; i < all.length; i++) if (b[i]) list.add(all[i]);
        if (list.isEmpty()) list.add(h.PHAGOCYTE);
        poolTypes = list.toArray(new h[0]);
    }

    private void reloadCurrentPlate() {
        if (!inGame || rq == null) return;
        if (currentSubstrateBytes != null) {
            loadPlateBytes(currentSubstrateBytes, levelIdx, sessionTitle);
        } else if (levelIdx < 0) {
            // Blank sandbox reset with current environment
            Environment cur = PcBridge.copyEnv(PcBridge.envOf(world));
            CellWorld cw = new CellWorld(false, cur);
            startSession(cw, -1, true);
        }
        sound.play((short) 0);
    }

    private void returnToMenu() {
        PcBridge.shutdownRenderer(rq);
        inGame = false;
        rq = null; world = null;
        showGenomeWin = false; showSubstrateWin = false; showObjectiveWin = false;
        showSavePlate = false; showLoadPlate = false;
        showSaveGenome = false; showLoadGenome = false; showNewPlate = false;
        sound.playMusic("menu");
    }

    private void onChallengeWon() {
        if (winHandled || levelIdx < 0 || studyMode) return;
        winHandled = true;
        winPopup = true;
        try {
            PcBridge.markWon(levelIdx, ctx);
            if (PcBridge.bestTime(ctx, levelIdx) == 0L) {
                j.a(ctx, levelIdx, challengeStartMs);
            }
            sound.play((short) 4);
            toast(ctx.getString(R.string.toast_challenge_completed));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- Deferred file save ----------------

    private void requestSavePlate(File target, String label) {
        pendingSaveFile = target;
        pendingSaveLabel = label;
        if (rq != null) rq.O = 0;
    }

    private void handlePendingSave() {
        if (pendingSaveFile == null) return;
        if (inGame && rq != null && rq.z != 0) return; // wait until frozen
        if (!inGame || world == null) {
            toast("Start a session first to save substrate");
            pendingSaveFile = null;
            return;
        }
        try (OutputStream fos = new BufferedOutputStream(new FileOutputStream(pendingSaveFile))) {
            PcBridge.saveWorldNow(world, fos);
            toast("Saved: " + pendingSaveFile.getName());
            sound.play((short) 7);
        } catch (Exception e) {
            e.printStackTrace();
            toast("Save failed: " + e.getMessage());
        } finally {
            pendingSaveFile = null; pendingSaveLabel = null;
        }
    }

    // ---------------- UI Drawing ----------------

    private void drawMainMenu() {
        ImGui.setNextWindowPos(0, 0, ImGuiCond.Always);
        ImGui.setNextWindowSize(winW, winH, ImGuiCond.Always);
        int flags = ImGuiWindowFlags.NoTitleBar | ImGuiWindowFlags.NoMove | ImGuiWindowFlags.NoResize
                | ImGuiWindowFlags.NoBringToFrontOnFocus | ImGuiWindowFlags.NoCollapse;
        ImGui.begin("MainMenuRoot", flags);
        if (selectedLevelIdx != -1) {
            drawLevelDetail(selectedLevelIdx);
        } else if (showAllChallengesTab) {
            drawChallengesBrowser();
        } else {
            drawMenuHome();
        }
        ImGui.end();
    }

    private void drawMenuHome() {
        float panelW = Math.min(560f, Math.max(300f, winW * 0.45f));
        ImGui.spacing();
        UI.colored(0.45f, 0.85f, 1.0f, 1.0f, "CELL LAB: EVOLUTION SANDBOX");
        UI.txt(tr("PC-версия — точный перенос симуляции 1:1 на Java", "PC Edition — Java 1:1 port of original simulation"));
        ImGui.separator();
        ImGui.spacing();

        ImGui.beginGroup();
        if (ImGui.button(tr("Песочница — новая пластина", "Sandbox — New Plate"), panelW, 46)) showNewPlate = true;
        ImGui.spacing();
        if (ImGui.button(tr("Испытания и обучение (", "Challenges & Tutorials (") + PcBridge.levels(ctx).size() + ")", panelW, 46)) {
            showAllChallengesTab = true; levelSearch.set("");
        }
        ImGui.spacing();
        if (ImGui.button(tr("Мои сохранённые пластины", "My Saved Plates (.substrate)"), panelW, 42)) { showLoadPlate = true; showSavePlate = false; }
        ImGui.spacing();
        if (ImGui.button(tr("Быстрый старт песочницы (2 мм)", "Quick Start Sandbox (2 mm)"), panelW, 42)) {
            startNewSandbox(2f, 1000, 3500, true, true);
        }
        ImGui.spacing();
        if (ImGui.button(tr("Настройки и язык", "Settings & Language"), panelW, 40)) showHelpWin = true;
        ImGui.spacing();
        if (ImGui.button(tr("Управление и помощь", "Controls & Help"), panelW, 40)) {
            boolean[] dummy = null;
            showHelpWin = true;
        }
        ImGui.spacing();
        if (ImGui.button(tr("Выход", "Quit"), panelW, 36)) glfwSetWindowShouldClose(window, true);
        ImGui.endGroup();

        // Challenge progress summary on the right
        ImGui.sameLine();
        if (ImGui.beginChild("menu_side", 0, Math.min(560, winH - 80), true)) {
            int won = 0, totalNonTut = 0;
            List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
            for (int i = 0; i < lv.size(); i++) {
                if (lv.get(i).tutIndex == -1) {
                    totalNonTut++;
                    if (PcBridge.isWon(i, ctx)) won++;
                }
            }
            UI.wrap(tr("Пройдено испытаний: ", "Challenges completed: ") + won + " / " + totalNonTut);
            UI.wrap(tr("Следующее испытание: ", "Next challenge: ") + nextChallengeLabel());
            ImGui.separator();
            UI.wrap(tr("Все 70 оригинальных испытаний и обучений, физика, шейдеры и форматы .substrate / .genome без изменений.", "All 70 original challenges and tutorials, exact physics, shaders, .substrate and .genome file formats."));
            ImGui.spacing();
            if (ImGui.button(tr("Продолжить испытание", "Continue challenge"), -1, 42)) {
                int next = firstPlayableLevel();
                startChallenge(next, false);
            }
            ImGui.separatorText(tr("Сохранённые пластины", "Saved plates"));
            List<String> plates = GenomeIO.listSaved(ctx, ".substrate");
            if (plates.isEmpty()) UI.txt(tr("Пока нет сохранённых пластин.", "No saved plates yet."));
            for (String p : plates) {
                if (ImGui.selectable(p + "##m" + p, false, 0)) openSavedPlateFromMenu(p);
                if (ImGui.isItemHovered()) UI.txt(tr("Нажмите, чтобы открыть", "Click to open"));
            }
        }
        ImGui.endChild();
    }

    private String nextChallengeLabel() {
        int iC = PcBridge.nextMilestoneUnwon(ctx);
        if (iC == -1) return tr("Все испытания пройдены!", "All challenges completed!");
        List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
        return "Challenge " + PcBridge.challengeNumber(iC, ctx) + ": " + lv.get(iC).title;
    }

    private int firstPlayableLevel() {
        List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
        for (int i = 0; i < lv.size(); i++) {
            if (lv.get(i).tutIndex == -1 && !PcBridge.isWon(i, ctx)) {
                int iC = PcBridge.nextMilestoneUnwon(ctx);
                if (iC == -1 || i <= iC) return i;
            }
        }
        for (int i = 0; i < lv.size(); i++) if (lv.get(i).tutIndex == -1) return i;
        return 0;
    }

    private void drawChallengesBrowser() {
        if (ImGui.button(tr("< Назад##backlv", "< Back##backlv"))) showAllChallengesTab = false;
        ImGui.sameLine();
        UI.colored(0.45f, 0.85f, 1.0f, 1f, tr("Испытания и обучение", "Challenges & Tutorials"));
        ImGui.sameLine();
        ImGui.setNextItemWidth(260);
        ImGui.inputText("##lvsearch", levelSearch);
        ImGui.sameLine();
        if (ImGui.checkbox(tr("Только доступные", "Only unlocked"), onlyUnlockedLevels)) onlyUnlockedLevels = !onlyUnlockedLevels;
        UI.txt(nextChallengeLabel());
        ImGui.separator();

        List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
        int iC = PcBridge.nextMilestoneUnwon(ctx);
        String search = levelSearch.get().toLowerCase(Locale.ROOT);
        if (ImGui.beginChild("lvlist", 0, -1, true)) {
            for (int i = 0; i < lv.size(); i++) {
                PcBridge.LevelInfo li = lv.get(i);
                boolean unlocked = iC == -1 || i <= iC;
                if (onlyUnlockedLevels && !unlocked) continue;
                boolean tut = li.tutIndex != -1;
                String label;
                if (tut) label = tr("Обучение ", "Tutorial ") + (li.tutIndex + 1) + ": " + li.title;
                else label = tr("Испытание ", "Challenge ") + PcBridge.challengeNumber(i, ctx) + ": " + li.title;
                if (!unlocked) label = tr("[ЗАКР] ", "[LOCKED] ") + label;
                if (PcBridge.isWon(i, ctx)) label += tr("  [ПРОЙДЕНО]", "  [DONE]");
                if (!search.isEmpty() && !label.toLowerCase(Locale.ROOT).contains(search)) continue;
                if (ImGui.selectable(label + "##lvl" + i, false, 0)) {
                    if (unlocked || true) selectedLevelIdx = i; // Allow viewing detail; start button enforces lock
                }
                if (ImGui.isItemHovered()) ImGui.setTooltip(UI.esc(li.obj == null ? "" : li.obj));
            }
        }
        ImGui.endChild();
    }

    private void drawLevelDetail(int idx) {
        List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
        if (idx < 0 || idx >= lv.size()) { selectedLevelIdx = -1; return; }
        PcBridge.LevelInfo li = lv.get(idx);
        int iC = PcBridge.nextMilestoneUnwon(ctx);
        boolean unlocked = iC == -1 || idx <= iC;

        if (ImGui.button(tr("< К списку", "< Back to list"))) selectedLevelIdx = -1;
        ImGui.sameLine();
        boolean tut = li.tutIndex != -1;
        String heading = tut ? "Tutorial: " + li.title : "Challenge " + PcBridge.challengeNumber(idx, ctx) + ": " + li.title;
        UI.colored(0.45f, 0.85f, 1f, 1f, heading);
        ImGui.separator();

        UI.txt(tr("Статус: ", "Status: ") + (PcBridge.isWon(idx, ctx) ? ctx.getString(R.string.objective_challenge_completed) : ctx.getString(R.string.challenges_challenge_not_completed)));
        
        UI.txt(ctx.getString(R.string.difficulty_level_0 + Math.max(0, Math.min(3, li.difficulty))));
        long bt = PcBridge.bestTime(ctx, idx);
        if (bt > 0) UI.txt("Best time: " + formatMillis(bt));

        ImGui.separatorText(tr("Задание", "Objective"));
        UI.wrap(li.obj == null ? "" : li.obj);

        if (li.unlocks != null && li.unlocks.length > 0) {
            ImGui.separatorText(tr("Открывает гены", "Unlocks"));
            StringBuilder sb = new StringBuilder();
            for (String u : li.unlocks) {
                try {
                    h ht = h.valueOf(u.toUpperCase(Locale.ROOT));
                    sb.append(ht.a(ctx)).append(", ");
                } catch (Exception e) { sb.append(u).append(", "); }
            }
            if (sb.length() >= 2) sb.setLength(sb.length() - 2);
            UI.wrap(sb.toString());
        }

        ImGui.spacing();
        if (!unlocked) {
            UI.colored(1f, 0.6f, 0.3f, 1f, "Locked: " + ctx.getString(R.string.chalenges_finish_first_1)
                    + " " + PcBridge.challengeNumber(iC, ctx) + " " + ctx.getString(R.string.challenges_finish_first_2));
        } else {
            if (ImGui.button(tr("Начать испытание", "Start challenge"), 260, 46)) startChallenge(idx, false);
            ImGui.sameLine();
            if (ImGui.button(tr("Изучить субстрат (песочница)", "Study substrate (sandbox)"), 300, 46)) startChallenge(idx, true);
        }
        ImGui.spacing();

        if (li.hintD != null && !li.hintD.trim().isEmpty()) {
            ImGui.separatorText(tr("Подсказка", "Hint"));
            UI.wrap(li.hintD);
        }
        if (li.hintE != null && !li.hintE.trim().isEmpty()) {
            if (ImGui.treeNode(tr("Полное решение (спойлер)", "Spoiler / solution hint") + "##sp" + idx)) {
                UI.wrap(li.hintE);
                ImGui.treePop();
            }
        }
    }

    private String formatMillis(long ms) {
        long s = ms / 1000, mm = s / 60;
        return String.format("%d:%02d", mm, s % 60);
    }

    private void openSavedPlateFromMenu(String name) {
        try {
            File f = new File(ctx.getFilesDir(), name + ".substrate");
            loadPlateBytes(Files.readAllBytes(f.toPath()), -1, name);
        } catch (Exception e) {
            toast("Load failed: " + e.getMessage());
        }
    }

    private void drawGameUi() {
        float topH = 50f;
        ImGui.setNextWindowPos(0, 0, ImGuiCond.Always);
        ImGui.setNextWindowSize(winW, topH, ImGuiCond.Always);
        int tFlags = ImGuiWindowFlags.NoTitleBar | ImGuiWindowFlags.NoMove | ImGuiWindowFlags.NoResize | ImGuiWindowFlags.NoBringToFrontOnFocus;
        ImGui.pushStyleVar(imgui.flag.ImGuiStyleVar.WindowPadding, 6f, 5f);
        ImGui.begin("TopBar", tFlags);

        boolean compact = winW < 1080f;
        if (ImGui.button(tr("Меню##top", "Menu##top"), compact ? 54 : 64, 34)) { returnToMenu(); ImGui.popStyleVar(); ImGui.end(); return; }
        ImGui.sameLine();
        if (ImGui.button(tr("Цель##top", "Goals##top"), compact ? 48 : 62, 34)) showObjectiveWin = !showObjectiveWin;
        ImGui.sameLine();
        if (ImGui.button(compact ? tr("Геном", "Genome") : tr("Геном (G)", "Genome (G)"), compact ? 62 : 96, 34)) showGenomeWin = !showGenomeWin;
        ImGui.sameLine();
        if (ImGui.button(compact ? tr("Среда", "Substrate") : tr("Среда (U)", "Substrate (U)"), compact ? 62 : 110, 34)) showSubstrateWin = !showSubstrateWin;
        ImGui.sameLine();
        if (ImGui.button(tr("Сохр.", "Save"), compact ? 48 : 54, 34)) { showSavePlate = !showSavePlate; showLoadPlate = false; }
        ImGui.sameLine();
        if (ImGui.button(tr("Откр.", "Load"), compact ? 48 : 54, 34)) { showLoadPlate = !showLoadPlate; showSavePlate = false; }

        boolean[] tools = toolsAllowed();
        String[] toolIcons = {"tool_cell", "tool_move", "tool_add", "tool_remove", "tool_info"};
        String[] toolLabels = {tr("1: Разместить клетки", "1: Place cells"), tr("2: Двигать / панорама", "2: Move / Pan"), tr("3: Добавить корм / покормить", "3: Add food / feed"), tr("4: Удалить клетки", "4: Remove cells"), tr("5: Изучить клетку", "5: Inspect cells")};
        ImGui.sameLine();
        UI.txt("|");
        for (int t = 0; t < 5; t++) {
            if (!tools[t]) continue;
            ImGui.sameLine();
            if (iconToolButton(toolIcons[t], "tool_btn_" + t, t == rq.A)) setTool(t);
            if (ImGui.isItemHovered()) ImGui.setTooltip(UI.esc(toolLabels[t] + " (" + tr("клавиша ", "key ") + new String[]{"Q", "W", "E", "R", "T"}[t] + ")"));
        }

        String[] modeIcons = {"temp_low", "temp_medium", "temp_high", "temp_slow"};
        String[] modeLabels = ctx.getResources().getStringArray(R.array.modes);
        if (modeLabels == null || modeLabels.length < 4) modeLabels = new String[]{"Freeze", "Observe", "Incubate", "Slow"};
        ImGui.sameLine();
        float rightGroupX = winW - (compact ? 174f : 196f);
        if (rightGroupX > ImGui.getCursorPosX() + 10f) ImGui.setCursorPosX(rightGroupX);
        for (int m = 0; m < 4; m++) {
            if (m > 0) ImGui.sameLine();
            if (iconModeButton(modeIcons[m], "mode_btn_" + m, rq.z == m, m)) { rq.O = m; sound.click(); }
            if (ImGui.isItemHovered()) ImGui.setTooltip(UI.esc(modeLabels[m] + " (" + tr("клавиша ", "key ") + (m + 1) + ")"));
        }

        ImGui.popStyleVar();
        ImGui.end();

        // Secondary info strip
        ImGui.setNextWindowPos(0, topH, ImGuiCond.Always);
        ImGui.setNextWindowSize(winW, 32, ImGuiCond.Always);
        ImGui.pushStyleColor(ImGuiCol.WindowBg, 0.05f, 0.08f, 0.14f, 0.78f);
        ImGui.begin("StatusStrip", tFlags);
        ImGui.popStyleColor();
        String objShort = "";
        if (levelIdx >= 0 && !studyMode) {
            PcBridge.LevelInfo li = PcBridge.levels(ctx).get(levelIdx);
            objShort = tr("  | Клетки игрока: ", "  | User cells: ") + countUserCells() + "/" + li.r + tr("  удалений макс: ", "  max removed: ") + countUserRemovedHint();
        }
        String modeStr = modeLabels[Math.max(0, Math.min(3, rq.z))];
        UI.txt(String.format(Locale.US, tr("%s | %s | Возраст: %.2f ч | Клеток: %d | Корма: %d%s", "%s | %s | Age: %.2f h | Cells: %d | Food: %d%s"),
                sessionTitle, modeStr, PcBridge.time(world), PcBridge.cellCount(world), PcBridge.foodCount(world), objShort));
        ImGui.end();

        // Left quick-action bar
        ImGui.setNextWindowPos(10, topH + 40, ImGuiCond.Always);
        ImGui.begin("QuickBar", ImGuiWindowFlags.AlwaysAutoResize | ImGuiWindowFlags.NoTitleBar);
        String[] modeBtns = ctx.getResources().getStringArray(R.array.modes);
        if (ImGui.smallButton(rq.z == 0 ? tr("Пуск (Пробел)", "Play (Space)") : tr("Стоп (Пробел)", "Freeze (Space)"))) { rq.O = (rq.z == 0) ? 1 : 0; sound.click(); }
        if (ImGui.isItemHovered()) ImGui.setTooltip(UI.esc("Shortcut: Space"));
        ImGui.sameLine();
        if (ImGui.smallButton(tr("Центр (F)", "Center (F)"))) { PcBridge.center(rq, 0f, 0f); PcBridge.clampView(rq); }
        if (ImGui.smallButton("Zoom +")) { rq.a(1.25f, winW * 0.5f, winH * 0.5f); }
        ImGui.sameLine();
        if (ImGui.smallButton("Zoom -")) { rq.a(1f / 1.25f, winW * 0.5f, winH * 0.5f); }
        UI.wrap(tr("Инструмент: ", "Tool: ") + toolLabels[Math.max(0, Math.min(4, rq.A))]);
        if (rq.z == 3) {
            float[] sv = {PcBridge.slowFactor(rq)};
            ImGui.setNextItemWidth(150);
            if (ImGui.sliderFloat("Slow", sv, 0.01f, 1.0f, "%.2f")) PcBridge.slowFactor(rq, sv[0]);
        }
        if (showInfoWin && rq.A == 4) {
            if (ImGui.smallButton(tr("Скрыть инфо", "Hide info"))) showInfoWin = false;
        } else if (rq.A != 4) {
            if (ImGui.smallButton(tr("Лупа клетки", "Inspect cell"))) { setTool(4); showInfoWin = true; }
        }
        ImGui.end();

        if (showInfoWin) drawCellInfoWindow();
    }

    private String countUserRemovedHint() {
        PcBridge.LevelInfo li = PcBridge.levels(ctx).get(levelIdx);
        if (li.A < 0) return "∞";
        return String.valueOf(li.A);
    }

    private int countUserCells() {
        if (world == null) return 0;
        Cell[] arr = PcBridge.cells(world);
        int cnt = 0, z = PcBridge.cellCount(world);
        for (int i = 0; i < z && i < arr.length; i++) if (arr[i] != null && arr[i].E == 1) cnt++;
        return cnt;
    }

    private boolean iconToolButton(String iconName, String id, boolean active) {
        long tex = icons.tex(iconName);
        if (active) ImGui.pushStyleColor(ImGuiCol.Button, 0.18f, 0.55f, 0.85f, 1f);
        boolean clicked;
        if (tex != 0) clicked = ImGui.imageButton(id, tex, 26f, 26f);
        else clicked = ImGui.button(id, 38, 34);
        if (active) ImGui.popStyleColor();
        return clicked;
    }

    private boolean iconModeButton(String iconName, String id, boolean active, int modeIdx) {
        long tex = icons.tex(iconName);
        if (active) ImGui.pushStyleColor(ImGuiCol.Button, 0.85f, 0.5f, 0.15f, 1f);
        boolean clicked;
        if (tex != 0) clicked = ImGui.imageButton(id, tex, 26f, 26f);
        else clicked = ImGui.button("M" + (modeIdx + 1) + id, 38, 34);
        if (active) ImGui.popStyleColor();
        return clicked;
    }

    private int inspectedCellIndex = -1;

    private void drawCellInfoWindow() {
        float cw = Math.min(326f, winW - 16f), ch = Math.min(480f, winH - 108f);
        ImGui.setNextWindowPos(Math.max(8f, winW - cw - 10f), 88f, ImGuiCond.Always);
        ImGui.setNextWindowSize(cw, ch, ImGuiCond.Always);
        ImBoolean open = new ImBoolean(showInfoWin);
        if (ImGui.begin(tr("Инфо о клетке", "Cell info") + "###CellInfoWin", open, ImGuiWindowFlags.NoCollapse)) {
            Gene[] selected = rq != null ? rq.c() : null;
            int idx = findFocusCell();
            if (idx != -1) {
                for (String line : CellInfoText.lines(ctx, world, idx, levelIdx)) {
                    if (line.equals("—")) ImGui.separator();
                    else UI.wrap(line);
                }
            } else {
                UI.wrap(ctx.getString(R.string.cell_info_select));
                UI.wrap(tr("Выберите инструмент лупы (клавиша T) и кликните по клетке на чашке.", "Tap a cell with the Inspect tool (T), then press buttons below."));
            }
            ImGui.separator();
            if (ImGui.button(tr("Найти клетку у центра", "Follow / find cell"), -1, 32)) {
                int fi = nearestCellToCenter();
                if (fi != -1 && world != null) {
                    PcBridge.tap(rq, PcBridge.cells(world)[fi].b, PcBridge.cells(world)[fi].c);
                }
            }
            if (ImGui.button(tr("Геном из этой клетки", "Load genome from cell"), -1, 32)) {
                Gene[] g = selected;
                if (g == null && world != null && PcBridge.cellCount(world) > 0) {
                    int fi = findFocusCell();
                    if (fi < 0) fi = nearestCellForCopy();
                    g = PcBridge.copyGenomeFromCell(PcBridge.cells(world)[fi]);
                }
                if (g != null) {
                    for (int i = 0; i < 40; i++) if (g[i] == null) g[i] = new Gene(genome[i]);
                    genome = g;
                    editor.setGenes(genome);
                    toast(tr("Геном загружен в редактор", "Loaded genome into editor"));
                    sound.click();
                } else toast(tr("Сначала выберите клетку (T)", "Select a cell first (tool T)"));
            }
            if (ImGui.button(tr("Открыть в редакторе генома", "Open in Genome editor"), -1, 32)) {
                showGenomeWin = true;
            }
        }
        showInfoWin = open.get();
        ImGui.end();
    }

    private int findFocusCell() {
        if (world == null) return -1;
        Cell[] arr = PcBridge.cells(world);
        int z = PcBridge.cellCount(world);
        for (int i = 0; i < z && i < arr.length; i++) if (arr[i] != null && arr[i].F != 0) return i;
        if (inspectedCellIndex >= 0 && inspectedCellIndex < z && inspectedCellIndex < arr.length && arr[inspectedCellIndex] != null) return inspectedCellIndex;
        return -1;
    }

    private int nearestCellToCenter() {
        if (world == null || PcBridge.cellCount(world) == 0) return -1;
        Cell[] arr = PcBridge.cells(world);
        double best = Double.MAX_VALUE; int bi = 0;
        for (int i = 0; i < PcBridge.cellCount(world); i++) {
            Cell c = arr[i]; if (c == null) continue;
            double d2 = c.b * c.b + c.c * c.c;
            if (d2 < best) { best = d2; bi = i; }
        }
        return bi;
    }

    private int nearestCellForCopy() {
        int idx = findFocusCell();
        if (idx != -1) return idx;
        return Math.max(0, nearestCellToCenter());
    }

    // ---------------- Floating windows ----------------

    private void drawFloatingDialogs() {
        if (showNewPlate) drawNewPlateWindow();
        if (showSavePlate) drawSavePlateWindow();
        if (showLoadPlate) drawLoadPlateWindow();
        if (showSaveGenome) drawSaveGenomeWindow();
        if (showLoadGenome) drawLoadGenomeWindow();
        if (showHelpWin) drawSettingsHelpWindow();
        if (inGame && showGenomeWin) drawGenomeEditorWindow();
        if (inGame && showSubstrateWin) drawSubstrateWindow();
        if (inGame && showObjectiveWin) drawObjectiveWindow();
        if (winPopup) drawWinPopup();
    }

    private void drawNewPlateWindow() {
        ImGui.setNextWindowPos(winW * 0.5f - 240, winH * 0.5f - 220, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showNewPlate);
        if (ImGui.begin("New Plate", open, ImGuiWindowFlags.AlwaysAutoResize)) {
            UI.txt("Create a blank petri dish");
            float[] dia = {newPlateDiameter};
            ImGui.setNextItemWidth(360);
            if (ImGui.sliderFloat("Petri dish diameter [mm]", dia, 1f, 10f, "%.2f mm")) newPlateDiameter = dia[0];
            int[] mc = {newPlateMaxCells};
            ImGui.setNextItemWidth(360);
            if (ImGui.sliderInt("Max cells", mc, 100, 5000, "%d")) newPlateMaxCells = mc[0];
            int[] mf = {newPlateMaxFood};
            ImGui.setNextItemWidth(360);
            if (ImGui.sliderInt("Max food", mf, 100, 12000, "%d")) newPlateMaxFood = mf[0];
            if (ImGui.checkbox(tr("Свет (для фотоцитов)", "Light (for Photocytes)"), newPlateLight)) newPlateLight = !newPlateLight;
            if (ImGui.checkbox(tr("Старение клеток", "Cell aging"), newPlateAging)) newPlateAging = !newPlateAging;
            ImGui.separator();
            if (ImGui.button("Create & Start", 200, 40)) {
                startNewSandbox(newPlateDiameter, newPlateMaxCells, newPlateMaxFood, newPlateLight, newPlateAging);
                showNewPlate = false;
            }
            ImGui.sameLine();
            if (ImGui.button("Cancel", 120, 40)) showNewPlate = false;
        }
        showNewPlate = open.get();
        ImGui.end();
    }

    private void drawSavePlateWindow() {
        ImGui.setNextWindowPos(winW * 0.5f - 250, winH * 0.5f - 160, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showSavePlate);
        if (ImGui.begin(tr("Сохранить субстрат", "Save substrate"), open, ImGuiWindowFlags.AlwaysAutoResize)) {
            if (!inGame) {
                UI.txt(tr("Сначала запустите сессию.", "Enter a game session first."));
                if (ImGui.button(tr("Закрыть", "Close"))) showSavePlate = false;
            } else {
                UI.txt(tr("Папка сохранения: ", "Saved into: ") + ctx.getFilesDir().getAbsolutePath());
                ImGui.setNextItemWidth(380);
                ImGui.inputText(tr("Имя файла (.substrate)", "File name (.substrate)"), plateSaveName);
                String clean = GenomeIO.cleanName(plateSaveName.get());
                File target = new File(ctx.getFilesDir(), clean + ".substrate");
                if (ImGui.button(tr("Сохранить", "Save"), 180, 38) && !clean.isEmpty()) {
                    requestSavePlate(target, clean);
                    showSavePlate = false;
                }
                ImGui.sameLine();
                if (ImGui.button(tr("Отмена", "Cancel"), 120, 38)) showSavePlate = false;

                ImGui.separatorText(tr("Существующие пластины (клик — перезаписать)", "Existing plates (click to overwrite)"));
                for (String name : GenomeIO.listSaved(ctx, ".substrate")) {
                    if (ImGui.selectable(name + "##sp" + name, false, 0)) {
                        plateSaveName.set(name);
                    }
                }
                ImGui.separatorText(tr("Экспорт по пути", "Export to custom path"));
                ImGui.setNextItemWidth(400);
                ImGui.inputText("##exportpath", customLoadPath);
                ImGui.sameLine();
                if (ImGui.button(tr("Экспорт", "Export"))) {
                    String p = customLoadPath.get().trim();
                    if (!p.isEmpty()) {
                        File out = new File(p.endsWith(".substrate") ? p : p + ".substrate");
                        requestSavePlate(out, out.getName());
                        showSavePlate = false;
                    }
                }
            }
        }
        showSavePlate = open.get();
        ImGui.end();
    }

    private void drawLoadPlateWindow() {
        ImGui.setNextWindowPos(Math.max(20, winW * 0.5f - 330), Math.max(40, winH * 0.5f - 240), ImGuiCond.Appearing);
        ImGui.setNextWindowSize(660, 480, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showLoadPlate);
        if (ImGui.begin(tr("Открыть субстрат", "Load substrate"), open)) {
            UI.txt(tr("Папка: ", "Folder: ") + ctx.getFilesDir().getAbsolutePath());
            ImGui.separatorText(tr("Сохранённые пластины", "Saved plates"));
            List<String> names = GenomeIO.listSaved(ctx, ".substrate");
            if (names.isEmpty()) UI.txt(tr("Сохранённых пластин пока нет.", "No saved plates in folder yet."));
            if (ImGui.beginChild("loadedlist", 0, 220, true)) {
                for (String name : names) {
                    UI.txt(name);
                    ImGui.sameLine(400);
                    if (ImGui.smallButton(tr("Открыть", "Load") + "##ld" + name)) {
                        openSavedPlateInCurrentSession(name);
                        showLoadPlate = false;
                    }
                    ImGui.sameLine();
                    if (ImGui.smallButton(tr("Удал.", "Delete") + "##del" + name)) {
                        ctx.deleteFile(name + ".substrate");
                    }
                }
            }
            ImGui.endChild();

            ImGui.separatorText(tr("Открыть .substrate из любой папки", "Open .substrate file from any folder"));
            ImGui.setNextItemWidth(440);
            ImGui.inputText("##customlp", customLoadPath);
            ImGui.sameLine();
            if (ImGui.button(tr("Открыть файл", "Open"))) {
                try {
                    File f = new File(customLoadPath.get().trim());
                    byte[] data = Files.readAllBytes(f.toPath());
                    loadPlateBytes(data, inGame ? levelIdx : -1, f.getName().replace(".substrate", ""));
                    showLoadPlate = false;
                } catch (Exception e) {
                    toast("Cannot read file: " + e.getMessage());
                }
            }
            ImGui.spacing();
            if (ImGui.button(tr("Закрыть", "Close"), 120, 34)) showLoadPlate = false;
        }
        showLoadPlate = open.get();
        ImGui.end();
    }

    private void openSavedPlateInCurrentSession(String name) {
        try {
            File f = new File(ctx.getFilesDir(), name + ".substrate");
            byte[] data = Files.readAllBytes(f.toPath());
            loadPlateBytes(data, inGame ? levelIdx : -1, name);
        } catch (Exception e) {
            toast("Load failed: " + e.getMessage());
        }
    }

    private void drawSaveGenomeWindow() {
        ImGui.setNextWindowPos(winW * 0.5f - 220, winH * 0.5f - 120, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showSaveGenome);
        if (ImGui.begin("Save genome (.genome)", open, ImGuiWindowFlags.AlwaysAutoResize)) {
            ImGui.inputText("Genome name", genomeSaveName);
            if (ImGui.button("Save", 160, 36)) {
                try {
                    GenomeIO.save(ctx, genomeSaveName.get(), genome);
                    toast("Genome saved: " + GenomeIO.cleanName(genomeSaveName.get()));
                    sound.play((short) 7);
                    showSaveGenome = false;
                } catch (Exception e) { toast("Save failed: " + e.getMessage()); }
            }
            ImGui.sameLine();
            if (ImGui.button("Cancel", 100, 36)) showSaveGenome = false;
            ImGui.separatorText("Overwrite existing");
            for (String gname : GenomeIO.listSaved(ctx, ".genome")) {
                if (ImGui.selectable(gname + "##gso" + gname, false, 0)) genomeSaveName.set(gname);
            }
        }
        showSaveGenome = open.get();
        ImGui.end();
    }

    private void drawLoadGenomeWindow() {
        ImGui.setNextWindowPos(winW * 0.5f - 250, winH * 0.5f - 200, ImGuiCond.Appearing);
        ImGui.setNextWindowSize(500, 400, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showLoadGenome);
        if (ImGui.begin("Load genome (.genome)", open)) {
            List<String> names = GenomeIO.listSaved(ctx, ".genome");
            if (names.isEmpty()) UI.txt(tr("Пока нет сохранённых геномов.", "No saved genomes yet."));
            for (String n : names) {
                if (ImGui.selectable(n + "##gls" + n, false, 0)) {
                    try {
                        Gene[] g = GenomeIO.load(ctx, n, poolAllowed, poolTypes);
                        genome = g;
                        editor.setGenes(genome);
                        toast("Loaded genome: " + n);
                        sound.click();
                        showLoadGenome = false;
                    } catch (Exception e) { toast("Genome load failed: " + e.getMessage()); }
                }
            }
            ImGui.separator();
            if (ImGui.button(tr("Сбросить к геному по умолчанию", "Reset default genome"))) {
                genome = GenomeFactory.defaultGenome(poolTypes.length > 0 ? poolTypes : h.values());
                editor.setGenes(genome);
                showLoadGenome = false;
            }
            ImGui.sameLine();
            if (ImGui.button(tr("Закрыть", "Close"))) showLoadGenome = false;
        }
        showLoadGenome = open.get();
        ImGui.end();
    }

    private void drawGenomeEditorWindow() {
        float w = Math.min(1100f, winW - 30f), h = Math.min(690f, winH - 100f);
        ImGui.setNextWindowPos((winW - w) * 0.5f, 84f, ImGuiCond.Appearing);
        ImGui.setNextWindowSize(w, h, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showGenomeWin);
        if (ImGui.begin(tr("Редактор генома", "Genome Editor"), open, ImGuiWindowFlags.NoCollapse)) {
            if (ImGui.button(tr("Сохранить геном", "Save genome"), 130, 30)) showSaveGenome = true;
            ImGui.sameLine();
            if (ImGui.button(tr("Загрузить геном", "Load genome"), 130, 30)) showLoadGenome = true;
            ImGui.sameLine();
            if (ImGui.button(tr("Взять из клетки под микроскопом", "From selected cell"), 230, 30)) {
                Gene[] g = rq.c();
                if (g == null && world != null && PcBridge.cellCount(world) > 0) g = PcBridge.copyGenomeFromCell(PcBridge.cells(world)[nearestCellForCopy()]);
                if (g != null) {
                    for (int i = 0; i < 40; i++) if (g[i] == null) g[i] = new Gene(genome[i]);
                    genome = g; editor.setGenes(genome);
                    toast("Copied genome from cell to editor");
                } else toast("No cell available to copy genome");
            }
            ImGui.sameLine();
            if (levelIdx >= 0 && !studyMode) {
                boolean ok = PcBridge.genomeWithinLimits(levelIdx, genome, ctx);
                UI.colored(ok ? 0.3f : 1f, ok ? 0.9f : 0.4f, 0.3f, 1f, ok ? tr("Лимиты типов соблюдены", "Cell type limits OK") : tr("Превышены лимиты типов!", "Genome exceeds challenge limits!"));
            }
            ImGui.separator();
            editor.draw(winW, winH, levelIdx, () -> {});
        }
        showGenomeWin = open.get();
        ImGui.end();
    }

    private void drawSubstrateWindow() {
        float w = Math.min(860f, winW - 30f), h = Math.min(640f, winH - 100f);
        ImGui.setNextWindowPos(Math.max(10, winW - w - 20f), 88f, ImGuiCond.Appearing);
        ImGui.setNextWindowSize(w, h, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showSubstrateWin);
        if (ImGui.begin(tr("Настройки среды", "Substrate settings"), open, ImGuiWindowFlags.NoCollapse)) {
            substratePanel.draw(ctx, rq, world, levelIdx, poolAllowed, this::reloadCurrentPlate);
            rebuildPoolTypes(levelIdx);
        }
        showSubstrateWin = open.get();
        ImGui.end();
    }

    private void drawObjectiveWindow() {
        if (levelIdx < 0 || studyMode) {
            ImGui.setNextWindowPos(12, 132, ImGuiCond.FirstUseEver);
            ImGui.begin("Sandbox objective", ImGuiWindowFlags.AlwaysAutoResize);
            UI.txt(tr("Экспериментальная лаборатория (песочница).", "Experimental lab (sandbox)."));
            UI.txt(tr("Нажмите Пробел или кнопку режима (наблюдение/инкубация), чтобы запустить симуляцию.", "Press Space or Observe/Incubate to run simulation."));
            ImGui.end();
            return;
        }
        PcBridge.LevelInfo li = PcBridge.levels(ctx).get(levelIdx);
        ImGui.setNextWindowPos(winW - 355f, 92f, ImGuiCond.FirstUseEver);
        ImGui.setNextWindowSize(345, 360, ImGuiCond.FirstUseEver);
        ImBoolean open = new ImBoolean(showObjectiveWin);
        if (ImGui.begin("Objective", open, ImGuiWindowFlags.NoCollapse)) {
            showObjectiveWin = open.get();
            UI.colored(0.45f, 0.85f, 1f, 1f, "Challenge " + PcBridge.challengeNumber(levelIdx, ctx));
            UI.wrap(li.title);
            ImGui.separator();
            UI.wrap(li.obj == null ? "" : li.obj);
            ImGui.separator();
            UI.txt("Age: " + String.format(Locale.US, "%.1f", PcBridge.time(world)) + " h");
            if (li.C > 0) UI.txt("Max time: " + li.C + " h");
            if (li.B > 0) UI.txt("Win hold time: " + li.B + " h");
            UI.txt("User cells (min/max): " + li.m + " / " + li.r + " (now: " + countUserCells() + ")");
            if (li.A >= 0) UI.txt("Removals limit: " + li.A);
            String[] cellNames = ctx.getResources().getStringArray(R.array.cell_type_names);
            h[] all = h.values();
            StringBuilder lim = new StringBuilder();
            for (int i = 0; i < all.length; i++) {
                int maxForType = PcBridge.maxModesOfType(levelIdx, all[i], ctx);
                if (maxForType > 0) lim.append(cellNames[i]).append(": max ").append(maxForType).append('\n');
            }
            if (lim.length() > 0) { ImGui.separator(); UI.txt(lim.toString()); }
            if (li.hintD != null && !li.hintD.trim().isEmpty()) {
                if (ImGui.collapsingHeader("Hint", 0)) UI.wrap(li.hintD);
            }
            ImGui.spacing();
            UI.txt(PcBridge.isWon(levelIdx, ctx) ? "Previously completed" : "Not completed yet");
            if (ImGui.button("Reload original substrate")) reloadCurrentPlate();
        } else showObjectiveWin = open.get();
        ImGui.end();
    }

    private void drawWinPopup() {
        ImGui.setNextWindowPos(winW * 0.5f - 200, winH * 0.5f - 110, ImGuiCond.Always);
        ImGui.setNextWindowSize(400, 210, ImGuiCond.Always);
        if (ImGui.begin("Challenge completed!", ImGuiWindowFlags.NoCollapse | ImGuiWindowFlags.NoResize)) {
            UI.colored(0.35f, 1f, 0.45f, 1f, ctx.getString(R.string.toast_challenge_completed));
            UI.wrap(ctx.getString(R.string.objective_challenge_completed));
            ImGui.spacing();
            ImGui.spacing();
            List<PcBridge.LevelInfo> lv = PcBridge.levels(ctx);
            int nextIdx = levelIdx + 1;
            if (nextIdx < lv.size()) {
                if (ImGui.button("Next challenge", 180, 40)) {
                    winPopup = false;
                    startChallenge(nextIdx, false);
                }
                ImGui.sameLine();
            }
            if (ImGui.button("Keep experimenting", 180, 40)) { winPopup = false; studyMode = true; levelIdx = -1; if (rq != null) rq.B = -1; }
            if (ImGui.button("Back to menu", 180, 36)) returnToMenu();
        }
        ImGui.end();
    }

    private void drawSettingsHelpWindow() {
        ImGui.setNextWindowPos(Math.max(20, winW * 0.5f - 310), Math.max(30, winH * 0.5f - 260), ImGuiCond.Appearing);
        ImGui.setNextWindowSize(620, 540, ImGuiCond.Appearing);
        ImBoolean open = new ImBoolean(showHelpWin);
        if (ImGui.begin(tr("Настройки и помощь", "Settings & Help"), open)) {
            ImGui.separatorText(tr("Язык игровых текстов", "Language of game texts"));
            String[] langs = {"en", "es", "ko", "pl", "ru"};
            String[] langNames = {"English", "Español", "Korean", "Polski", "Русский"};
            for (int i = 0; i < langs.length; i++) {
                if (i > 0) ImGui.sameLine();
                boolean sel = language.equals(langs[i]);
                if (ImGui.radioButton(langNames[i], sel)) {
                    language = langs[i];
                    ctx.getResources().setLocale(language);
                    android.preference.PreferenceManager.getDefaultSharedPreferences(ctx).edit().putString("ui_language", language).apply();
                    toast("Language changed to " + langNames[i]);
                }
            }

            ImGui.separatorText(tr("Звук", "Audio"));
            if (ImGui.checkbox(tr("Звуковые эффекты", "Sound effects"), soundEnabled)) { boolean sOn = !soundEnabled; soundEnabled = sOn; sound.setSoundEnabled(sOn); android.preference.PreferenceManager.getDefaultSharedPreferences(ctx).edit().putBoolean("sound_enabled", sOn).apply(); }
            ImGui.sameLine();
            if (ImGui.checkbox(tr("Музыка", "Music"), musicEnabled)) {
                boolean mOn = !musicEnabled;
                musicEnabled = mOn; sound.setMusicEnabled(mOn); android.preference.PreferenceManager.getDefaultSharedPreferences(ctx).edit().putBoolean("music_enabled", mOn).apply();
                sound.playMusic(inGame ? (levelIdx >= 0 ? "challenge_song" : "experiment_song") : "menu");
            }

            ImGui.separatorText(tr("Управление", "Controls"));
            UI.bullet(tr("ЛКМ (инструмент клетки): разместить организм или выбрать клетку", "Left click: place genome organism or select cell"));
            UI.bullet(tr("Инструмент руки (W): перетаскивать клетки или панорамировать чашку", "Move tool: drag cells or pan dish"));
            UI.bullet(tr("Инструмент корма (E): клик — добавить корм; по клетке — покормить", "Add food tool: click to add food; on cell to feed"));
            UI.bullet(tr("Инструмент удаления (R): клик по клетке удаляет её", "Remove tool: click cells to remove"));
            UI.bullet(tr("Инструмент лупы (T): клик по клетке показывает её параметры", "Inspect tool: click a cell to inspect"));
            UI.bullet(tr("ПКМ / средняя кнопка: панорама; колесо мыши: масштаб", "Right / Middle drag: pan; Wheel: zoom"));
            UI.bullet(tr("Пробел: стоп/пуск; 1-4: заморозка / наблюдение / инкубация / медленно", "Space: freeze/observe; 1-4: modes"));
            UI.bullet(tr("Q W E R T — инструменты; G — геном; U — среда; O — цель; F — в центр", "Q W E R T: tools; G: genome; U: substrate; O: objective; F: center"));
            UI.bullet(tr("Стрелки: панорамирование камеры", "Arrow keys: pan camera"));
            ImGui.spacing();
            UI.txt(tr("Папка сохранений: ", "Saved data folder: ") + ctx.getFilesDir().getAbsolutePath());
            if (ImGui.button(tr("Закрыть", "Close"), 120, 34)) showHelpWin = false;
        }
        showHelpWin = open.get();
        ImGui.end();
    }

    private void toast(String msg) {
        synchronized (toasts) {
            toasts.add(new String[]{msg, String.valueOf(System.currentTimeMillis() + 4200)});
            if (toasts.size() > 6) toasts.remove(0);
        }
    }

    private void drawToastOverlay() {
        long now = System.currentTimeMillis();
        synchronized (toasts) { toasts.removeIf(entry -> Long.parseLong(entry[1]) < now); }
        if (toasts.isEmpty()) return;
        ImGui.setNextWindowPos(winW * 0.5f - 280, winH - 70, ImGuiCond.Always);
        ImGui.setNextWindowSize(560, 56, ImGuiCond.Always);
        ImGui.pushStyleColor(ImGuiCol.WindowBg, 0.1f, 0.2f, 0.32f, 0.92f);
        ImGui.begin("ToastOverlay", ImGuiWindowFlags.NoTitleBar | ImGuiWindowFlags.NoResize | ImGuiWindowFlags.NoMove
                | ImGuiWindowFlags.NoInputs | ImGuiWindowFlags.NoSavedSettings);
        ImGui.popStyleColor();
        synchronized (toasts) {
            toasts.removeIf(entry -> Long.parseLong(entry[1]) < now);
            if (!toasts.isEmpty()) UI.wrap(toasts.get(toasts.size() - 1)[0]);
        }
        ImGui.end();
    }


    private String tr(String ru, String en) { return "ru".equals(language) ? ru : en; }

    private short[] shotPix; private byte[] shotBytes;
    private void saveScreenshot(File out) {
        try {
            java.nio.IntBuffer swb = org.lwjgl.BufferUtils.createIntBuffer(1), shb = org.lwjgl.BufferUtils.createIntBuffer(1);
            org.lwjgl.glfw.GLFW.glfwGetFramebufferSize(window, swb, shb);
            int w = swb.get(0), h = shb.get(0);
            if (w <= 0 || h <= 0) return;
            java.nio.ByteBuffer bb = org.lwjgl.BufferUtils.createByteBuffer(w * h * 4);
            org.lwjgl.opengl.GL11.glReadPixels(0, 0, w, h, org.lwjgl.opengl.GL11.GL_RGBA, org.lwjgl.opengl.GL11.GL_UNSIGNED_BYTE, bb);
            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < h; y++) {
                int row = h - 1 - y;
                for (int x = 0; x < w; x++) {
                    int i = (row * w + x) * 4;
                    int r = bb.get(i) & 255, g = bb.get(i + 1) & 255, b = bb.get(i + 2) & 255, a = bb.get(i + 3) & 255;
                    img.setRGB(x, y, (a << 24) | (r << 16) | (g << 8) | b);
                }
            }
            javax.imageio.ImageIO.write(img, "PNG", out);
            System.out.println("SCREENSHOT SAVED: " + out.getAbsolutePath());
        } catch (Throwable t) { t.printStackTrace(); }
    }

    private boolean visualTest = false;
    private int vtFrame = 0;
    private File vtDir = new File("/tmp/opencode/vt-shots");

    private void runVisualTestStep() {
        vtFrame++;
        try {
            switch (vtFrame) {
                case 20 -> saveScreenshot(new File(vtDir, "01_menu.png"));
                case 25 -> { showAllChallengesTab = true; }
                case 45 -> saveScreenshot(new File(vtDir, "02_challenges.png"));
                case 50 -> { selectedLevelIdx = 2; }
                case 70 -> saveScreenshot(new File(vtDir, "03_level_detail.png"));
                case 75 -> { selectedLevelIdx = -1; showAllChallengesTab = false; startChallenge(8, true); }
                case 90 -> {
                    if (world != null && PcBridge.cellCount(world) > 0) {
                        setTool(4);
                        Cell[] cs = PcBridge.cells(world);
                        int pick = -1;
                        for (int i = 0; i < PcBridge.cellCount(world); i++) if (cs[i] != null) { pick = i; break; }
                        if (pick >= 0) {
                            inspectedCellIndex = pick;
                            PcBridge.tap(rq, cs[pick].b, cs[pick].c);
                            PcBridge.center(rq, (float) cs[pick].b, (float) cs[pick].c);
                            rq.a(7.0f, winW * 0.5f, winH * 0.5f);
                            showInfoWin = true;
                        }
                    }
                    rq.O = 1;
                }
                case 115 -> {
                    if (world != null && PcBridge.cellCount(world) > 0) {
                        Cell[] cs = PcBridge.cells(world);
                        for (int i = 0; i < PcBridge.cellCount(world); i++) {
                            if (cs[i] != null && cs[i].F != 0) { PcBridge.center(rq, (float) cs[i].b, (float) cs[i].c); break; }
                        }
                    }
                }
                case 140 -> saveScreenshot(new File(vtDir, "04_microscope_observe.png"));
                case 145 -> { showGenomeWin = true; editor.previewHours = 20.0; }
                case 200 -> saveScreenshot(new File(vtDir, "05_genome_editor.png"));
                case 205 -> { showGenomeWin = false; showSubstrateWin = true; }
                case 225 -> saveScreenshot(new File(vtDir, "06_substrate.png"));
                case 230 -> { showSubstrateWin = false; setTool(1); glfwSetWindowSize(window, 860, 620); }
                case 255 -> {
                    saveScreenshot(new File(vtDir, "07_narrow.png"));
                    keyPressed[GLFW_KEY_G] = true;
                }
                case 262 -> {
                    boolean kbOk = showGenomeWin;
                    System.out.println("KEYBOARD_SHORTCUT_G_OK=" + kbOk);
                    System.out.println("VISUAL_TEST_COMPLETE keyboardShortcutG=" + kbOk + " cells=" + (world != null ? PcBridge.cellCount(world) : -1));
                    glfwSetWindowShouldClose(window, true);
                }
            }
        } catch (Throwable t) { t.printStackTrace(); }
    }

    private void cleanup() {
        try { if (rq != null) PcBridge.shutdownRenderer(rq); } catch (Exception ignored) {}
        try {
            if (editor != null) editor.destroyFbo();
            if (imGuiGl3 != null) imGuiGl3.shutdown();
            if (imGuiGlfw != null) imGuiGlfw.shutdown();
            ImGui.destroyContext();
        } catch (Exception e) { e.printStackTrace(); }
        glfwDestroyWindow(window);
        glfwTerminate();
        if (sound != null) sound.stopMusic();
        System.exit(0);
    }
}
