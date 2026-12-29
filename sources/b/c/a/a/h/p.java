package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: YAxisRendererHorizontalBarChart.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends o {
    protected Path r;
    protected Path s;
    protected float[] t;

    public p(b.c.a.a.i.j jVar, b.c.a.a.c.i iVar, b.c.a.a.i.g gVar) {
        super(jVar, iVar, gVar);
        this.r = new Path();
        this.s = new Path();
        this.t = new float[4];
        this.g.setTextAlign(Paint.Align.LEFT);
    }

    @Override // b.c.a.a.h.a
    public void a(float f2, float f3, boolean z) {
        float f4;
        double d2;
        if (this.f2240a.g() > 10.0f && !this.f2240a.v()) {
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

    @Override // b.c.a.a.h.o
    protected void d(Canvas canvas, float f2, float[] fArr, float f3) {
        this.f2222e.setTypeface(this.h.c());
        this.f2222e.setTextSize(this.h.b());
        this.f2222e.setColor(this.h.a());
        int i = this.h.W() ? this.h.n : this.h.n - 1;
        for (int i2 = !this.h.V() ? 1 : 0; i2 < i; i2++) {
            canvas.drawText(this.h.m(i2), fArr[i2 * 2], f2 - f3, this.f2222e);
        }
    }

    @Override // b.c.a.a.h.o
    protected void e(Canvas canvas) {
        int iSave = canvas.save();
        this.n.set(this.f2240a.o());
        this.n.inset(-this.h.U(), 0.0f);
        canvas.clipRect(this.q);
        b.c.a.a.i.d dVarA = this.f2220c.a(0.0f, 0.0f);
        this.i.setColor(this.h.T());
        this.i.setStrokeWidth(this.h.U());
        Path path = this.r;
        path.reset();
        path.moveTo(((float) dVarA.f2247c) - 1.0f, this.f2240a.j());
        path.lineTo(((float) dVarA.f2247c) - 1.0f, this.f2240a.f());
        canvas.drawPath(path, this.i);
        canvas.restoreToCount(iSave);
    }

    @Override // b.c.a.a.h.o
    public RectF f() {
        this.k.set(this.f2240a.o());
        this.k.inset(-this.f2219b.q(), 0.0f);
        return this.k;
    }

    @Override // b.c.a.a.h.o
    protected float[] g() {
        int length = this.l.length;
        int i = this.h.n;
        if (length != i * 2) {
            this.l = new float[i * 2];
        }
        float[] fArr = this.l;
        for (int i2 = 0; i2 < fArr.length; i2 += 2) {
            fArr[i2] = this.h.l[i2 / 2];
        }
        this.f2220c.e(fArr);
        return fArr;
    }

    @Override // b.c.a.a.h.o
    protected Path h(Path path, int i, float[] fArr) {
        path.moveTo(fArr[i], this.f2240a.j());
        path.lineTo(fArr[i], this.f2240a.f());
        return path;
    }

    @Override // b.c.a.a.h.o
    public void i(Canvas canvas) {
        float f2;
        if (this.h.f() && this.h.y()) {
            float[] fArrG = g();
            this.f2222e.setTypeface(this.h.c());
            this.f2222e.setTextSize(this.h.b());
            this.f2222e.setColor(this.h.a());
            this.f2222e.setTextAlign(Paint.Align.CENTER);
            float fE = b.c.a.a.i.i.e(2.5f);
            float fA = b.c.a.a.i.i.a(this.f2222e, "Q");
            b.c.a.a.c.i.a aVarL = this.h.L();
            b.c.a.a.c.i.b bVarM = this.h.M();
            if (aVarL == b.c.a.a.c.i.a.LEFT) {
                f2 = (bVarM == b.c.a.a.c.i.b.OUTSIDE_CHART ? this.f2240a.j() : this.f2240a.j()) - fE;
            } else {
                f2 = (bVarM == b.c.a.a.c.i.b.OUTSIDE_CHART ? this.f2240a.f() : this.f2240a.f()) + fA + fE;
            }
            d(canvas, f2, fArrG, this.h.e());
        }
    }

    @Override // b.c.a.a.h.o
    public void j(Canvas canvas) {
        if (this.h.f() && this.h.w()) {
            this.f2223f.setColor(this.h.j());
            this.f2223f.setStrokeWidth(this.h.l());
            if (this.h.L() == b.c.a.a.c.i.a.LEFT) {
                canvas.drawLine(this.f2240a.h(), this.f2240a.j(), this.f2240a.i(), this.f2240a.j(), this.f2223f);
            } else {
                canvas.drawLine(this.f2240a.h(), this.f2240a.f(), this.f2240a.i(), this.f2240a.f(), this.f2223f);
            }
        }
    }

    @Override // b.c.a.a.h.o
    public void l(Canvas canvas) {
        List<b.c.a.a.c.g> listS = this.h.s();
        if (listS == null || listS.size() <= 0) {
            return;
        }
        float[] fArr = this.t;
        float f2 = 0.0f;
        fArr[0] = 0.0f;
        char c2 = 1;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        Path path = this.s;
        path.reset();
        int i = 0;
        while (i < listS.size()) {
            b.c.a.a.c.g gVar = listS.get(i);
            if (gVar.f()) {
                int iSave = canvas.save();
                this.q.set(this.f2240a.o());
                this.q.inset(-gVar.n(), f2);
                canvas.clipRect(this.q);
                fArr[0] = gVar.l();
                fArr[2] = gVar.l();
                this.f2220c.e(fArr);
                fArr[c2] = this.f2240a.j();
                fArr[3] = this.f2240a.f();
                path.moveTo(fArr[0], fArr[c2]);
                path.lineTo(fArr[2], fArr[3]);
                this.g.setStyle(Paint.Style.STROKE);
                this.g.setColor(gVar.m());
                this.g.setPathEffect(gVar.i());
                this.g.setStrokeWidth(gVar.n());
                canvas.drawPath(path, this.g);
                path.reset();
                String strJ = gVar.j();
                if (strJ != null && !strJ.equals(BuildConfig.FLAVOR)) {
                    this.g.setStyle(gVar.o());
                    this.g.setPathEffect(null);
                    this.g.setColor(gVar.a());
                    this.g.setTypeface(gVar.c());
                    this.g.setStrokeWidth(0.5f);
                    this.g.setTextSize(gVar.b());
                    float fN = gVar.n() + gVar.d();
                    float fE = b.c.a.a.i.i.e(2.0f) + gVar.e();
                    b.c.a.a.c.g.a aVarK = gVar.k();
                    if (aVarK == b.c.a.a.c.g.a.RIGHT_TOP) {
                        float fA = b.c.a.a.i.i.a(this.g, strJ);
                        this.g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strJ, fArr[0] + fN, this.f2240a.j() + fE + fA, this.g);
                    } else if (aVarK == b.c.a.a.c.g.a.RIGHT_BOTTOM) {
                        this.g.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText(strJ, fArr[0] + fN, this.f2240a.f() - fE, this.g);
                    } else if (aVarK == b.c.a.a.c.g.a.LEFT_TOP) {
                        this.g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strJ, fArr[0] - fN, this.f2240a.j() + fE + b.c.a.a.i.i.a(this.g, strJ), this.g);
                    } else {
                        this.g.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(strJ, fArr[0] - fN, this.f2240a.f() - fE, this.g);
                    }
                }
                canvas.restoreToCount(iSave);
            }
            i++;
            f2 = 0.0f;
            c2 = 1;
        }
    }
}
