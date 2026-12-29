package com.google.android.material.internal;

import a.h.l.u;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final boolean b0;
    private static final Paint c0;
    private boolean A;
    private Bitmap B;
    private Paint C;
    private float D;
    private float E;
    private int[] F;
    private boolean G;
    private final TextPaint H;
    private final TextPaint I;
    private TimeInterpolator J;
    private TimeInterpolator K;
    private float L;
    private float M;
    private float N;
    private ColorStateList O;
    private float P;
    private float Q;
    private float R;
    private ColorStateList S;
    private float T;
    private float U;
    private StaticLayout V;
    private float W;
    private float X;
    private float Y;
    private CharSequence Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f7475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f7476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f7477f;
    private ColorStateList k;
    private ColorStateList l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private Typeface s;
    private Typeface t;
    private Typeface u;
    private b.d.a.d.y.a v;
    private b.d.a.d.y.a w;
    private CharSequence x;
    private CharSequence y;
    private boolean z;
    private int g = 16;
    private int h = 16;
    private float i = 15.0f;
    private float j = 15.0f;
    private int a0 = 1;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class C0218a implements b.d.a.d.y.a.InterfaceC0090a {
        C0218a() {
        }

        @Override // b.d.a.d.y.a.InterfaceC0090a
        public void a(Typeface typeface) {
            a.this.S(typeface);
        }
    }

    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class b implements b.d.a.d.y.a.InterfaceC0090a {
        b() {
        }

        @Override // b.d.a.d.y.a.InterfaceC0090a
        public void a(Typeface typeface) {
            a.this.b0(typeface);
        }
    }

    static {
        b0 = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        c0 = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            paint.setColor(-65281);
        }
    }

    public a(View view) {
        this.f7472a = view;
        TextPaint textPaint = new TextPaint(129);
        this.H = textPaint;
        this.I = new TextPaint(textPaint);
        this.f7476e = new Rect();
        this.f7475d = new Rect();
        this.f7477f = new RectF();
    }

    private void C(TextPaint textPaint) {
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.T);
        }
    }

    private void D(TextPaint textPaint) {
        textPaint.setTextSize(this.i);
        textPaint.setTypeface(this.t);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.U);
        }
    }

    private void E(float f2) {
        this.f7477f.left = I(this.f7475d.left, this.f7476e.left, f2, this.J);
        this.f7477f.top = I(this.m, this.n, f2, this.J);
        this.f7477f.right = I(this.f7475d.right, this.f7476e.right, f2, this.J);
        this.f7477f.bottom = I(this.f7475d.bottom, this.f7476e.bottom, f2, this.J);
    }

    private static boolean F(float f2, float f3) {
        return Math.abs(f2 - f3) < 0.001f;
    }

    private boolean G() {
        return u.B(this.f7472a) == 1;
    }

    private static float I(float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f4 = timeInterpolator.getInterpolation(f4);
        }
        return b.d.a.d.m.a.a(f2, f3, f4);
    }

    private static boolean L(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    private void P(float f2) {
        this.W = f2;
        u.d0(this.f7472a);
    }

    private boolean T(Typeface typeface) {
        b.d.a.d.y.a aVar = this.w;
        if (aVar != null) {
            aVar.c();
        }
        if (this.s == typeface) {
            return false;
        }
        this.s = typeface;
        return true;
    }

    private void X(float f2) {
        this.X = f2;
        u.d0(this.f7472a);
    }

    private static int a(int i, int i2, float f2) {
        float f3 = 1.0f - f2;
        return Color.argb((int) ((Color.alpha(i) * f3) + (Color.alpha(i2) * f2)), (int) ((Color.red(i) * f3) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f3) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f3) + (Color.blue(i2) * f2)));
    }

    private void b() {
        StaticLayout staticLayout;
        float f2 = this.E;
        g(this.j);
        CharSequence charSequence = this.y;
        if (charSequence != null && (staticLayout = this.V) != null) {
            this.Z = TextUtils.ellipsize(charSequence, this.H, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.Z;
        float fMeasureText = charSequence2 != null ? this.H.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iB = a.h.l.e.b(this.h, this.z ? 1 : 0);
        int i = iB & R.styleable.AppCompatTheme_tooltipForegroundColor;
        if (i == 48) {
            this.n = this.f7476e.top;
        } else if (i != 80) {
            this.n = this.f7476e.centerY() - ((this.H.descent() - this.H.ascent()) / 2.0f);
        } else {
            this.n = this.f7476e.bottom + this.H.ascent();
        }
        int i2 = iB & 8388615;
        if (i2 == 1) {
            this.p = this.f7476e.centerX() - (fMeasureText / 2.0f);
        } else if (i2 != 5) {
            this.p = this.f7476e.left;
        } else {
            this.p = this.f7476e.right - fMeasureText;
        }
        g(this.i);
        StaticLayout staticLayout2 = this.V;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        CharSequence charSequence3 = this.y;
        float fMeasureText2 = charSequence3 != null ? this.H.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout3 = this.V;
        if (staticLayout3 != null && this.a0 > 1 && !this.z) {
            fMeasureText2 = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.V;
        this.Y = staticLayout4 != null ? staticLayout4.getLineLeft(0) : 0.0f;
        int iB2 = a.h.l.e.b(this.g, this.z ? 1 : 0);
        int i3 = iB2 & R.styleable.AppCompatTheme_tooltipForegroundColor;
        if (i3 == 48) {
            this.m = this.f7475d.top;
        } else if (i3 != 80) {
            this.m = this.f7475d.centerY() - (height / 2.0f);
        } else {
            this.m = (this.f7475d.bottom - height) + this.H.descent();
        }
        int i4 = iB2 & 8388615;
        if (i4 == 1) {
            this.o = this.f7475d.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 != 5) {
            this.o = this.f7475d.left;
        } else {
            this.o = this.f7475d.right - fMeasureText2;
        }
        h();
        e0(f2);
    }

    private boolean c0(Typeface typeface) {
        b.d.a.d.y.a aVar = this.v;
        if (aVar != null) {
            aVar.c();
        }
        if (this.t == typeface) {
            return false;
        }
        this.t = typeface;
        return true;
    }

    private void d() {
        f(this.f7474c);
    }

    private boolean e(CharSequence charSequence) {
        return (G() ? a.h.j.e.f412d : a.h.j.e.f411c).a(charSequence, 0, charSequence.length());
    }

    private void e0(float f2) {
        g(f2);
        boolean z = b0 && this.D != 1.0f;
        this.A = z;
        if (z) {
            l();
        }
        u.d0(this.f7472a);
    }

    private void f(float f2) {
        E(f2);
        this.q = I(this.o, this.p, f2, this.J);
        this.r = I(this.m, this.n, f2, this.J);
        e0(I(this.i, this.j, f2, this.K));
        TimeInterpolator timeInterpolator = b.d.a.d.m.a.f2624b;
        P(1.0f - I(0.0f, 1.0f, 1.0f - f2, timeInterpolator));
        X(I(1.0f, 0.0f, f2, timeInterpolator));
        if (this.l != this.k) {
            this.H.setColor(a(v(), t(), f2));
        } else {
            this.H.setColor(t());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = this.T;
            float f4 = this.U;
            if (f3 != f4) {
                this.H.setLetterSpacing(I(f4, f3, f2, timeInterpolator));
            } else {
                this.H.setLetterSpacing(f3);
            }
        }
        this.H.setShadowLayer(I(this.P, this.L, f2, null), I(this.Q, this.M, f2, null), I(this.R, this.N, f2, null), a(u(this.S), u(this.O), f2));
        u.d0(this.f7472a);
    }

    private void g(float f2) {
        boolean z;
        float f3;
        boolean z2;
        if (this.x == null) {
            return;
        }
        float fWidth = this.f7476e.width();
        float fWidth2 = this.f7475d.width();
        if (F(f2, this.j)) {
            f3 = this.j;
            this.D = 1.0f;
            Typeface typeface = this.u;
            Typeface typeface2 = this.s;
            if (typeface != typeface2) {
                this.u = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f4 = this.i;
            Typeface typeface3 = this.u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.u = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (F(f2, f4)) {
                this.D = 1.0f;
            } else {
                this.D = f2 / this.i;
            }
            float f5 = this.j / this.i;
            fWidth = fWidth2 * f5 > fWidth ? Math.min(fWidth / f5, fWidth2) : fWidth2;
            f3 = f4;
            z2 = z;
        }
        if (fWidth > 0.0f) {
            z2 = this.E != f3 || this.G || z2;
            this.E = f3;
            this.G = false;
        }
        if (this.y == null || z2) {
            this.H.setTextSize(this.E);
            this.H.setTypeface(this.u);
            this.H.setLinearText(this.D != 1.0f);
            this.z = e(this.x);
            StaticLayout staticLayoutI = i(l0() ? this.a0 : 1, fWidth, this.z);
            this.V = staticLayoutI;
            this.y = staticLayoutI.getText();
        }
    }

    private void h() {
        Bitmap bitmap = this.B;
        if (bitmap != null) {
            bitmap.recycle();
            this.B = null;
        }
    }

    private StaticLayout i(int i, float f2, boolean z) {
        StaticLayout staticLayoutA;
        try {
            l lVarC = l.c(this.x, this.H, (int) f2);
            lVarC.e(TextUtils.TruncateAt.END);
            lVarC.g(z);
            lVarC.d(Layout.Alignment.ALIGN_NORMAL);
            lVarC.f(false);
            lVarC.h(i);
            staticLayoutA = lVarC.a();
        } catch (l.a e2) {
            Log.e("CollapsingTextHelper", e2.getCause().getMessage(), e2);
            staticLayoutA = null;
        }
        a.h.k.h.c(staticLayoutA);
        return staticLayoutA;
    }

    private void k(Canvas canvas, float f2, float f3) {
        int alpha = this.H.getAlpha();
        canvas.translate(f2, f3);
        float f4 = alpha;
        this.H.setAlpha((int) (this.X * f4));
        this.V.draw(canvas);
        this.H.setAlpha((int) (this.W * f4));
        int lineBaseline = this.V.getLineBaseline(0);
        CharSequence charSequence = this.Z;
        float f5 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f5, this.H);
        String strTrim = this.Z.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.H.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.V.getLineEnd(0), str.length()), 0.0f, f5, (Paint) this.H);
    }

    private void l() {
        if (this.B != null || this.f7475d.isEmpty() || TextUtils.isEmpty(this.y)) {
            return;
        }
        f(0.0f);
        int width = this.V.getWidth();
        int height = this.V.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.B = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.V.draw(new Canvas(this.B));
        if (this.C == null) {
            this.C = new Paint(3);
        }
    }

    private boolean l0() {
        return (this.a0 <= 1 || this.z || this.A) ? false : true;
    }

    private float q(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (c() / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.z ? this.f7476e.left : this.f7476e.right - c();
        }
        return this.z ? this.f7476e.right - c() : this.f7476e.left;
    }

    private float r(RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (c() / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.z ? rectF.left + c() : this.f7476e.right;
        }
        return this.z ? this.f7476e.right : rectF.left + c();
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.F;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.k);
    }

    public int A() {
        return this.a0;
    }

    public CharSequence B() {
        return this.x;
    }

    public final boolean H() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.l;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.k) != null && colorStateList.isStateful());
    }

    void J() {
        this.f7473b = this.f7476e.width() > 0 && this.f7476e.height() > 0 && this.f7475d.width() > 0 && this.f7475d.height() > 0;
    }

    public void K() {
        if (this.f7472a.getHeight() <= 0 || this.f7472a.getWidth() <= 0) {
            return;
        }
        b();
        d();
    }

    public void M(int i, int i2, int i3, int i4) {
        if (L(this.f7476e, i, i2, i3, i4)) {
            return;
        }
        this.f7476e.set(i, i2, i3, i4);
        this.G = true;
        J();
    }

    public void N(Rect rect) {
        M(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void O(int i) {
        b.d.a.d.y.d dVar = new b.d.a.d.y.d(this.f7472a.getContext(), i);
        ColorStateList colorStateList = dVar.f2667a;
        if (colorStateList != null) {
            this.l = colorStateList;
        }
        float f2 = dVar.k;
        if (f2 != 0.0f) {
            this.j = f2;
        }
        ColorStateList colorStateList2 = dVar.f2668b;
        if (colorStateList2 != null) {
            this.O = colorStateList2;
        }
        this.M = dVar.f2672f;
        this.N = dVar.g;
        this.L = dVar.h;
        this.T = dVar.j;
        b.d.a.d.y.a aVar = this.w;
        if (aVar != null) {
            aVar.c();
        }
        this.w = new b.d.a.d.y.a(new C0218a(), dVar.e());
        dVar.h(this.f7472a.getContext(), this.w);
        K();
    }

    public void Q(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            K();
        }
    }

    public void R(int i) {
        if (this.h != i) {
            this.h = i;
            K();
        }
    }

    public void S(Typeface typeface) {
        if (T(typeface)) {
            K();
        }
    }

    public void U(int i, int i2, int i3, int i4) {
        if (L(this.f7475d, i, i2, i3, i4)) {
            return;
        }
        this.f7475d.set(i, i2, i3, i4);
        this.G = true;
        J();
    }

    public void V(Rect rect) {
        U(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void W(int i) {
        b.d.a.d.y.d dVar = new b.d.a.d.y.d(this.f7472a.getContext(), i);
        ColorStateList colorStateList = dVar.f2667a;
        if (colorStateList != null) {
            this.k = colorStateList;
        }
        float f2 = dVar.k;
        if (f2 != 0.0f) {
            this.i = f2;
        }
        ColorStateList colorStateList2 = dVar.f2668b;
        if (colorStateList2 != null) {
            this.S = colorStateList2;
        }
        this.Q = dVar.f2672f;
        this.R = dVar.g;
        this.P = dVar.h;
        this.U = dVar.j;
        b.d.a.d.y.a aVar = this.v;
        if (aVar != null) {
            aVar.c();
        }
        this.v = new b.d.a.d.y.a(new b(), dVar.e());
        dVar.h(this.f7472a.getContext(), this.v);
        K();
    }

    public void Y(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            K();
        }
    }

    public void Z(int i) {
        if (this.g != i) {
            this.g = i;
            K();
        }
    }

    public void a0(float f2) {
        if (this.i != f2) {
            this.i = f2;
            K();
        }
    }

    public void b0(Typeface typeface) {
        if (c0(typeface)) {
            K();
        }
    }

    public float c() {
        if (this.x == null) {
            return 0.0f;
        }
        C(this.I);
        TextPaint textPaint = this.I;
        CharSequence charSequence = this.x;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void d0(float f2) {
        float fA = a.h.h.a.a(f2, 0.0f, 1.0f);
        if (fA != this.f7474c) {
            this.f7474c = fA;
            d();
        }
    }

    public void f0(int i) {
        if (i != this.a0) {
            this.a0 = i;
            h();
            K();
        }
    }

    public void g0(TimeInterpolator timeInterpolator) {
        this.J = timeInterpolator;
        K();
    }

    public final boolean h0(int[] iArr) {
        this.F = iArr;
        if (!H()) {
            return false;
        }
        K();
        return true;
    }

    public void i0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.x, charSequence)) {
            this.x = charSequence;
            this.y = null;
            h();
            K();
        }
    }

    public void j(Canvas canvas) {
        int iSave = canvas.save();
        if (this.y == null || !this.f7473b) {
            return;
        }
        boolean z = false;
        float lineLeft = (this.q + this.V.getLineLeft(0)) - (this.Y * 2.0f);
        this.H.setTextSize(this.E);
        float f2 = this.q;
        float f3 = this.r;
        if (this.A && this.B != null) {
            z = true;
        }
        float f4 = this.D;
        if (f4 != 1.0f) {
            canvas.scale(f4, f4, f2, f3);
        }
        if (z) {
            canvas.drawBitmap(this.B, f2, f3, this.C);
            canvas.restoreToCount(iSave);
            return;
        }
        if (l0()) {
            k(canvas, lineLeft, f3);
        } else {
            canvas.translate(f2, f3);
            this.V.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void j0(TimeInterpolator timeInterpolator) {
        this.K = timeInterpolator;
        K();
    }

    public void k0(Typeface typeface) {
        boolean zT = T(typeface);
        boolean zC0 = c0(typeface);
        if (zT || zC0) {
            K();
        }
    }

    public void m(RectF rectF, int i, int i2) {
        this.z = e(this.x);
        rectF.left = q(i, i2);
        rectF.top = this.f7476e.top;
        rectF.right = r(rectF, i, i2);
        rectF.bottom = this.f7476e.top + p();
    }

    public ColorStateList n() {
        return this.l;
    }

    public int o() {
        return this.h;
    }

    public float p() {
        C(this.I);
        return -this.I.ascent();
    }

    public Typeface s() {
        Typeface typeface = this.s;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int t() {
        return u(this.l);
    }

    public int w() {
        return this.g;
    }

    public float x() {
        D(this.I);
        return -this.I.ascent();
    }

    public Typeface y() {
        Typeface typeface = this.t;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float z() {
        return this.f7474c;
    }
}
