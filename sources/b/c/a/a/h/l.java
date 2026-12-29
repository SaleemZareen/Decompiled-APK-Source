package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: XAxisRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends a {
    protected b.c.a.a.c.h h;
    protected Path i;
    protected float[] j;
    protected RectF k;
    protected float[] l;
    protected RectF m;
    float[] n;
    private Path o;

    public l(b.c.a.a.i.j jVar, b.c.a.a.c.h hVar, b.c.a.a.i.g gVar) {
        super(jVar, gVar, hVar);
        this.i = new Path();
        this.j = new float[2];
        this.k = new RectF();
        this.l = new float[2];
        this.m = new RectF();
        this.n = new float[4];
        this.o = new Path();
        this.h = hVar;
        this.f2222e.setColor(-16777216);
        this.f2222e.setTextAlign(Paint.Align.CENTER);
        this.f2222e.setTextSize(b.c.a.a.i.i.e(10.0f));
    }

    @Override // b.c.a.a.h.a
    public void a(float f2, float f3, boolean z) {
        float f4;
        double d2;
        if (this.f2240a.k() > 10.0f && !this.f2240a.v()) {
            b.c.a.a.i.d dVarB = this.f2220c.b(this.f2240a.h(), this.f2240a.j());
            b.c.a.a.i.d dVarB2 = this.f2220c.b(this.f2240a.i(), this.f2240a.j());
            if (z) {
                f4 = (float) dVarB2.f2247c;
                d2 = dVarB.f2247c;
            } else {
                f4 = (float) dVarB.f2247c;
                d2 = dVarB2.f2247c;
            }
            b.c.a.a.i.d.c(dVarB);
            b.c.a.a.i.d.c(dVarB2);
            f2 = f4;
            f3 = (float) d2;
        }
        b(f2, f3);
    }

    @Override // b.c.a.a.h.a
    protected void b(float f2, float f3) {
        super.b(f2, f3);
        d();
    }

    protected void d() {
        String strT = this.h.t();
        this.f2222e.setTypeface(this.h.c());
        this.f2222e.setTextSize(this.h.b());
        b.c.a.a.i.b bVarB = b.c.a.a.i.i.b(this.f2222e, strT);
        float f2 = bVarB.f2244c;
        float fA = b.c.a.a.i.i.a(this.f2222e, "Q");
        b.c.a.a.i.b bVarT = b.c.a.a.i.i.t(f2, fA, this.h.L());
        this.h.I = Math.round(f2);
        this.h.J = Math.round(fA);
        this.h.K = Math.round(bVarT.f2244c);
        this.h.L = Math.round(bVarT.f2245d);
        b.c.a.a.i.b.c(bVarT);
        b.c.a.a.i.b.c(bVarB);
    }

    protected void e(Canvas canvas, float f2, float f3, Path path) {
        path.moveTo(f2, this.f2240a.f());
        path.lineTo(f2, this.f2240a.j());
        canvas.drawPath(path, this.f2221d);
        path.reset();
    }

    protected void f(Canvas canvas, String str, float f2, float f3, b.c.a.a.i.e eVar, float f4) {
        b.c.a.a.i.i.g(canvas, str, f2, f3, this.f2222e, eVar, f4);
    }

    protected void g(Canvas canvas, float f2, b.c.a.a.i.e eVar) {
        float fL = this.h.L();
        boolean zV = this.h.v();
        int i = this.h.n * 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2 += 2) {
            if (zV) {
                fArr[i2] = this.h.m[i2 / 2];
            } else {
                fArr[i2] = this.h.l[i2 / 2];
            }
        }
        this.f2220c.e(fArr);
        for (int i3 = 0; i3 < i; i3 += 2) {
            float fD = fArr[i3];
            if (this.f2240a.C(fD)) {
                b.c.a.a.d.c cVarU = this.h.u();
                b.c.a.a.c.h hVar = this.h;
                String strA = cVarU.a(hVar.l[i3 / 2], hVar);
                if (this.h.N()) {
                    int i4 = this.h.n;
                    if (i3 == i4 - 1 && i4 > 1) {
                        float fD2 = b.c.a.a.i.i.d(this.f2222e, strA);
                        if (fD2 > this.f2240a.H() * 2.0f && fD + fD2 > this.f2240a.m()) {
                            fD -= fD2 / 2.0f;
                        }
                    } else if (i3 == 0) {
                        fD += b.c.a.a.i.i.d(this.f2222e, strA) / 2.0f;
                    }
                }
                f(canvas, strA, fD, f2, eVar, fL);
            }
        }
    }

    public RectF h() {
        this.k.set(this.f2240a.o());
        this.k.inset(-this.f2219b.q(), 0.0f);
        return this.k;
    }

    public void i(Canvas canvas) {
        if (this.h.f() && this.h.y()) {
            float fE = this.h.e();
            this.f2222e.setTypeface(this.h.c());
            this.f2222e.setTextSize(this.h.b());
            this.f2222e.setColor(this.h.a());
            b.c.a.a.i.e eVarC = b.c.a.a.i.e.c(0.0f, 0.0f);
            if (this.h.M() == b.c.a.a.c.h.a.TOP) {
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 1.0f;
                g(canvas, this.f2240a.j() - fE, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.TOP_INSIDE) {
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 1.0f;
                g(canvas, this.f2240a.j() + fE + this.h.L, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.BOTTOM) {
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 0.0f;
                g(canvas, this.f2240a.f() + fE, eVarC);
            } else if (this.h.M() == b.c.a.a.c.h.a.BOTTOM_INSIDE) {
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 0.0f;
                g(canvas, (this.f2240a.f() - fE) - this.h.L, eVarC);
            } else {
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 1.0f;
                g(canvas, this.f2240a.j() - fE, eVarC);
                eVarC.f2250c = 0.5f;
                eVarC.f2251d = 0.0f;
                g(canvas, this.f2240a.f() + fE, eVarC);
            }
            b.c.a.a.i.e.e(eVarC);
        }
    }

    public void j(Canvas canvas) {
        if (this.h.w() && this.h.f()) {
            this.f2223f.setColor(this.h.j());
            this.f2223f.setStrokeWidth(this.h.l());
            this.f2223f.setPathEffect(this.h.k());
            if (this.h.M() == b.c.a.a.c.h.a.TOP || this.h.M() == b.c.a.a.c.h.a.TOP_INSIDE || this.h.M() == b.c.a.a.c.h.a.BOTH_SIDED) {
                canvas.drawLine(this.f2240a.h(), this.f2240a.j(), this.f2240a.i(), this.f2240a.j(), this.f2223f);
            }
            if (this.h.M() == b.c.a.a.c.h.a.BOTTOM || this.h.M() == b.c.a.a.c.h.a.BOTTOM_INSIDE || this.h.M() == b.c.a.a.c.h.a.BOTH_SIDED) {
                canvas.drawLine(this.f2240a.h(), this.f2240a.f(), this.f2240a.i(), this.f2240a.f(), this.f2223f);
            }
        }
    }

    public void k(Canvas canvas) {
        if (this.h.x() && this.h.f()) {
            int iSave = canvas.save();
            canvas.clipRect(h());
            if (this.j.length != this.f2219b.n * 2) {
                this.j = new float[this.h.n * 2];
            }
            float[] fArr = this.j;
            for (int i = 0; i < fArr.length; i += 2) {
                float[] fArr2 = this.h.l;
                int i2 = i / 2;
                fArr[i] = fArr2[i2];
                fArr[i + 1] = fArr2[i2];
            }
            this.f2220c.e(fArr);
            o();
            Path path = this.i;
            path.reset();
            for (int i3 = 0; i3 < fArr.length; i3 += 2) {
                e(canvas, fArr[i3], fArr[i3 + 1], path);
            }
            canvas.restoreToCount(iSave);
        }
    }

    public void l(Canvas canvas, b.c.a.a.c.g gVar, float[] fArr, float f2) {
        String strJ = gVar.j();
        if (strJ == null || strJ.equals(BuildConfig.FLAVOR)) {
            return;
        }
        this.g.setStyle(gVar.o());
        this.g.setPathEffect(null);
        this.g.setColor(gVar.a());
        this.g.setStrokeWidth(0.5f);
        this.g.setTextSize(gVar.b());
        float fN = gVar.n() + gVar.d();
        b.c.a.a.c.g.a aVarK = gVar.k();
        if (aVarK == b.c.a.a.c.g.a.RIGHT_TOP) {
            float fA = b.c.a.a.i.i.a(this.g, strJ);
            this.g.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(strJ, fArr[0] + fN, this.f2240a.j() + f2 + fA, this.g);
        } else if (aVarK == b.c.a.a.c.g.a.RIGHT_BOTTOM) {
            this.g.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(strJ, fArr[0] + fN, this.f2240a.f() - f2, this.g);
        } else if (aVarK != b.c.a.a.c.g.a.LEFT_TOP) {
            this.g.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(strJ, fArr[0] - fN, this.f2240a.f() - f2, this.g);
        } else {
            this.g.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(strJ, fArr[0] - fN, this.f2240a.j() + f2 + b.c.a.a.i.i.a(this.g, strJ), this.g);
        }
    }

    public void m(Canvas canvas, b.c.a.a.c.g gVar, float[] fArr) {
        float[] fArr2 = this.n;
        fArr2[0] = fArr[0];
        fArr2[1] = this.f2240a.j();
        float[] fArr3 = this.n;
        fArr3[2] = fArr[0];
        fArr3[3] = this.f2240a.f();
        this.o.reset();
        Path path = this.o;
        float[] fArr4 = this.n;
        path.moveTo(fArr4[0], fArr4[1]);
        Path path2 = this.o;
        float[] fArr5 = this.n;
        path2.lineTo(fArr5[2], fArr5[3]);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setColor(gVar.m());
        this.g.setStrokeWidth(gVar.n());
        this.g.setPathEffect(gVar.i());
        canvas.drawPath(this.o, this.g);
    }

    public void n(Canvas canvas) {
        List<b.c.a.a.c.g> listS = this.h.s();
        if (listS == null || listS.size() <= 0) {
            return;
        }
        float[] fArr = this.l;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        for (int i = 0; i < listS.size(); i++) {
            b.c.a.a.c.g gVar = listS.get(i);
            if (gVar.f()) {
                int iSave = canvas.save();
                this.m.set(this.f2240a.o());
                this.m.inset(-gVar.n(), 0.0f);
                canvas.clipRect(this.m);
                fArr[0] = gVar.l();
                fArr[1] = 0.0f;
                this.f2220c.e(fArr);
                m(canvas, gVar, fArr);
                l(canvas, gVar, fArr, gVar.e() + 2.0f);
                canvas.restoreToCount(iSave);
            }
        }
    }

    protected void o() {
        this.f2221d.setColor(this.h.o());
        this.f2221d.setStrokeWidth(this.h.q());
        this.f2221d.setPathEffect(this.h.p());
    }
}
