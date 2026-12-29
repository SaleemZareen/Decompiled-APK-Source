package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import b.c.a.a.c.e;
import b.c.a.a.c.h;
import b.c.a.a.g.f;
import b.c.a.a.i.i;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.g;

/* JADX INFO: compiled from: PieRadarChartBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends g<? extends b.c.a.a.f.b.d<? extends Entry>>> extends b<T> {
    private float L;
    private float M;
    protected boolean N;
    protected float O;

    /* JADX INFO: compiled from: PieRadarChartBase.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f4402c;

        static {
            int[] iArr = new int[e.EnumC0079e.values().length];
            f4402c = iArr;
            try {
                iArr[e.EnumC0079e.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4402c[e.EnumC0079e.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[e.d.values().length];
            f4401b = iArr2;
            try {
                iArr2[e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4401b[e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4401b[e.d.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[e.g.values().length];
            f4400a = iArr3;
            try {
                iArr3[e.g.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4400a[e.g.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = 270.0f;
        this.M = 270.0f;
        this.N = true;
        this.O = 0.0f;
    }

    public b.c.a.a.i.e A(b.c.a.a.i.e eVar, float f2, float f3) {
        b.c.a.a.i.e eVarC = b.c.a.a.i.e.c(0.0f, 0.0f);
        B(eVar, f2, f3, eVarC);
        return eVarC;
    }

    public void B(b.c.a.a.i.e eVar, float f2, float f3, b.c.a.a.i.e eVar2) {
        double d2 = eVar.f2250c;
        double d3 = f2;
        double d4 = f3;
        double dCos = Math.cos(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d2);
        eVar2.f2250c = (float) (d2 + (dCos * d3));
        double d5 = eVar.f2251d;
        double dSin = Math.sin(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d5);
        eVar2.f2251d = (float) (d5 + (d3 * dSin));
    }

    public boolean C() {
        return this.N;
    }

    @Override // android.view.View
    public void computeScroll() {
        b.c.a.a.g.b bVar = this.s;
        if (bVar instanceof f) {
            ((f) bVar).g();
        }
    }

    @Override // com.github.mikephil.charting.charts.b
    public void f() {
        float requiredBaseOffset;
        float requiredBaseOffset2;
        float requiredBaseOffset3;
        float fE;
        float fMin;
        float f2;
        float f3;
        e eVar = this.q;
        float requiredBaseOffset4 = 0.0f;
        if (eVar == null || !eVar.f() || this.q.D()) {
            requiredBaseOffset = 0.0f;
            requiredBaseOffset2 = 0.0f;
            requiredBaseOffset3 = 0.0f;
        } else {
            float fMin2 = Math.min(this.q.x, this.y.m() * this.q.v());
            int i = a.f4402c[this.q.y().ordinal()];
            if (i != 1) {
                if (i == 2 && (this.q.A() == e.g.TOP || this.q.A() == e.g.BOTTOM)) {
                    fMin = Math.min(this.q.y + getRequiredLegendOffset(), this.y.l() * this.q.v());
                    int i2 = a.f4400a[this.q.A().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            f2 = fMin;
                            fE = 0.0f;
                        }
                        f3 = 0.0f;
                    } else {
                        f3 = fMin;
                        fE = 0.0f;
                        f2 = 0.0f;
                    }
                    requiredBaseOffset4 += getRequiredBaseOffset();
                    requiredBaseOffset = fE + getRequiredBaseOffset();
                    requiredBaseOffset3 = f3 + getRequiredBaseOffset();
                    requiredBaseOffset2 = f2 + getRequiredBaseOffset();
                }
                fE = 0.0f;
                f2 = 0.0f;
                f3 = 0.0f;
                requiredBaseOffset4 += getRequiredBaseOffset();
                requiredBaseOffset = fE + getRequiredBaseOffset();
                requiredBaseOffset3 = f3 + getRequiredBaseOffset();
                requiredBaseOffset2 = f2 + getRequiredBaseOffset();
            } else {
                if (this.q.u() != e.d.LEFT && this.q.u() != e.d.RIGHT) {
                    fE = 0.0f;
                } else if (this.q.A() == e.g.CENTER) {
                    fE = fMin2 + i.e(13.0f);
                } else {
                    fE = fMin2 + i.e(8.0f);
                    e eVar2 = this.q;
                    float f4 = eVar2.y + eVar2.z;
                    b.c.a.a.i.e center = getCenter();
                    float width = this.q.u() == e.d.RIGHT ? (getWidth() - fE) + 15.0f : fE - 15.0f;
                    float f5 = f4 + 15.0f;
                    float fX = x(width, f5);
                    b.c.a.a.i.e eVarA = A(center, getRadius(), y(width, f5));
                    float fX2 = x(eVarA.f2250c, eVarA.f2251d);
                    float fE2 = i.e(5.0f);
                    if (f5 < center.f2251d || getHeight() - fE <= getWidth()) {
                        fE = fX < fX2 ? fE2 + (fX2 - fX) : 0.0f;
                    }
                    b.c.a.a.i.e.e(center);
                    b.c.a.a.i.e.e(eVarA);
                }
                int i3 = a.f4401b[this.q.u().ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        f2 = 0.0f;
                    } else if (i3 == 3) {
                        int i4 = a.f4400a[this.q.A().ordinal()];
                        if (i4 == 1) {
                            fMin = Math.min(this.q.y, this.y.l() * this.q.v());
                            f3 = fMin;
                            fE = 0.0f;
                            f2 = 0.0f;
                            requiredBaseOffset4 += getRequiredBaseOffset();
                            requiredBaseOffset = fE + getRequiredBaseOffset();
                            requiredBaseOffset3 = f3 + getRequiredBaseOffset();
                            requiredBaseOffset2 = f2 + getRequiredBaseOffset();
                        } else if (i4 == 2) {
                            fMin = Math.min(this.q.y, this.y.l() * this.q.v());
                            f2 = fMin;
                            fE = 0.0f;
                        }
                    }
                    f3 = 0.0f;
                    requiredBaseOffset4 += getRequiredBaseOffset();
                    requiredBaseOffset = fE + getRequiredBaseOffset();
                    requiredBaseOffset3 = f3 + getRequiredBaseOffset();
                    requiredBaseOffset2 = f2 + getRequiredBaseOffset();
                } else {
                    requiredBaseOffset4 = fE;
                }
                fE = 0.0f;
                f2 = 0.0f;
                f3 = 0.0f;
                requiredBaseOffset4 += getRequiredBaseOffset();
                requiredBaseOffset = fE + getRequiredBaseOffset();
                requiredBaseOffset3 = f3 + getRequiredBaseOffset();
                requiredBaseOffset2 = f2 + getRequiredBaseOffset();
            }
        }
        float fE3 = i.e(this.O);
        if (this instanceof d) {
            h xAxis = getXAxis();
            if (xAxis.f() && xAxis.y()) {
                fE3 = Math.max(fE3, xAxis.K);
            }
        }
        float extraTopOffset = requiredBaseOffset3 + getExtraTopOffset();
        float extraRightOffset = requiredBaseOffset + getExtraRightOffset();
        float extraBottomOffset = requiredBaseOffset2 + getExtraBottomOffset();
        float fMax = Math.max(fE3, requiredBaseOffset4 + getExtraLeftOffset());
        float fMax2 = Math.max(fE3, extraTopOffset);
        float fMax3 = Math.max(fE3, extraRightOffset);
        float fMax4 = Math.max(fE3, Math.max(getRequiredBaseOffset(), extraBottomOffset));
        this.y.K(fMax, fMax2, fMax3, fMax4);
        if (this.f4398f) {
            Log.i("MPAndroidChart", "offsetLeft: " + fMax + ", offsetTop: " + fMax2 + ", offsetRight: " + fMax3 + ", offsetBottom: " + fMax4);
        }
    }

    public float getDiameter() {
        RectF rectFO = this.y.o();
        rectFO.left += getExtraLeftOffset();
        rectFO.top += getExtraTopOffset();
        rectFO.right -= getExtraRightOffset();
        rectFO.bottom -= getExtraBottomOffset();
        return Math.min(rectFO.width(), rectFO.height());
    }

    @Override // com.github.mikephil.charting.charts.b, b.c.a.a.f.a.c
    public int getMaxVisibleCount() {
        return this.g.h();
    }

    public float getMinOffset() {
        return this.O;
    }

    public abstract float getRadius();

    public float getRawRotationAngle() {
        return this.M;
    }

    protected abstract float getRequiredBaseOffset();

    protected abstract float getRequiredLegendOffset();

    public float getRotationAngle() {
        return this.L;
    }

    @Override // com.github.mikephil.charting.charts.b
    public float getYChartMax() {
        return 0.0f;
    }

    @Override // com.github.mikephil.charting.charts.b
    public float getYChartMin() {
        return 0.0f;
    }

    @Override // com.github.mikephil.charting.charts.b
    protected void n() {
        super.n();
        this.s = new f(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b.c.a.a.g.b bVar;
        return (!this.o || (bVar = this.s) == null) ? super.onTouchEvent(motionEvent) : bVar.onTouch(this, motionEvent);
    }

    @Override // com.github.mikephil.charting.charts.b
    public void s() {
        if (this.g == null) {
            return;
        }
        w();
        if (this.q != null) {
            this.v.a(this.g);
        }
        f();
    }

    public void setMinOffset(float f2) {
        this.O = f2;
    }

    public void setRotationAngle(float f2) {
        this.M = f2;
        this.L = i.q(f2);
    }

    public void setRotationEnabled(boolean z) {
        this.N = z;
    }

    protected void w() {
    }

    public float x(float f2, float f3) {
        b.c.a.a.i.e centerOffsets = getCenterOffsets();
        float f4 = centerOffsets.f2250c;
        float f5 = f2 > f4 ? f2 - f4 : f4 - f2;
        float f6 = centerOffsets.f2251d;
        float fSqrt = (float) Math.sqrt(Math.pow(f5, 2.0d) + Math.pow(f3 > f6 ? f3 - f6 : f6 - f3, 2.0d));
        b.c.a.a.i.e.e(centerOffsets);
        return fSqrt;
    }

    public float y(float f2, float f3) {
        b.c.a.a.i.e centerOffsets = getCenterOffsets();
        double d2 = f2 - centerOffsets.f2250c;
        double d3 = f3 - centerOffsets.f2251d;
        Double.isNaN(d2);
        Double.isNaN(d2);
        Double.isNaN(d3);
        Double.isNaN(d3);
        double dSqrt = Math.sqrt((d2 * d2) + (d3 * d3));
        Double.isNaN(d3);
        float degrees = (float) Math.toDegrees(Math.acos(d3 / dSqrt));
        if (f2 > centerOffsets.f2250c) {
            degrees = 360.0f - degrees;
        }
        float f4 = degrees + 90.0f;
        if (f4 > 360.0f) {
            f4 -= 360.0f;
        }
        b.c.a.a.i.e.e(centerOffsets);
        return f4;
    }

    public abstract int z(float f2);
}
