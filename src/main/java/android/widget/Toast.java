package android.widget;

import java.util.function.Consumer;

public class Toast {
    public static final int LENGTH_SHORT = 0;
    public static final int LENGTH_LONG = 1;
    public static volatile Consumer<String> handler;

    private final String text;
    private Toast(String text) { this.text = text; }
    public static Toast makeText(Object context, CharSequence text, int duration) { return new Toast(String.valueOf(text)); }
    public static Toast makeText(Object context, int resId, int duration) {
        android.content.Context ctx = context instanceof android.content.Context ? (android.content.Context) context : new android.content.Context();
        return new Toast(ctx.getString(resId));
    }
    public void show() {
        System.out.println("[Toast] " + text);
        Consumer<String> h = handler;
        if (h != null) h.accept(text);
    }
}
