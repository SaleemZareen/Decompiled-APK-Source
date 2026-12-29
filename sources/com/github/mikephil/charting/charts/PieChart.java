package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import b.c.a.a.c.h;
import b.c.a.a.e.f;
import b.c.a.a.f.b.g;
import b.c.a.a.i.e;
import com.github.mikephil.charting.data.i;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class PieChart extends c<i> {
    private RectF P;
    private boolean Q;
    private float[] R;
    private float[] S;
    private boolean T;
    private boolean U;
    private boolean V;
    private CharSequence W;
    private e a0;
    private float b0;
    protected float c0;
    private boolean d0;
    private float e0;
    protected float f0;

    public PieChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = new RectF();
        this.Q = true;
        this.R = new float[1];
        this.S = new float[1];
        this.T = true;
        this.U = false;
        this.V = false;
        this.W = BuildConfig.FLAVOR;
        this.a0 = e.c(0.0f, 0.0f);
        this.b0 = 50.0f;
        this.c0 = 55.0f;
        this.d0 = true;
        this.e0 = 100.0f;
        this.f0 = 360.0f;
    }

    private float D(float f2, float f3) {
        return (f2 / f3) * this.f0;
    }

    private void E() {
        int iH = ((i) this.g).h();
        if (this.R.length != iH) {
            this.R = new float[iH];
        } else {
            for (int i = 0; i < iH; i++) {
                this.R[i] = 0.0f;
            }
        }
        if (this.S.length != iH) {
            this.S = new float[iH];
        } else {
            for (int i2 = 0; i2 < iH; i2++) {
                this.S[i2] = 0.0f;
            }
        }
        float fY = ((i) this.g).y();
        List<g> listG = ((i) this.g).g();
        int i3 = 0;
        for (int i4 = 0; i4 < ((i) this.g).f(); i4++) {
            g gVar = listG.get(i4);
            for (int i5 = 0; i5 < gVar.e0(); i5++) {
                this.R[i3] = D(Math.abs(gVar.l0(i5).c()), fY);
                if (i3 == 0) {
                    this.S[i3] = this.R[i3];
                } else {
                    float[] fArr = this.S;
                    fArr[i3] = fArr[i3 - 1] + this.R[i3];
                }
                i3++;
            }
        }
    }

    public boolean F() {
        return this.d0;
    }

    public boolean G() {
        return this.Q;
    }

    public boolean H() {
        return this.T;
    }

    public boolean I() {
        return this.U;
    }

    public boolean J() {
        return this.V;
    }

    public boolean K(int i) {
        if (!v()) {
            return false;
        }
        int i2 = 0;
        while (true) {
            b.c.a.a.e.c[] cVarArr = this.F;
            if (i2 >= cVarArr.length) {
                return false;
            }
            if (((int) cVarArr[i2].g()) == i) {
                return true;
            }
            i2++;
        }
    }

    @Override // com.github.mikephil.charting.charts.c, com.github.mikephil.charting.charts.b
    public void f() {
        super.f();
        if (this.g == 0) {
            return;
        }
        float diameter = getDiameter() / 2.0f;
        e centerOffsets = getCenterOffsets();
        float fO = ((i) this.g).w().O();
        RectF rectF = this.P;
        float f2 = centerOffsets.f2250c;
        float f3 = centerOffsets.f2251d;
        rectF.set((f2 - diameter) + fO, (f3 - diameter) + fO, (f2 + diameter) - fO, (f3 + diameter) - fO);
        e.e(centerOffsets);
    }

    public float[] getAbsoluteAngles() {
        return this.S;
    }

    public e getCenterCircleBox() {
        return e.c(this.P.centerX(), this.P.centerY());
    }

    public CharSequence getCenterText() {
        return this.W;
    }

    public e getCenterTextOffset() {
        e eVar = this.a0;
        return e.c(eVar.f2250c, eVar.f2251d);
    }

    public float getCenterTextRadiusPercent() {
        return this.e0;
    }

    public RectF getCircleBox() {
        return this.P;
    }

    public float[] getDrawAngles() {
        return this.R;
    }

    public float getHoleRadius() {
        return this.b0;
    }

    public float getMaxAngle() {
        return this.f0;
    }

    @Override // com.github.mikephil.charting.charts.c
    public float getRadius() {
        RectF rectF = this.P;
        if (rectF == null) {
            return 0.0f;
        }
        return Math.min(rectF.width() / 2.0f, this.P.height() / 2.0f);
    }

    @Override // com.github.mikephil.charting.charts.c
    protected float getRequiredBaseOffset() {
        return 0.0f;
    }

    @Override // com.github.mikephil.charting.charts.c
    protected float getRequiredLegendOffset() {
        return this.v.d().getTextSize() * 2.0f;
    }

    public float getTransparentCircleRadius() {
        return this.c0;
    }

    @Override // com.github.mikephil.charting.charts.b
    @Deprecated
    public h getXAxis() {
        throw new RuntimeException("PieChart has no XAxis");
    }

    @Override // com.github.mikephil.charting.charts.b
    protected float[] l(b.c.a.a.e.c cVar) {
        e centerCircleBox = getCenterCircleBox();
        float radius = getRadius();
        float holeRadius = (radius / 10.0f) * 3.6f;
        if (H()) {
            holeRadius = (radius - ((radius / 100.0f) * getHoleRadius())) / 2.0f;
        }
        float f2 = radius - holeRadius;
        float rotationAngle = getRotationAngle();
        int iG = (int) cVar.g();
        float f3 = this.R[iG] / 2.0f;
        double d2 = f2;
        double dCos = Math.cos(Math.toRadians(((this.S[iG] + rotationAngle) - f3) * this.z.b()));
        Double.isNaN(d2);
        double d3 = centerCircleBox.f2250c;
        Double.isNaN(d3);
        float f4 = (float) ((dCos * d2) + d3);
        double dSin = Math.sin(Math.toRadians(((rotationAngle + this.S[iG]) - f3) * this.z.b()));
        Double.isNaN(d2);
        double d4 = d2 * dSin;
        double d5 = centerCircleBox.f2251d;
        Double.isNaN(d5);
        e.e(centerCircleBox);
        return new float[]{f4, (float) (d4 + d5)};
    }

    @Override // com.github.mikephil.charting.charts.c, com.github.mikephil.charting.charts.b
    protected void n() {
        super.n();
        this.w = new b.c.a.a.h.i(this, this.z, this.y);
        this.n = null;
        this.x = new f(this);
    }

    @Override // com.github.mikephil.charting.charts.b, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        b.c.a.a.h.d dVar = this.w;
        if (dVar != null && (dVar instanceof b.c.a.a.h.i)) {
            ((b.c.a.a.h.i) dVar).s();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.github.mikephil.charting.charts.b, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.g == 0) {
            return;
        }
        this.w.b(canvas);
        if (v()) {
            this.w.d(canvas, this.F);
        }
        this.w.c(canvas);
        this.w.f(canvas);
        this.v.e(canvas);
        h(canvas);
        i(canvas);
    }

    public void setCenterText(CharSequence charSequence) {
        if (charSequence == null) {
            this.W = BuildConfig.FLAVOR;
        } else {
            this.W = charSequence;
        }
    }

    public void setCenterTextColor(int i) {
        ((b.c.a.a.h.i) this.w).n().setColor(i);
    }

    public void setCenterTextRadiusPercent(float f2) {
        this.e0 = f2;
    }

    public void setCenterTextSize(float f2) {
        ((b.c.a.a.h.i) this.w).n().setTextSize(b.c.a.a.i.i.e(f2));
    }

    public void setCenterTextSizePixels(float f2) {
        ((b.c.a.a.h.i) this.w).n().setTextSize(f2);
    }

    public void setCenterTextTypeface(Typeface typeface) {
        ((b.c.a.a.h.i) this.w).n().setTypeface(typeface);
    }

    public void setDrawCenterText(boolean z) {
        this.d0 = z;
    }

    public void setDrawEntryLabels(boolean z) {
        this.Q = z;
    }

    public void setDrawHoleEnabled(boolean z) {
        this.T = z;
    }

    @Deprecated
    public void setDrawSliceText(boolean z) {
        this.Q = z;
    }

    public void setDrawSlicesUnderHole(boolean z) {
        this.U = z;
    }

    public void setEntryLabelColor(int i) {
        ((b.c.a.a.h.i) this.w).o().setColor(i);
    }

    public void setEntryLabelTextSize(float f2) {
        ((b.c.a.a.h.i) this.w).o().setTextSize(b.c.a.a.i.i.e(f2));
    }

    public void setEntryLabelTypeface(Typeface typeface) {
        ((b.c.a.a.h.i) this.w).o().setTypeface(typeface);
    }

    public void setHoleColor(int i) {
        ((b.c.a.a.h.i) this.w).p().setColor(i);
    }

    public void setHoleRadius(float f2) {
        this.b0 = f2;
    }

    public void setMaxAngle(float f2) {
        if (f2 > 360.0f) {
            f2 = 360.0f;
        }
        if (f2 < 90.0f) {
            f2 = 90.0f;
        }
        this.f0 = f2;
    }

    public void setTransparentCircleAlpha(int i) {
        ((b.c.a.a.h.i) this.w).q().setAlpha(i);
    }

    public void setTransparentCircleColor(int i) {
        Paint paintQ = ((b.c.a.a.h.i) this.w).q();
        int alpha = paintQ.getAlpha();
        paintQ.setColor(i);
        paintQ.setAlpha(alpha);
    }

    public void setTransparentCircleRadius(float f2) {
        this.c0 = f2;
    }

    public void setUsePercentValues(boolean z) {
        this.V = z;
    }

    @Override // com.github.mikephil.charting.charts.c
    protected void w() {
        E();
    }

    @Override // com.github.mikephil.charting.charts.c
    public int z(float f2) {
        float fQ = b.c.a.a.i.i.q(f2 - getRotationAngle());
        int i = 0;
        while (true) {
            float[] fArr = this.S;
            if (i >= fArr.length) {
                return -1;
            }
            if (fArr[i] > fQ) {
                return i;
            }
            i++;
        }
    }
}
