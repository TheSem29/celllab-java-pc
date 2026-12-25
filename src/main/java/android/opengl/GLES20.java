package android.opengl;

import java.nio.*;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;

/** Desktop OpenGL compatibility mapping of Android GLES20 calls (compat profile, client buffers allowed). */
public class GLES20 {
    public static final int GL_ARRAY_BUFFER = 34962;
    public static final int GL_ELEMENT_ARRAY_BUFFER = 34963;

    public static void glActiveTexture(int texture) { org.lwjgl.opengl.GL13.glActiveTexture(texture); }
    public static void glAttachShader(int program, int shader) { GL20.glAttachShader(program, shader); }
    public static void glBindFramebuffer(int target, int framebuffer) { GL30.glBindFramebuffer(target, framebuffer); }
    public static void glBindRenderbuffer(int target, int renderbuffer) { GL30.glBindRenderbuffer(target, renderbuffer); }
    public static void glBindTexture(int target, int texture) { GL11.glBindTexture(target, texture); }
    public static void glBlendFunc(int sfactor, int dfactor) { GL11.glBlendFunc(sfactor, dfactor); }
    public static void glClear(int mask) { GL11.glClear(mask); }
    public static void glClearColor(float r, float g, float b, float a) { GL11.glClearColor(r, g, b, a); }
    public static void glCompileShader(int shader) { GL20.glCompileShader(shader); }
    public static int glCreateProgram() { return GL20.glCreateProgram(); }
    public static int glCreateShader(int type) { return GL20.glCreateShader(type); }
    public static void glDeleteShader(int shader) { GL20.glDeleteShader(shader); }
    public static void glDepthFunc(int func) { GL11.glDepthFunc(func); }
    public static void glDepthMask(boolean flag) { GL11.glDepthMask(flag); }
    public static void glDisable(int cap) { GL11.glDisable(cap); }
    public static void glDisableVertexAttribArray(int index) { GL20.glDisableVertexAttribArray(index); }

    public static void glDrawArrays(int mode, int first, int count) { GL11.glDrawArrays(mode, first, count); }

    public static void glDrawElements(int mode, int count, int type, Buffer indices) {
        if (indices instanceof ShortBuffer) {
            ShortBuffer sb = ((ShortBuffer) indices).duplicate();
            sb.position(indices.position());
            sb.limit(Math.min(sb.capacity(), indices.position() + count));
            ShortBuffer sl = sb.slice();
            GL11.glDrawElements(mode, sl);
        } else if (indices instanceof ByteBuffer) {
            ByteBuffer bb = ((ByteBuffer) indices).duplicate();
            int pos = indices.position();
            bb.position(pos);
            bb.limit(Math.min(bb.capacity(), pos + (type == 5121 ? count : count * 2)));
            GL11.glDrawElements(mode, bb.slice());
        } else {
            throw new IllegalArgumentException("Unsupported index buffer: " + indices);
        }
    }

    public static void glEnable(int cap) { GL11.glEnable(cap); }
    public static void glEnableVertexAttribArray(int index) { GL20.glEnableVertexAttribArray(index); }
    public static void glFramebufferRenderbuffer(int target, int attachment, int rbTarget, int rb) { GL30.glFramebufferRenderbuffer(target, attachment, rbTarget, rb); }
    public static void glFramebufferTexture2D(int target, int attachment, int texTarget, int tex, int level) { GL30.glFramebufferTexture2D(target, attachment, texTarget, tex, level); }

    public static void glGenFramebuffers(int n, int[] out, int offset) { for (int i = 0; i < n; i++) out[offset + i] = GL30.glGenFramebuffers(); }
    public static void glGenRenderbuffers(int n, int[] out, int offset) { for (int i = 0; i < n; i++) out[offset + i] = GL30.glGenRenderbuffers(); }
    public static void glGenTextures(int n, int[] out, int offset) { for (int i = 0; i < n; i++) out[offset + i] = GL11.glGenTextures(); }

    public static int glGetAttribLocation(int program, String name) { return GL20.glGetAttribLocation(program, name); }
    public static int glGetUniformLocation(int program, String name) { return GL20.glGetUniformLocation(program, name); }
    public static int glGetError() { return GL11.glGetError(); }
    public static String glGetShaderInfoLog(int shader) { return GL20.glGetShaderInfoLog(shader, 16384); }
    public static void glGetShaderiv(int shader, int pname, int[] params, int offset) {
        IntBuffer ib = BufferUtils.createIntBuffer(1);
        GL20.glGetShaderiv(shader, pname, ib);
        params[offset] = ib.get(0);
    }
    public static void glLinkProgram(int program) { GL20.glLinkProgram(program); }
    public static void glRenderbufferStorage(int target, int internalformat, int width, int height) { GL30.glRenderbufferStorage(target, internalformat, width, height); }
    public static void glShaderSource(int shader, String string) { GL20.glShaderSource(shader, string); }

    public static void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, Buffer pixels) {
        GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ByteBuffer) pixels);
    }
    public static void glTexParameteri(int target, int pname, int param) { GL11.glTexParameteri(target, pname, param); }

    public static void glUniform1f(int location, float x) { GL20.glUniform1f(location, x); }
    public static void glUniform1i(int location, int x) { GL20.glUniform1i(location, x); }
    public static void glUniform2f(int location, float x, float y) { GL20.glUniform2f(location, x, y); }
    public static void glUniform4f(int location, float x, float y, float z, float w) { GL20.glUniform4f(location, x, y, z, w); }
    public static void glUniformMatrix4fv(int location, int count, boolean transpose, float[] value, int offset) {
        FloatBuffer fb = BufferUtils.createFloatBuffer(value.length);
        fb.put(value, offset, value.length).flip();
        org.lwjgl.opengl.GL20.glUniformMatrix4fv(location, false, fb);
    }

    public static void glUseProgram(int program) { GL20.glUseProgram(program); }
    public static void glVertexAttribPointer(int index, int size, int type, boolean normalized, int stride, Buffer pointer) {
        if (pointer instanceof FloatBuffer) GL20.glVertexAttribPointer(index, size, type, normalized, stride, (FloatBuffer) pointer);
        else if (pointer instanceof ShortBuffer) GL20.glVertexAttribPointer(index, size, type, normalized, stride, (ShortBuffer) pointer);
        else if (pointer instanceof ByteBuffer) GL20.glVertexAttribPointer(index, size, type, normalized, stride, (ByteBuffer) pointer);
        else throw new IllegalArgumentException("Unsupported vertex buffer: " + pointer);
    }
    public static void glViewport(int x, int y, int width, int height) { GL11.glViewport(x, y, width, height); }
}
