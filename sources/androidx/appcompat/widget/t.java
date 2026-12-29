package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q0 f1190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q0 f1191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f1192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q0 f1193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q0 f1194f;
    private q0 g;
    private q0 h;
    private final v i;
    private int j = 0;
    private int k = -1;
    private Typeface l;
    private boolean m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends androidx.core.content.d.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1197c;

        a(int i, int i2, WeakReference weakReference) {
            this.f1195a = i;
            this.f1196b = i2;
            this.f1197c = weakReference;
        }

        @Override // androidx.core.content.d.f.a
        public void c(int i) {
        }

        @Override // androidx.core.content.d.f.a
        public void d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1195a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1196b & 2) != 0);
            }
            t.this.n(this.f1197c, typeface);
        }
    }

    t(TextView textView) {
        this.f1189a = textView;
        this.i = new v(textView);
    }

    private void A(int i, float f2) {
        this.i.y(i, f2);
    }

    private void B(Context context, s0 s0Var) {
        String strO;
        this.j = s0Var.k(a.a.j.V2, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iK = s0Var.k(a.a.j.a3, -1);
            this.k = iK;
            if (iK != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        int i2 = a.a.j.Z2;
        if (!s0Var.s(i2) && !s0Var.s(a.a.j.b3)) {
            int i3 = a.a.j.U2;
            if (s0Var.s(i3)) {
                this.m = false;
                int iK2 = s0Var.k(i3, 1);
                if (iK2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i4 = a.a.j.b3;
        if (s0Var.s(i4)) {
            i2 = i4;
        }
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = s0Var.j(i2, this.j, new a(i5, i6, new WeakReference(this.f1189a)));
                if (typefaceJ != null) {
                    if (i < 28 || this.k == -1) {
                        this.l = typefaceJ;
                    } else {
                        this.l = Typeface.create(Typeface.create(typefaceJ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strO = s0Var.o(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(strO, this.j);
        } else {
            this.l = Typeface.create(Typeface.create(strO, 0), this.k, (this.j & 2) != 0);
        }
    }

    private void a(Drawable drawable, q0 q0Var) {
        if (drawable == null || q0Var == null) {
            return;
        }
        h.i(drawable, q0Var, this.f1189a.getDrawableState());
    }

    private static q0 d(Context context, h hVar, int i) {
        ColorStateList colorStateListF = hVar.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        q0 q0Var = new q0();
        q0Var.f1179d = true;
        q0Var.f1176a = colorStateListF;
        return q0Var;
    }

    private void x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1189a.getCompoundDrawablesRelative();
            TextView textView = this.f1189a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (i >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.f1189a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.f1189a;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.f1189a.getCompoundDrawables();
        TextView textView3 = this.f1189a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void y() {
        q0 q0Var = this.h;
        this.f1190b = q0Var;
        this.f1191c = q0Var;
        this.f1192d = q0Var;
        this.f1193e = q0Var;
        this.f1194f = q0Var;
        this.g = q0Var;
    }

    void b() {
        if (this.f1190b != null || this.f1191c != null || this.f1192d != null || this.f1193e != null) {
            Drawable[] compoundDrawables = this.f1189a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1190b);
            a(compoundDrawables[1], this.f1191c);
            a(compoundDrawables[2], this.f1192d);
            a(compoundDrawables[3], this.f1193e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f1194f == null && this.g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.f1189a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f1194f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    void c() {
        this.i.b();
    }

    int e() {
        return this.i.j();
    }

    int f() {
        return this.i.k();
    }

    int g() {
        return this.i.l();
    }

    int[] h() {
        return this.i.m();
    }

    int i() {
        return this.i.n();
    }

    ColorStateList j() {
        q0 q0Var = this.h;
        if (q0Var != null) {
            return q0Var.f1176a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        q0 q0Var = this.h;
        if (q0Var != null) {
            return q0Var.f1177b;
        }
        return null;
    }

    boolean l() {
        return this.i.s();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a6  */
    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i) {
        String strO;
        ColorStateList colorStateListC;
        String strO2;
        boolean zA;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        boolean z;
        int i2;
        String strO3;
        h hVar;
        int i3;
        int i4;
        int i5;
        Context context = this.f1189a.getContext();
        h hVarB = h.b();
        int[] iArr = a.a.j.V;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i, 0);
        TextView textView = this.f1189a;
        a.h.l.u.k0(textView, textView.getContext(), iArr, attributeSet, s0VarV.r(), i, 0);
        int iN = s0VarV.n(a.a.j.W, -1);
        int i6 = a.a.j.Z;
        if (s0VarV.s(i6)) {
            this.f1190b = d(context, hVarB, s0VarV.n(i6, 0));
        }
        int i7 = a.a.j.X;
        if (s0VarV.s(i7)) {
            this.f1191c = d(context, hVarB, s0VarV.n(i7, 0));
        }
        int i8 = a.a.j.a0;
        if (s0VarV.s(i8)) {
            this.f1192d = d(context, hVarB, s0VarV.n(i8, 0));
        }
        int i9 = a.a.j.Y;
        if (s0VarV.s(i9)) {
            this.f1193e = d(context, hVarB, s0VarV.n(i9, 0));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 17) {
            int i11 = a.a.j.b0;
            if (s0VarV.s(i11)) {
                this.f1194f = d(context, hVarB, s0VarV.n(i11, 0));
            }
            int i12 = a.a.j.c0;
            if (s0VarV.s(i12)) {
                this.g = d(context, hVarB, s0VarV.n(i12, 0));
            }
        }
        s0VarV.w();
        boolean z2 = this.f1189a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            s0 s0VarT = s0.t(context, iN, a.a.j.S2);
            if (z2) {
                zA = false;
                z = false;
            } else {
                int i13 = a.a.j.d3;
                if (s0VarT.s(i13)) {
                    zA = s0VarT.a(i13, false);
                    z = true;
                } else {
                    zA = false;
                    z = false;
                }
            }
            B(context, s0VarT);
            if (i10 < 23) {
                int i14 = a.a.j.W2;
                colorStateListC = s0VarT.s(i14) ? s0VarT.c(i14) : null;
                int i15 = a.a.j.X2;
                colorStateListC2 = s0VarT.s(i15) ? s0VarT.c(i15) : null;
                int i16 = a.a.j.Y2;
                colorStateListC3 = s0VarT.s(i16) ? s0VarT.c(i16) : null;
                i4 = a.a.j.e3;
                if (s0VarT.s(i4)) {
                    strO2 = s0VarT.o(i4);
                } else {
                    strO2 = null;
                }
                if (i10 >= 26) {
                    i5 = a.a.j.c3;
                    if (s0VarT.s(i5)) {
                        strO = s0VarT.o(i5);
                    } else {
                        strO = null;
                    }
                } else {
                    strO = null;
                }
                s0VarT.w();
            } else {
                colorStateListC = null;
                colorStateListC2 = null;
            }
            i4 = a.a.j.e3;
            if (s0VarT.s(i4)) {
                strO2 = s0VarT.o(i4);
            } else {
                strO2 = null;
            }
            if (i10 >= 26) {
                i5 = a.a.j.c3;
                if (s0VarT.s(i5)) {
                    strO = s0VarT.o(i5);
                } else {
                    strO = null;
                }
            } else {
                strO = null;
            }
            s0VarT.w();
        } else {
            strO = null;
            colorStateListC = null;
            strO2 = null;
            zA = false;
            colorStateListC2 = null;
            colorStateListC3 = null;
            z = false;
        }
        s0 s0VarV2 = s0.v(context, attributeSet, a.a.j.S2, i, 0);
        if (z2) {
            i2 = 23;
        } else {
            int i17 = a.a.j.d3;
            if (s0VarV2.s(i17)) {
                zA = s0VarV2.a(i17, false);
                i2 = 23;
                z = true;
            } else {
                i2 = 23;
            }
        }
        if (i10 < i2) {
            int i18 = a.a.j.W2;
            if (s0VarV2.s(i18)) {
                colorStateListC = s0VarV2.c(i18);
            }
            int i19 = a.a.j.X2;
            if (s0VarV2.s(i19)) {
                colorStateListC2 = s0VarV2.c(i19);
            }
            int i20 = a.a.j.Y2;
            if (s0VarV2.s(i20)) {
                colorStateListC3 = s0VarV2.c(i20);
            }
        }
        int i21 = a.a.j.e3;
        if (s0VarV2.s(i21)) {
            strO2 = s0VarV2.o(i21);
        }
        if (i10 >= 26) {
            int i22 = a.a.j.c3;
            if (s0VarV2.s(i22)) {
                strO3 = s0VarV2.o(i22);
            } else {
                strO3 = strO;
            }
        } else {
            strO3 = strO;
        }
        if (i10 >= 28) {
            int i23 = a.a.j.T2;
            if (s0VarV2.s(i23)) {
                hVar = hVarB;
                if (s0VarV2.f(i23, -1) == 0) {
                    this.f1189a.setTextSize(0, 0.0f);
                }
            } else {
                hVar = hVarB;
            }
        } else {
            hVar = hVarB;
        }
        B(context, s0VarV2);
        s0VarV2.w();
        if (colorStateListC != null) {
            this.f1189a.setTextColor(colorStateListC);
        }
        if (colorStateListC2 != null) {
            this.f1189a.setHintTextColor(colorStateListC2);
        }
        if (colorStateListC3 != null) {
            this.f1189a.setLinkTextColor(colorStateListC3);
        }
        if (!z2 && z) {
            r(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.f1189a.setTypeface(typeface, this.j);
            } else {
                this.f1189a.setTypeface(typeface);
            }
        }
        if (strO3 != null) {
            this.f1189a.setFontVariationSettings(strO3);
        }
        if (strO2 != null) {
            if (i10 >= 24) {
                this.f1189a.setTextLocales(LocaleList.forLanguageTags(strO2));
            } else if (i10 >= 21) {
                this.f1189a.setTextLocale(Locale.forLanguageTag(strO2.substring(0, strO2.indexOf(44))));
            }
        }
        this.i.t(attributeSet, i);
        if (androidx.core.widget.b.f1550a && this.i.n() != 0) {
            int[] iArrM = this.i.m();
            if (iArrM.length > 0) {
                if (this.f1189a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f1189a.setAutoSizeTextTypeUniformWithConfiguration(this.i.k(), this.i.j(), this.i.l(), 0);
                } else {
                    this.f1189a.setAutoSizeTextTypeUniformWithPresetSizes(iArrM, 0);
                }
            }
        }
        s0 s0VarU = s0.u(context, attributeSet, a.a.j.d0);
        int iN2 = s0VarU.n(a.a.j.l0, -1);
        h hVar2 = hVar;
        Drawable drawableC = iN2 != -1 ? hVar2.c(context, iN2) : null;
        int iN3 = s0VarU.n(a.a.j.q0, -1);
        Drawable drawableC2 = iN3 != -1 ? hVar2.c(context, iN3) : null;
        int iN4 = s0VarU.n(a.a.j.m0, -1);
        Drawable drawableC3 = iN4 != -1 ? hVar2.c(context, iN4) : null;
        int iN5 = s0VarU.n(a.a.j.j0, -1);
        Drawable drawableC4 = iN5 != -1 ? hVar2.c(context, iN5) : null;
        int iN6 = s0VarU.n(a.a.j.n0, -1);
        Drawable drawableC5 = iN6 != -1 ? hVar2.c(context, iN6) : null;
        int iN7 = s0VarU.n(a.a.j.k0, -1);
        x(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? hVar2.c(context, iN7) : null);
        int i24 = a.a.j.o0;
        if (s0VarU.s(i24)) {
            androidx.core.widget.i.j(this.f1189a, s0VarU.c(i24));
        }
        int i25 = a.a.j.p0;
        if (s0VarU.s(i25)) {
            i3 = -1;
            androidx.core.widget.i.k(this.f1189a, z.e(s0VarU.k(i25, -1), null));
        } else {
            i3 = -1;
        }
        int iF = s0VarU.f(a.a.j.r0, i3);
        int iF2 = s0VarU.f(a.a.j.s0, i3);
        int iF3 = s0VarU.f(a.a.j.t0, i3);
        s0VarU.w();
        if (iF != i3) {
            androidx.core.widget.i.m(this.f1189a, iF);
        }
        if (iF2 != i3) {
            androidx.core.widget.i.n(this.f1189a, iF2);
        }
        if (iF3 != i3) {
            androidx.core.widget.i.o(this.f1189a, iF3);
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.j);
            }
        }
    }

    void o(boolean z, int i, int i2, int i3, int i4) {
        if (androidx.core.widget.b.f1550a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i) {
        String strO;
        ColorStateList colorStateListC;
        s0 s0VarT = s0.t(context, i, a.a.j.S2);
        int i2 = a.a.j.d3;
        if (s0VarT.s(i2)) {
            r(s0VarT.a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = a.a.j.W2;
            if (s0VarT.s(i4) && (colorStateListC = s0VarT.c(i4)) != null) {
                this.f1189a.setTextColor(colorStateListC);
            }
        }
        int i5 = a.a.j.T2;
        if (s0VarT.s(i5) && s0VarT.f(i5, -1) == 0) {
            this.f1189a.setTextSize(0, 0.0f);
        }
        B(context, s0VarT);
        if (i3 >= 26) {
            int i6 = a.a.j.c3;
            if (s0VarT.s(i6) && (strO = s0VarT.o(i6)) != null) {
                this.f1189a.setFontVariationSettings(strO);
            }
        }
        s0VarT.w();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f1189a.setTypeface(typeface, this.j);
        }
    }

    void r(boolean z) {
        this.f1189a.setAllCaps(z);
    }

    void s(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.i.u(i, i2, i3, i4);
    }

    void t(int[] iArr, int i) throws IllegalArgumentException {
        this.i.v(iArr, i);
    }

    void u(int i) {
        this.i.w(i);
    }

    void v(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new q0();
        }
        q0 q0Var = this.h;
        q0Var.f1176a = colorStateList;
        q0Var.f1179d = colorStateList != null;
        y();
    }

    void w(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new q0();
        }
        q0 q0Var = this.h;
        q0Var.f1177b = mode;
        q0Var.f1178c = mode != null;
        y();
    }

    void z(int i, float f2) {
        if (androidx.core.widget.b.f1550a || l()) {
            return;
        }
        A(i, f2);
    }
}
