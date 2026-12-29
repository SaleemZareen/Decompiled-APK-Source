package com.google.android.material.internal;

import a.h.l.c0;
import a.h.l.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: ScrimInsetsFrameLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f7494f;
    Rect g;
    private Rect h;
    private boolean i;
    private boolean j;

    /* JADX INFO: compiled from: ScrimInsetsFrameLayout.java */
    class a implements a.h.l.q {
        a() {
        }

        @Override // a.h.l.q
        public c0 a(View view, c0 c0Var) {
            j jVar = j.this;
            if (jVar.g == null) {
                jVar.g = new Rect();
            }
            j.this.g.set(c0Var.f(), c0Var.h(), c0Var.g(), c0Var.e());
            j.this.a(c0Var);
            j.this.setWillNotDraw(!c0Var.j() || j.this.f7494f == null);
            u.d0(j.this);
            return c0Var.c();
        }
    }

    public j(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected void a(c0 c0Var) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.g == null || this.f7494f == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.i) {
            this.h.set(0, 0, width, this.g.top);
            this.f7494f.setBounds(this.h);
            this.f7494f.draw(canvas);
        }
        if (this.j) {
            this.h.set(0, height - this.g.bottom, width, height);
            this.f7494f.setBounds(this.h);
            this.f7494f.draw(canvas);
        }
        Rect rect = this.h;
        Rect rect2 = this.g;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f7494f.setBounds(this.h);
        this.f7494f.draw(canvas);
        Rect rect3 = this.h;
        Rect rect4 = this.g;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f7494f.setBounds(this.h);
        this.f7494f.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f7494f;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f7494f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.j = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.i = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f7494f = drawable;
    }

    public j(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new Rect();
        this.i = true;
        this.j = true;
        TypedArray typedArrayH = o.h(context, attributeSet, b.d.a.d.l.G3, i, b.d.a.d.k.k, new int[0]);
        this.f7494f = typedArrayH.getDrawable(b.d.a.d.l.H3);
        typedArrayH.recycle();
        setWillNotDraw(true);
        u.y0(this, new a());
    }
}
