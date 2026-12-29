package com.google.android.material.timepicker;

import a.h.l.u;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import b.d.a.d.b0.g;
import b.d.a.d.b0.i;
import b.d.a.d.f;
import b.d.a.d.h;
import b.d.a.d.l;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: classes.dex */
class a extends ConstraintLayout {
    private g A;
    private final Runnable y;
    private int z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RadialViewGroup.java */
    class RunnableC0226a implements Runnable {
        RunnableC0226a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.y();
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable u() {
        g gVar = new g();
        this.A = gVar;
        gVar.V(new i(0.5f));
        this.A.X(ColorStateList.valueOf(-1));
        return this.A;
    }

    private static boolean x(View view) {
        return "skip".equals(view.getTag());
    }

    private void z() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.y);
            handler.post(this.y);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(u.k());
        }
        z();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        y();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        z();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.A.X(ColorStateList.valueOf(i));
    }

    public int v() {
        return this.z;
    }

    public void w(int i) {
        this.z = i;
        y();
    }

    protected void y() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (x(getChildAt(i2))) {
                i++;
            }
        }
        d dVar = new d();
        dVar.g(this);
        float f2 = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = f.f2591b;
            if (id != i4 && !x(childAt)) {
                dVar.i(childAt.getId(), i4, this.z, f2);
                f2 += 360.0f / (childCount - i);
            }
        }
        dVar.c(this);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(h.o, this);
        u.p0(this, u());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.E3, i, 0);
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.F3, 0);
        this.y = new RunnableC0226a();
        typedArrayObtainStyledAttributes.recycle();
    }
}
