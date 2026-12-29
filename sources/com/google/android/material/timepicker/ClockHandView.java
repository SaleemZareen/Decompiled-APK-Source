package com.google.android.material.timepicker;

import a.h.l.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import b.d.a.d.k;
import b.d.a.d.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ValueAnimator f7685f;
    private boolean g;
    private float h;
    private float i;
    private boolean j;
    private int k;
    private final List<d> l;
    private final int m;
    private final float n;
    private final Paint o;
    private final RectF p;
    private final int q;
    private float r;
    private boolean s;
    private c t;
    private double u;
    private int v;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    class b extends AnimatorListenerAdapter {
        b(ClockHandView clockHandView) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void a(float f2, boolean z);
    }

    public interface d {
        void a(float f2, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.d.a.d.b.x);
    }

    private void c(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f2 = width;
        float fCos = (this.v * ((float) Math.cos(this.u))) + f2;
        float f3 = height;
        float fSin = (this.v * ((float) Math.sin(this.u))) + f3;
        this.o.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.m, this.o);
        double dSin = Math.sin(this.u);
        double dCos = Math.cos(this.u);
        double d2 = this.v - this.m;
        Double.isNaN(d2);
        Double.isNaN(d2);
        this.o.setStrokeWidth(this.q);
        canvas.drawLine(f2, f3, width + ((int) (dCos * d2)), height + ((int) (d2 * dSin)), this.o);
        canvas.drawCircle(f2, f3, this.n, this.o);
    }

    private int e(float f2, float f3) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f3 - (getHeight() / 2), f2 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    private Pair<Float, Float> h(float f2) {
        float f3 = f();
        if (Math.abs(f3 - f2) > 180.0f) {
            if (f3 > 180.0f && f2 < 180.0f) {
                f2 += 360.0f;
            }
            if (f3 < 180.0f && f2 > 180.0f) {
                f3 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(f3), Float.valueOf(f2));
    }

    private boolean i(float f2, float f3, boolean z, boolean z2, boolean z3) {
        float fE = e(f2, f3);
        boolean z4 = false;
        boolean z5 = f() != fE;
        if (z2 && z5) {
            return true;
        }
        if (!z5 && !z) {
            return false;
        }
        if (z3 && this.g) {
            z4 = true;
        }
        l(fE, z4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(float f2, boolean z) {
        float f3 = f2 % 360.0f;
        this.r = f3;
        this.u = Math.toRadians(f3 - 90.0f);
        int height = getHeight() / 2;
        float width = (getWidth() / 2) + (this.v * ((float) Math.cos(this.u)));
        float fSin = height + (this.v * ((float) Math.sin(this.u)));
        RectF rectF = this.p;
        int i = this.m;
        rectF.set(width - i, fSin - i, width + i, fSin + i);
        Iterator<d> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().a(f3, z);
        }
        invalidate();
    }

    public void b(d dVar) {
        this.l.add(dVar);
    }

    public RectF d() {
        return this.p;
    }

    public float f() {
        return this.r;
    }

    public int g() {
        return this.m;
    }

    public void j(int i) {
        this.v = i;
        invalidate();
    }

    public void k(float f2) {
        l(f2, false);
    }

    public void l(float f2, boolean z) {
        ValueAnimator valueAnimator = this.f7685f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            m(f2, false);
            return;
        }
        Pair<Float, Float> pairH = h(f2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pairH.first).floatValue(), ((Float) pairH.second).floatValue());
        this.f7685f = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f7685f.addUpdateListener(new a());
        this.f7685f.addListener(new b(this));
        this.f7685f.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k(f());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        c cVar;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i = (int) (x - this.h);
                int i2 = (int) (y - this.i);
                this.j = (i * i) + (i2 * i2) > this.k;
                boolean z4 = this.s;
                z = actionMasked == 1;
                z2 = z4;
            } else {
                z = false;
                z2 = false;
            }
            z3 = false;
        } else {
            this.h = x;
            this.i = y;
            this.j = true;
            this.s = false;
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean zI = i(x, y, z2, z3, z) | this.s;
        this.s = zI;
        if (zI && z && (cVar = this.t) != null) {
            cVar.a(e(x, y), this.j);
        }
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new ArrayList();
        Paint paint = new Paint();
        this.o = paint;
        this.p = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.R0, i, k.y);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.T0, 0);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.U0, 0);
        Resources resources = getResources();
        this.q = resources.getDimensionPixelSize(b.d.a.d.d.n);
        this.n = resources.getDimensionPixelSize(b.d.a.d.d.l);
        int color = typedArrayObtainStyledAttributes.getColor(l.S0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        k(0.0f);
        this.k = ViewConfiguration.get(context).getScaledTouchSlop();
        u.w0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
