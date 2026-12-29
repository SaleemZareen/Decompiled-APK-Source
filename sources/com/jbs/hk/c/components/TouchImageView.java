package com.jbs.hk.c.components;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes2.dex */
public class TouchImageView extends ImageView {
    private float A;
    private float B;
    private ScaleGestureDetector C;
    private GestureDetector D;
    private GestureDetector.OnDoubleTapListener E;
    private View.OnTouchListener F;
    private f G;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10164f;
    private Matrix g;
    private Matrix h;
    private i i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float[] n;
    private Context o;
    private d p;
    private ImageView.ScaleType q;
    private boolean r;
    private boolean s;
    private j t;
    private int u;
    private int v;
    private int w;
    private int x;
    private float y;
    private float z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10165a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f10165a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10165a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10165a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10165a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10165a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @TargetApi(9)
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Scroller f10166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        OverScroller f10167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10168c;

        public b(TouchImageView touchImageView, Context context) {
            if (Build.VERSION.SDK_INT < 9) {
                this.f10168c = true;
                this.f10166a = new Scroller(context);
            } else {
                this.f10168c = false;
                this.f10167b = new OverScroller(context);
            }
        }

        public boolean a() {
            if (this.f10168c) {
                return this.f10166a.computeScrollOffset();
            }
            this.f10167b.computeScrollOffset();
            return this.f10167b.computeScrollOffset();
        }

