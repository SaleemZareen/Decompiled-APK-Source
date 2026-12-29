package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1113b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h f1114c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i0 f1115a;

    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements i0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1116a = {a.a.e.S, a.a.e.Q, a.a.e.f19a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1117b = {a.a.e.o, a.a.e.B, a.a.e.t, a.a.e.p, a.a.e.q, a.a.e.s, a.a.e.r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1118c = {a.a.e.P, a.a.e.R, a.a.e.k, a.a.e.I, a.a.e.J, a.a.e.L, a.a.e.N, a.a.e.K, a.a.e.M, a.a.e.O};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1119d = {a.a.e.w, a.a.e.i, a.a.e.v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1120e = {a.a.e.H, a.a.e.T};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1121f = {a.a.e.f21c, a.a.e.g, a.a.e.f22d, a.a.e.h};

        a() {
        }

        private boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i) {
            int iC = n0.c(context, a.a.a.v);
            return new ColorStateList(new int[][]{n0.f1162b, n0.f1164d, n0.f1163c, n0.f1166f}, new int[]{n0.b(context, a.a.a.t), a.h.e.a.f(iC, i), a.h.e.a.f(iC, i), i});
        }

        private ColorStateList i(Context context) {
            return h(context, n0.c(context, a.a.a.s));
        }

        private ColorStateList j(Context context) {
            return h(context, n0.c(context, a.a.a.t));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = a.a.a.y;
            ColorStateList colorStateListE = n0.e(context, i);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = n0.f1162b;
                iArr2[0] = n0.b(context, i);
                iArr[1] = n0.f1165e;
                iArr2[1] = n0.c(context, a.a.a.u);
                iArr[2] = n0.f1166f;
                iArr2[2] = n0.c(context, i);
            } else {
                iArr[0] = n0.f1162b;
                iArr2[0] = colorStateListE.getColorForState(iArr[0], 0);
                iArr[1] = n0.f1165e;
                iArr2[1] = n0.c(context, a.a.a.u);
                iArr[2] = n0.f1166f;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private void l(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (z.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = h.f1113b;
            }
            drawable.setColorFilter(h.e(i, mode));
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0046  */
        /* JADX WARN: Code duplicated, block: B:23:0x004c  */
        /* JADX WARN: Code duplicated, block: B:26:0x005d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061 A[RETURN] */
        @Override // androidx.appcompat.widget.i0.e
        public boolean a(Context context, int i, Drawable drawable) {
            int iRound;
            boolean z;
            PorterDuff.Mode mode = h.f1113b;
            boolean zF = f(this.f1116a, i);
            int i2 = R.attr.colorBackground;
            if (zF) {
                i2 = a.a.a.w;
            } else if (f(this.f1118c, i)) {
                i2 = a.a.a.u;
            } else {
                if (!f(this.f1119d, i)) {
                    if (i == a.a.e.u) {
                        i2 = R.attr.colorForeground;
                        iRound = Math.round(40.8f);
                        z = true;
                    } else if (i != a.a.e.l) {
                        iRound = -1;
                        z = false;
                        i2 = 0;
                    }
                    if (z) {
                        return false;
                    }
                    if (z.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(h.e(n0.c(context, i2), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
            }
            iRound = -1;
            z = true;
            if (z) {
                return false;
            }
            if (z.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(h.e(n0.c(context, i2), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.i0.e
        public PorterDuff.Mode b(int i) {
            if (i == a.a.e.F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.i0.e
        public Drawable c(i0 i0Var, Context context, int i) {
            if (i == a.a.e.j) {
                return new LayerDrawable(new Drawable[]{i0Var.j(context, a.a.e.i), i0Var.j(context, a.a.e.k)});
            }
            return null;
        }

        @Override // androidx.appcompat.widget.i0.e
        public ColorStateList d(Context context, int i) {
            if (i == a.a.e.m) {
                return a.a.k.a.a.c(context, a.a.c.f11e);
            }
            if (i == a.a.e.G) {
                return a.a.k.a.a.c(context, a.a.c.h);
            }
            if (i == a.a.e.F) {
                return k(context);
            }
            if (i == a.a.e.f24f) {
                return j(context);
            }
            if (i == a.a.e.f20b) {
                return g(context);
            }
            if (i == a.a.e.f23e) {
                return i(context);
            }
            if (i == a.a.e.D || i == a.a.e.E) {
                return a.a.k.a.a.c(context, a.a.c.g);
            }
            if (f(this.f1117b, i)) {
                return n0.e(context, a.a.a.w);
            }
            if (f(this.f1120e, i)) {
                return a.a.k.a.a.c(context, a.a.c.f10d);
            }
            if (f(this.f1121f, i)) {
                return a.a.k.a.a.c(context, a.a.c.f9c);
            }
            if (i == a.a.e.A) {
                return a.a.k.a.a.c(context, a.a.c.f12f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.i0.e
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == a.a.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = a.a.a.w;
                l(drawableFindDrawableByLayerId, n0.c(context, i2), h.f1113b);
                l(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), n0.c(context, i2), h.f1113b);
                l(layerDrawable.findDrawableByLayerId(R.id.progress), n0.c(context, a.a.a.u), h.f1113b);
                return true;
            }
            if (i != a.a.e.y && i != a.a.e.x && i != a.a.e.z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            l(layerDrawable2.findDrawableByLayerId(R.id.background), n0.b(context, a.a.a.w), h.f1113b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = a.a.a.u;
            l(drawableFindDrawableByLayerId2, n0.c(context, i3), h.f1113b);
            l(layerDrawable2.findDrawableByLayerId(R.id.progress), n0.c(context, i3), h.f1113b);
            return true;
        }
    }

    public static synchronized h b() {
        if (f1114c == null) {
            h();
        }
        return f1114c;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        return i0.l(i, mode);
    }

    public static synchronized void h() {
        if (f1114c == null) {
            h hVar = new h();
            f1114c = hVar;
            hVar.f1115a = i0.h();
            f1114c.f1115a.u(new a());
        }
    }

    static void i(Drawable drawable, q0 q0Var, int[] iArr) {
        i0.w(drawable, q0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i) {
        return this.f1115a.j(context, i);
    }

    synchronized Drawable d(Context context, int i, boolean z) {
        return this.f1115a.k(context, i, z);
    }

    synchronized ColorStateList f(Context context, int i) {
        return this.f1115a.m(context, i);
    }

    public synchronized void g(Context context) {
        this.f1115a.s(context);
    }
}
