package b.d.a.d.r;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import b.d.a.d.y.b;

/* JADX INFO: compiled from: MaterialColors.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static int a(int i, int i2) {
        return a.h.e.a.i(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(Context context, int i, int i2) {
        TypedValue typedValueA = b.a(context, i);
        return typedValueA != null ? typedValueA.data : i2;
    }

    public static int c(Context context, int i, String str) {
        return b.c(context, i, str);
    }

    public static int d(View view, int i) {
        return b.d(view, i);
    }

    public static int e(View view, int i, int i2) {
        return b(view.getContext(), i, i2);
    }

    public static int f(int i, int i2) {
        return a.h.e.a.f(i2, i);
    }

    public static int g(int i, int i2, float f2) {
        return f(i, a.h.e.a.i(i2, Math.round(Color.alpha(i2) * f2)));
    }

    public static int h(View view, int i, int i2, float f2) {
        return g(d(view, i), d(view, i2), f2);
    }
}
