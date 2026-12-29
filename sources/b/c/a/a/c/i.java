package b.c.a.a.c;

import android.graphics.Paint;

/* JADX INFO: compiled from: YAxis.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends b.c.a.a.c.a {
    private a R;
    private boolean I = true;
    private boolean J = true;
    protected boolean K = false;
    protected boolean L = false;
    protected int M = -7829368;
    protected float N = 1.0f;
    protected float O = 10.0f;
    protected float P = 10.0f;
    private b Q = b.OUTSIDE_CHART;
    protected float S = 0.0f;
    protected float T = Float.POSITIVE_INFINITY;

    /* JADX INFO: compiled from: YAxis.java */
    public enum a {
        LEFT,
        RIGHT
    }

    /* JADX INFO: compiled from: YAxis.java */
    public enum b {
        OUTSIDE_CHART,
        INSIDE_CHART
    }

    public i(a aVar) {
        this.R = aVar;
        this.f2178c = 0.0f;
    }

    public a L() {
        return this.R;
    }

    public b M() {
        return this.Q;
    }

    public float N() {
        return this.T;
    }

    public float O() {
        return this.S;
    }

    public float P(Paint paint) {
        paint.setTextSize(this.f2180e);
        return b.c.a.a.i.i.a(paint, t()) + (e() * 2.0f);
    }

    public float Q(Paint paint) {
        paint.setTextSize(this.f2180e);
        float fD = b.c.a.a.i.i.d(paint, t()) + (d() * 2.0f);
        float fO = O();
        float fN = N();
        if (fO > 0.0f) {
            fO = b.c.a.a.i.i.e(fO);
        }
        if (fN > 0.0f && fN != Float.POSITIVE_INFINITY) {
            fN = b.c.a.a.i.i.e(fN);
        }
        if (fN <= 0.0d) {
            fN = fD;
        }
        return Math.max(fO, Math.min(fD, fN));
    }

    public float R() {
        return this.P;
    }

    public float S() {
        return this.O;
    }

    public int T() {
        return this.M;
    }

    public float U() {
        return this.N;
    }

    public boolean V() {
        return this.I;
    }

    public boolean W() {
        return this.J;
    }

    public boolean X() {
        return this.L;
    }

    public boolean Y() {
        return this.K;
    }

    public boolean Z() {
        return f() && y() && M() == b.OUTSIDE_CHART;
    }

    public void a0(b bVar) {
        this.Q = bVar;
    }

    public void b0(float f2) {
        this.O = f2;
    }

    @Override // b.c.a.a.c.a
    public void i(float f2, float f3) {
        if (this.D) {
            f2 = this.G;
        }
        if (this.E) {
            f3 = this.F;
        }
        float fAbs = Math.abs(f3 - f2);
        if (fAbs == 0.0f) {
            f3 += 1.0f;
            f2 -= 1.0f;
        }
        if (!this.D) {
            this.G = f2 - ((fAbs / 100.0f) * R());
        }
        if (!this.E) {
            this.F = f3 + ((fAbs / 100.0f) * S());
        }
        this.H = Math.abs(this.F - this.G);
    }
}
