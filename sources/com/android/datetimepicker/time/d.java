package com.android.datetimepicker.time;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: RadialTextsView.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends View {
    private int A;
    private int B;
    private int C;
    private float D;
    private boolean E;
    private float F;
    private float G;
    private float[] H;
    private float[] I;
    private float[] J;
    private float[] K;
    private float L;
    private float M;
    private float N;
    ObjectAnimator O;
    ObjectAnimator P;
    private a Q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f3021f;
    private boolean g;
    private boolean h;
    private Typeface i;
    private Typeface j;
    private String[] k;
    private String[] l;
    private boolean m;
    private boolean n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private int u;
    private int v;
    private int w;
    private int x;
    protected int y;
    protected int z;

    /* JADX INFO: compiled from: RadialTextsView.java */
    private class a implements ValueAnimator.AnimatorUpdateListener {
    }

    public d(Context context) {
        super(context);
        this.f3021f = new Paint();
        this.h = false;
    }

    private void a(float f2, float f3, float f4, float f5, float[] fArr, float[] fArr2) {
        float fSqrt = (((float) Math.sqrt(3.0d)) * f2) / 2.0f;
        float f6 = f2 / 2.0f;
        this.f3021f.setTextSize(f5);
        float fDescent = f4 - ((this.f3021f.descent() + this.f3021f.ascent()) / 2.0f);
        fArr[0] = fDescent - f2;
        fArr2[0] = f3 - f2;
        fArr[1] = fDescent - fSqrt;
        fArr2[1] = f3 - fSqrt;
        fArr[2] = fDescent - f6;
        fArr2[2] = f3 - f6;
        fArr[3] = fDescent;
        fArr2[3] = f3;
        fArr[4] = fDescent + f6;
        fArr2[4] = f6 + f3;
        fArr[5] = fDescent + fSqrt;
        fArr2[5] = fSqrt + f3;
        fArr[6] = fDescent + f2;
        fArr2[6] = f3 + f2;
    }

    private void b(Canvas canvas, String str, float f2, float f3) {
        setPaintColorEnabledOrDisabled(str);
        canvas.drawText(str, f2, f3, this.f3021f);
    }

    private void c(Canvas canvas, float f2, Typeface typeface, String[] strArr, float[] fArr, float[] fArr2) {
        this.f3021f.setTextSize(f2);
        this.f3021f.setTypeface(typeface);
        b(canvas, strArr[0], fArr[3], fArr2[0]);
        b(canvas, strArr[1], fArr[4], fArr2[1]);
        b(canvas, strArr[2], fArr[5], fArr2[2]);
        b(canvas, strArr[3], fArr[6], fArr2[3]);
        b(canvas, strArr[4], fArr[5], fArr2[4]);
        b(canvas, strArr[5], fArr[4], fArr2[5]);
        b(canvas, strArr[6], fArr[3], fArr2[6]);
        b(canvas, strArr[7], fArr[2], fArr2[5]);
        b(canvas, strArr[8], fArr[1], fArr2[4]);
        b(canvas, strArr[9], fArr[0], fArr2[3]);
        b(canvas, strArr[10], fArr[1], fArr2[2]);
        b(canvas, strArr[11], fArr[2], fArr2[1]);
    }

    private void d() {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.2f, this.M), Keyframe.ofFloat(1.0f, this.N)), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500);
        this.O = duration;
        duration.addUpdateListener(this.Q);
        float f2 = 500;
        int i = (int) (1.25f * f2);
        float f3 = (f2 * 0.25f) / i;
        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("animationRadiusMultiplier", Keyframe.ofFloat(0.0f, this.N), Keyframe.ofFloat(f3, this.N), Keyframe.ofFloat(1.0f - ((1.0f - f3) * 0.2f), this.M), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(f3, 0.0f), Keyframe.ofFloat(1.0f, 1.0f))).setDuration(i);
        this.P = duration2;
        duration2.addUpdateListener(this.Q);
    }

    private void setPaintColorEnabledOrDisabled(String str) {
        if (this.n) {
            if (Integer.parseInt(str) < this.u || Integer.parseInt(str) > this.v) {
                this.f3021f.setColor(this.y);
                return;
            } else {
                this.f3021f.setColor(this.z);
                return;
            }
        }
        boolean z = true;
        boolean z2 = this.A != this.u || Integer.parseInt(str) >= this.x;
        if (this.A == this.v) {
            z = Integer.parseInt(str) <= this.w;
        }
        if (z2 && z) {
            this.f3021f.setColor(this.z);
        } else {
            this.f3021f.setColor(this.y);
        }
    }

    public ObjectAnimator getDisappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.h && this.g && (objectAnimator = this.O) != null) {
            return objectAnimator;
        }
        Log.e("RadialTextsView", "RadialTextView was not ready for animation.");
        return null;
    }

    public ObjectAnimator getReappearAnimator() {
        ObjectAnimator objectAnimator;
        if (this.h && this.g && (objectAnimator = this.P) != null) {
            return objectAnimator;
        }
        Log.e("RadialTextsView", "RadialTextView was not ready for animation.");
        return null;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.h) {
            return;
        }
        if (!this.g) {
            this.B = getWidth() / 2;
            int height = getHeight() / 2;
            this.C = height;
            float fMin = Math.min(this.B, height) * this.o;
            this.D = fMin;
            if (!this.m) {
                this.C = (int) (this.C - ((this.p * fMin) / 2.0f));
            }
            this.F = this.s * fMin;
            if (this.n) {
                this.G = fMin * this.t;
            }
            d();
            this.E = true;
            this.g = true;
        }
        if (this.E) {
            a(this.D * this.q * this.L, this.B, this.C, this.F, this.H, this.I);
            if (this.n) {
                a(this.D * this.r * this.L, this.B, this.C, this.G, this.J, this.K);
            }
            this.E = false;
        }
        c(canvas, this.F, this.i, this.k, this.I, this.H);
        if (this.n) {
            c(canvas, this.G, this.j, this.l, this.K, this.J);
        }
    }

    public void setAnimationRadiusMultiplier(float f2) {
        this.L = f2;
        this.E = true;
    }

    public void setSelectedHour(int i) {
        this.A = i;
    }
}
