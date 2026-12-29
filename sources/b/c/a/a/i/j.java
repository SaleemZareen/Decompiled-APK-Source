package b.c.a.a.i;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: compiled from: ViewPortHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Matrix f2271a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected RectF f2272b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f2273c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f2274d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2275e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2276f = Float.MAX_VALUE;
    private float g = 1.0f;
    private float h = Float.MAX_VALUE;
    private float i = 1.0f;
    private float j = 1.0f;
    private float k = 0.0f;
    private float l = 0.0f;
    private float m = 0.0f;
    private float n = 0.0f;
    protected Matrix o = new Matrix();
    protected final float[] p = new float[9];

    public boolean A(float f2) {
        return this.f2272b.right >= (((float) ((int) (f2 * 100.0f))) / 100.0f) - 1.0f;
    }

    public boolean B(float f2) {
        return this.f2272b.top <= f2;
    }

    public boolean C(float f2) {
        return z(f2) && A(f2);
    }

    public boolean D(float f2) {
        return B(f2) && y(f2);
    }

    public void E(Matrix matrix, RectF rectF) {
        float fHeight;
        matrix.getValues(this.p);
        float[] fArr = this.p;
        float f2 = fArr[2];
        float f3 = fArr[0];
        float f4 = fArr[5];
        float f5 = fArr[4];
        this.i = Math.min(Math.max(this.g, f3), this.h);
        this.j = Math.min(Math.max(this.f2275e, f5), this.f2276f);
        float fWidth = 0.0f;
        if (rectF != null) {
            fWidth = rectF.width();
            fHeight = rectF.height();
        } else {
            fHeight = 0.0f;
        }
        this.k = Math.min(Math.max(f2, ((-fWidth) * (this.i - 1.0f)) - this.m), this.m);
        float fMax = Math.max(Math.min(f4, (fHeight * (this.j - 1.0f)) + this.n), -this.n);
        this.l = fMax;
        float[] fArr2 = this.p;
        fArr2[2] = this.k;
        fArr2[0] = this.i;
        fArr2[5] = fMax;
        fArr2[4] = this.j;
        matrix.setValues(fArr2);
    }

    public float F() {
        return this.f2274d - this.f2272b.bottom;
    }

    public float G() {
        return this.f2272b.left;
    }

    public float H() {
        return this.f2273c - this.f2272b.right;
    }

    public float I() {
        return this.f2272b.top;
    }

    public Matrix J(Matrix matrix, View view, boolean z) {
        this.f2271a.set(matrix);
        E(this.f2271a, this.f2272b);
        if (z) {
            view.invalidate();
        }
        matrix.set(this.f2271a);
        return matrix;
    }

    public void K(float f2, float f3, float f4, float f5) {
        this.f2272b.set(f2, f3, this.f2273c - f4, this.f2274d - f5);
    }

    public void L(float f2, float f3) {
        float fG = G();
        float fI = I();
        float fH = H();
        float F = F();
        this.f2274d = f3;
        this.f2273c = f2;
        K(fG, fI, fH, F);
    }

    public void M(float f2) {
        this.m = i.e(f2);
    }

    public void N(float f2) {
        this.n = i.e(f2);
    }

    public void O(float f2) {
        if (f2 == 0.0f) {
            f2 = Float.MAX_VALUE;
        }
        this.h = f2;
        E(this.f2271a, this.f2272b);
    }

    public void P(float f2) {
        if (f2 == 0.0f) {
            f2 = Float.MAX_VALUE;
        }
        this.f2276f = f2;
        E(this.f2271a, this.f2272b);
    }

    public void Q(float f2) {
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        this.g = f2;
        E(this.f2271a, this.f2272b);
    }

    public void R(float f2) {
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        this.f2275e = f2;
        E(this.f2271a, this.f2272b);
    }

    public void S(float f2, float f3, float f4, float f5, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f2271a);
        matrix.postScale(f2, f3, f4, f5);
    }

    public boolean a() {
        return this.i < this.h;
    }

    public boolean b() {
        return this.j < this.f2276f;
    }

    public boolean c() {
        return this.i > this.g;
    }

    public boolean d() {
        return this.j > this.f2275e;
    }

    public void e(float[] fArr, View view) {
        Matrix matrix = this.o;
        matrix.reset();
        matrix.set(this.f2271a);
        matrix.postTranslate(-(fArr[0] - G()), -(fArr[1] - I()));
        J(matrix, view, true);
    }

    public float f() {
        return this.f2272b.bottom;
    }

    public float g() {
        return this.f2272b.height();
    }

    public float h() {
        return this.f2272b.left;
    }

    public float i() {
        return this.f2272b.right;
    }

    public float j() {
        return this.f2272b.top;
    }

    public float k() {
        return this.f2272b.width();
    }

    public float l() {
        return this.f2274d;
    }

    public float m() {
        return this.f2273c;
    }

    public e n() {
        return e.c(this.f2272b.centerX(), this.f2272b.centerY());
    }

    public RectF o() {
        return this.f2272b;
    }

    public Matrix p() {
        return this.f2271a;
    }

    public float q() {
        return this.i;
    }

    public float r() {
        return this.j;
    }

    public float s() {
        return Math.min(this.f2272b.width(), this.f2272b.height());
    }

    public boolean t() {
        return this.m <= 0.0f && this.n <= 0.0f;
    }

    public boolean u() {
        return v() && w();
    }

    public boolean v() {
        float f2 = this.i;
        float f3 = this.g;
        return f2 <= f3 && f3 <= 1.0f;
    }

    public boolean w() {
        float f2 = this.j;
        float f3 = this.f2275e;
        return f2 <= f3 && f3 <= 1.0f;
    }

    public boolean x(float f2, float f3) {
        return C(f2) && D(f3);
    }

    public boolean y(float f2) {
        return this.f2272b.bottom >= ((float) ((int) (f2 * 100.0f))) / 100.0f;
    }

    public boolean z(float f2) {
        return this.f2272b.left <= f2 + 1.0f;
    }
}
