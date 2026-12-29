package b.c.a.a.h;

import android.graphics.Paint;

/* JADX INFO: compiled from: AxisRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b.c.a.a.c.a f2219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b.c.a.a.i.g f2220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f2221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f2222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint f2223f;
    protected Paint g;

    public a(b.c.a.a.i.j jVar, b.c.a.a.i.g gVar, b.c.a.a.c.a aVar) {
        super(jVar);
        this.f2220c = gVar;
        this.f2219b = aVar;
        if (this.f2240a != null) {
            this.f2222e = new Paint(1);
            Paint paint = new Paint();
            this.f2221d = paint;
            paint.setColor(-7829368);
            this.f2221d.setStrokeWidth(1.0f);
            this.f2221d.setStyle(Paint.Style.STROKE);
            this.f2221d.setAlpha(90);
            Paint paint2 = new Paint();
            this.f2223f = paint2;
            paint2.setColor(-16777216);
            this.f2223f.setStrokeWidth(1.0f);
            this.f2223f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint(1);
            this.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
        }
    }

    public void a(float f2, float f3, boolean z) {
        float f4;
        double d2;
        b.c.a.a.i.j jVar = this.f2240a;
        if (jVar != null && jVar.k() > 10.0f && !this.f2240a.w()) {
            b.c.a.a.i.d dVarB = this.f2220c.b(this.f2240a.h(), this.f2240a.j());
            b.c.a.a.i.d dVarB2 = this.f2220c.b(this.f2240a.h(), this.f2240a.f());
            if (z) {
                f4 = (float) dVarB.f2248d;
                d2 = dVarB2.f2248d;
            } else {
                f4 = (float) dVarB2.f2248d;
                d2 = dVarB.f2248d;
            }
            b.c.a.a.i.d.c(dVarB);
            b.c.a.a.i.d.c(dVarB2);
            f2 = f4;
            f3 = (float) d2;
        }
        b(f2, f3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    protected void b(float f2, float f3) {
        double dCeil;
        double dW;
        float f4 = f2;
        int iR = this.f2219b.r();
        double dAbs = Math.abs(f3 - f4);
        if (iR == 0 || dAbs <= 0.0d || Double.isInfinite(dAbs)) {
            b.c.a.a.c.a aVar = this.f2219b;
            aVar.l = new float[0];
            aVar.m = new float[0];
            aVar.n = 0;
            return;
        }
        double d2 = iR;
        Double.isNaN(dAbs);
        Double.isNaN(d2);
        double dY = b.c.a.a.i.i.y(dAbs / d2);
        if (this.f2219b.B() && dY < this.f2219b.n()) {
            dY = this.f2219b.n();
        }
        double dY2 = b.c.a.a.i.i.y(Math.pow(10.0d, (int) Math.log10(dY)));
        Double.isNaN(dY2);
        if (((int) (dY / dY2)) > 5) {
            Double.isNaN(dY2);
            dY = Math.floor(dY2 * 10.0d);
        }
        int iV = this.f2219b.v();
        if (this.f2219b.A()) {
            dY = ((float) dAbs) / (iR - 1);
            b.c.a.a.c.a aVar2 = this.f2219b;
            aVar2.n = iR;
            if (aVar2.l.length < iR) {
                aVar2.l = new float[iR];
            }
            for (int i = 0; i < iR; i++) {
                this.f2219b.l[i] = f4;
                double d3 = f4;
                Double.isNaN(d3);
                Double.isNaN(dY);
                f4 = (float) (d3 + dY);
            }
        } else {
            if (dY == 0.0d) {
                dCeil = 0.0d;
            } else {
                double d4 = f4;
                Double.isNaN(d4);
                dCeil = Math.ceil(d4 / dY) * dY;
            }
            if (this.f2219b.v()) {
                dCeil -= dY;
            }
            if (dY == 0.0d) {
                dW = 0.0d;
            } else {
                double d5 = f3;
                Double.isNaN(d5);
                dW = b.c.a.a.i.i.w(Math.floor(d5 / dY) * dY);
            }
            if (dY != 0.0d) {
                double d6 = dCeil;
                iV = iV;
                while (d6 <= dW) {
                    d6 += dY;
                    iV++;
                }
            }
            b.c.a.a.c.a aVar3 = this.f2219b;
            aVar3.n = iV;
            if (aVar3.l.length < iV) {
                aVar3.l = new float[iV];
            }
            for (int i2 = 0; i2 < iV; i2++) {
                if (dCeil == 0.0d) {
                    dCeil = 0.0d;
                }
                this.f2219b.l[i2] = (float) dCeil;
                dCeil += dY;
            }
            iR = iV;
        }
        if (dY < 1.0d) {
            this.f2219b.o = (int) Math.ceil(-Math.log10(dY));
        } else {
            this.f2219b.o = 0;
        }
        if (this.f2219b.v()) {
            b.c.a.a.c.a aVar4 = this.f2219b;
            if (aVar4.m.length < iR) {
                aVar4.m = new float[iR];
            }
            float f5 = ((float) dY) / 2.0f;
            for (int i3 = 0; i3 < iR; i3++) {
                b.c.a.a.c.a aVar5 = this.f2219b;
                aVar5.m[i3] = aVar5.l[i3] + f5;
            }
        }
    }

    public Paint c() {
        return this.f2222e;
    }
}
