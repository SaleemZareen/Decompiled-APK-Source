package a.t;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i0 f663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f664b;

    /* JADX INFO: compiled from: ViewUtils.java */
    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(c0.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f2) {
            c0.g(view, f2.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return a.h.l.u.u(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            a.h.l.u.s0(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f663a = new h0();
        } else if (i >= 23) {
            f663a = new g0();
        } else if (i >= 22) {
            f663a = new f0();
        } else if (i >= 21) {
            f663a = new e0();
        } else if (i >= 19) {
            f663a = new d0();
        } else {
            f663a = new i0();
        }
        f664b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f663a.a(view);
    }

    static b0 b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new a0(view) : z.e(view);
    }

    static float c(View view) {
        return f663a.c(view);
    }

    static m0 d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new l0(view) : new k0(view.getWindowToken());
    }

    static void e(View view) {
        f663a.d(view);
    }

    static void f(View view, int i, int i2, int i3, int i4) {
        f663a.e(view, i, i2, i3, i4);
    }

    static void g(View view, float f2) {
        f663a.f(view, f2);
    }

    static void h(View view, int i) {
        f663a.g(view, i);
    }

    static void i(View view, Matrix matrix) {
        f663a.h(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f663a.i(view, matrix);
    }
}
