package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.mikephil.charting.charts.BarChart;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: XAxisRendererHorizontalBarChart.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends l {
    protected Path p;

    public m(b.c.a.a.i.j jVar, b.c.a.a.c.h hVar, b.c.a.a.i.g gVar, BarChart barChart) {
        super(jVar, hVar, gVar);
        this.p = new Path();
    }

    @Override // b.c.a.a.h.l, b.c.a.a.h.a
    public void a(float f2, float f3, boolean z) {
        float f4;
        double d2;
        if (this.f2240a.k() > 10.0f && !this.f2240a.w()) {
            b.c.a.a.i.d dVarB = this.f2220c.b(this.f2240a.h(), this.f2240a.f());
            b.c.a.a.i.d dVarB2 = this.f2220c.b(this.f2240a.h(), this.f2240a.j());
            if (z) {
                f4 = (float) dVarB2.f2248d;
                d2 = dVarB.f2248d;
            } else {
                f4 = (float) dVarB.f2248d;
                d2 = dVarB2.f2248d;
            }
            b.c.a.a.i.d.c(dVarB);
            b.c.a.a.i.d.c(dVarB2);
            f2 = f4;
            f3 = (float) d2;
        }
        b(f2, f3);
    }

    @Override // b.c.a.a.h.l
    protected void d() {
        this.f2222e.setTypeface(this.h.c());
        this.f2222e.setTextSize(this.h.b());
        b.c.a.a.i.b bVarB = b.c.a.a.i.i.b(this.f2222e, this.h.t());
        float fD = (int) (bVarB.f2244c + (this.h.d() * 3.5f));
        float f2 = bVarB.f2245d;
        b.c.a.a.i.b bVarT = b.c.a.a.i.i.t(bVarB.f2244c, f2, this.h.L());
        this.h.I = Math.round(fD);
        this.h.J = Math.round(f2);
        b.c.a.a.c.h hVar = this.h;
        hVar.K = (int) (bVarT.f2244c + (hVar.d() * 3.5f));
        this.h.L = Math.round(bVarT.f2245d);
        b.c.a.a.i.b.c(bVarT);
    }

    @Override // b.c.a.a.h.l
    protected void e(Canvas canvas, float f2, float f3, Path path) {
        path.moveTo(this.f2240a.i(), f3);
        path.lineTo(this.f2240a.h(), f3);
        canvas.drawPath(path, this.f2221d);
        path.reset();
    }

    @Override // b.c.a.a.h.l
    protected void g(Canvas canvas, float f2, b.c.a.a.i.e eVar) {
        float fL = this.h.L();
        boolean zV = this.h.v();
        int i = this.h.n * 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2 += 2) {
            if (zV) {
                fArr[i2 + 1] = this.h.m[i2 / 2];
            } else {
                fArr[i2 + 1] = this.h.l[i2 / 2];
            }
        }
        this.f2220c.e(fArr);
        for (int i3 = 0; i3 < i; i3 += 2) {
            float f3 = fArr[i3 + 1];
            if (this.f2240a.D(f3)) {
                b.c.a.a.d.c cVarU = this.h.u();
                b.c.a.a.c.h hVar = this.h;
                f(canvas, cVarU.a(hVar.l[i3 / 2], hVar), f2, f3, eVar, fL);
            }
        }
    }

    @Override // b.c.a.a.h.l
    public RectF h() {
        this.k.set(this.f2240a.o());
        this.k.inset(0.0f, -this.f2219b.q());
        return this.k;
    }

    @Override // b.c.a.a.h.l
    public void i(Canvas canvas) {
        if (this.h.f() && this.h.y()) {
            float fD = this.h.d();
            this.f2222e.setTypeface(this.h.c());
            this.f2222e.setTextSize(this.h.b());
            this.f2222e.setColor(this.h.a());
            b.c.a.a.i.e eVarC = b.c.a.a.i.e.c(0.0f, 0.0f);
            if (this.h.M() == b.c.a.a.c.h.a.TOP) {
                eVarC.f2250c = 0.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.i() + fD, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.TOP_INSIDE) {
                eVarC.f2250c = 1.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.i() - fD, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.BOTTOM) {
                eVarC.f2250c = 1.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.h() - fD, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.BOTTOM_INSIDE) {
                eVarC.f2250c = 1.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.h() + fD, eVarC);
            } else {
                eVarC.f2250c = 0.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.i() + fD, eVarC);
                eVarC.f2250c = 1.0f;
                eVarC.f2251d = 0.5f;
                g(canvas, this.f2240a.h() - fD, eVarC);
            }
            b.c.a.a.i.e.e(eVarC);
        }
    }

    @Override // b.c.a.a.h.l
    public void j(Canvas canvas) {
        if (this.h.w() && this.h.f()) {
            this.f2223f.setColor(this.h.j());
            this.f2223f.setStrokeWidth(this.h.l());
            if (this.h.M() == b.c.a.a.c.h.a.TOP || this.h.M() == b.c.a.a.c.h.a.TOP_INSIDE || this.h.M() == b.c.a.a.c.h.a.BOTH_SIDED) {
                canvas.drawLine(this.f2240a.i(), this.f2240a.j(), this.f2240a.i(), this.f2240a.f(), this.f2223f);
            }
            if (this.h.M() == b.c.a.a.c.h.a.BOTTOM || this.h.M() == b.c.a.a.c.h.a.BOTTOM_INSIDE || this.h.M() == b.c.a.a.c.h.a.BOTH_SIDED) {
                canvas.drawLine(this.f2240a.h(), this.f2240a.j(), this.f2240a.h(), this.f2240a.f(), this.f2223f);
            }
        }
    }

    @Override // b.c.a.a.h.l
    public void n(Canvas canvas) {
        List<b.c.a.a.c.g> listS = this.h.s();
        if (listS == null || listS.size() <= 0) {
            return;
        }
        float[] fArr = this.l;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Path path = this.p;
        path.reset();
        for (int i = 0; i < listS.size(); i++) {
            b.c.a.a.c.g gVar = listS.get(i);
            if (gVar.f()) {
                int iSave = canvas.save();
                this.m.set(this.f2240a.o());
                this.m.inset(0.0f, -gVar.n());
                canvas.clipRect(this.m);
                this.g.setStyle(Paint.Style.STROKE);
                this.g.setColor(gVar.m());
                this.g.setStrokeWidth(gVar.n());
                this.g.setPathEffect(gVar.i());
                fArr[1] = gVar.l();
                this.f2220c.e(fArr);
                path.moveTo(this.f2240a.h(), fArr[1]);
                path.lineTo(this.f2240a.i(), fArr[1]);
                canvas.drawPath(path, this.g);
                path.reset();
                String strJ = gVar.j();
                if (strJ != null && !strJ.equals(BuildConfig.FLAVOR)) {
                    this.g.setStyle(gVar.o());
                    this.g.setPathEffect(null);
                    this.g.setColor(gVar.a());
                    this.g.setStrokeWidth(0.5f);
                    this.g.setTextSize(gVar.b());
                    float fA = b.c.a.a.i.i.a(this.g, strJ);
                    float fE = b.c.a.a.i.i.e(4.0f) + gVar.d();
                    float fN = gVar.n() + fA + gVar.e();
                    b.c.a.a.c.g.a aVarK = gVar.k();
                    if (aVarK == b.c.a.a.c.g.a.RIGHT_TOP) {
                        this.g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strJ, this.f2240a.i() - fE, (fArr[1] - fN) + fA, this.g);
                    } else if (aVarK == b.c.a.a.c.g.a.RIGHT_BOTTOM) {
                        this.g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strJ, this.f2240a.i() - fE, fArr[1] + fN, this.g);
                    } else if (aVarK == b.c.a.a.c.g.a.LEFT_TOP) {
                        this.g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strJ, this.f2240a.h() + fE, (fArr[1] - fN) + fA, this.g);
                    } else {
                        this.g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strJ, this.f2240a.G() + fE, fArr[1] + fN, this.g);
                    }
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
