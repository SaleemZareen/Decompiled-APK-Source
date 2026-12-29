package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q0 f1145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q0 f1146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f1147d;

    public l(ImageView imageView) {
        this.f1144a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1147d == null) {
            this.f1147d = new q0();
        }
        q0 q0Var = this.f1147d;
        q0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1144a);
        if (colorStateListA != null) {
            q0Var.f1179d = true;
            q0Var.f1176a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1144a);
        if (modeB != null) {
            q0Var.f1178c = true;
            q0Var.f1177b = modeB;
        }
        if (!q0Var.f1179d && !q0Var.f1178c) {
            return false;
        }
        h.i(drawable, q0Var, this.f1144a.getDrawableState());
        return true;
    }

    private boolean j() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.f1145b != null;
        }
        return i == 21;
    }

    void b() {
        Drawable drawable = this.f1144a.getDrawable();
        if (drawable != null) {
            z.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            q0 q0Var = this.f1146c;
            if (q0Var != null) {
                h.i(drawable, q0Var, this.f1144a.getDrawableState());
                return;
            }
            q0 q0Var2 = this.f1145b;
            if (q0Var2 != null) {
                h.i(drawable, q0Var2, this.f1144a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        q0 q0Var = this.f1146c;
        if (q0Var != null) {
            return q0Var.f1176a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        q0 q0Var = this.f1146c;
        if (q0Var != null) {
            return q0Var.f1177b;
        }
        return null;
    }

    boolean e() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1144a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i) {
        int iN;
        Context context = this.f1144a.getContext();
        int[] iArr = a.a.j.M;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1144a;
        a.h.l.u.k0(imageView, imageView.getContext(), iArr, attributeSet, s0VarV.r(), i, 0);
        try {
            Drawable drawable = this.f1144a.getDrawable();
            if (drawable == null && (iN = s0VarV.n(a.a.j.N, -1)) != -1 && (drawable = a.a.k.a.a.d(this.f1144a.getContext(), iN)) != null) {
                this.f1144a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                z.b(drawable);
            }
            int i2 = a.a.j.O;
            if (s0VarV.s(i2)) {
                androidx.core.widget.e.c(this.f1144a, s0VarV.c(i2));
            }
            int i3 = a.a.j.P;
            if (s0VarV.s(i3)) {
                androidx.core.widget.e.d(this.f1144a, z.e(s0VarV.k(i3, -1), null));
            }
        } finally {
            s0VarV.w();
        }
    }

    public void g(int i) {
        if (i != 0) {
            Drawable drawableD = a.a.k.a.a.d(this.f1144a.getContext(), i);
            if (drawableD != null) {
                z.b(drawableD);
            }
            this.f1144a.setImageDrawable(drawableD);
        } else {
            this.f1144a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.f1146c == null) {
            this.f1146c = new q0();
        }
        q0 q0Var = this.f1146c;
        q0Var.f1176a = colorStateList;
        q0Var.f1179d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.f1146c == null) {
            this.f1146c = new q0();
        }
        q0 q0Var = this.f1146c;
        q0Var.f1177b = mode;
        q0Var.f1178c = true;
        b();
    }
}
