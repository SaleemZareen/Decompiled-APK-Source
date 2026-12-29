package me.zhanghai.android.materialratingbar;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;

/* JADX INFO: compiled from: ClipDrawableCompat.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends ClipDrawable implements h {
    private static final String h = b.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f12260f;
    private C0356b g;

    /* JADX INFO: renamed from: me.zhanghai.android.materialratingbar.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClipDrawableCompat.java */
    private class C0356b extends Drawable.ConstantState {
        private C0356b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return b.this;
        }
    }

    public b(Drawable drawable, int i, int i2) {
        super(drawable, i, i2);
        this.g = new C0356b();
        this.f12260f = drawable;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.g;
    }

    @Override // android.graphics.drawable.DrawableWrapper
    public Drawable getDrawable() {
        return this.f12260f;
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTint(int i) {
        Object obj = this.f12260f;
        if (obj instanceof h) {
            ((h) obj).setTint(i);
        } else {
            Log.w(h, "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
            super.setTint(i);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTintList(ColorStateList colorStateList) {
        Object obj = this.f12260f;
        if (obj instanceof h) {
            ((h) obj).setTintList(colorStateList);
        } else {
            Log.w(h, "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
            super.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, me.zhanghai.android.materialratingbar.h
    public void setTintMode(PorterDuff.Mode mode) {
        Object obj = this.f12260f;
        if (obj instanceof h) {
            ((h) obj).setTintMode(mode);
        } else {
            Log.w(h, "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
            super.setTintMode(mode);
        }
    }
}
