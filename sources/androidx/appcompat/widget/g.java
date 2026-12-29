package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1108b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1109c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1110d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1111e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1112f;

    g(CompoundButton compoundButton) {
        this.f1107a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1107a);
        if (drawableA != null) {
            if (this.f1110d || this.f1111e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawableA).mutate();
                if (this.f1110d) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f1108b);
                }
                if (this.f1111e) {
                    androidx.core.graphics.drawable.a.p(drawableMutate, this.f1109c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1107a.getDrawableState());
                }
                this.f1107a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i) {
        Drawable drawableA;
        return (Build.VERSION.SDK_INT >= 17 || (drawableA = androidx.core.widget.c.a(this.f1107a)) == null) ? i : i + drawableA.getIntrinsicWidth();
    }

    ColorStateList c() {
        return this.f1108b;
    }

    PorterDuff.Mode d() {
        return this.f1109c;
    }

    void e(AttributeSet attributeSet, int i) {
        boolean z;
        int iN;
        int iN2;
        Context context = this.f1107a.getContext();
        int[] iArr = a.a.j.L0;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f1107a;
        a.h.l.u.k0(compoundButton, compoundButton.getContext(), iArr, attributeSet, s0VarV.r(), i, 0);
        try {
            int i2 = a.a.j.N0;
            if (!s0VarV.s(i2) || (iN2 = s0VarV.n(i2, 0)) == 0) {
                z = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f1107a;
                    compoundButton2.setButtonDrawable(a.a.k.a.a.d(compoundButton2.getContext(), iN2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
            if (!z) {
                int i3 = a.a.j.M0;
                if (s0VarV.s(i3) && (iN = s0VarV.n(i3, 0)) != 0) {
                    CompoundButton compoundButton3 = this.f1107a;
                    compoundButton3.setButtonDrawable(a.a.k.a.a.d(compoundButton3.getContext(), iN));
                }
            }
            int i4 = a.a.j.O0;
            if (s0VarV.s(i4)) {
                androidx.core.widget.c.c(this.f1107a, s0VarV.c(i4));
            }
            int i5 = a.a.j.P0;
            if (s0VarV.s(i5)) {
                androidx.core.widget.c.d(this.f1107a, z.e(s0VarV.k(i5, -1), null));
            }
        } finally {
            s0VarV.w();
        }
    }

    void f() {
        if (this.f1112f) {
            this.f1112f = false;
        } else {
            this.f1112f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1108b = colorStateList;
        this.f1110d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f1109c = mode;
        this.f1111e = true;
        a();
    }
}
