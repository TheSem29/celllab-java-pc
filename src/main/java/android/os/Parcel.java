package android.os;
import java.util.ArrayList;
import java.util.List;

public class Parcel {
    private final List<Object> data = new ArrayList<>();
    private int pos = 0;

    public static Parcel obtain() { return new Parcel(); }
    public void recycle() { data.clear(); pos = 0; }
    public void setDataPosition(int p) { pos = p; }
    private <T> T next() { return (T) data.get(pos++); }

    public void writeInt(int v) { data.add(v); }
    public int readInt() { return (int) (Integer) next(); }
    public void writeLong(long v) { data.add(v); }
    public long readLong() { return (Long) next(); }
    public void writeFloat(float v) { data.add(v); }
    public float readFloat() { return (Float) next(); }
    public void writeDouble(double v) { data.add(v); }
    public double readDouble() { return (Double) next(); }
    public void writeByte(byte v) { data.add(v); }
    public byte readByte() { return (Byte) next(); }
    public void writeString(String v) { data.add(v); }
    public String readString() { return (String) next(); }
    public void writeFloatArray(float[] v) { data.add(v.clone()); }
    public void readFloatArray(float[] out) {
        Object o = next();
        if (o instanceof float[]) System.arraycopy(o, 0, out, 0, Math.min(out.length, ((float[]) o).length));
        else if (o instanceof List) {
            List<?> l = (List<?>) o;
            for (int i = 0; i < out.length && i < l.size(); i++) out[i] = ((Number) l.get(i)).floatValue();
        }
    }
    public void writeArray(Object[] arr) { data.add(arr.clone()); }
    public <T> T[] createTypedArray(Parcelable.Creator<T> c) {
        Object o = next();
        if (o instanceof Object[]) {
            Object[] src = (Object[]) o;
            T[] out = c.newArray(src.length);
            for (int i = 0; i < src.length; i++) out[i] = (T) src[i];
            return out;
        }
        return c.newArray(0);
    }
    public void writeParcelable(Parcelable p, int flags) { data.add(p); }
    public <T extends Parcelable> T readParcelable(ClassLoader loader) { return (T) next(); }
}
