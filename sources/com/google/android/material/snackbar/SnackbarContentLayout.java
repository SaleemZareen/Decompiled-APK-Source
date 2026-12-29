package com.google.android.material.snackbar;

import a.h.l.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import b.d.a.d.d;
import b.d.a.d.f;
import b.d.a.d.l;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f7589f;
    private Button g;
    private int h;
    private int i;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.V3);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.W3, -1);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.d4, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static void d(View view, int i, int i2) {
        if (u.U(view)) {
            u.z0(view, u.H(view), i, u.G(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    private boolean e(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f7589f.getPaddingTop() == i2 && this.f7589f.getPaddingBottom() == i3) {
            return z;
        }
        d(this.f7589f, i2, i3);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i, int i2) {
        this.f7589f.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.f7589f.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.g.getVisibility() == 0) {
            this.g.setAlpha(0.0f);
            this.g.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i, int i2) {
        this.f7589f.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.f7589f.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.g.getVisibility() == 0) {
            this.g.setAlpha(1.0f);
            this.g.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    void c(float f2) {
        if (f2 != 1.0f) {
            this.g.setTextColor(b.d.a.d.r.a.g(b.d.a.d.r.a.d(this, b.d.a.d.b.n), this.g.getCurrentTextColor(), f2));
        }
    }

    public Button getActionView() {
        return this.g;
    }

    public TextView getMessageView() {
        return this.f7589f;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f7589f = (TextView) findViewById(f.I);
        this.g = (Button) findViewById(f.H);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.h;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.h);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.g);
        boolean z = false;
        boolean z2 = this.f7589f.getLayout().getLineCount() > 1;
        if (!z2 || this.i <= 0 || this.g.getMeasuredWidth() <= this.i) {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (e(0, dimensionPixelSize, dimensionPixelSize)) {
                z = true;
            }
        } else if (e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            z = true;
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    public void setMaxInlineActionWidth(int i) {
        this.i = i;
    }
}
