package pc;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL12.GL_UNPACK_ROW_LENGTH;
import static org.lwjgl.opengl.GL12.GL_UNPACK_SKIP_PIXELS;
import static org.lwjgl.opengl.GL12.GL_UNPACK_SKIP_ROWS;

public class Icons {
    private final File dir;
    private final Map<String, Long> cache = new HashMap<>();

    public Icons(File drawableDir) { this.dir = drawableDir; }

    public long tex(String name) {
        Long v = cache.get(name);
        if (v != null) return v;
        File f = new File(dir, name + ".png");
        long id = 0;
        if (f.exists()) {
            try {
                BufferedImage img = ImageIO.read(f);
                int w = img.getWidth(), h = img.getHeight();
                int[] argb = img.getRGB(0, 0, w, h, null, 0, w);
                ByteBuffer buf = ByteBuffer.allocateDirect(w * h * 4).order(ByteOrder.nativeOrder());
                for (int p : argb) {
                    buf.put((byte) ((p >> 16) & 255));
                    buf.put((byte) ((p >> 8) & 255));
                    buf.put((byte) (p & 255));
                    buf.put((byte) ((p >> 24) & 255));
                }
                buf.flip();
                int[] ids = new int[1];
                glGenTextures(ids);
                id = ids[0];
                glBindTexture(GL_TEXTURE_2D, (int) id);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
                glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
                glPixelStorei(GL_UNPACK_ALIGNMENT, 1);
                glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, w, h, 0, GL_RGBA, GL_UNSIGNED_BYTE, buf);
                glBindTexture(GL_TEXTURE_2D, 0);
            } catch (Exception e) {
                System.err.println("Icon load failed " + name + ": " + e);
            }
        }
        cache.put(name, id);
        return id;
    }
}
