package me.zhanghai.android.materialratingbar;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: BaseDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a extends Drawable implements h {
    protected ColorFilter g;
    protected ColorStateList h;
    protected PorterDuffColorFilter j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f12258f = 255;
    protected PorterDuff.Mode i = PorterDuff.Mode.SRC_IN;
    private b k = new b();

    /* JADX INFO: compiled from: BaseDrawable.java */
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

    a() {
    }

    private boolean c() {
        ColorStateList colorStateList = this.h;
        if (colorStateList != null && this.i != null) {
            this.j = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), this.i);
            return true;
        }
        boolean z = this.j != null;
        this.j = null;
        return z;
    }

    protected ColorFilter a() {
        ColorFilter colorFilter = this.g;
        return colorFilter != null ? colorFilter : this.j;
    }

    protected abstract void b(Canvas canvas, int i, int i2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        b(canvas, bounds.width(), bounds.height());
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12258f;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.h;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        return c();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f12258f != i) {
            this.f12258f = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.g = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTintList(ColorStateList colorStateList) {
        this.h = colorStateList;
        if (c()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTintMode(PorterDuff.Mode mode) {
        this.i = mode;
        if (c()) {
            invalidateSelf();
        }
    }
}
