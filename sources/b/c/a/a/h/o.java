package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: YAxisRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends a {
    protected b.c.a.a.c.i h;
    protected Paint i;
    protected Path j;
    protected RectF k;
    protected float[] l;
    protected Path m;
    protected RectF n;
    protected Path o;
    protected float[] p;
    protected RectF q;

    public o(b.c.a.a.i.j jVar, b.c.a.a.c.i iVar, b.c.a.a.i.g gVar) {
        super(jVar, gVar, iVar);
        this.j = new Path();
        this.k = new RectF();
        this.l = new float[2];
        this.m = new Path();
        this.n = new RectF();
        this.o = new Path();
        this.p = new float[2];
        this.q = new RectF();
        this.h = iVar;
        if (this.f2240a != null) {
            this.f2222e.setColor(-16777216);
            this.f2222e.setTextSize(b.c.a.a.i.i.e(10.0f));
            Paint paint = new Paint(1);
            this.i = paint;
            paint.setColor(-7829368);
            this.i.setStrokeWidth(1.0f);
            this.i.setStyle(Paint.Style.STROKE);
        }
    }

    protected void d(Canvas canvas, float f2, float[] fArr, float f3) {
        int i = this.h.W() ? this.h.n : this.h.n - 1;
        for (int i2 = !this.h.V() ? 1 : 0; i2 < i; i2++) {
            canvas.drawText(this.h.m(i2), f2, fArr[(i2 * 2) + 1] + f3, this.f2222e);
        }
    }

    protected void e(Canvas canvas) {
        int iSave = canvas.save();
        this.n.set(this.f2240a.o());
        this.n.inset(0.0f, -this.h.U());
        canvas.clipRect(this.n);
        b.c.a.a.i.d dVarA = this.f2220c.a(0.0f, 0.0f);
        this.i.setColor(this.h.T());
        this.i.setStrokeWidth(this.h.U());
        Path path = this.m;
        path.reset();
        path.moveTo(this.f2240a.h(), (float) dVarA.f2248d);
        path.lineTo(this.f2240a.i(), (float) dVarA.f2248d);
        canvas.drawPath(path, this.i);
        canvas.restoreToCount(iSave);
    }

    public RectF f() {
        this.k.set(this.f2240a.o());
        this.k.inset(0.0f, -this.f2219b.q());
        return this.k;
    }

    protected float[] g() {
        int length = this.l.length;
        int i = this.h.n;
        if (length != i * 2) {
            this.l = new float[i * 2];
        }
        float[] fArr = this.l;
        for (int i2 = 0; i2 < fArr.length; i2 += 2) {
            fArr[i2 + 1] = this.h.l[i2 / 2];
        }
        this.f2220c.e(fArr);
        return fArr;
    }

    protected Path h(Path path, int i, float[] fArr) {
        int i2 = i + 1;
        path.moveTo(this.f2240a.G(), fArr[i2]);
        path.lineTo(this.f2240a.i(), fArr[i2]);
        return path;
    }

    public void i(Canvas canvas) {
        float fI;
        float fI2;
        float f2;
        if (this.h.f() && this.h.y()) {
            float[] fArrG = g();
            this.f2222e.setTypeface(this.h.c());
            this.f2222e.setTextSize(this.h.b());
            this.f2222e.setColor(this.h.a());
            float fD = this.h.d();
            float fA = (b.c.a.a.i.i.a(this.f2222e, "A") / 2.5f) + this.h.e();
            b.c.a.a.c.i.a aVarL = this.h.L();
            b.c.a.a.c.i.b bVarM = this.h.M();
            if (aVarL == b.c.a.a.c.i.a.LEFT) {
                if (bVarM == b.c.a.a.c.i.b.OUTSIDE_CHART) {
                    this.f2222e.setTextAlign(Paint.Align.RIGHT);
                    fI = this.f2240a.G();
                    f2 = fI - fD;
                } else {
                    this.f2222e.setTextAlign(Paint.Align.LEFT);
                    fI2 = this.f2240a.G();
                    f2 = fI2 + fD;
                }
            } else if (bVarM == b.c.a.a.c.i.b.OUTSIDE_CHART) {
                this.f2222e.setTextAlign(Paint.Align.LEFT);
                fI2 = this.f2240a.i();
                f2 = fI2 + fD;
            } else {
                this.f2222e.setTextAlign(Paint.Align.RIGHT);
                fI = this.f2240a.i();
                f2 = fI - fD;
            }
            d(canvas, f2, fArrG, fA);
        }
    }

    public void j(Canvas canvas) {
        if (this.h.f() && this.h.w()) {
            this.f2223f.setColor(this.h.j());
            this.f2223f.setStrokeWidth(this.h.l());
            if (this.h.L() == b.c.a.a.c.i.a.LEFT) {
                canvas.drawLine(this.f2240a.h(), this.f2240a.j(), this.f2240a.h(), this.f2240a.f(), this.f2223f);
            } else {
                canvas.drawLine(this.f2240a.i(), this.f2240a.j(), this.f2240a.i(), this.f2240a.f(), this.f2223f);
            }
        }
    }

    public void k(Canvas canvas) {
        if (this.h.f()) {
            if (this.h.x()) {
                int iSave = canvas.save();
                canvas.clipRect(f());
                float[] fArrG = g();
                this.f2221d.setColor(this.h.o());
                this.f2221d.setStrokeWidth(this.h.q());
                this.f2221d.setPathEffect(this.h.p());
                Path path = this.j;
                path.reset();
                for (int i = 0; i < fArrG.length; i += 2) {
                    canvas.drawPath(h(path, i, fArrG), this.f2221d);
                    path.reset();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.h.X()) {
                e(canvas);
            }
        }
    }

    public void l(Canvas canvas) {
        List<b.c.a.a.c.g> listS = this.h.s();
        if (listS == null || listS.size() <= 0) {
            return;
        }
        float[] fArr = this.p;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Path path = this.o;
        path.reset();
        for (int i = 0; i < listS.size(); i++) {
            b.c.a.a.c.g gVar = listS.get(i);
            if (gVar.f()) {
                int iSave = canvas.save();
                this.q.set(this.f2240a.o());
                this.q.inset(0.0f, -gVar.n());
                canvas.clipRect(this.q);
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
                    this.g.setTypeface(gVar.c());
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