        public void b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.f10168c) {
                this.f10166a.fling(i, i2, i3, i4, i5, i6, i7, i8);
            } else {
                this.f10167b.fling(i, i2, i3, i4, i5, i6, i7, i8);
            }
        }

        public void c(boolean z) {
            if (this.f10168c) {
                this.f10166a.forceFinished(z);
            } else {
                this.f10167b.forceFinished(z);
            }
        }

        public int d() {
            return this.f10168c ? this.f10166a.getCurrX() : this.f10167b.getCurrX();
        }

        public int e() {
            return this.f10168c ? this.f10166a.getCurrY() : this.f10167b.getCurrY();
        }

        public boolean f() {
            return this.f10168c ? this.f10166a.isFinished() : this.f10167b.isFinished();
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f10169f;
        private float g;
        private float h;
        private float i;
        private float j;
        private boolean k;
        private AccelerateDecelerateInterpolator l = new AccelerateDecelerateInterpolator();
        private PointF m;
        private PointF n;

        c(float f2, float f3, float f4, boolean z) {
            TouchImageView.this.setState(i.ANIMATE_ZOOM);
            this.f10169f = System.currentTimeMillis();
            this.g = TouchImageView.this.f10164f;
            this.h = f2;
            this.k = z;
            PointF pointFP = TouchImageView.this.P(f3, f4, false);
            float f5 = pointFP.x;
            this.i = f5;
            float f6 = pointFP.y;
            this.j = f6;
            this.m = TouchImageView.this.O(f5, f6);
            this.n = new PointF(TouchImageView.this.u / 2, TouchImageView.this.v / 2);
        }

        private double a(float f2) {
            float f3 = this.g;
            double d2 = f3 + (f2 * (this.h - f3));
            double d3 = TouchImageView.this.f10164f;
            Double.isNaN(d2);
            Double.isNaN(d3);
            return d2 / d3;
        }

        private float b() {
            return this.l.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f10169f) / 500.0f));
        }

        private void c(float f2) {
            PointF pointF = this.m;
            float f3 = pointF.x;
            PointF pointF2 = this.n;
            float f4 = f3 + ((pointF2.x - f3) * f2);
            float f5 = pointF.y;
            float f6 = f5 + (f2 * (pointF2.y - f5));
            PointF pointFO = TouchImageView.this.O(this.i, this.j);
            TouchImageView.this.g.postTranslate(f4 - pointFO.x, f6 - pointFO.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            float fB = b();
            TouchImageView.this.J(a(fB), this.i, this.j, this.k);
            c(fB);
            TouchImageView.this.C();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.g);
            if (TouchImageView.this.G != null) {
                TouchImageView.this.G.a();
            }
            if (fB < 1.0f) {
                TouchImageView.this.A(this);
            } else {
                TouchImageView.this.setState(i.NONE);
            }
        }
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        b f10170f;
        int g;
        int h;

        d(int i, int i2) {
            int imageWidth;
            int i3;
            int imageHeight;
            int i4;
            TouchImageView.this.setState(i.FLING);
            this.f10170f = new b(TouchImageView.this, TouchImageView.this.o);
            TouchImageView.this.g.getValues(TouchImageView.this.n);
            int i5 = (int) TouchImageView.this.n[2];
            int i6 = (int) TouchImageView.this.n[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.u) {
                imageWidth = TouchImageView.this.u - ((int) TouchImageView.this.getImageWidth());
                i3 = 0;
            } else {
                imageWidth = i5;
                i3 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.v) {
                imageHeight = TouchImageView.this.v - ((int) TouchImageView.this.getImageHeight());
                i4 = 0;
            } else {
                imageHeight = i6;
                i4 = imageHeight;
            }
            this.f10170f.b(i5, i6, i, i2, imageWidth, i3, imageHeight, i4);
            this.g = i5;
            this.h = i6;
        }

        public void a() {
            if (this.f10170f != null) {
                TouchImageView.this.setState(i.NONE);
                this.f10170f.c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.G != null) {
                TouchImageView.this.G.a();
            }
            if (this.f10170f.f()) {
                this.f10170f = null;
                return;
            }
            if (this.f10170f.a()) {
                int iD = this.f10170f.d();
                int iE = this.f10170f.e();
                int i = iD - this.g;
                int i2 = iE - this.h;
                this.g = iD;
                this.h = iE;
                TouchImageView.this.g.postTranslate(i, i2);
                TouchImageView.this.D();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.g);
                TouchImageView.this.A(this);
            }
        }
    }

    private class e extends GestureDetector.SimpleOnGestureListener {
        private e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = TouchImageView.this.E != null ? TouchImageView.this.E.onDoubleTap(motionEvent) : false;
            if (TouchImageView.this.i != i.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.this.A(TouchImageView.this.new c(TouchImageView.this.f10164f == TouchImageView.this.j ? TouchImageView.this.k : TouchImageView.this.j, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchImageView.this.E != null) {
                return TouchImageView.this.E.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (TouchImageView.this.p != null) {
                TouchImageView.this.p.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.p = touchImageView.new d((int) f2, (int) f3);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.A(touchImageView2.p);
            return super.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return TouchImageView.this.E != null ? TouchImageView.this.E.onSingleTapConfirmed(motionEvent) : TouchImageView.this.performClick();
        }

        /* synthetic */ e(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public interface f {
        void a();
    }

    private class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private h() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.J(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (TouchImageView.this.G == null) {
                return true;
            }
            TouchImageView.this.G.a();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(i.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(i.NONE);
            float f2 = TouchImageView.this.f10164f;
            boolean z = true;
            if (TouchImageView.this.f10164f > TouchImageView.this.k) {
                f2 = TouchImageView.this.k;
            } else if (TouchImageView.this.f10164f < TouchImageView.this.j) {
                f2 = TouchImageView.this.j;
            } else {
                z = false;
            }
            float f3 = f2;
            if (z) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.A(touchImageView.new c(f3, touchImageView.u / 2, TouchImageView.this.v / 2, true));
            }
        }

        /* synthetic */ h(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    private enum i {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    private class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f10175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ImageView.ScaleType f10178d;

        public j(TouchImageView touchImageView, float f2, float f3, float f4, ImageView.ScaleType scaleType) {
            this.f10175a = f2;
            this.f10176b = f3;
            this.f10177c = f4;
            this.f10178d = scaleType;
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E = null;
        this.F = null;
        this.G = null;
        N(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(16)
    public void A(Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            postOnAnimation(runnable);
        } else {
            postDelayed(runnable, 16L);
        }
    }

    private void B() {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.g == null || this.h == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float f2 = intrinsicWidth;
        float fMax = this.u / f2;
        float f3 = intrinsicHeight;
        float f4 = this.v / f3;
        int i2 = a.f10165a[this.q.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    fMax = Math.min(1.0f, Math.min(fMax, f4));
                    f4 = fMax;
                } else if (i2 != 4) {
                    if (i2 != 5) {
                        throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                    }
                }
                fMax = Math.min(fMax, f4);
            } else {
                fMax = Math.max(fMax, f4);
            }
            f4 = fMax;
        } else {
            fMax = 1.0f;
            f4 = 1.0f;
        }
        int i3 = this.u;
        float f5 = i3 - (fMax * f2);
        int i4 = this.v;
        float f6 = i4 - (f4 * f3);
        this.y = i3 - f5;
        this.z = i4 - f6;
        if (G() || this.r) {
            if (this.A == 0.0f || this.B == 0.0f) {
                I();
            }
            this.h.getValues(this.n);
            float[] fArr = this.n;
            float f7 = this.y / f2;
            float f8 = this.f10164f;
            fArr[0] = f7 * f8;
            fArr[4] = (this.z / f3) * f8;
            float f9 = fArr[2];
            float f10 = fArr[5];
            Q(2, f9, this.A * f8, getImageWidth(), this.w, this.u, intrinsicWidth);
            Q(5, f10, this.B * this.f10164f, getImageHeight(), this.x, this.v, intrinsicHeight);
            this.g.setValues(this.n);
        } else {
            this.g.setScale(fMax, f4);
            this.g.postTranslate(f5 / 2.0f, f6 / 2.0f);
            this.f10164f = 1.0f;
        }
        D();
        setImageMatrix(this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        D();
        this.g.getValues(this.n);
        float imageWidth = getImageWidth();
        int i2 = this.u;
        if (imageWidth < i2) {
            this.n[2] = (i2 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i3 = this.v;
        if (imageHeight < i3) {
            this.n[5] = (i3 - getImageHeight()) / 2.0f;
        }
        this.g.setValues(this.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.g.getValues(this.n);
        float[] fArr = this.n;
        float f2 = fArr[2];
        float f3 = fArr[5];
        float F = F(f2, this.u, getImageWidth());
        float F2 = F(f3, this.v, getImageHeight());
        if (F == 0.0f && F2 == 0.0f) {
            return;
        }
        this.g.postTranslate(F, F2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float E(float f2, float f3, float f4) {
        if (f4 <= f3) {
            return 0.0f;
        }
        return f2;
    }

    private float F(float f2, float f3, float f4) {
        float f5;
        float f6;
        if (f4 <= f3) {
            f6 = f3 - f4;
            f5 = 0.0f;
        } else {
            f5 = f3 - f4;
            f6 = 0.0f;
        }
        if (f2 < f5) {
            return (-f2) + f5;
        }
        if (f2 > f6) {
            return (-f2) + f6;
        }
        return 0.0f;
    }

    private void I() {
        Matrix matrix = this.g;
        if (matrix == null || this.v == 0 || this.u == 0) {
            return;
        }
        matrix.getValues(this.n);
        this.h.setValues(this.n);
        this.B = this.z;
        this.A = this.y;
        this.x = this.v;
        this.w = this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(double d2, float f2, float f3, boolean z) {
        float f4;
        float f5;
        if (z) {
            f4 = this.l;
            f5 = this.m;
        } else {
            f4 = this.j;
            f5 = this.k;
        }
        float f6 = this.f10164f;
        double d3 = f6;
        Double.isNaN(d3);
        float f7 = (float) (d3 * d2);
        this.f10164f = f7;
        if (f7 > f5) {
            this.f10164f = f5;
            d2 = f5 / f6;
        } else if (f7 < f4) {
            this.f10164f = f4;
            d2 = f4 / f6;
        }
        float f8 = (float) d2;
        this.g.postScale(f8, f8, f2, f3);
        C();
    }

    private int K(int i2, int i3, int i4) {
        if (i2 != Integer.MIN_VALUE) {
            return i2 != 0 ? i3 : i4;
        }
        return Math.min(i4, i3);
    }

    private void N(Context context) {
        super.setClickable(true);
        this.o = context;
        a aVar = null;
        this.C = new ScaleGestureDetector(context, new h(this, aVar));
        this.D = new GestureDetector(context, new e(this, aVar));
        this.g = new Matrix();
        this.h = new Matrix();
        this.n = new float[9];
        this.f10164f = 1.0f;
        if (this.q == null) {
            this.q = ImageView.ScaleType.FIT_CENTER;
        }
        this.j = 1.0f;
        this.k = 3.0f;
        this.l = 1.0f * 0.75f;
        this.m = 3.0f * 1.25f;
        setImageMatrix(this.g);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(i.NONE);
        this.s = false;
        super.setOnTouchListener(new g(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF O(float f2, float f3) {
        this.g.getValues(this.n);
        return new PointF(this.n[2] + (getImageWidth() * (f2 / getDrawable().getIntrinsicWidth())), this.n[5] + (getImageHeight() * (f3 / getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF P(float f2, float f3, boolean z) {
        this.g.getValues(this.n);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.n;
        float f4 = fArr[2];
        float f5 = fArr[5];
        float imageWidth = ((f2 - f4) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f3 - f5) * intrinsicHeight) / getImageHeight();
        if (z) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    private void Q(int i2, float f2, float f3, float f4, int i3, int i4, int i5) {
        float f5 = i4;
        if (f4 < f5) {
            float[] fArr = this.n;
            fArr[i2] = (f5 - (i5 * fArr[0])) * 0.5f;
        } else if (f2 > 0.0f) {
            this.n[i2] = -((f4 - f5) * 0.5f);
        } else {
            this.n[i2] = -((((Math.abs(f2) + (i3 * 0.5f)) / f3) * f4) - (f5 * 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.z * this.f10164f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.y * this.f10164f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(i iVar) {
        this.i = iVar;
    }

    public boolean G() {
        return this.f10164f != 1.0f;
    }

    public void H() {
        this.f10164f = 1.0f;
        B();
    }

    public void L(float f2, float f3, float f4) {
        M(f2, f3, f4, this.q);
    }

    public void M(float f2, float f3, float f4, ImageView.ScaleType scaleType) {
        if (!this.s) {
            this.t = new j(this, f2, f3, f4, scaleType);
            return;
        }
        if (scaleType != this.q) {
            setScaleType(scaleType);
        }
        H();
        J(f2, this.u / 2, this.v / 2, true);
        this.g.getValues(this.n);
        this.n[2] = -((f3 * getImageWidth()) - (this.u * 0.5f));
        this.n[5] = -((f4 * getImageHeight()) - (this.v * 0.5f));
        this.g.setValues(this.n);
        D();
        setImageMatrix(this.g);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        this.g.getValues(this.n);
        float f2 = this.n[2];
        if (getImageWidth() < this.u) {
            return false;
        }
        if (f2 < -1.0f || i2 >= 0) {
            return (Math.abs(f2) + ((float) this.u)) + 1.0f < getImageWidth() || i2 <= 0;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f10164f;
    }

    public float getMaxZoom() {
        return this.k;
    }

    public float getMinZoom() {
        return this.j;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.q;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFP = P(this.u / 2, this.v / 2, true);
        pointFP.x /= intrinsicWidth;
        pointFP.y /= intrinsicHeight;
        return pointFP;
    }

    public RectF getZoomedRect() {
        if (this.q == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFP = P(0.0f, 0.0f, true);
        PointF pointFP2 = P(this.u, this.v, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFP.x / intrinsicWidth, pointFP.y / intrinsicHeight, pointFP2.x / intrinsicWidth, pointFP2.y / intrinsicHeight);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        I();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.s = true;
        this.r = true;
        j jVar = this.t;
        if (jVar != null) {
            M(jVar.f10175a, jVar.f10176b, jVar.f10177c, jVar.f10178d);
            this.t = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        this.u = K(mode, size, intrinsicWidth);
        int iK = K(mode2, size2, intrinsicHeight);
        this.v = iK;
        setMeasuredDimension(this.u, iK);
        B();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f10164f = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.n = floatArray;
        this.h.setValues(floatArray);
        this.B = bundle.getFloat("matchViewHeight");
        this.A = bundle.getFloat("matchViewWidth");
        this.x = bundle.getInt("viewHeight");
        this.w = bundle.getInt("viewWidth");
        this.r = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f10164f);
        bundle.putFloat("matchViewHeight", this.z);
        bundle.putFloat("matchViewWidth", this.y);
        bundle.putInt("viewWidth", this.u);
        bundle.putInt("viewHeight", this.v);
        this.g.getValues(this.n);
        bundle.putFloatArray("matrix", this.n);
        bundle.putBoolean("imageRendered", this.r);
        return bundle;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        I();
        B();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        I();
        B();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        I();
        B();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        I();
        B();
    }

    public void setMaxZoom(float f2) {
        this.k = f2;
        this.m = f2 * 1.25f;
    }

    public void setMinZoom(float f2) {
        this.j = f2;
        this.l = f2 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.E = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(f fVar) {
        this.G = fVar;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.F = onTouchListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.q = scaleType;
        if (this.s) {
            setZoom(this);
        }
    }

    public void setZoom(float f2) {
        L(f2, 0.5f, 0.5f);
    }

    private class g implements View.OnTouchListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PointF f10172f;

        private g() {
            this.f10172f = new PointF();
        }

        /* JADX WARN: Code duplicated, block: B:19:0x009d  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TouchImageView.this.C.onTouchEvent(motionEvent);
            TouchImageView.this.D.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            i iVar = TouchImageView.this.i;
            i iVar2 = i.NONE;
            if (iVar == iVar2 || TouchImageView.this.i == i.DRAG || TouchImageView.this.i == i.FLING) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f10172f.set(pointF);
                    if (TouchImageView.this.p != null) {
                        TouchImageView.this.p.a();
                    }
                    TouchImageView.this.setState(i.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(iVar2);
                } else if (action != 2) {
                    if (action == 6) {
                        TouchImageView.this.setState(iVar2);
                    }
                } else if (TouchImageView.this.i == i.DRAG) {
                    float f2 = pointF.x;
                    PointF pointF2 = this.f10172f;
                    float f3 = f2 - pointF2.x;
                    float f4 = pointF.y - pointF2.y;
                    TouchImageView touchImageView = TouchImageView.this;
                    float fE = touchImageView.E(f3, touchImageView.u, TouchImageView.this.getImageWidth());
                    TouchImageView touchImageView2 = TouchImageView.this;
                    TouchImageView.this.g.postTranslate(fE, touchImageView2.E(f4, touchImageView2.v, TouchImageView.this.getImageHeight()));
                    TouchImageView.this.D();
                    this.f10172f.set(pointF.x, pointF.y);
                }
            }
            TouchImageView touchImageView3 = TouchImageView.this;
            touchImageView3.setImageMatrix(touchImageView3.g);
            if (TouchImageView.this.F != null) {
                TouchImageView.this.F.onTouch(view, motionEvent);
            }
            if (TouchImageView.this.G != null) {
                TouchImageView.this.G.a();
            }
            return true;
        }

        /* synthetic */ g(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        M(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }
}
