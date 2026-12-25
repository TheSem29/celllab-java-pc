package com.saterskog.b;

import android.content.Context;
import android.opengl.GLES20;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class c {
    public static int a(Context context, int drawableId, boolean clamp) {
        BufferedImage img;
        try (InputStream in = context.getResources().openDrawable(drawableId)) {
            img = ImageIO.read(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load texture drawable " + drawableId, e);
        }
        int w = img.getWidth(), h = img.getHeight();
        int[] argb = img.getRGB(0, 0, w, h, null, 0, w);
        ByteBuffer buf = ByteBuffer.allocateDirect(w * h * 4).order(ByteOrder.nativeOrder());
        for (int i = 0; i < w * h; i++) {
            int p = argb[i];
            buf.put((byte) ((p >> 16) & 255));
            buf.put((byte) ((p >> 8) & 255));
            buf.put((byte) (p & 255));
            buf.put((byte) ((p >> 24) & 255));
        }
        buf.flip();
        int[] ids = new int[1];
        GLES20.glGenTextures(1, ids, 0);
        int id = ids[0];
        GLES20.glBindTexture(3553, id);
        org.lwjgl.opengl.GL11.glPixelStorei(org.lwjgl.opengl.GL11.GL_UNPACK_ALIGNMENT, 1);
        GLES20.glTexParameteri(3553, 10241, 9728); // GL_NEAREST
        GLES20.glTexParameteri(3553, 10240, 9729); // GL_LINEAR
        GLES20.glTexParameteri(3553, 10242, clamp ? 33071 : 10497);
        GLES20.glTexParameteri(3553, 10243, clamp ? 33071 : 10497);
        GLES20.glTexImage2D(3553, 0, 6408, w, h, 0, 6408, 5121, buf);
        return id;
    }

    private static String readText(Context context, int rawId) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(rawId), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line).append('\n');
        br.close();
        return adaptShader(sb.toString());
    }

    private static String adaptShader(String src) {
        StringBuilder out = new StringBuilder("#version 120\n");
        String[] lines = src.split("\n", -1);
        for (String l : lines) {
            String t = l.trim();
            if (t.startsWith("#version")) continue;
            if (t.matches("precision\\s+(lowp|mediump|highp)\\s+\\w+\\s*;")) continue;
            if (t.startsWith("#extension GL_OES_standard_derivatives") || t.startsWith("#extension GL_EXT_shader_framebuffer_fetch")) continue;
            out.append(l).append('\n');
        }
        return out.toString();
    }

    private static int compile(int type, String src, String label) {
        int id = GLES20.glCreateShader(type);
        GLES20.glShaderSource(id, src);
        GLES20.glCompileShader(id);
        int[] ok = new int[1];
        GLES20.glGetShaderiv(id, 35713, ok, 0);
        if (ok[0] == 0) {
            String log = GLES20.glGetShaderInfoLog(id);
            System.err.println("[Shader] Compile failed for " + label + ":\n" + log);
            GLES20.glDeleteShader(id);
            return 0;
        }
        return id;
    }

    public static int a(Context context, int vertId, int fragId) {
        String label = context.getResources().getResourceEntryName(vertId) + "/" + context.getResources().getResourceEntryName(fragId);
        try {
            int vs = compile(35633, readText(context, vertId), label + " vert");
            int fs = compile(35632, readText(context, fragId), label + " frag");
            int prog = GLES20.glCreateProgram();
            GLES20.glAttachShader(prog, vs);
            GLES20.glAttachShader(prog, fs);
            GLES20.glLinkProgram(prog);
            int[] ok = new int[1];
            java.nio.IntBuffer ib = java.nio.ByteBuffer.allocateDirect(16).order(java.nio.ByteOrder.nativeOrder()).asIntBuffer(); ib.put(0); ib.position(0); org.lwjgl.opengl.GL20.glGetProgramiv(prog, 35714, ib); ok[0] = ib.get(0); // GL_LINK_STATUS
            if (ok[0] == 0) {
                System.err.println("[Shader] Link failed for " + label + ": " + org.lwjgl.opengl.GL20.glGetProgramInfoLog(prog, 8192));
            }
            GLES20.glDeleteShader(vs);
            GLES20.glDeleteShader(fs);
            return prog;
        } catch (IOException e) {
            throw new RuntimeException("Shader load error " + label, e);
        }
    }
}
