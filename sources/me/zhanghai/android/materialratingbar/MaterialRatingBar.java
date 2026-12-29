package me.zhanghai.android.materialratingbar;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.widget.s0;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class MaterialRatingBar extends RatingBar {
    private static final String j = MaterialRatingBar.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f12251f;
    private me.zhanghai.android.materialratingbar.c g;
    private b h;
    private float i;

    public interface b {
        void a(MaterialRatingBar materialRatingBar, float f2);
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ColorStateList f12252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PorterDuff.Mode f12253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12255d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f12256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PorterDuff.Mode f12257f;
        public boolean g;
        public boolean h;
        public ColorStateList i;
        public PorterDuff.Mode j;
        public boolean k;
        public boolean l;
        public ColorStateList m;
        public PorterDuff.Mode n;
        public boolean o;
        public boolean p;

        private c() {
        }
    }

    public MaterialRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12251f = new c();
        h(attributeSet, 0);
    }

    private void a() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        c cVar = this.f12251f;
        if (cVar.o || cVar.p) {
            indeterminateDrawable.mutate();
            c cVar2 = this.f12251f;
            f(indeterminateDrawable, cVar2.m, cVar2.o, cVar2.n, cVar2.p);
        }
    }

    private void b() {
        Drawable drawableG;
        if (getProgressDrawable() == null) {
            return;
        }
        c cVar = this.f12251f;
        if ((cVar.f12254c || cVar.f12255d) && (drawableG = g(R.id.progress, true)) != null) {
            c cVar2 = this.f12251f;
            f(drawableG, cVar2.f12252a, cVar2.f12254c, cVar2.f12253b, cVar2.f12255d);
        }
    }

    private void c() {
        Drawable drawableG;
        if (getProgressDrawable() == null) {
            return;
        }
        c cVar = this.f12251f;
        if ((cVar.k || cVar.l) && (drawableG = g(R.id.background, false)) != null) {
            c cVar2 = this.f12251f;
            f(drawableG, cVar2.i, cVar2.k, cVar2.j, cVar2.l);
        }
    }

    private void d() {
        if (getProgressDrawable() == null) {
            return;
        }
        b();
        c();
        e();
    }

    private void e() {
        Drawable drawableG;
        if (getProgressDrawable() == null) {
            return;
        }
        c cVar = this.f12251f;
        if ((cVar.g || cVar.h) && (drawableG = g(R.id.secondaryProgress, false)) != null) {
            c cVar2 = this.f12251f;
            f(drawableG, cVar2.f12256e, cVar2.g, cVar2.f12257f, cVar2.h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    private void f(Drawable drawable, ColorStateList colorStateList, boolean z, PorterDuff.Mode mode, boolean z2) {
        if (z || z2) {
            if (z) {
                if (drawable instanceof h) {
                    ((h) drawable).setTintList(colorStateList);
                } else {
                    i();
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.setTintList(colorStateList);
                    }
                }
            }
            if (z2) {
                if (drawable instanceof h) {
                    ((h) drawable).setTintMode(mode);
                } else {
                    i();
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.setTintMode(mode);
                    }
                }
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
    }

    private Drawable g(int i, boolean z) {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable == null) {
            return null;
        }
        progressDrawable.mutate();
        Drawable drawableFindDrawableByLayerId = progressDrawable instanceof LayerDrawable ? ((LayerDrawable) progressDrawable).findDrawableByLayerId(i) : null;
        return (drawableFindDrawableByLayerId == null && z) ? progressDrawable : drawableFindDrawableByLayerId;
    }

    private void h(AttributeSet attributeSet, int i) {
        s0 s0VarV = s0.v(getContext(), attributeSet, f.f12267a, i, 0);
        int i2 = f.g;
        if (s0VarV.s(i2)) {
            this.f12251f.f12252a = s0VarV.c(i2);
            this.f12251f.f12254c = true;
        }
        int i3 = f.h;
        if (s0VarV.s(i3)) {
            this.f12251f.f12253b = me.zhanghai.android.materialratingbar.i.a.a(s0VarV.k(i3, -1), null);
            this.f12251f.f12255d = true;
        }
        int i4 = f.i;
        if (s0VarV.s(i4)) {
            this.f12251f.f12256e = s0VarV.c(i4);
            this.f12251f.g = true;
        }
        int i5 = f.j;
        if (s0VarV.s(i5)) {
            this.f12251f.f12257f = me.zhanghai.android.materialratingbar.i.a.a(s0VarV.k(i5, -1), null);
            this.f12251f.h = true;
        }
        int i6 = f.f12271e;
        if (s0VarV.s(i6)) {
            this.f12251f.i = s0VarV.c(i6);
            this.f12251f.k = true;
        }
        int i7 = f.f12272f;
        if (s0VarV.s(i7)) {
            this.f12251f.j = me.zhanghai.android.materialratingbar.i.a.a(s0VarV.k(i7, -1), null);
            this.f12251f.l = true;
        }
        int i8 = f.f12269c;
        if (s0VarV.s(i8)) {
            this.f12251f.m = s0VarV.c(i8);
            this.f12251f.o = true;
        }
        int i9 = f.f12270d;
        if (s0VarV.s(i9)) {
            this.f12251f.n = me.zhanghai.android.materialratingbar.i.a.a(s0VarV.k(i9, -1), null);
            this.f12251f.p = true;
        }
        boolean zA = s0VarV.a(f.f12268b, isIndicator());
        s0VarV.w();
        me.zhanghai.android.materialratingbar.c cVar = new me.zhanghai.android.materialratingbar.c(getContext(), zA);
        this.g = cVar;
        cVar.g(getNumStars());
        setProgressDrawable(this.g);
    }

    private void i() {
        Log.w(j, "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
    }

    private void j() {
        Log.w(j, "Non-support version of tint method called, this is error-prone and will crash below Lollipop if you are calling it as a method of RatingBar instead of MaterialRatingBar");
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getIndeterminateTintList() {
        j();
        return getSupportIndeterminateTintList();
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getIndeterminateTintMode() {
        j();
        return getSupportIndeterminateTintMode();
    }

    public b getOnRatingChangeListener() {
        return this.h;
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getProgressBackgroundTintList() {
        j();
        return getSupportProgressBackgroundTintList();
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getProgressBackgroundTintMode() {
        j();
        return getSupportProgressBackgroundTintMode();
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getProgressTintList() {
        if (this.f12251f == null) {
            return null;
        }
        j();
        return getSupportProgressTintList();
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getProgressTintMode() {
        j();
        return getSupportProgressTintMode();
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getSecondaryProgressTintList() {
        j();
        return getSupportSecondaryProgressTintList();
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getSecondaryProgressTintMode() {
        j();
        return getSupportSecondaryProgressTintMode();
    }

    public ColorStateList getSupportIndeterminateTintList() {
        return this.f12251f.m;
    }

    public PorterDuff.Mode getSupportIndeterminateTintMode() {
        return this.f12251f.n;
    }

    public ColorStateList getSupportProgressBackgroundTintList() {
        return this.f12251f.i;
    }

    public PorterDuff.Mode getSupportProgressBackgroundTintMode() {
        return this.f12251f.j;
    }

    public ColorStateList getSupportProgressTintList() {
        return this.f12251f.f12252a;
    }

    public PorterDuff.Mode getSupportProgressTintMode() {
        return this.f12251f.f12253b;
    }

    public ColorStateList getSupportSecondaryProgressTintList() {
        return this.f12251f.f12256e;
    }

    public PorterDuff.Mode getSupportSecondaryProgressTintMode() {
        return this.f12251f.f12257f;
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        setMeasuredDimension(View.resolveSizeAndState(Math.round(measuredHeight * this.g.f() * getNumStars()), i, 0), measuredHeight);
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        super.setIndeterminateDrawable(drawable);
        if (this.f12251f != null) {
            a();
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateTintList(ColorStateList colorStateList) {
        j();
        setSupportIndeterminateTintList(colorStateList);
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateTintMode(PorterDuff.Mode mode) {
        j();
        setSupportIndeterminateTintMode(mode);
    }

    @Override // android.widget.RatingBar
    public void setNumStars(int i) {
        super.setNumStars(i);
        me.zhanghai.android.materialratingbar.c cVar = this.g;
        if (cVar != null) {
            cVar.g(i);
        }
    }

    public void setOnRatingChangeListener(b bVar) {
        this.h = bVar;
    }

    @Override // android.widget.ProgressBar
    public void setProgressBackgroundTintList(ColorStateList colorStateList) {
        j();
        setSupportProgressBackgroundTintList(colorStateList);
    }

    @Override // android.widget.ProgressBar
    public void setProgressBackgroundTintMode(PorterDuff.Mode mode) {
        j();
        setSupportProgressBackgroundTintMode(mode);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        if (this.f12251f != null) {
            d();
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintList(ColorStateList colorStateList) {
        j();
        setSupportProgressTintList(colorStateList);
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintMode(PorterDuff.Mode mode) {
        j();
        setSupportProgressTintMode(mode);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setSecondaryProgress(int i) {
        super.setSecondaryProgress(i);
        float rating = getRating();
        b bVar = this.h;
        if (bVar != null && rating != this.i) {
            bVar.a(this, rating);
        }
        this.i = rating;
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgressTintList(ColorStateList colorStateList) {
        j();
        setSupportSecondaryProgressTintList(colorStateList);
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgressTintMode(PorterDuff.Mode mode) {
        j();
        setSupportSecondaryProgressTintMode(mode);
    }

    public void setSupportIndeterminateTintList(ColorStateList colorStateList) {
        c cVar = this.f12251f;
        cVar.m = colorStateList;
        cVar.o = true;
        a();
    }

    public void setSupportIndeterminateTintMode(PorterDuff.Mode mode) {
        c cVar = this.f12251f;
        cVar.n = mode;
        cVar.p = true;
        a();
    }

    public void setSupportProgressBackgroundTintList(ColorStateList colorStateList) {
        c cVar = this.f12251f;
        cVar.i = colorStateList;
        cVar.k = true;
        c();
    }

    public void setSupportProgressBackgroundTintMode(PorterDuff.Mode mode) {
        c cVar = this.f12251f;
        cVar.j = mode;
        cVar.l = true;
        c();
    }

    public void setSupportProgressTintList(ColorStateList colorStateList) {
        c cVar = this.f12251f;
        cVar.f12252a = colorStateList;
        cVar.f12254c = true;
        b();
    }

    public void setSupportProgressTintMode(PorterDuff.Mode mode) {
        c cVar = this.f12251f;
        cVar.f12253b = mode;
        cVar.f12255d = true;
        b();
    }

    public void setSupportSecondaryProgressTintList(ColorStateList colorStateList) {
        c cVar = this.f12251f;
        cVar.f12256e = colorStateList;
        cVar.g = true;
        e();
    }

    public void setSupportSecondaryProgressTintMode(PorterDuff.Mode mode) {
        c cVar = this.f12251f;
        cVar.f12257f = mode;
        cVar.h = true;
        e();
    }
}
