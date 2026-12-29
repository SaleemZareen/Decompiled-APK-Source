package b.c.a.a.i;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: compiled from: Transformer.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected j f2262c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Matrix f2260a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Matrix f2261b = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Matrix f2263d = new Matrix();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float[] f2264e = new float[2];

    public g(j jVar) {
        new Matrix();
        new Matrix();
        this.f2262c = jVar;
    }

    public d a(float f2, float f3) {
        float[] fArr = this.f2264e;
        fArr[0] = f2;
        fArr[1] = f3;
        e(fArr);
        float[] fArr2 = this.f2264e;
        return d.b(fArr2[0], fArr2[1]);
    }

    public d b(float f2, float f3) {
        d dVarB = d.b(0.0d, 0.0d);
        c(f2, f3, dVarB);
        return dVarB;
    }

    public void c(float f2, float f3, d dVar) {
        float[] fArr = this.f2264e;
        fArr[0] = f2;
        fArr[1] = f3;
        d(fArr);
        float[] fArr2 = this.f2264e;
        dVar.f2247c = fArr2[0];
        dVar.f2248d = fArr2[1];
    }

    public void d(float[] fArr) {
        Matrix matrix = this.f2263d;
        matrix.reset();
        this.f2261b.invert(matrix);
        matrix.mapPoints(fArr);
        this.f2262c.p().invert(matrix);
        matrix.mapPoints(fArr);
        this.f2260a.invert(matrix);
        matrix.mapPoints(fArr);
    }

    public void e(float[] fArr) {
        this.f2260a.mapPoints(fArr);
        this.f2262c.p().mapPoints(fArr);
        this.f2261b.mapPoints(fArr);
    }

    public void f(boolean z) {
        this.f2261b.reset();
        if (!z) {
            this.f2261b.postTranslate(this.f2262c.G(), this.f2262c.l() - this.f2262c.F());
        } else {
            this.f2261b.setTranslate(this.f2262c.G(), -this.f2262c.I());
            this.f2261b.postScale(1.0f, -1.0f);
        }
    }

    public void g(float f2, float f3, float f4, float f5) {
        float fK = this.f2262c.k() / f3;
        float fG = this.f2262c.g() / f4;
        if (Float.isInfinite(fK)) {
            fK = 0.0f;
        }
        if (Float.isInfinite(fG)) {
            fG = 0.0f;
        }
        this.f2260a.reset();
        this.f2260a.postTranslate(-f2, -f5);
        this.f2260a.postScale(fK, -fG);
    }

    public void h(RectF rectF, float f2) {
        rectF.top *= f2;
        rectF.bottom *= f2;
        this.f2260a.mapRect(rectF);
        this.f2262c.p().mapRect(rectF);
        this.f2261b.mapRect(rectF);
    }

    public void i(RectF rectF, float f2) {
        rectF.left *= f2;
        rectF.right *= f2;
        this.f2260a.mapRect(rectF);
        this.f2262c.p().mapRect(rectF);
        this.f2261b.mapRect(rectF);
    }

    public void j(RectF rectF) {
        this.f2260a.mapRect(rectF);
        this.f2262c.p().mapRect(rectF);
        this.f2261b.mapRect(rectF);
    }
}
