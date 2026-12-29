package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
class r extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1182f;
    private PorterDuff.Mode g;
    private boolean h;
    private boolean i;

    r(SeekBar seekBar) {
        super(seekBar);
        this.f1182f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.f1180d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1181e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f1181e = drawableR;
                if (this.h) {
                    androidx.core.graphics.drawable.a.o(drawableR, this.f1182f);
                }
                if (this.i) {
                    androidx.core.graphics.drawable.a.p(this.f1181e, this.g);
                }
                if (this.f1181e.isStateful()) {
                    this.f1181e.setState(this.f1180d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.o
    void c(AttributeSet attributeSet, int i) {
        super.c(attributeSet, i);
        Context context = this.f1180d.getContext();
        int[] iArr = a.a.j.Q;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1180d;
        a.h.l.u.k0(seekBar, seekBar.getContext(), iArr, attributeSet, s0VarV.r(), i, 0);
        Drawable drawableH = s0VarV.h(a.a.j.R);
        if (drawableH != null) {
            this.f1180d.setThumb(drawableH);
        }
        j(s0VarV.g(a.a.j.S));
        int i2 = a.a.j.U;
        if (s0VarV.s(i2)) {
            this.g = z.e(s0VarV.k(i2, -1), this.g);
            this.i = true;
        }
        int i3 = a.a.j.T;
        if (s0VarV.s(i3)) {
            this.f1182f = s0VarV.c(i3);
            this.h = true;
        }
        s0VarV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1181e != null) {
            int max = this.f1180d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1181e.getIntrinsicWidth();
                int intrinsicHeight = this.f1181e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1181e.setBounds(-i, -i2, i, i2);
                float width = ((this.f1180d.getWidth() - this.f1180d.getPaddingLeft()) - this.f1180d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1180d.getPaddingLeft(), this.f1180d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1181e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1181e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1180d.getDrawableState())) {
            this.f1180d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1181e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1181e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1181e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1180d);
            androidx.core.graphics.drawable.a.m(drawable, a.h.l.u.B(this.f1180d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1180d.getDrawableState());
            }
            f();
        }
        this.f1180d.invalidate();
    }
}
