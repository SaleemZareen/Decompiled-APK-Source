package com.github.mikephil.charting.charts;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import b.c.a.a.c.e;
import b.c.a.a.c.h;
import b.c.a.a.h.f;
import b.c.a.a.i.i;
import b.c.a.a.i.j;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.g;
import java.util.ArrayList;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Chart.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public abstract class b<T extends g<? extends b.c.a.a.f.b.d<? extends Entry>>> extends ViewGroup implements b.c.a.a.f.a.c {
    private float A;
    private float B;
    private float C;
    private float D;
    private boolean E;
    protected b.c.a.a.e.c[] F;
    protected float G;
    protected boolean H;
    protected b.c.a.a.c.d I;
    protected ArrayList<Runnable> J;
    private boolean K;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f4398f;
    protected T g;
    protected boolean h;
    private boolean i;
    private float j;
    protected b.c.a.a.d.b k;
    protected Paint l;
    protected Paint m;
    protected h n;
    protected boolean o;
    protected b.c.a.a.c.c p;
    protected e q;
    protected b.c.a.a.g.d r;
    protected b.c.a.a.g.b s;
    private String t;
    private b.c.a.a.g.c u;
    protected f v;
    protected b.c.a.a.h.d w;
    protected b.c.a.a.e.e x;
    protected j y;
    protected b.c.a.a.a.a z;

    /* JADX INFO: compiled from: Chart.java */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.postInvalidate();
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4398f = false;
        this.g = null;
        this.h = true;
        this.i = true;
        this.j = 0.9f;
        this.k = new b.c.a.a.d.b(0);
        this.o = true;
        this.t = "No chart data available.";
        this.y = new j();
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = false;
        this.G = 0.0f;
        this.H = true;
        this.J = new ArrayList<>();
        this.K = false;
        n();
    }

    private void u(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback(null);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                viewGroup.removeAllViews();
                return;
            } else {
                u(viewGroup.getChildAt(i));
                i++;
            }
        }
    }

    protected abstract void f();

    public void g() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public b.c.a.a.a.a getAnimator() {
        return this.z;
    }

    public b.c.a.a.i.e getCenter() {
        return b.c.a.a.i.e.c(getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public b.c.a.a.i.e getCenterOfView() {
        return getCenter();
    }

    public b.c.a.a.i.e getCenterOffsets() {
        return this.y.n();
    }

    public Bitmap getChartBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        draw(canvas);
        return bitmapCreateBitmap;
    }

    public RectF getContentRect() {
        return this.y.o();
    }

    public T getData() {
        return this.g;
    }

    public b.c.a.a.d.d getDefaultValueFormatter() {
        return this.k;
    }

    public b.c.a.a.c.c getDescription() {
        return this.p;
    }

    public float getDragDecelerationFrictionCoef() {
        return this.j;
    }

    public float getExtraBottomOffset() {
        return this.C;
    }

    public float getExtraLeftOffset() {
        return this.D;
    }

    public float getExtraRightOffset() {
        return this.B;
    }

    public float getExtraTopOffset() {
        return this.A;
    }

    public b.c.a.a.e.c[] getHighlighted() {
        return this.F;
    }

    public b.c.a.a.e.e getHighlighter() {
        return this.x;
    }

    public ArrayList<Runnable> getJobs() {
        return this.J;
    }

    public e getLegend() {
        return this.q;
    }

    public f getLegendRenderer() {
        return this.v;
    }

    public b.c.a.a.c.d getMarker() {
        return this.I;
    }

    @Deprecated
    public b.c.a.a.c.d getMarkerView() {
        return getMarker();
    }

    @Override // b.c.a.a.f.a.c
    public float getMaxHighlightDistance() {
        return this.G;
    }

    public abstract /* synthetic */ int getMaxVisibleCount();

    public b.c.a.a.g.c getOnChartGestureListener() {
        return this.u;
    }

    public b.c.a.a.g.b getOnTouchListener() {
        return this.s;
    }

    public b.c.a.a.h.d getRenderer() {
        return this.w;
    }

    public j getViewPortHandler() {
        return this.y;
    }

    public h getXAxis() {
        return this.n;
    }

    public float getXChartMax() {
        return this.n.F;
    }

    public float getXChartMin() {
        return this.n.G;
    }

    public float getXRange() {
        return this.n.H;
    }

    public abstract /* synthetic */ float getYChartMax();

    public abstract /* synthetic */ float getYChartMin();

    public float getYMax() {
        return this.g.o();
    }

    public float getYMin() {
        return this.g.q();
    }

    protected void h(Canvas canvas) {
        float height;
        float width;
        b.c.a.a.c.c cVar = this.p;
        if (cVar == null || !cVar.f()) {
            return;
        }
        b.c.a.a.i.e eVarI = this.p.i();
        this.l.setTypeface(this.p.c());
        this.l.setTextSize(this.p.b());
        this.l.setColor(this.p.a());
        this.l.setTextAlign(this.p.k());
        if (eVarI == null) {
            width = (getWidth() - this.y.H()) - this.p.d();
            height = (getHeight() - this.y.F()) - this.p.e();
        } else {
            float f2 = eVarI.f2250c;
            height = eVarI.f2251d;
            width = f2;
        }
        canvas.drawText(this.p.j(), width, height, this.l);
    }

    protected void i(Canvas canvas) {
        if (this.I == null || !p() || !v()) {
            return;
        }
        int i = 0;
        while (true) {
            b.c.a.a.e.c[] cVarArr = this.F;
            if (i >= cVarArr.length) {
                return;
            }
            b.c.a.a.e.c cVar = cVarArr[i];
            b.c.a.a.f.b.d dVarE = this.g.e(cVar.c());
            Entry entryI = this.g.i(this.F[i]);
            int iV = dVarE.v(entryI);
            if (entryI != null && iV <= dVarE.e0() * this.z.a()) {
                float[] fArrL = l(cVar);
                if (this.y.x(fArrL[0], fArrL[1])) {
                    this.I.a(entryI, cVar);
                    this.I.b(canvas, fArrL[0], fArrL[1]);
                }
            }
            i++;
        }
    }

    public void j() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    public b.c.a.a.e.c k(float f2, float f3) {
        if (this.g != null) {
            return getHighlighter().a(f2, f3);
        }
        Log.e("MPAndroidChart", "Can't select by touch. No data set.");
        return null;
    }

    protected float[] l(b.c.a.a.e.c cVar) {
        return new float[]{cVar.d(), cVar.e()};
    }

    public void m(b.c.a.a.e.c cVar, boolean z) {
        Entry entry = null;
        if (cVar == null) {
            this.F = null;
        } else {
            if (this.f4398f) {
                Log.i("MPAndroidChart", "Highlighted: " + cVar.toString());
            }
            Entry entryI = this.g.i(cVar);
            if (entryI == null) {
                this.F = null;
                cVar = null;
            } else {
                this.F = new b.c.a.a.e.c[]{cVar};
            }
            entry = entryI;
        }
        setLastHighlighted(this.F);
        if (z && this.r != null) {
            if (v()) {
                this.r.g(entry, cVar);
            } else {
                this.r.j();
            }
        }
        invalidate();
    }

    protected void n() {
        setWillNotDraw(false);
        if (Build.VERSION.SDK_INT < 11) {
            this.z = new b.c.a.a.a.a();
        } else {
            this.z = new b.c.a.a.a.a(new a());
        }
        i.v(getContext());
        this.G = i.e(500.0f);
        this.p = new b.c.a.a.c.c();
        e eVar = new e();
        this.q = eVar;
        this.v = new f(this.y, eVar);
        this.n = new h();
        this.l = new Paint(1);
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setColor(Color.rgb(247, 189, 51));
        this.m.setTextAlign(Paint.Align.CENTER);
        this.m.setTextSize(i.e(12.0f));
        if (this.f4398f) {
            Log.i(BuildConfig.FLAVOR, "Chart.init()");
        }
    }

    public boolean o() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.K) {
            u(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.g == null) {
            if (!TextUtils.isEmpty(this.t)) {
                b.c.a.a.i.e center = getCenter();
                canvas.drawText(this.t, center.f2250c, center.f2251d, this.m);
                return;
            }
            return;
        }
        if (this.E) {
            return;
        }
        f();
        this.E = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            getChildAt(i5).layout(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iE = (int) i.e(50.0f);
        setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), ViewGroup.resolveSize(iE, i)), Math.max(getSuggestedMinimumHeight(), ViewGroup.resolveSize(iE, i2)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.f4398f) {
            Log.i("MPAndroidChart", "OnSizeChanged()");
        }
        if (i > 0 && i2 > 0 && i < 10000 && i2 < 10000) {
            this.y.L(i, i2);
            if (this.f4398f) {
                Log.i("MPAndroidChart", "Setting chart dimens, width: " + i + ", height: " + i2);
            }
            Iterator<Runnable> it = this.J.iterator();
            while (it.hasNext()) {
                post(it.next());
            }
            this.J.clear();
        }
        s();
        super.onSizeChanged(i, i2, i3, i4);
    }

    public boolean p() {
        return this.H;
    }

    public boolean q() {
        return this.h;
    }

    public boolean r() {
        return this.f4398f;
    }

    public abstract void s();

    public void setData(T t) {
        this.g = t;
        this.E = false;
        if (t == null) {
            return;
        }
        t(t.q(), t.o());
        for (b.c.a.a.f.b.d dVar : this.g.g()) {
            if (dVar.g() || dVar.d0() == this.k) {
                dVar.t(this.k);
            }
        }
        s();
        if (this.f4398f) {
            Log.i("MPAndroidChart", "Data is set.");
        }
    }

    public void setDescription(b.c.a.a.c.c cVar) {
        this.p = cVar;
    }

    public void setDragDecelerationEnabled(boolean z) {
        this.i = z;
    }

    public void setDragDecelerationFrictionCoef(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 >= 1.0f) {
            f2 = 0.999f;
        }
        this.j = f2;
    }

    @Deprecated
    public void setDrawMarkerViews(boolean z) {
        setDrawMarkers(z);
    }

    public void setDrawMarkers(boolean z) {
        this.H = z;
    }

    public void setExtraBottomOffset(float f2) {
        this.C = i.e(f2);
    }

    public void setExtraLeftOffset(float f2) {
        this.D = i.e(f2);
    }

    public void setExtraRightOffset(float f2) {
        this.B = i.e(f2);
    }

    public void setExtraTopOffset(float f2) {
        this.A = i.e(f2);
    }

    public void setHardwareAccelerationEnabled(boolean z) {
        if (Build.VERSION.SDK_INT < 11) {
            Log.e("MPAndroidChart", "Cannot enable/disable hardware acceleration for devices below API level 11.");
        } else if (z) {
            setLayerType(2, null);
        } else {
            setLayerType(1, null);
        }
    }

    public void setHighlightPerTapEnabled(boolean z) {
        this.h = z;
    }

    public void setHighlighter(b.c.a.a.e.b bVar) {
        this.x = bVar;
    }

    protected void setLastHighlighted(b.c.a.a.e.c[] cVarArr) {
        if (cVarArr == null || cVarArr.length <= 0 || cVarArr[0] == null) {
            this.s.d(null);
        } else {
            this.s.d(cVarArr[0]);
        }
    }

    public void setLogEnabled(boolean z) {
        this.f4398f = z;
    }

    public void setMarker(b.c.a.a.c.d dVar) {
        this.I = dVar;
    }

    @Deprecated
    public void setMarkerView(b.c.a.a.c.d dVar) {
        setMarker(dVar);
    }

    public void setMaxHighlightDistance(float f2) {
        this.G = i.e(f2);
    }

    public void setNoDataText(String str) {
        this.t = str;
    }

    public void setNoDataTextColor(int i) {
        this.m.setColor(i);
    }

    public void setNoDataTextTypeface(Typeface typeface) {
        this.m.setTypeface(typeface);
    }

    public void setOnChartGestureListener(b.c.a.a.g.c cVar) {
        this.u = cVar;
    }

    public void setOnChartValueSelectedListener(b.c.a.a.g.d dVar) {
        this.r = dVar;
    }

    public void setOnTouchListener(b.c.a.a.g.b bVar) {
        this.s = bVar;
    }

    public void setRenderer(b.c.a.a.h.d dVar) {
        if (dVar != null) {
            this.w = dVar;
        }
    }

    public void setTouchEnabled(boolean z) {
        this.o = z;
    }

    public void setUnbindEnabled(boolean z) {
        this.K = z;
    }

    protected void t(float f2, float f3) {
        T t = this.g;
        this.k.b(i.i((t == null || t.h() < 2) ? Math.max(Math.abs(f2), Math.abs(f3)) : Math.abs(f3 - f2)));
    }

    public boolean v() {
        b.c.a.a.e.c[] cVarArr = this.F;
        return (cVarArr == null || cVarArr.length <= 0 || cVarArr[0] == null) ? false : true;
    }
}
