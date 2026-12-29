package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.b;
import b.d.a.d.b0.g;
import b.d.a.d.l;
import b.d.a.d.m.h;
import b.d.a.d.y.c;
import b.d.a.d.y.d;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends g implements b, Drawable.Callback, m.b {
    private static final int[] N0 = {R.attr.state_enabled};
    private static final ShapeDrawable O0 = new ShapeDrawable(new OvalShape());
    private int A0;
    private ColorFilter B0;
    private PorterDuffColorFilter C0;
    private ColorStateList D;
    private ColorStateList D0;
    private ColorStateList E;
    private PorterDuff.Mode E0;
    private float F;
    private int[] F0;
    private float G;
    private boolean G0;
    private ColorStateList H;
    private ColorStateList H0;
    private float I;
    private WeakReference<InterfaceC0214a> I0;
    private ColorStateList J;
    private TextUtils.TruncateAt J0;
    private CharSequence K;
    private boolean K0;
    private boolean L;
    private int L0;
    private Drawable M;
    private boolean M0;
    private ColorStateList N;
    private float O;
    private boolean P;
    private boolean Q;
    private Drawable R;
    private Drawable S;
    private ColorStateList T;
    private float U;
    private CharSequence V;
    private boolean W;
    private boolean X;
    private Drawable Y;
    private ColorStateList Z;
    private h a0;
    private h b0;
    private float c0;
    private float d0;
    private float e0;
    private float f0;
    private float g0;
    private float h0;
    private float i0;
    private float j0;
    private final Context k0;
    private final Paint l0;
    private final Paint m0;
    private final Paint.FontMetrics n0;
    private final RectF o0;
    private final PointF p0;
    private final Path q0;
    private final m r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private int w0;
    private int x0;
    private boolean y0;
    private int z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0214a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.G = -1.0f;
        this.l0 = new Paint(1);
        this.n0 = new Paint.FontMetrics();
        this.o0 = new RectF();
        this.p0 = new PointF();
        this.q0 = new Path();
        this.A0 = 255;
        this.E0 = PorterDuff.Mode.SRC_IN;
        this.I0 = new WeakReference<>(null);
        M(context);
        this.k0 = context;
        m mVar = new m(this);
        this.r0 = mVar;
        this.K = BuildConfig.FLAVOR;
        mVar.e().density = context.getResources().getDisplayMetrics().density;
        this.m0 = null;
        int[] iArr = N0;
        setState(iArr);
        l2(iArr);
        this.K0 = true;
        if (b.d.a.d.z.b.f2682a) {
            O0.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (this.M0) {
            return;
        }
        this.l0.setColor(this.s0);
        this.l0.setStyle(Paint.Style.FILL);
        this.o0.set(rect);
        canvas.drawRoundRect(this.o0, I0(), I0(), this.l0);
    }

    private void B0(Canvas canvas, Rect rect) {
        if (O2()) {
            o0(rect, this.o0);
            RectF rectF = this.o0;
            float f2 = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f2, f3);
            this.R.setBounds(0, 0, (int) this.o0.width(), (int) this.o0.height());
            if (b.d.a.d.z.b.f2682a) {
                this.S.setBounds(this.R.getBounds());
                this.S.jumpToCurrentState();
                this.S.draw(canvas);
            } else {
                this.R.draw(canvas);
            }
            canvas.translate(-f2, -f3);
        }
    }

    private void C0(Canvas canvas, Rect rect) {
        this.l0.setColor(this.w0);
        this.l0.setStyle(Paint.Style.FILL);
        this.o0.set(rect);
        if (!this.M0) {
            canvas.drawRoundRect(this.o0, I0(), I0(), this.l0);
        } else {
            h(new RectF(rect), this.q0);
            super.p(canvas, this.l0, this.q0, u());
        }
    }

    private void D0(Canvas canvas, Rect rect) {
        Paint paint = this.m0;
        if (paint != null) {
            paint.setColor(a.h.e.a.i(-16777216, 127));
            canvas.drawRect(rect, this.m0);
            if (N2() || M2()) {
                l0(rect, this.o0);
                canvas.drawRect(this.o0, this.m0);
            }
            if (this.K != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.m0);
            }
            if (O2()) {
                o0(rect, this.o0);
                canvas.drawRect(this.o0, this.m0);
            }
            this.m0.setColor(a.h.e.a.i(-65536, 127));
            n0(rect, this.o0);
            canvas.drawRect(this.o0, this.m0);
            this.m0.setColor(a.h.e.a.i(-16711936, 127));
            p0(rect, this.o0);
            canvas.drawRect(this.o0, this.m0);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        if (this.K != null) {
            Paint.Align alignT0 = t0(rect, this.p0);
            r0(rect, this.o0);
            if (this.r0.d() != null) {
                this.r0.e().drawableState = getState();
                this.r0.j(this.k0);
            }
            this.r0.e().setTextAlign(alignT0);
            int iSave = 0;
            boolean z = Math.round(this.r0.f(h1().toString())) > Math.round(this.o0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.o0);
            }
            CharSequence charSequenceEllipsize = this.K;
            if (z && this.J0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.r0.e(), this.o0.width(), this.J0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.p0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.r0.e());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean M2() {
        return this.X && this.Y != null && this.y0;
    }

    private boolean N2() {
        return this.L && this.M != null;
    }

    private boolean O2() {
        return this.Q && this.R != null;
    }

    private void P2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void Q2() {
        this.H0 = this.G0 ? b.d.a.d.z.b.d(this.J) : null;
    }

    @TargetApi(21)
    private void R2() {
        this.S = new RippleDrawable(b.d.a.d.z.b.d(f1()), this.R, O0);
    }

    private float Z0() {
        Drawable drawable = this.y0 ? this.Y : this.M;
        float fCeil = this.O;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(p.b(this.k0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float a1() {
        Drawable drawable = this.y0 ? this.Y : this.M;
        float f2 = this.O;
        return (f2 > 0.0f || drawable == null) ? f2 : drawable.getIntrinsicWidth();
    }

    private void b2(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            onStateChange(getState());
        }
    }

    private void k0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.R) {
            if (drawable.isStateful()) {
                drawable.setState(W0());
            }
            androidx.core.graphics.drawable.a.o(drawable, this.T);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.M;
        if (drawable == drawable2 && this.P) {
            androidx.core.graphics.drawable.a.o(drawable2, this.N);
        }
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (N2() || M2()) {
            float f2 = this.c0 + this.d0;
            float fA1 = a1();
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.left + f2;
                rectF.left = f3;
                rectF.right = f3 + fA1;
            } else {
                float f4 = rect.right - f2;
                rectF.right = f4;
                rectF.left = f4 - fA1;
            }
            float fZ0 = Z0();
            float fExactCenterY = rect.exactCenterY() - (fZ0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fZ0;
        }
    }

    private ColorFilter l1() {
        ColorFilter colorFilter = this.B0;
        return colorFilter != null ? colorFilter : this.C0;
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (O2()) {
            float f2 = this.j0 + this.i0 + this.U + this.h0 + this.g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.right = rect.right - f2;
            } else {
                rectF.left = rect.left + f2;
            }
        }
    }

    private static boolean n1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void o0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (O2()) {
            float f2 = this.j0 + this.i0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.right - f2;
                rectF.right = f3;
                rectF.left = f3 - this.U;
            } else {
                float f4 = rect.left + f2;
                rectF.left = f4;
                rectF.right = f4 + this.U;
            }
            float fExactCenterY = rect.exactCenterY();
            float f5 = this.U;
            float f6 = fExactCenterY - (f5 / 2.0f);
            rectF.top = f6;
            rectF.bottom = f6 + f5;
        }
    }

    private void p0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (O2()) {
            float f2 = this.j0 + this.i0 + this.U + this.h0 + this.g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.right;
                rectF.right = f3;
                rectF.left = f3 - f2;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f2;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.K != null) {
            float fM0 = this.c0 + m0() + this.f0;
            float fQ0 = this.j0 + q0() + this.g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.left = rect.left + fM0;
                rectF.right = rect.right - fQ0;
            } else {
                rectF.left = rect.left + fQ0;
                rectF.right = rect.right - fM0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean r1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float s0() {
        this.r0.e().getFontMetrics(this.n0);
        Paint.FontMetrics fontMetrics = this.n0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean s1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean t1(d dVar) {
        ColorStateList colorStateList;
        return (dVar == null || (colorStateList = dVar.f2667a) == null || !colorStateList.isStateful()) ? false : true;
    }

    private boolean u0() {
        return this.X && this.Y != null && this.W;
    }

    private void u1(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayH = o.h(this.k0, attributeSet, l.Q, i, i2, new int[0]);
        this.M0 = typedArrayH.hasValue(l.C0);
        b2(c.a(this.k0, typedArrayH, l.p0));
        F1(c.a(this.k0, typedArrayH, l.c0));
        T1(typedArrayH.getDimension(l.k0, 0.0f));
        int i3 = l.d0;
        if (typedArrayH.hasValue(i3)) {
            H1(typedArrayH.getDimension(i3, 0.0f));
        }
        X1(c.a(this.k0, typedArrayH, l.n0));
        Z1(typedArrayH.getDimension(l.o0, 0.0f));
        y2(c.a(this.k0, typedArrayH, l.B0));
        D2(typedArrayH.getText(l.W));
        d dVarF = c.f(this.k0, typedArrayH, l.R);
        dVarF.k = typedArrayH.getDimension(l.S, dVarF.k);
        E2(dVarF);
        int i4 = typedArrayH.getInt(l.U, 0);
        if (i4 == 1) {
            q2(TextUtils.TruncateAt.START);
        } else if (i4 == 2) {
            q2(TextUtils.TruncateAt.MIDDLE);
        } else if (i4 == 3) {
            q2(TextUtils.TruncateAt.END);
        }
        S1(typedArrayH.getBoolean(l.j0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            S1(typedArrayH.getBoolean(l.g0, false));
        }
        L1(c.d(this.k0, typedArrayH, l.f0));
        int i5 = l.i0;
        if (typedArrayH.hasValue(i5)) {
            P1(c.a(this.k0, typedArrayH, i5));
        }
        N1(typedArrayH.getDimension(l.h0, -1.0f));
        o2(typedArrayH.getBoolean(l.w0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            o2(typedArrayH.getBoolean(l.r0, false));
        }
        c2(c.d(this.k0, typedArrayH, l.q0));
        m2(c.a(this.k0, typedArrayH, l.v0));
        h2(typedArrayH.getDimension(l.t0, 0.0f));
        x1(typedArrayH.getBoolean(l.X, false));
        E1(typedArrayH.getBoolean(l.b0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            E1(typedArrayH.getBoolean(l.Z, false));
        }
        z1(c.d(this.k0, typedArrayH, l.Y));
        int i6 = l.a0;
        if (typedArrayH.hasValue(i6)) {
            B1(c.a(this.k0, typedArrayH, i6));
        }
        B2(h.b(this.k0, typedArrayH, l.D0));
        r2(h.b(this.k0, typedArrayH, l.y0));
        V1(typedArrayH.getDimension(l.m0, 0.0f));
        v2(typedArrayH.getDimension(l.A0, 0.0f));
        t2(typedArrayH.getDimension(l.z0, 0.0f));
        I2(typedArrayH.getDimension(l.F0, 0.0f));
        G2(typedArrayH.getDimension(l.E0, 0.0f));
        j2(typedArrayH.getDimension(l.u0, 0.0f));
        e2(typedArrayH.getDimension(l.s0, 0.0f));
        J1(typedArrayH.getDimension(l.e0, 0.0f));
        x2(typedArrayH.getDimensionPixelSize(l.V, Integer.MAX_VALUE));
        typedArrayH.recycle();
    }

    public static a v0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.u1(attributeSet, i, i2);
        return aVar;
    }

    private void w0(Canvas canvas, Rect rect) {
        if (M2()) {
            l0(rect, this.o0);
            RectF rectF = this.o0;
            float f2 = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f2, f3);
            this.Y.setBounds(0, 0, (int) this.o0.width(), (int) this.o0.height());
            this.Y.draw(canvas);
            canvas.translate(-f2, -f3);
        }
    }

    private boolean w1(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.D;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.s0) : 0);
        boolean state = true;
        if (this.s0 != iL) {
            this.s0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.E;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.t0) : 0);
        if (this.t0 != iL2) {
            this.t0 = iL2;
            zOnStateChange = true;
        }
        int iF = b.d.a.d.r.a.f(iL, iL2);
        if ((this.u0 != iF) | (x() == null)) {
            this.u0 = iF;
            X(ColorStateList.valueOf(iF));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.H;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.v0) : 0;
        if (this.v0 != colorForState) {
            this.v0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.H0 == null || !b.d.a.d.z.b.e(iArr)) ? 0 : this.H0.getColorForState(iArr, this.w0);
        if (this.w0 != colorForState2) {
            this.w0 = colorForState2;
            if (this.G0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.r0.d() == null || this.r0.d().f2667a == null) ? 0 : this.r0.d().f2667a.getColorForState(iArr, this.x0);
        if (this.x0 != colorForState3) {
            this.x0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = n1(getState(), R.attr.state_checked) && this.W;
        if (this.y0 == z2 || this.Y == null) {
            z = false;
        } else {
            float fM0 = m0();
            this.y0 = z2;
            if (fM0 != m0()) {
                zOnStateChange = true;
                z = true;
            } else {
                zOnStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.D0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.z0) : 0;
        if (this.z0 != colorForState4) {
            this.z0 = colorForState4;
            this.C0 = b.d.a.d.t.a.a(this, this.D0, this.E0);
        } else {
            state = zOnStateChange;
        }
        if (s1(this.M)) {
            state |= this.M.setState(iArr);
        }
        if (s1(this.Y)) {
            state |= this.Y.setState(iArr);
        }
        if (s1(this.R)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.R.setState(iArr3);
        }
        if (b.d.a.d.z.b.f2682a && s1(this.S)) {
            state |= this.S.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            v1();
        }
        return state;
    }

    private void x0(Canvas canvas, Rect rect) {
        if (this.M0) {
            return;
        }
        this.l0.setColor(this.t0);
        this.l0.setStyle(Paint.Style.FILL);
        this.l0.setColorFilter(l1());
        this.o0.set(rect);
        canvas.drawRoundRect(this.o0, I0(), I0(), this.l0);
    }

    private void y0(Canvas canvas, Rect rect) {
        if (N2()) {
            l0(rect, this.o0);
            RectF rectF = this.o0;
            float f2 = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f2, f3);
            this.M.setBounds(0, 0, (int) this.o0.width(), (int) this.o0.height());
            this.M.draw(canvas);
            canvas.translate(-f2, -f3);
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.I <= 0.0f || this.M0) {
            return;
        }
        this.l0.setColor(this.v0);
        this.l0.setStyle(Paint.Style.STROKE);
        if (!this.M0) {
            this.l0.setColorFilter(l1());
        }
        RectF rectF = this.o0;
        float f2 = rect.left;
        float f3 = this.I;
        rectF.set(f2 + (f3 / 2.0f), rect.top + (f3 / 2.0f), rect.right - (f3 / 2.0f), rect.bottom - (f3 / 2.0f));
        float f4 = this.G - (this.I / 2.0f);
        canvas.drawRoundRect(this.o0, f4, f4, this.l0);
    }

    public void A1(int i) {
        z1(a.a.k.a.a.d(this.k0, i));
    }

    void A2(boolean z) {
        this.K0 = z;
    }

    public void B1(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (u0()) {
                androidx.core.graphics.drawable.a.o(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void B2(h hVar) {
        this.a0 = hVar;
    }

    public void C1(int i) {
        B1(a.a.k.a.a.c(this.k0, i));
    }

    public void C2(int i) {
        B2(h.c(this.k0, i));
    }

    public void D1(int i) {
        E1(this.k0.getResources().getBoolean(i));
    }

    public void D2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        if (TextUtils.equals(this.K, charSequence)) {
            return;
        }
        this.K = charSequence;
        this.r0.i(true);
        invalidateSelf();
        v1();
    }

    public void E1(boolean z) {
        if (this.X != z) {
            boolean zM2 = M2();
            this.X = z;
            boolean zM3 = M2();
            if (zM2 != zM3) {
                if (zM3) {
                    k0(this.Y);
                } else {
                    P2(this.Y);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    public void E2(d dVar) {
        this.r0.h(dVar, this.k0);
    }

    public Drawable F0() {
        return this.Y;
    }

    public void F1(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    public void F2(int i) {
        E2(new d(this.k0, i));
    }

    public ColorStateList G0() {
        return this.Z;
    }

    public void G1(int i) {
        F1(a.a.k.a.a.c(this.k0, i));
    }

    public void G2(float f2) {
        if (this.g0 != f2) {
            this.g0 = f2;
            invalidateSelf();
            v1();
        }
    }

    public ColorStateList H0() {
        return this.E;
    }

    @Deprecated
    public void H1(float f2) {
        if (this.G != f2) {
            this.G = f2;
            setShapeAppearanceModel(C().w(f2));
        }
    }

    public void H2(int i) {
        G2(this.k0.getResources().getDimension(i));
    }

    public float I0() {
        return this.M0 ? F() : this.G;
    }

    @Deprecated
    public void I1(int i) {
        H1(this.k0.getResources().getDimension(i));
    }

    public void I2(float f2) {
        if (this.f0 != f2) {
            this.f0 = f2;
            invalidateSelf();
            v1();
        }
    }

    public float J0() {
        return this.j0;
    }

    public void J1(float f2) {
        if (this.j0 != f2) {
            this.j0 = f2;
            invalidateSelf();
            v1();
        }
    }

    public void J2(int i) {
        I2(this.k0.getResources().getDimension(i));
    }

    public Drawable K0() {
        Drawable drawable = this.M;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void K1(int i) {
        J1(this.k0.getResources().getDimension(i));
    }

    public void K2(boolean z) {
        if (this.G0 != z) {
            this.G0 = z;
            Q2();
            onStateChange(getState());
        }
    }

    public float L0() {
        return this.O;
    }

    public void L1(Drawable drawable) {
        Drawable drawableK0 = K0();
        if (drawableK0 != drawable) {
            float fM0 = m0();
            this.M = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            float fM1 = m0();
            P2(drawableK0);
            if (N2()) {
                k0(this.M);
            }
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    boolean L2() {
        return this.K0;
    }

    public ColorStateList M0() {
        return this.N;
    }

    public void M1(int i) {
        L1(a.a.k.a.a.d(this.k0, i));
    }

    public float N0() {
        return this.F;
    }

    public void N1(float f2) {
        if (this.O != f2) {
            float fM0 = m0();
            this.O = f2;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public float O0() {
        return this.c0;
    }

    public void O1(int i) {
        N1(this.k0.getResources().getDimension(i));
    }

    public ColorStateList P0() {
        return this.H;
    }

    public void P1(ColorStateList colorStateList) {
        this.P = true;
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (N2()) {
                androidx.core.graphics.drawable.a.o(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float Q0() {
        return this.I;
    }

    public void Q1(int i) {
        P1(a.a.k.a.a.c(this.k0, i));
    }

    public Drawable R0() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void R1(int i) {
        S1(this.k0.getResources().getBoolean(i));
    }

    public CharSequence S0() {
        return this.V;
    }

    public void S1(boolean z) {
        if (this.L != z) {
            boolean zN2 = N2();
            this.L = z;
            boolean zN3 = N2();
            if (zN2 != zN3) {
                if (zN3) {
                    k0(this.M);
                } else {
                    P2(this.M);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    public float T0() {
        return this.i0;
    }

    public void T1(float f2) {
        if (this.F != f2) {
            this.F = f2;
            invalidateSelf();
            v1();
        }
    }

    public float U0() {
        return this.U;
    }

    public void U1(int i) {
        T1(this.k0.getResources().getDimension(i));
    }

    public float V0() {
        return this.h0;
    }

    public void V1(float f2) {
        if (this.c0 != f2) {
            this.c0 = f2;
            invalidateSelf();
            v1();
        }
    }

    public int[] W0() {
        return this.F0;
    }

    public void W1(int i) {
        V1(this.k0.getResources().getDimension(i));
    }

    public ColorStateList X0() {
        return this.T;
    }

    public void X1(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (this.M0) {
                f0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y0(RectF rectF) {
        p0(getBounds(), rectF);
    }

    public void Y1(int i) {
        X1(a.a.k.a.a.c(this.k0, i));
    }

    public void Z1(float f2) {
        if (this.I != f2) {
            this.I = f2;
            this.l0.setStrokeWidth(f2);
            if (this.M0) {
                super.g0(f2);
            }
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.internal.m.b
    public void a() {
        v1();
        invalidateSelf();
    }

    public void a2(int i) {
        Z1(this.k0.getResources().getDimension(i));
    }

    public TextUtils.TruncateAt b1() {
        return this.J0;
    }

    public h c1() {
        return this.b0;
    }

    public void c2(Drawable drawable) {
        Drawable drawableR0 = R0();
        if (drawableR0 != drawable) {
            float fQ0 = q0();
            this.R = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            if (b.d.a.d.z.b.f2682a) {
                R2();
            }
            float fQ1 = q0();
            P2(drawableR0);
            if (O2()) {
                k0(this.R);
            }
            invalidateSelf();
            if (fQ0 != fQ1) {
                v1();
            }
        }
    }

    public float d1() {
        return this.e0;
    }

    public void d2(CharSequence charSequence) {
        if (this.V != charSequence) {
            this.V = a.h.j.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.A0;
        int iA = i < 255 ? b.d.a.d.n.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        A0(canvas, bounds);
        x0(canvas, bounds);
        if (this.M0) {
            super.draw(canvas);
        }
        z0(canvas, bounds);
        C0(canvas, bounds);
        y0(canvas, bounds);
        w0(canvas, bounds);
        if (this.K0) {
            E0(canvas, bounds);
        }
        B0(canvas, bounds);
        D0(canvas, bounds);
        if (this.A0 < 255) {
            canvas.restoreToCount(iA);
        }
    }

    public float e1() {
        return this.d0;
    }

    public void e2(float f2) {
        if (this.i0 != f2) {
            this.i0 = f2;
            invalidateSelf();
            if (O2()) {
                v1();
            }
        }
    }

    public ColorStateList f1() {
        return this.J;
    }

    public void f2(int i) {
        e2(this.k0.getResources().getDimension(i));
    }

    public h g1() {
        return this.a0;
    }

    public void g2(int i) {
        c2(a.a.k.a.a.d(this.k0, i));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.c0 + m0() + this.f0 + this.r0.f(h1().toString()) + this.g0 + q0() + this.j0), this.L0);
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.M0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.G);
        } else {
            outline.setRoundRect(bounds, this.G);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public CharSequence h1() {
        return this.K;
    }

    public void h2(float f2) {
        if (this.U != f2) {
            this.U = f2;
            invalidateSelf();
            if (O2()) {
                v1();
            }
        }
    }

    public d i1() {
        return this.r0.d();
    }

    public void i2(int i) {
        h2(this.k0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return r1(this.D) || r1(this.E) || r1(this.H) || (this.G0 && r1(this.H0)) || t1(this.r0.d()) || u0() || s1(this.M) || s1(this.Y) || r1(this.D0);
    }

    public float j1() {
        return this.g0;
    }

    public void j2(float f2) {
        if (this.h0 != f2) {
            this.h0 = f2;
            invalidateSelf();
            if (O2()) {
                v1();
            }
        }
    }

    public float k1() {
        return this.f0;
    }

    public void k2(int i) {
        j2(this.k0.getResources().getDimension(i));
    }

    public boolean l2(int[] iArr) {
        if (Arrays.equals(this.F0, iArr)) {
            return false;
        }
        this.F0 = iArr;
        if (O2()) {
            return w1(getState(), iArr);
        }
        return false;
    }

    float m0() {
        if (N2() || M2()) {
            return this.d0 + a1() + this.e0;
        }
        return 0.0f;
    }

    public boolean m1() {
        return this.G0;
    }

    public void m2(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (O2()) {
                androidx.core.graphics.drawable.a.o(this.R, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void n2(int i) {
        m2(a.a.k.a.a.c(this.k0, i));
    }

    public boolean o1() {
        return this.W;
    }

    public void o2(boolean z) {
        if (this.Q != z) {
            boolean zO2 = O2();
            this.Q = z;
            boolean zO3 = O2();
            if (zO2 != zO3) {
                if (zO3) {
                    k0(this.R);
                } else {
                    P2(this.R);
                }
                invalidateSelf();
                v1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (N2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.M, i);
        }
        if (M2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.Y, i);
        }
        if (O2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.R, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (N2()) {
            zOnLevelChange |= this.M.setLevel(i);
        }
        if (M2()) {
            zOnLevelChange |= this.Y.setLevel(i);
        }
        if (O2()) {
            zOnLevelChange |= this.R.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.M0) {
            super.onStateChange(iArr);
        }
        return w1(iArr, W0());
    }

    public boolean p1() {
        return s1(this.R);
    }

    public void p2(InterfaceC0214a interfaceC0214a) {
        this.I0 = new WeakReference<>(interfaceC0214a);
    }

    float q0() {
        if (O2()) {
            return this.h0 + this.U + this.i0;
        }
        return 0.0f;
    }

    public boolean q1() {
        return this.Q;
    }

    public void q2(TextUtils.TruncateAt truncateAt) {
        this.J0 = truncateAt;
    }

    public void r2(h hVar) {
        this.b0 = hVar;
    }

    public void s2(int i) {
        r2(h.c(this.k0, i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A0 != i) {
            this.A0 = i;
            invalidateSelf();
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.B0 != colorFilter) {
            this.B0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // b.d.a.d.b0.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.E0 != mode) {
            this.E0 = mode;
            this.C0 = b.d.a.d.t.a.a(this, this.D0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (N2()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (M2()) {
            visible |= this.Y.setVisible(z, z2);
        }
        if (O2()) {
            visible |= this.R.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    Paint.Align t0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.K != null) {
            float fM0 = this.c0 + m0() + this.f0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                pointF.x = rect.left + fM0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - fM0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - s0();
        }
        return align;
    }

    public void t2(float f2) {
        if (this.e0 != f2) {
            float fM0 = m0();
            this.e0 = f2;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void u2(int i) {
        t2(this.k0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    protected void v1() {
        InterfaceC0214a interfaceC0214a = this.I0.get();
        if (interfaceC0214a != null) {
            interfaceC0214a.a();
        }
    }

    public void v2(float f2) {
        if (this.d0 != f2) {
            float fM0 = m0();
            this.d0 = f2;
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void w2(int i) {
        v2(this.k0.getResources().getDimension(i));
    }

    public void x1(boolean z) {
        if (this.W != z) {
            this.W = z;
            float fM0 = m0();
            if (!z && this.y0) {
                this.y0 = false;
            }
            float fM1 = m0();
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void x2(int i) {
        this.L0 = i;
    }

    public void y1(int i) {
        x1(this.k0.getResources().getBoolean(i));
    }

    public void y2(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            Q2();
            onStateChange(getState());
        }
    }

    public void z1(Drawable drawable) {
        if (this.Y != drawable) {
            float fM0 = m0();
            this.Y = drawable;
            float fM1 = m0();
            P2(this.Y);
            k0(this.Y);
            invalidateSelf();
            if (fM0 != fM1) {
                v1();
            }
        }
    }

    public void z2(int i) {
        y2(a.a.k.a.a.c(this.k0, i));
    }
}
