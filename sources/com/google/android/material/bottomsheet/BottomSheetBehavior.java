package com.google.android.material.bottomsheet;

import a.h.l.c0;
import a.h.l.u;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import b.d.a.d.j;
import b.d.a.d.k;
import b.d.a.d.l;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    private static final int R = k.g;
    a.j.a.c A;
    private boolean B;
    private int C;
    private boolean D;
    private int E;
    int F;
    int G;
    WeakReference<V> H;
    WeakReference<View> I;
    private final ArrayList<f> J;
    private VelocityTracker K;
    int L;
    private int M;
    boolean N;
    private Map<View, Integer> O;
    private int P;
    private final a.j.a.c.AbstractC0020c Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7336f;
    private int g;
    private int h;
    private boolean i;
    private b.d.a.d.b0.g j;
    private int k;
    private boolean l;
    private b.d.a.d.b0.k m;
    private boolean n;
    private BottomSheetBehavior<V>.g o;
    private ValueAnimator p;
    int q;
    int r;
    int s;
    float t;
    int u;
    float v;
    boolean w;
    private boolean x;
    private boolean y;
    int z;

    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f7337f;
        final /* synthetic */ int g;

        a(View view, int i) {
            this.f7337f = view;
            this.g = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.o0(this.f7337f, this.g);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.j != null) {
                BottomSheetBehavior.this.j.Y(fFloatValue);
            }
        }
    }

    class c implements p.c {
        c() {
        }

        @Override // com.google.android.material.internal.p.c
        public c0 a(View view, c0 c0Var, p.d dVar) {
            BottomSheetBehavior.this.k = c0Var.d().f326d;
            BottomSheetBehavior.this.v0(false);
            return c0Var;
        }
    }

    class d extends a.j.a.c.AbstractC0020c {
        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.G + bottomSheetBehavior.V()) / 2;
        }

        @Override // a.j.a.c.AbstractC0020c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // a.j.a.c.AbstractC0020c
        public int b(View view, int i, int i2) {
            int iV = BottomSheetBehavior.this.V();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return a.h.h.a.b(i, iV, bottomSheetBehavior.w ? bottomSheetBehavior.G : bottomSheetBehavior.u);
        }

        @Override // a.j.a.c.AbstractC0020c
        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.w ? bottomSheetBehavior.G : bottomSheetBehavior.u;
        }

        @Override // a.j.a.c.AbstractC0020c
        public void j(int i) {
            if (i == 1 && BottomSheetBehavior.this.y) {
                BottomSheetBehavior.this.m0(1);
            }
        }

        @Override // a.j.a.c.AbstractC0020c
        public void k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.T(i2);
        }

        @Override // a.j.a.c.AbstractC0020c
        public void l(View view, float f2, float f3) {
            int i;
            int i2 = 4;
            if (f3 < 0.0f) {
                if (BottomSheetBehavior.this.f7332b) {
                    i = BottomSheetBehavior.this.r;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior.s;
                    if (top > i3) {
                        i = i3;
                        i2 = 6;
                    } else {
                        i = bottomSheetBehavior.q;
                    }
                }
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.w && bottomSheetBehavior2.q0(view, f3)) {
                    if ((Math.abs(f2) >= Math.abs(f3) || f3 <= 500.0f) && !n(view)) {
                        if (BottomSheetBehavior.this.f7332b) {
                            i = BottomSheetBehavior.this.r;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.q) < Math.abs(view.getTop() - BottomSheetBehavior.this.s)) {
                            i = BottomSheetBehavior.this.q;
                        } else {
                            i = BottomSheetBehavior.this.s;
                            i2 = 6;
                        }
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.G;
                        i2 = 5;
                    }
                } else if (f3 == 0.0f || Math.abs(f2) > Math.abs(f3)) {
                    int top2 = view.getTop();
                    if (!BottomSheetBehavior.this.f7332b) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i4 = bottomSheetBehavior3.s;
                        if (top2 < i4) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior3.u)) {
                                i = BottomSheetBehavior.this.q;
                                i2 = 3;
                            } else {
                                i = BottomSheetBehavior.this.s;
                            }
                        } else if (Math.abs(top2 - i4) < Math.abs(top2 - BottomSheetBehavior.this.u)) {
                            i = BottomSheetBehavior.this.s;
                        } else {
                            i = BottomSheetBehavior.this.u;
                        }
                        i2 = 6;
                    } else if (Math.abs(top2 - BottomSheetBehavior.this.r) < Math.abs(top2 - BottomSheetBehavior.this.u)) {
                        i = BottomSheetBehavior.this.r;
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.u;
                    }
                } else if (BottomSheetBehavior.this.f7332b) {
                    i = BottomSheetBehavior.this.u;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - BottomSheetBehavior.this.s) < Math.abs(top3 - BottomSheetBehavior.this.u)) {
                        i = BottomSheetBehavior.this.s;
                        i2 = 6;
                    } else {
                        i = BottomSheetBehavior.this.u;
                    }
                }
            }
            BottomSheetBehavior.this.r0(view, i2, i, true);
        }

        @Override // a.j.a.c.AbstractC0020c
        public boolean m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.z;
            if (i2 == 1 || bottomSheetBehavior.N) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.L == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.I;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.H;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements a.h.l.d0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7341a;

        e(int i) {
            this.f7341a = i;
        }

        @Override // a.h.l.d0.f
        public boolean a(View view, a.h.l.d0.f.a aVar) {
            BottomSheetBehavior.this.l0(this.f7341a);
            return true;
        }
    }

    public static abstract class f {
        public abstract void a(View view, float f2);

        public abstract void b(View view, int i);
    }

    private class g implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final View f7343f;
        private boolean g;
        int h;

        g(View view, int i) {
            this.f7343f = view;
            this.h = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.j.a.c cVar = BottomSheetBehavior.this.A;
            if (cVar == null || !cVar.m(true)) {
                BottomSheetBehavior.this.m0(this.h);
            } else {
                u.e0(this.f7343f, this);
            }
            this.g = false;
        }
    }

    public BottomSheetBehavior() {
        this.f7331a = 0;
        this.f7332b = true;
        this.f7333c = false;
        this.o = null;
        this.t = 0.5f;
        this.v = -1.0f;
        this.y = true;
        this.z = 4;
        this.J = new ArrayList<>();
        this.P = -1;
        this.Q = new d();
    }

    private int L(V v, int i, int i2) {
        return u.b(v, v.getResources().getString(i), P(i2));
    }

    private void M() {
        int iO = O();
        if (this.f7332b) {
            this.u = Math.max(this.G - iO, this.r);
        } else {
            this.u = this.G - iO;
        }
    }

    private void N() {
        this.s = (int) (this.G * (1.0f - this.t));
    }

    private int O() {
        int i;
        if (this.f7336f) {
            return Math.min(Math.max(this.g, this.G - ((this.F * 9) / 16)), this.E);
        }
        return (this.l || (i = this.k) <= 0) ? this.f7335e : Math.max(this.f7335e, i + this.h);
    }

    private a.h.l.d0.f P(int i) {
        return new e(i);
    }

    private void Q(Context context, AttributeSet attributeSet, boolean z) {
        R(context, attributeSet, z, null);
    }

    private void R(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.i) {
            this.m = b.d.a.d.b0.k.e(context, attributeSet, b.d.a.d.b.f2509d, R).m();
            b.d.a.d.b0.g gVar = new b.d.a.d.b0.g(this.m);
            this.j = gVar;
            gVar.M(context);
            if (z && colorStateList != null) {
                this.j.X(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.j.setTint(typedValue.data);
        }
    }

    private void S() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.p.addUpdateListener(new b());
    }

    private float W() {
        VelocityTracker velocityTracker = this.K;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, this.f7334d);
        return this.K.getYVelocity(this.L);
    }

    private void Y(V v, a.h.l.d0.c.a aVar, int i) {
        u.i0(v, aVar, null, P(i));
    }

    private void Z() {
        this.L = -1;
        VelocityTracker velocityTracker = this.K;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.K = null;
        }
    }

    private void a0(SavedState savedState) {
        int i = this.f7331a;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f7335e = savedState.i;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f7332b = savedState.j;
        }
        if (i == -1 || (i & 4) == 4) {
            this.w = savedState.k;
        }
        if (i == -1 || (i & 8) == 8) {
            this.x = savedState.l;
        }
    }

    private void n0(View view) {
        if (Build.VERSION.SDK_INT < 29 || X() || this.f7336f) {
            return;
        }
        p.a(view, new c());
    }

    private void p0(int i) {
        V v = this.H.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && u.R(v)) {
            v.post(new a(v, i));
        } else {
            o0(v, i);
        }
    }

    private void s0() {
        V v;
        WeakReference<V> weakReference = this.H;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        u.g0(v, 524288);
        u.g0(v, 262144);
        u.g0(v, 1048576);
        int i = this.P;
        if (i != -1) {
            u.g0(v, i);
        }
        if (this.z != 6) {
            this.P = L(v, j.f2605a, 6);
        }
        if (this.w && this.z != 5) {
            Y(v, a.h.l.d0.c.a.l, 5);
        }
        int i2 = this.z;
        if (i2 == 3) {
            Y(v, a.h.l.d0.c.a.k, this.f7332b ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            Y(v, a.h.l.d0.c.a.j, this.f7332b ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            Y(v, a.h.l.d0.c.a.k, 4);
            Y(v, a.h.l.d0.c.a.j, 3);
        }
    }

    private void t0(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.n != z) {
            this.n = z;
            if (this.j == null || (valueAnimator = this.p) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.p.reverse();
                return;
            }
            float f2 = z ? 0.0f : 1.0f;
            this.p.setFloatValues(1.0f - f2, f2);
            this.p.start();
        }
    }

    private void u0(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.H;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                if (this.O != null) {
                    return;
                } else {
                    this.O = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.H.get()) {
                    if (z) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.O.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        if (this.f7333c) {
                            u.w0(childAt, 4);
                        }
                    } else if (this.f7333c && (map = this.O) != null && map.containsKey(childAt)) {
                        u.w0(childAt, this.O.get(childAt).intValue());
                    }
                }
            }
            if (!z) {
                this.O = null;
            } else if (this.f7333c) {
                this.H.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(boolean z) {
        V v;
        if (this.H != null) {
            M();
            if (this.z != 4 || (v = this.H.get()) == null) {
                return;
            }
            if (z) {
                p0(this.z);
            } else {
                v.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.C = 0;
        this.D = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == V()) {
            m0(3);
            return;
        }
        WeakReference<View> weakReference = this.I;
        if (weakReference != null && view == weakReference.get() && this.D) {
            if (this.C > 0) {
                if (this.f7332b) {
                    i2 = this.r;
                } else {
                    int top = v.getTop();
                    int i4 = this.s;
                    if (top > i4) {
                        i2 = i4;
                        i3 = 6;
                    } else {
                        i2 = this.q;
                    }
                }
            } else if (this.w && q0(v, W())) {
                i2 = this.G;
                i3 = 5;
            } else if (this.C == 0) {
                int top2 = v.getTop();
                if (!this.f7332b) {
                    int i5 = this.s;
                    if (top2 < i5) {
                        if (top2 < Math.abs(top2 - this.u)) {
                            i2 = this.q;
                        } else {
                            i2 = this.s;
                        }
                    } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.u)) {
                        i2 = this.s;
                    } else {
                        i2 = this.u;
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.r) < Math.abs(top2 - this.u)) {
                    i2 = this.r;
                } else {
                    i2 = this.u;
                    i3 = 4;
                }
            } else {
                if (this.f7332b) {
                    i2 = this.u;
                } else {
                    int top3 = v.getTop();
                    if (Math.abs(top3 - this.s) < Math.abs(top3 - this.u)) {
                        i2 = this.s;
                        i3 = 6;
                    } else {
                        i2 = this.u;
                    }
                }
                i3 = 4;
            }
            r0(v, i3, i2, false);
            this.D = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.z == 1 && actionMasked == 0) {
            return true;
        }
        a.j.a.c cVar = this.A;
        if (cVar != null) {
            cVar.E(motionEvent);
        }
        if (actionMasked == 0) {
            Z();
        }
        if (this.K == null) {
            this.K = VelocityTracker.obtain();
        }
        this.K.addMovement(motionEvent);
        if (this.A != null && actionMasked == 2 && !this.B && Math.abs(this.M - motionEvent.getY()) > this.A.y()) {
            this.A.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.B;
    }

    void T(int i) {
        float f2;
        float fV;
        V v = this.H.get();
        if (v == null || this.J.isEmpty()) {
            return;
        }
        int i2 = this.u;
        if (i > i2 || i2 == V()) {
            int i3 = this.u;
            f2 = i3 - i;
            fV = this.G - i3;
        } else {
            int i4 = this.u;
            f2 = i4 - i;
            fV = i4 - V();
        }
        float f3 = f2 / fV;
        for (int i5 = 0; i5 < this.J.size(); i5++) {
            this.J.get(i5).a(v, f3);
        }
    }

    View U(View view) {
        if (u.T(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewU = U(viewGroup.getChildAt(i));
            if (viewU != null) {
                return viewU;
            }
        }
        return null;
    }

    public int V() {
        return this.f7332b ? this.r : this.q;
    }

    public boolean X() {
        return this.l;
    }

    public void b0(boolean z) {
        this.y = z;
    }

    public void c0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.q = i;
    }

    public void d0(boolean z) {
        if (this.f7332b == z) {
            return;
        }
        this.f7332b = z;
        if (this.H != null) {
            M();
        }
        m0((this.f7332b && this.z == 6) ? 3 : this.z);
        s0();
    }

    public void e0(boolean z) {
        this.l = z;
    }

    public void f0(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.t = f2;
        if (this.H != null) {
            N();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.H = null;
        this.A = null;
    }

    public void g0(boolean z) {
        if (this.w != z) {
            this.w = z;
            if (!z && this.z == 5) {
                l0(4);
            }
            s0();
        }
    }

    public void h0(int i) {
        i0(i, false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public final void i0(int i, boolean z) {
        boolean z2 = true;
        if (i == -1) {
            if (this.f7336f) {
                z2 = false;
            } else {
                this.f7336f = true;
            }
        } else if (this.f7336f || this.f7335e != i) {
            this.f7336f = false;
            this.f7335e = Math.max(0, i);
        } else {
            z2 = false;
        }
        if (z2) {
            v0(z);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.H = null;
        this.A = null;
    }

    public void j0(int i) {
        this.f7331a = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        a.j.a.c cVar;
        if (!v.isShown() || !this.y) {
            this.B = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Z();
        }
        if (this.K == null) {
            this.K = VelocityTracker.obtain();
        }
        this.K.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.M = (int) motionEvent.getY();
            if (this.z != 2) {
                WeakReference<View> weakReference = this.I;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.B(view, x, this.M)) {
                    this.L = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.N = true;
                }
            }
            this.B = this.L == -1 && !coordinatorLayout.B(v, x, this.M);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.N = false;
            this.L = -1;
            if (this.B) {
                this.B = false;
                return false;
            }
        }
        if (!this.B && (cVar = this.A) != null && cVar.N(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.I;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.B || this.z == 1 || coordinatorLayout.B(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.A == null || Math.abs(((float) this.M) - motionEvent.getY()) <= ((float) this.A.y())) ? false : true;
    }

    public void k0(boolean z) {
        this.x = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v, int i) {
        b.d.a.d.b0.g gVar;
        if (u.y(coordinatorLayout) && !u.y(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.H == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(b.d.a.d.d.f2579b);
            n0(v);
            this.H = new WeakReference<>(v);
            if (this.i && (gVar = this.j) != null) {
                u.p0(v, gVar);
            }
            b.d.a.d.b0.g gVar2 = this.j;
            if (gVar2 != null) {
                float fW = this.v;
                if (fW == -1.0f) {
                    fW = u.w(v);
                }
                gVar2.W(fW);
                boolean z = this.z == 3;
                this.n = z;
                this.j.Y(z ? 0.0f : 1.0f);
            }
            s0();
            if (u.z(v) == 0) {
                u.w0(v, 1);
            }
        }
        if (this.A == null) {
            this.A = a.j.a.c.o(coordinatorLayout, this.Q);
        }
        int top = v.getTop();
        coordinatorLayout.I(v, i);
        this.F = coordinatorLayout.getWidth();
        this.G = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.E = height;
        this.r = Math.max(0, this.G - height);
        N();
        M();
        int i2 = this.z;
        if (i2 == 3) {
            u.Y(v, V());
        } else if (i2 == 6) {
            u.Y(v, this.s);
        } else if (this.w && i2 == 5) {
            u.Y(v, this.G);
        } else if (i2 == 4) {
            u.Y(v, this.u);
        } else if (i2 == 1 || i2 == 2) {
            u.Y(v, top - v.getTop());
        }
        this.I = new WeakReference<>(U(v));
        return true;
    }

    public void l0(int i) {
        if (i == this.z) {
            return;
        }
        if (this.H != null) {
            p0(i);
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.w && i == 5)) {
            this.z = i;
        }
    }

    void m0(int i) {
        V v;
        if (this.z == i) {
            return;
        }
        this.z = i;
        WeakReference<V> weakReference = this.H;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            u0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            u0(false);
        }
        t0(i);
        for (int i2 = 0; i2 < this.J.size(); i2++) {
            this.J.get(i2).b(v, i);
        }
        s0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V v, View view, float f2, float f3) {
        WeakReference<View> weakReference = this.I;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.z != 3 || super.o(coordinatorLayout, v, view, f2, f3);
    }

    void o0(View view, int i) {
        int iV;
        int i2;
        if (i == 4) {
            iV = this.u;
        } else if (i == 6) {
            int i3 = this.s;
            if (!this.f7332b || i3 > (i2 = this.r)) {
                iV = i3;
            } else {
                iV = i2;
                i = 3;
            }
        } else if (i == 3) {
            iV = V();
        } else {
            if (!this.w || i != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i);
            }
            iV = this.G;
        }
        r0(view, i, iV, false);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.I;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < V()) {
                iArr[1] = top - V();
                u.Y(v, -iArr[1]);
                m0(3);
            } else {
                if (!this.y) {
                    return;
                }
                iArr[1] = i2;
                u.Y(v, -i2);
                m0(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.u;
            if (i4 > i5 && !this.w) {
                iArr[1] = top - i5;
                u.Y(v, -iArr[1]);
                m0(4);
            } else {
                if (!this.y) {
                    return;
                }
                iArr[1] = i2;
                u.Y(v, -i2);
                m0(1);
            }
        }
        T(v.getTop());
        this.C = i2;
        this.D = true;
    }

    boolean q0(View view, float f2) {
        if (this.x) {
            return true;
        }
        if (view.getTop() < this.u) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f2 * 0.1f)) - ((float) this.u)) / ((float) O()) > 0.5f;
    }

    void r0(View view, int i, int i2, boolean z) {
        a.j.a.c cVar = this.A;
        if (!(cVar != null && (!z ? !cVar.O(view, view.getLeft(), i2) : !cVar.M(view.getLeft(), i2)))) {
            m0(i);
            return;
        }
        m0(2);
        t0(i);
        if (this.o == null) {
            this.o = new g(view, i);
        }
        if (((g) this.o).g) {
            this.o.h = i;
            return;
        }
        BottomSheetBehavior<V>.g gVar = this.o;
        gVar.h = i;
        u.e0(view, gVar);
        ((g) this.o).g = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.x(coordinatorLayout, v, savedState.a());
        a0(savedState);
        int i = savedState.h;
        if (i == 1 || i == 2) {
            this.z = 4;
        } else {
            this.z = i;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.y(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final int h;
        int i;
        boolean j;
        boolean k;
        boolean l;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt() == 1;
            this.k = parcel.readInt() == 1;
            this.l = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeInt(this.l ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.h = bottomSheetBehavior.z;
            this.i = ((BottomSheetBehavior) bottomSheetBehavior).f7335e;
            this.j = ((BottomSheetBehavior) bottomSheetBehavior).f7332b;
            this.k = bottomSheetBehavior.w;
            this.l = ((BottomSheetBehavior) bottomSheetBehavior).x;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.f7331a = 0;
        this.f7332b = true;
        this.f7333c = false;
        this.o = null;
        this.t = 0.5f;
        this.v = -1.0f;
        this.y = true;
        this.z = 4;
        this.J = new ArrayList<>();
        this.P = -1;
        this.Q = new d();
        this.h = context.getResources().getDimensionPixelSize(b.d.a.d.d.T);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.D);
        this.i = typedArrayObtainStyledAttributes.hasValue(l.P);
        int i2 = l.F;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i2);
        if (zHasValue) {
            R(context, attributeSet, zHasValue, b.d.a.d.y.c.a(context, typedArrayObtainStyledAttributes, i2));
        } else {
            Q(context, attributeSet, zHasValue);
        }
        S();
        if (Build.VERSION.SDK_INT >= 21) {
            this.v = typedArrayObtainStyledAttributes.getDimension(l.E, -1.0f);
        }
        int i3 = l.L;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i3);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            h0(i);
        } else {
            h0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, -1));
        }
        g0(typedArrayObtainStyledAttributes.getBoolean(l.K, false));
        e0(typedArrayObtainStyledAttributes.getBoolean(l.O, false));
        d0(typedArrayObtainStyledAttributes.getBoolean(l.I, true));
        k0(typedArrayObtainStyledAttributes.getBoolean(l.N, false));
        b0(typedArrayObtainStyledAttributes.getBoolean(l.G, true));
        j0(typedArrayObtainStyledAttributes.getInt(l.M, 0));
        f0(typedArrayObtainStyledAttributes.getFloat(l.J, 0.5f));
        int i4 = l.H;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i4);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            c0(typedValuePeekValue2.data);
        } else {
            c0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i4, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f7334d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
