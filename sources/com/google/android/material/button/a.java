package com.google.android.material.button;

import a.h.l.u;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import b.d.a.d.b;
import b.d.a.d.b0.g;
import b.d.a.d.b0.k;
import b.d.a.d.b0.n;
import b.d.a.d.l;
import b.d.a.d.y.c;
import com.google.android.material.internal.p;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private static final boolean t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f7354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f7355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7359f;
    private int g;
    private int h;
    private PorterDuff.Mode i;
    private ColorStateList j;
    private ColorStateList k;
    private ColorStateList l;
    private Drawable m;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private boolean q;
    private LayerDrawable r;
    private int s;

    static {
        t = Build.VERSION.SDK_INT >= 21;
    }

    a(MaterialButton materialButton, k kVar) {
        this.f7354a = materialButton;
        this.f7355b = kVar;
    }

    private void E(int i, int i2) {
        int iH = u.H(this.f7354a);
        int paddingTop = this.f7354a.getPaddingTop();
        int iG = u.G(this.f7354a);
        int paddingBottom = this.f7354a.getPaddingBottom();
        int i3 = this.f7358e;
        int i4 = this.f7359f;
        this.f7359f = i2;
        this.f7358e = i;
        if (!this.o) {
            F();
        }
        u.z0(this.f7354a, iH, (paddingTop + i) - i3, iG, (paddingBottom + i2) - i4);
    }

    private void F() {
        this.f7354a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.W(this.s);
        }
    }

    private void G(k kVar) {
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void I() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.e0(this.h, this.k);
            if (gVarN != null) {
                gVarN.d0(this.h, this.n ? b.d.a.d.r.a.d(this.f7354a, b.n) : 0);
            }
        }
    }

    private InsetDrawable J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f7356c, this.f7358e, this.f7357d, this.f7359f);
    }

    private Drawable a() {
        g gVar = new g(this.f7355b);
        gVar.M(this.f7354a.getContext());
        androidx.core.graphics.drawable.a.o(gVar, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            androidx.core.graphics.drawable.a.p(gVar, mode);
        }
        gVar.e0(this.h, this.k);
        g gVar2 = new g(this.f7355b);
        gVar2.setTint(0);
        gVar2.d0(this.h, this.n ? b.d.a.d.r.a.d(this.f7354a, b.n) : 0);
        if (t) {
            g gVar3 = new g(this.f7355b);
            this.m = gVar3;
            androidx.core.graphics.drawable.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.d.a.d.z.b.d(this.l), J(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.m);
            this.r = rippleDrawable;
            return rippleDrawable;
        }
        b.d.a.d.z.a aVar = new b.d.a.d.z.a(this.f7355b);
        this.m = aVar;
        androidx.core.graphics.drawable.a.o(aVar, b.d.a.d.z.b.d(this.l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.m});
        this.r = layerDrawable;
        return J(layerDrawable);
    }

    private g g(boolean z) {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return t ? (g) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (g) this.r.getDrawable(!z ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            I();
        }
    }

    void B(int i) {
        if (this.h != i) {
            this.h = i;
            I();
        }
    }

    void C(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            if (f() != null) {
                androidx.core.graphics.drawable.a.o(f(), this.j);
            }
        }
    }

    void D(PorterDuff.Mode mode) {
        if (this.i != mode) {
            this.i = mode;
            if (f() == null || this.i == null) {
                return;
            }
            androidx.core.graphics.drawable.a.p(f(), this.i);
        }
    }

    void H(int i, int i2) {
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setBounds(this.f7356c, this.f7358e, i2 - this.f7357d, i - this.f7359f);
        }
    }

    int b() {
        return this.g;
    }

    public int c() {
        return this.f7359f;
    }

    public int d() {
        return this.f7358e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.r.getNumberOfLayers() > 2 ? (n) this.r.getDrawable(2) : (n) this.r.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.l;
    }

    k i() {
        return this.f7355b;
    }

    ColorStateList j() {
        return this.k;
    }

    int k() {
        return this.h;
    }

    ColorStateList l() {
        return this.j;
    }

    PorterDuff.Mode m() {
        return this.i;
    }

    boolean o() {
        return this.o;
    }

    boolean p() {
        return this.q;
    }

    void q(TypedArray typedArray) {
        this.f7356c = typedArray.getDimensionPixelOffset(l.Z1, 0);
        this.f7357d = typedArray.getDimensionPixelOffset(l.a2, 0);
        this.f7358e = typedArray.getDimensionPixelOffset(l.b2, 0);
        this.f7359f = typedArray.getDimensionPixelOffset(l.c2, 0);
        int i = l.g2;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.g = dimensionPixelSize;
            y(this.f7355b.w(dimensionPixelSize));
            this.p = true;
        }
        this.h = typedArray.getDimensionPixelSize(l.q2, 0);
        this.i = p.e(typedArray.getInt(l.f2, -1), PorterDuff.Mode.SRC_IN);
        this.j = c.a(this.f7354a.getContext(), typedArray, l.e2);
        this.k = c.a(this.f7354a.getContext(), typedArray, l.p2);
        this.l = c.a(this.f7354a.getContext(), typedArray, l.o2);
        this.q = typedArray.getBoolean(l.d2, false);
        this.s = typedArray.getDimensionPixelSize(l.h2, 0);
        int iH = u.H(this.f7354a);
        int paddingTop = this.f7354a.getPaddingTop();
        int iG = u.G(this.f7354a);
        int paddingBottom = this.f7354a.getPaddingBottom();
        if (typedArray.hasValue(l.Y1)) {
            s();
        } else {
            F();
        }
        u.z0(this.f7354a, iH + this.f7356c, paddingTop + this.f7358e, iG + this.f7357d, paddingBottom + this.f7359f);
    }

    void r(int i) {
        if (f() != null) {
            f().setTint(i);
        }
    }

    void s() {
        this.o = true;
        this.f7354a.setSupportBackgroundTintList(this.j);
        this.f7354a.setSupportBackgroundTintMode(this.i);
    }

    void t(boolean z) {
        this.q = z;
    }

    void u(int i) {
        if (this.p && this.g == i) {
            return;
        }
        this.g = i;
        this.p = true;
        y(this.f7355b.w(i));
    }

    public void v(int i) {
        E(this.f7358e, i);
    }

    public void w(int i) {
        E(i, this.f7359f);
    }

    void x(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = t;
            if (z && (this.f7354a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f7354a.getBackground()).setColor(b.d.a.d.z.b.d(colorStateList));
            } else {
                if (z || !(this.f7354a.getBackground() instanceof b.d.a.d.z.a)) {
                    return;
                }
                ((b.d.a.d.z.a) this.f7354a.getBackground()).setTintList(b.d.a.d.z.b.d(colorStateList));
            }
        }
    }

    void y(k kVar) {
        this.f7355b = kVar;
        G(kVar);
    }

    void z(boolean z) {
        this.n = z;
        I();
    }
}
