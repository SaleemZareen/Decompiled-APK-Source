package com.android.datetimepicker.time;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: RadialSelectorView.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends View {
    private int A;
    private double B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private boolean J;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f3020f;
    private boolean g;
    private boolean h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private boolean p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private int u;
    private float v;
    private float w;
    private int x;
    private int y;
    private a z;

    /* JADX INFO: compiled from: RadialSelectorView.java */
    private class a implements ValueAnimator.AnimatorUpdateListener {
    }

    public c(Context context) {
        super(context);
        this.f3020f = new Paint();
        this.g = false;
    }

    private boolean a(boolean z, int i) {
        return this.J ? d(z, i) : e(i);
    }

    private boolean b(float f2, float f3) {
        return Math.abs(f2 - f3) < 0.001f;
    }

    private boolean d(boolean z, int i) {
        float f2 = i / 30.0f;
        int i2 = (int) f2;
        int i3 = i2 + (f2 - ((float) i2) < 0.5f ? 0 : 1);
        if (!z) {
            i3 += 12;
            if (i3 == 24) {
                i3 = 0;
            }
        } else if (i3 == 0) {
            i3 = 12;
        }
        return i3 >= this.D && i3 <= this.F;
    }

    private boolean e(int i) {
        int i2 = i / 6;
        int i3 = this.H;
        return (i3 != this.F || i2 <= this.G) && (i3 != this.D || i2 >= this.E);
    }

    public int c(float f2, float f3, boolean z, Boolean[] boolArr) {
        if (!this.h) {
            return -1;
        }
        int i = this.t;
        float f4 = (f3 - i) * (f3 - i);
        int i2 = this.s;
        double dSqrt = Math.sqrt(f4 + ((f2 - i2) * (f2 - i2)));
        if (this.q) {
            if (z) {
                double d2 = (int) (this.u * this.k);
                Double.isNaN(d2);
                int iAbs = (int) Math.abs(dSqrt - d2);
                double d3 = (int) (this.u * this.l);
                Double.isNaN(d3);
                boolArr[0] = Boolean.valueOf(iAbs <= ((int) Math.abs(dSqrt - d3)));
            } else {
                int i3 = this.u;
                float f5 = this.k;
                int i4 = this.y;
                int i5 = ((int) (i3 * f5)) - i4;
                float f6 = this.l;
                int i6 = ((int) (i3 * f6)) + i4;
                int i7 = (int) (i3 * ((f6 + f5) / 2.0f));
                if (dSqrt >= i5 && dSqrt <= i7) {
                    boolArr[0] = Boolean.TRUE;
                } else {
                    if (dSqrt > i6 || dSqrt < i7) {
                        return -1;
                    }
                    boolArr[0] = Boolean.FALSE;
                }
            }
        } else if (!z) {
            double d4 = this.x;
            Double.isNaN(d4);
            if (((int) Math.abs(dSqrt - d4)) > ((int) (this.u * (1.0f - this.m)))) {
                return -1;
            }
        }
        double dAbs = Math.abs(f3 - this.t);
        Double.isNaN(dAbs);
        int iAsin = (int) ((Math.asin(dAbs / dSqrt) * 180.0d) / 3.141592653589793d);
        boolean z2 = f2 > ((float) this.s);
        boolean z3 = f3 < ((float) this.t);
        if (z2 && z3) {
            return 90 - iAsin;
        }
        if (z2 && !z3) {
            return iAsin + 90;
        }
        if (z2 || z3) {
            return (z2 || !z3) ? iAsin : iAsin + 270;
        }
        return 270 - iAsin;
    }

    public void f(int i, boolean z, boolean z2) {
        this.A = i;
        double d2 = i;
        Double.isNaN(d2);
        this.B = (d2 * 3.141592653589793d) / 180.0d;
        this.C = z2;
        if (this.q) {
            if (z) {
                this.m = this.k;
            } else {
                this.m = this.l;
            }
        }
    }

    public ObjectAnimator getDisappearAnimator() {
        if (!this.g || !this.h) {
            Log.e("RadialSelectorView", "RadialSelectorView was not ready for animation.");
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.2f, this.v), Keyframe.ofFloat(1.0f, this.w)), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500);
        duration.addUpdateListener(this.z);
        return duration;
    }

    public ObjectAnimator getReappearAnimator() {
        if (!this.g || !this.h) {
            Log.e("RadialSelectorView", "RadialSelectorView was not ready for animation.");
            return null;
        }
        float f2 = 500;
        int i = (int) (1.25f * f2);
        float f3 = (f2 * 0.25f) / i;
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, this.w), Keyframe.ofFloat(f3, this.w), Keyframe.ofFloat(1.0f - ((1.0f - f3) * 0.2f), this.v), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(f3, 0.0f), Keyframe.ofFloat(1.0f, 1.0f))).setDuration(i);
        duration.addUpdateListener(this.z);
        return duration;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.g) {
            return;
        }
        if (!this.h) {
            this.s = getWidth() / 2;
            int height = getHeight() / 2;
            this.t = height;
            int iMin = (int) (Math.min(this.s, height) * this.i);
            this.u = iMin;
            if (!this.p) {
                this.t -= ((int) (iMin * this.j)) / 2;
            }
            this.y = (int) (iMin * this.n);
            this.h = true;
        }
        int i = (int) (this.u * this.m * this.o);
        this.x = i;
        int i2 = this.s;
        double d2 = i;
        double dSin = Math.sin(this.B);
        Double.isNaN(d2);
        int i3 = i2 + ((int) (d2 * dSin));
        int i4 = this.t;
        double d3 = this.x;
        double dCos = Math.cos(this.B);
        Double.isNaN(d3);
        int i5 = i4 - ((int) (d3 * dCos));
        this.f3020f.setAlpha(this.r);
        boolean zB = b(this.m, Float.parseFloat(getResources().getString(com.android.datetimepicker.d.f3014b)));
        this.I = zB;
        if (a(zB, this.A)) {
            canvas.drawCircle(i3, i5, this.y, this.f3020f);
        }
        if ((this.A % 30 != 0) || this.C) {
            this.f3020f.setAlpha(255);
            if (a(this.I, this.A)) {
                canvas.drawCircle(i3, i5, (this.y * 2) / 7, this.f3020f);
            }
        } else {
            int i6 = this.x - this.y;
            int i7 = this.s;
            double d4 = i6;
            double dSin2 = Math.sin(this.B);
            Double.isNaN(d4);
            i3 = i7 + ((int) (dSin2 * d4));
            int i8 = this.t;
            double dCos2 = Math.cos(this.B);
            Double.isNaN(d4);
            i5 = i8 - ((int) (d4 * dCos2));
        }
        this.f3020f.setAlpha(255);
        this.f3020f.setStrokeWidth(1.0f);
        if (a(this.I, this.A)) {
            canvas.drawLine(this.s, this.t, i3, i5, this.f3020f);
        }
    }

    public void setAnimationRadiusMultiplier(float f2) {
        this.o = f2;
    }

    public void setSelectedHour(int i) {
        this.H = i;
    }
}
