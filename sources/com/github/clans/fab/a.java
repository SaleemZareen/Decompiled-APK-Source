package com.github.clans.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.widget.TextView;

/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends TextView {
    private static final Xfermode x = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4366f;
    private int g;
    private int h;
    private int i;
    private Drawable j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private FloatingActionButton r;
    private Animation s;
    private Animation t;
    private boolean u;
    private boolean v;
    GestureDetector w;

    /* JADX INFO: renamed from: com.github.clans.fab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Label.java */
    class C0166a extends ViewOutlineProvider {
        C0166a(a aVar) {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    /* JADX INFO: compiled from: Label.java */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            a.this.s();
            if (a.this.r != null) {
                a.this.r.z();
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            a.this.t();
            if (a.this.r != null) {
                a.this.r.A();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Label.java */
    private class c extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f4368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Paint f4369b;

        /* synthetic */ c(a aVar, C0166a c0166a) {
            this();
        }

        private void a() {
            a.this.setLayerType(1, null);
            this.f4368a.setStyle(Paint.Style.FILL);
            this.f4368a.setColor(a.this.n);
            this.f4369b.setXfermode(a.x);
            if (a.this.isInEditMode()) {
                return;
            }
            this.f4368a.setShadowLayer(a.this.f4366f, a.this.g, a.this.h, a.this.i);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = new RectF(a.this.f4366f + Math.abs(a.this.g), a.this.f4366f + Math.abs(a.this.h), a.this.l, a.this.m);
            canvas.drawRoundRect(rectF, a.this.q, a.this.q, this.f4368a);
            canvas.drawRoundRect(rectF, a.this.q, a.this.q, this.f4369b);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        private c() {
            this.f4368a = new Paint(1);
            this.f4369b = new Paint(1);
            a();
        }
    }

    public a(Context context) {
        super(context);
        this.k = true;
        this.v = true;
        this.w = new GestureDetector(getContext(), new b());
    }

    private int k() {
        if (this.m == 0) {
            this.m = getMeasuredHeight();
        }
        return getMeasuredHeight() + m();
    }

    private int l() {
        if (this.l == 0) {
            this.l = getMeasuredWidth();
        }
        return getMeasuredWidth() + n();
    }

    @TargetApi(21)
    private Drawable o() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, p(this.o));
        stateListDrawable.addState(new int[0], p(this.n));
        if (!g.c()) {
            this.j = stateListDrawable;
            return stateListDrawable;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.p}), stateListDrawable, null);
        setOutlineProvider(new C0166a(this));
        setClipToOutline(true);
        this.j = rippleDrawable;
        return rippleDrawable;
    }

    private Drawable p(int i) {
        int i2 = this.q;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{i2, i2, i2, i2, i2, i2, i2, i2}, null, null));
        shapeDrawable.getPaint().setColor(i);
        return shapeDrawable;
    }

    @TargetApi(21)
    private void setBackgroundCompat(Drawable drawable) {
        if (g.b()) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
    }

    private void setShadow(FloatingActionButton floatingActionButton) {
        this.i = floatingActionButton.getShadowColor();
        this.f4366f = floatingActionButton.getShadowRadius();
        this.g = floatingActionButton.getShadowXOffset();
        this.h = floatingActionButton.getShadowYOffset();
        this.k = floatingActionButton.t();
    }

    private void u() {
        if (this.t != null) {
            this.s.cancel();
            startAnimation(this.t);
        }
    }

    private void v() {
        if (this.s != null) {
            this.t.cancel();
            startAnimation(this.s);
        }
    }

    int m() {
        if (this.k) {
            return this.f4366f + Math.abs(this.h);
        }
        return 0;
    }

    int n() {
        if (this.k) {
            return this.f4366f + Math.abs(this.g);
        }
        return 0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(l(), k());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        FloatingActionButton floatingActionButton = this.r;
        if (floatingActionButton == null || floatingActionButton.getOnClickListener() == null || !this.r.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            t();
            this.r.A();
        }
        this.w.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    void q(boolean z) {
        if (z) {
            u();
        }
        setVisibility(4);
    }

    boolean r() {
        return this.v;
    }

    @TargetApi(21)
    void s() {
        if (this.u) {
            this.j = getBackground();
        }
        Drawable drawable = this.j;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_pressed});
            return;
        }
        if (g.c()) {
            Drawable drawable2 = this.j;
            if (drawable2 instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable2;
                rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
                rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                rippleDrawable.setVisible(true, true);
            }
        }
    }

    void setCornerRadius(int i) {
        this.q = i;
    }

    void setFab(FloatingActionButton floatingActionButton) {
        this.r = floatingActionButton;
        setShadow(floatingActionButton);
    }

    void setHandleVisibilityChanges(boolean z) {
        this.v = z;
    }

    void setHideAnimation(Animation animation) {
        this.t = animation;
    }

    void setShowAnimation(Animation animation) {
        this.s = animation;
    }

    void setShowShadow(boolean z) {
        this.k = z;
    }

    void setUsingStyle(boolean z) {
        this.u = z;
    }

    @TargetApi(21)
    void t() {
        if (this.u) {
            this.j = getBackground();
        }
        Drawable drawable = this.j;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[0]);
            return;
        }
        if (g.c()) {
            Drawable drawable2 = this.j;
            if (drawable2 instanceof RippleDrawable) {
                RippleDrawable rippleDrawable = (RippleDrawable) drawable2;
                rippleDrawable.setState(new int[0]);
                rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                rippleDrawable.setVisible(true, true);
            }
        }
    }

    void w(int i, int i2, int i3) {
        this.n = i;
        this.o = i2;
        this.p = i3;
    }

    void x(boolean z) {
        if (z) {
            v();
        }
        setVisibility(0);
    }

    void y() {
        LayerDrawable layerDrawable;
        if (this.k) {
            layerDrawable = new LayerDrawable(new Drawable[]{new c(this, null), o()});
            layerDrawable.setLayerInset(1, this.f4366f + Math.abs(this.g), this.f4366f + Math.abs(this.h), this.f4366f + Math.abs(this.g), this.f4366f + Math.abs(this.h));
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{o()});
        }
        setBackgroundCompat(layerDrawable);
    }
}
