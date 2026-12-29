package com.google.android.material.timepicker;

import a.h.l.d0.c;
import a.h.l.u;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import b.d.a.d.d;
import b.d.a.d.f;
import b.d.a.d.h;
import b.d.a.d.k;
import b.d.a.d.l;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends com.google.android.material.timepicker.a implements ClockHandView.d {
    private final ClockHandView B;
    private final Rect C;
    private final RectF D;
    private final SparseArray<TextView> E;
    private final a.h.l.a F;
    private final int[] G;
    private final float[] H;
    private final int I;
    private String[] J;
    private float K;
    private final ColorStateList L;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.w(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.B.g()) - ClockFaceView.this.I);
            return true;
        }
    }

    class b extends a.h.l.a {
        b() {
        }

        @Override // a.h.l.a
        public void g(View view, c cVar) {
            super.g(view, cVar);
            int iIntValue = ((Integer) view.getTag(f.n)).intValue();
            if (iIntValue > 0) {
                cVar.A0((View) ClockFaceView.this.E.get(iIntValue - 1));
            }
            cVar.d0(c.C0015c.a(0, 1, iIntValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.d.a.d.b.x);
    }

    private void D() {
        RectF rectFD = this.B.d();
        for (int i = 0; i < this.E.size(); i++) {
            TextView textView = this.E.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.C);
                this.C.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.C);
                this.D.set(this.C);
                textView.getPaint().setShader(E(rectFD, this.D));
                textView.invalidate();
            }
        }
    }

    private RadialGradient E(RectF rectF, RectF rectF2) {
        if (RectF.intersects(rectF, rectF2)) {
            return new RadialGradient(rectF.centerX() - this.D.left, rectF.centerY() - this.D.top, rectF.width() * 0.5f, this.G, this.H, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private void G(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.E.size();
        for (int i2 = 0; i2 < Math.max(this.J.length, size); i2++) {
            TextView textView = this.E.get(i2);
            if (i2 >= this.J.length) {
                removeView(textView);
                this.E.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(h.m, (ViewGroup) this, false);
                    this.E.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.J[i2]);
                textView.setTag(f.n, Integer.valueOf(i2));
                u.m0(textView, this.F);
                textView.setTextColor(this.L);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.J[i2]));
                }
            }
        }
    }

    public void F(String[] strArr, int i) {
        this.J = strArr;
        G(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.d
    public void a(float f2, boolean z) {
        if (Math.abs(this.K - f2) > 0.001f) {
            this.K = f2;
            D();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c.D0(accessibilityNodeInfo).c0(c.b.b(1, this.J.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        D();
    }

    @Override // com.google.android.material.timepicker.a
    public void w(int i) {
        if (i != v()) {
            super.w(i);
            this.B.j(v());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.C = new Rect();
        this.D = new RectF();
        this.E = new SparseArray<>();
        this.H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.O0, i, k.y);
        Resources resources = getResources();
        ColorStateList colorStateListA = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, l.Q0);
        this.L = colorStateListA;
        LayoutInflater.from(context).inflate(h.n, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(f.h);
        this.B = clockHandView;
        this.I = resources.getDimensionPixelSize(d.m);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.G = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = a.a.k.a.a.c(context, b.d.a.d.c.f2577f).getDefaultColor();
        ColorStateList colorStateListA2 = b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, l.P0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.F = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, BuildConfig.FLAVOR);
        F(strArr, 0);
    }
}
