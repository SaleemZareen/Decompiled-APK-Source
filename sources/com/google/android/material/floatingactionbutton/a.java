package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import b.d.a.d.b0.k;
import b.d.a.d.b0.l;

/* JADX INFO: compiled from: BorderDrawable.java */
/* JADX INFO: loaded from: classes.dex */
class a extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f7440b;
    float h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private k o;
    private ColorStateList p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f7439a = l.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f7441c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f7442d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f7443e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f7444f = new RectF();
    private final b g = new b();
    private boolean n = true;

    /* JADX INFO: compiled from: BorderDrawable.java */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    a(k kVar) {
        this.o = kVar;
        Paint paint = new Paint(1);
        this.f7440b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        Rect rect = this.f7442d;
        copyBounds(rect);
        float fHeight = this.h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{a.h.e.a.f(this.i, this.m), a.h.e.a.f(this.j, this.m), a.h.e.a.f(a.h.e.a.i(this.j, 0), this.m), a.h.e.a.f(a.h.e.a.i(this.l, 0), this.m), a.h.e.a.f(this.l, this.m), a.h.e.a.f(this.k, this.m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f7444f.set(getBounds());
        return this.f7444f;
    }

    void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.m = colorStateList.getColorForState(getState(), this.m);
        }
        this.p = colorStateList;
        this.n = true;
        invalidateSelf();
    }

    public void d(float f2) {
        if (this.h != f2) {
            this.h = f2;
            this.f7440b.setStrokeWidth(f2 * 1.3333f);
            this.n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.n) {
            this.f7440b.setShader(a());
            this.n = false;
        }
        float strokeWidth = this.f7440b.getStrokeWidth() / 2.0f;
        copyBounds(this.f7442d);
        this.f7443e.set(this.f7442d);
        float fMin = Math.min(this.o.r().a(b()), this.f7443e.width() / 2.0f);
        if (this.o.u(b())) {
            this.f7443e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f7443e, fMin, fMin, this.f7440b);
        }
    }

    void e(int i, int i2, int i3, int i4) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }

    public void f(k kVar) {
        this.o = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.o.u(b())) {
            outline.setRoundRect(getBounds(), this.o.r().a(b()));
            return;
        }
        copyBounds(this.f7442d);
        this.f7443e.set(this.f7442d);
        this.f7439a.d(this.o, 1.0f, this.f7443e, this.f7441c);
        if (this.f7441c.isConvex()) {
            outline.setConvexPath(this.f7441c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.o.u(b())) {
            return true;
        }
        int iRound = Math.round(this.h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.m)) != this.m) {
            this.n = true;
            this.m = colorForState;
        }
        if (this.n) {
            invalidateSelf();
        }
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f7440b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7440b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
