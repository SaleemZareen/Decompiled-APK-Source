package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1089a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f1092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q0 f1093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q0 f1094f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1091c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f1090b = h.b();

    d(View view) {
        this.f1089a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1094f == null) {
            this.f1094f = new q0();
        }
        q0 q0Var = this.f1094f;
        q0Var.a();
        ColorStateList colorStateListS = a.h.l.u.s(this.f1089a);
        if (colorStateListS != null) {
            q0Var.f1179d = true;
            q0Var.f1176a = colorStateListS;
        }
        PorterDuff.Mode modeT = a.h.l.u.t(this.f1089a);
        if (modeT != null) {
            q0Var.f1178c = true;
            q0Var.f1177b = modeT;
        }
        if (!q0Var.f1179d && !q0Var.f1178c) {
            return false;
        }
        h.i(drawable, q0Var, this.f1089a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.f1092d != null;
        }
        return i == 21;
    }

    void b() {
        Drawable background = this.f1089a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            q0 q0Var = this.f1093e;
            if (q0Var != null) {
                h.i(background, q0Var, this.f1089a.getDrawableState());
                return;
            }
            q0 q0Var2 = this.f1092d;
            if (q0Var2 != null) {
                h.i(background, q0Var2, this.f1089a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        q0 q0Var = this.f1093e;
        if (q0Var != null) {
            return q0Var.f1176a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        q0 q0Var = this.f1093e;
        if (q0Var != null) {
            return q0Var.f1177b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i) {
        Context context = this.f1089a.getContext();
        int[] iArr = a.a.j.M3;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i, 0);
        View view = this.f1089a;
        a.h.l.u.k0(view, view.getContext(), iArr, attributeSet, s0VarV.r(), i, 0);
        try {
            int i2 = a.a.j.N3;
            if (s0VarV.s(i2)) {
                this.f1091c = s0VarV.n(i2, -1);
                ColorStateList colorStateListF = this.f1090b.f(this.f1089a.getContext(), this.f1091c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i3 = a.a.j.O3;
            if (s0VarV.s(i3)) {
                a.h.l.u.q0(this.f1089a, s0VarV.c(i3));
            }
            int i4 = a.a.j.P3;
            if (s0VarV.s(i4)) {
                a.h.l.u.r0(this.f1089a, z.e(s0VarV.k(i4, -1), null));
            }
        } finally {
            s0VarV.w();
        }
    }

    void f(Drawable drawable) {
        this.f1091c = -1;
        h(null);
        b();
    }

    void g(int i) {
        this.f1091c = i;
        h hVar = this.f1090b;
        h(hVar != null ? hVar.f(this.f1089a.getContext(), i) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1092d == null) {
                this.f1092d = new q0();
            }
            q0 q0Var = this.f1092d;
            q0Var.f1176a = colorStateList;
            q0Var.f1179d = true;
        } else {
            this.f1092d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1093e == null) {
            this.f1093e = new q0();
        }
        q0 q0Var = this.f1093e;
        q0Var.f1176a = colorStateList;
        q0Var.f1179d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1093e == null) {
            this.f1093e = new q0();
        }
        q0 q0Var = this.f1093e;
        q0Var.f1177b = mode;
        q0Var.f1178c = true;
        b();
    }
}
