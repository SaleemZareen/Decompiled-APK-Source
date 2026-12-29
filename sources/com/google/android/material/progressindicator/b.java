package com.google.android.material.progressindicator;

import a.h.l.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.google.android.material.internal.o;
import com.google.android.material.progressindicator.c;
import java.util.Arrays;

/* JADX INFO: compiled from: BaseProgressIndicator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<S extends com.google.android.material.progressindicator.c> extends ProgressBar {
    static final int s = b.d.a.d.k.x;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    S f7528f;
    private int g;
    private boolean h;
    private boolean i;
    private final int j;
    private long k;
    com.google.android.material.progressindicator.a l;
    private boolean m;
    private int n;
    private final Runnable o;
    private final Runnable p;
    private final a.u.a.a.b q;
    private final a.u.a.a.b r;

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class RunnableC0220b implements Runnable {
        RunnableC0220b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.j();
            b.this.k = -1L;
        }
    }

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class c extends a.u.a.a.b {
        c() {
        }

        @Override // a.u.a.a.b
        public void a(Drawable drawable) {
            b.this.setIndeterminate(false);
            b.this.o(0, false);
            b bVar = b.this;
            bVar.o(bVar.g, b.this.h);
        }
    }

    /* JADX INFO: compiled from: BaseProgressIndicator.java */
    class d extends a.u.a.a.b {
        d() {
        }

        @Override // a.u.a.a.b
        public void a(Drawable drawable) {
            super.a(drawable);
            if (b.this.m) {
                return;
            }
            b bVar = b.this;
            bVar.setVisibility(bVar.n);
        }
    }

    protected b(Context context, AttributeSet attributeSet, int i, int i2) {
        super(com.google.android.material.theme.a.a.c(context, attributeSet, i, s), attributeSet, i);
        this.m = false;
        this.n = 4;
        this.o = new a();
        this.p = new RunnableC0220b();
        this.q = new c();
        this.r = new d();
        Context context2 = getContext();
        this.f7528f = (S) i(context2, attributeSet);
        TypedArray typedArrayH = o.h(context2, attributeSet, b.d.a.d.l.u, i, i2, new int[0]);
        typedArrayH.getInt(b.d.a.d.l.z, -1);
        this.j = Math.min(typedArrayH.getInt(b.d.a.d.l.x, -1), com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        typedArrayH.recycle();
        this.l = new com.google.android.material.progressindicator.a();
        this.i = true;
    }

    private f<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().u();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ((e) getCurrentDrawable()).p(false, false, true);
        if (m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.j > 0) {
            SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    private void n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().t().d(this.q);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().l(this.r);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().l(this.r);
        }
    }

    private void p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().r(this.r);
            getIndeterminateDrawable().t().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().r(this.r);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f7528f.f7538f;
    }

    public int[] getIndicatorColor() {
        return this.f7528f.f7535c;
    }

    public int getShowAnimationBehavior() {
        return this.f7528f.f7537e;
    }

    public int getTrackColor() {
        return this.f7528f.f7536d;
    }

    public int getTrackCornerRadius() {
        return this.f7528f.f7534b;
    }

    public int getTrackThickness() {
        return this.f7528f.f7533a;
    }

    protected void h(boolean z) {
        if (this.i) {
            ((e) getCurrentDrawable()).p(q(), false, z);
        }
    }

    abstract S i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    boolean l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public void o(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.g = i;
            this.h = z;
            this.m = true;
            if (!getIndeterminateDrawable().isVisible() || this.l.a(getContext().getContentResolver()) == 0.0f) {
                this.q.a(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().t().f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        if (q()) {
            k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.p);
        removeCallbacks(this.o);
        ((e) getCurrentDrawable()).h();
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        f<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        int iE = currentDrawingDelegate.e();
        int iD = currentDrawingDelegate.d();
        setMeasuredDimension(iE < 0 ? getMeasuredWidth() : iE + getPaddingLeft() + getPaddingRight(), iD < 0 ? getMeasuredHeight() : iD + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        h(i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        h(false);
    }

    boolean q() {
        return u.R(this) && getWindowVisibility() == 0 && l();
    }

    public void setAnimatorDurationScaleProvider(com.google.android.material.progressindicator.a aVar) {
        this.l = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().h = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().h = aVar;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.f7528f.f7538f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        if (z == isIndeterminate()) {
            return;
        }
        if (q() && z) {
            throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
        }
        e eVar = (e) getCurrentDrawable();
        if (eVar != null) {
            eVar.h();
        }
        super.setIndeterminate(z);
        e eVar2 = (e) getCurrentDrawable();
        if (eVar2 != null) {
            eVar2.p(q(), false, false);
        }
        this.m = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof h)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((e) drawable).h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{b.d.a.d.r.a.b(getContext(), b.d.a.d.b.l, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f7528f.f7535c = iArr;
        getIndeterminateDrawable().t().c();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        o(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof com.google.android.material.progressindicator.d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            com.google.android.material.progressindicator.d dVar = (com.google.android.material.progressindicator.d) drawable;
            dVar.h();
            super.setProgressDrawable(dVar);
            dVar.z(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.f7528f.f7537e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        S s2 = this.f7528f;
        if (s2.f7536d != i) {
            s2.f7536d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        S s2 = this.f7528f;
        if (s2.f7534b != i) {
            s2.f7534b = Math.min(i, s2.f7533a / 2);
        }
    }

    public void setTrackThickness(int i) {
        S s2 = this.f7528f;
        if (s2.f7533a != i) {
            s2.f7533a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.n = i;
    }

    @Override // android.widget.ProgressBar
    public h<S> getIndeterminateDrawable() {
        return (h) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public com.google.android.material.progressindicator.d<S> getProgressDrawable() {
        return (com.google.android.material.progressindicator.d) super.getProgressDrawable();
    }
}
