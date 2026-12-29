package androidx.swiperefreshlayout.widget;

import a.h.l.k;
import a.h.l.l;
import a.h.l.o;
import a.h.l.p;
import a.h.l.u;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements o, k {
    private static final String T = SwipeRefreshLayout.class.getSimpleName();
    private static final int[] U = {R.attr.enabled};
    private int A;
    protected int B;
    float C;
    protected int D;
    int E;
    int F;
    androidx.swiperefreshlayout.widget.b G;
    private Animation H;
    private Animation I;
    private Animation J;
    private Animation K;
    private Animation L;
    boolean M;
    private int N;
    boolean O;
    private i P;
    private Animation.AnimationListener Q;
    private final Animation R;
    private final Animation S;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f2064f;
    j g;
    boolean h;
    private int i;
    private float j;
    private float k;
    private final p l;
    private final l m;
    private final int[] n;
    private final int[] o;
    private boolean p;
    private int q;
    int r;
    private float s;
    private float t;
    private boolean u;
    private int v;
    boolean w;
    private boolean x;
    private final DecelerateInterpolator y;
    androidx.swiperefreshlayout.widget.a z;

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.h) {
                swipeRefreshLayout.q();
                return;
            }
            swipeRefreshLayout.G.setAlpha(255);
            SwipeRefreshLayout.this.G.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.M && (jVar = swipeRefreshLayout2.g) != null) {
                jVar.a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.r = swipeRefreshLayout3.z.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f2);
        }
    }

    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f2);
        }
    }

    class d extends Animation {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f2068f;
        final /* synthetic */ int g;

        d(int i, int i2) {
            this.f2068f = i;
            this.g = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = SwipeRefreshLayout.this.G;
            int i = this.f2068f;
            bVar.setAlpha((int) (i + ((this.g - i) * f2)));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.w) {
                return;
            }
            swipeRefreshLayout.w(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.O ? swipeRefreshLayout.E - Math.abs(swipeRefreshLayout.D) : swipeRefreshLayout.E;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.B;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((iAbs - i) * f2))) - swipeRefreshLayout2.z.getTop());
            SwipeRefreshLayout.this.G.e(1.0f - f2);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            SwipeRefreshLayout.this.l(f2);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f3 = swipeRefreshLayout.C;
            swipeRefreshLayout.setAnimationProgress(f3 + ((-f3) * f2));
            SwipeRefreshLayout.this.l(f2);
        }
    }

    public interface i {
        boolean a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    public interface j {
        void a();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = false;
        this.j = -1.0f;
        this.n = new int[2];
        this.o = new int[2];
        this.v = -1;
        this.A = -1;
        this.Q = new a();
        this.R = new f();
        this.S = new g();
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
        this.q = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.y = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.N = (int) (displayMetrics.density * 40.0f);
        e();
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.E = i2;
        this.j = i2;
        this.l = new p(this);
        this.m = new l(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.N;
        this.r = i3;
        this.D = i3;
        l(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, U);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void a(int i2, Animation.AnimationListener animationListener) {
        this.B = i2;
        this.R.reset();
        this.R.setDuration(200L);
        this.R.setInterpolator(this.y);
        if (animationListener != null) {
            this.z.b(animationListener);
        }
        this.z.clearAnimation();
        this.z.startAnimation(this.R);
    }

    private void b(int i2, Animation.AnimationListener animationListener) {
        if (this.w) {
            x(i2, animationListener);
            return;
        }
        this.B = i2;
        this.S.reset();
        this.S.setDuration(200L);
        this.S.setInterpolator(this.y);
        if (animationListener != null) {
            this.z.b(animationListener);
        }
        this.z.clearAnimation();
        this.z.startAnimation(this.S);
    }

    private void e() {
        this.z = new androidx.swiperefreshlayout.widget.a(getContext(), -328966);
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.G = bVar;
        bVar.l(1);
        this.z.setImageDrawable(this.G);
        this.z.setVisibility(8);
        addView(this.z);
    }

    private void f() {
        if (this.f2064f == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.z)) {
                    this.f2064f = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f2) {
        if (f2 > this.j) {
            r(true, true);
            return;
        }
        this.h = false;
        this.G.j(0.0f, 0.0f);
        b(this.r, this.w ? null : new e());
        this.G.d(false);
    }

    private boolean h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void k(float f2) {
        this.G.d(true);
        float fMin = Math.min(1.0f, Math.abs(f2 / this.j));
        double d2 = fMin;
        Double.isNaN(d2);
        float fMax = (((float) Math.max(d2 - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f2) - this.j;
        int i2 = this.F;
        if (i2 <= 0) {
            i2 = this.O ? this.E - this.D : this.E;
        }
        float f3 = i2;
        double dMax = Math.max(0.0f, Math.min(fAbs, f3 * 2.0f) / f3) / 4.0f;
        double dPow = Math.pow(dMax, 2.0d);
        Double.isNaN(dMax);
        float f4 = ((float) (dMax - dPow)) * 2.0f;
        int i3 = this.D + ((int) ((f3 * fMin) + (f3 * f4 * 2.0f)));
        if (this.z.getVisibility() != 0) {
            this.z.setVisibility(0);
        }
        if (!this.w) {
            this.z.setScaleX(1.0f);
            this.z.setScaleY(1.0f);
        }
        if (this.w) {
            setAnimationProgress(Math.min(1.0f, f2 / this.j));
        }
        if (f2 < this.j) {
            if (this.G.getAlpha() > 76 && !h(this.J)) {
                v();
            }
        } else if (this.G.getAlpha() < 255 && !h(this.K)) {
            u();
        }
        this.G.j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.G.e(Math.min(1.0f, fMax));
        this.G.g((((fMax * 0.4f) - 0.25f) + (f4 * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i3 - this.r);
    }

    private void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.v) {
            this.v = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void r(boolean z, boolean z2) {
        if (this.h != z) {
            this.M = z2;
            f();
            this.h = z;
            if (z) {
                a(this.r, this.Q);
            } else {
                w(this.Q);
            }
        }
    }

    private Animation s(int i2, int i3) {
        d dVar = new d(i2, i3);
        dVar.setDuration(300L);
        this.z.b(null);
        this.z.clearAnimation();
        this.z.startAnimation(dVar);
        return dVar;
    }

    private void setColorViewAlpha(int i2) {
        this.z.getBackground().setAlpha(i2);
        this.G.setAlpha(i2);
    }

    private void t(float f2) {
        float f3 = this.t;
        float f4 = f2 - f3;
        int i2 = this.i;
        if (f4 <= i2 || this.u) {
            return;
        }
        this.s = f3 + i2;
        this.u = true;
        this.G.setAlpha(76);
    }

    private void u() {
        this.K = s(this.G.getAlpha(), 255);
    }

    private void v() {
        this.J = s(this.G.getAlpha(), 76);
    }

    private void x(int i2, Animation.AnimationListener animationListener) {
        this.B = i2;
        this.C = this.z.getScaleX();
        h hVar = new h();
        this.L = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.z.b(animationListener);
        }
        this.z.clearAnimation();
        this.z.startAnimation(this.L);
    }

    private void y(Animation.AnimationListener animationListener) {
        this.z.setVisibility(0);
        this.G.setAlpha(255);
        b bVar = new b();
        this.H = bVar;
        bVar.setDuration(this.q);
        if (animationListener != null) {
            this.z.b(animationListener);
        }
        this.z.clearAnimation();
        this.z.startAnimation(this.H);
    }

    public boolean d() {
        i iVar = this.P;
        if (iVar != null) {
            return iVar.a(this, this.f2064f);
        }
        View view = this.f2064f;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.m.a(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return this.m.b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.m.c(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.m.f(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.A;
        if (i4 < 0) {
            return i3;
        }
        if (i3 == i2 - 1) {
            return i4;
        }
        return i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.l.a();
    }

    public int getProgressCircleDiameter() {
        return this.N;
    }

    public int getProgressViewEndOffset() {
        return this.E;
    }

    public int getProgressViewStartOffset() {
        return this.D;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.m.j();
    }

    @Override // android.view.View, a.h.l.k
    public boolean isNestedScrollingEnabled() {
        return this.m.l();
    }

    void l(float f2) {
        int i2 = this.B;
        setTargetOffsetTopAndBottom((i2 + ((int) ((this.D - i2) * f2))) - this.z.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.x && actionMasked == 0) {
            this.x = false;
        }
        if (!isEnabled() || this.x || d() || this.h || this.p) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.D - this.z.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.v = pointerId;
            this.u = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.t = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.u = false;
            this.v = -1;
        } else if (actionMasked == 2) {
            int i2 = this.v;
            if (i2 == -1) {
                Log.e(T, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i2);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            t(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.u = false;
            this.v = -1;
        } else if (actionMasked == 6) {
            p(motionEvent);
        }
        return this.u;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f2064f == null) {
            f();
        }
        View view = this.f2064f;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.z.getMeasuredWidth();
        int measuredHeight2 = this.z.getMeasuredHeight();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = this.r;
        this.z.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f2064f == null) {
            f();
        }
        View view = this.f2064f;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.z.measure(View.MeasureSpec.makeMeasureSpec(this.N, 1073741824), View.MeasureSpec.makeMeasureSpec(this.N, 1073741824));
        this.A = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.z) {
                this.A = i4;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f2 = this.k;
            if (f2 > 0.0f) {
                float f3 = i3;
                if (f3 > f2) {
                    iArr[1] = i3 - ((int) f2);
                    this.k = 0.0f;
                } else {
                    this.k = f2 - f3;
                    iArr[1] = i3;
                }
                k(this.k);
            }
        }
        if (this.O && i3 > 0 && this.k == 0.0f && Math.abs(i3 - iArr[1]) > 0) {
            this.z.setVisibility(8);
        }
        int[] iArr2 = this.n;
        if (dispatchNestedPreScroll(i2 - iArr[0], i3 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        dispatchNestedScroll(i2, i3, i4, i5, this.o);
        int i6 = i5 + this.o[1];
        if (i6 >= 0 || d()) {
            return;
        }
        float fAbs = this.k + Math.abs(i6);
        this.k = fAbs;
        k(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.l.b(view, view2, i2);
        startNestedScroll(i2 & 2);
        this.k = 0.0f;
        this.p = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.x || this.h || (i2 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, a.h.l.o
    public void onStopNestedScroll(View view) {
        this.l.d(view);
        this.p = false;
        float f2 = this.k;
        if (f2 > 0.0f) {
            g(f2);
            this.k = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.x && actionMasked == 0) {
            this.x = false;
        }
        if (!isEnabled() || this.x || d() || this.h || this.p) {
            return false;
        }
        if (actionMasked == 0) {
            this.v = motionEvent.getPointerId(0);
            this.u = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.v);
                if (iFindPointerIndex < 0) {
                    Log.e(T, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.u) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.s) * 0.5f;
                    this.u = false;
                    g(y);
                }
                this.v = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.v);
                if (iFindPointerIndex2 < 0) {
                    Log.e(T, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                t(y2);
                if (this.u) {
                    float f2 = (y2 - this.s) * 0.5f;
                    if (f2 <= 0.0f) {
                        return false;
                    }
                    k(f2);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(T, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.v = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    p(motionEvent);
                }
            }
        }
        return true;
    }

    void q() {
        this.z.clearAnimation();
        this.G.stop();
        this.z.setVisibility(8);
        setColorViewAlpha(255);
        if (this.w) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.D - this.r);
        }
        this.r = this.z.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f2064f instanceof AbsListView)) {
            View view = this.f2064f;
            if (view == null || u.T(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    void setAnimationProgress(float f2) {
        this.z.setScaleX(f2);
        this.z.setScaleY(f2);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.G.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = androidx.core.content.a.d(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.j = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        q();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.m.m(z);
    }

    public void setOnChildScrollUpCallback(i iVar) {
        this.P = iVar;
    }

    public void setOnRefreshListener(j jVar) {
        this.g = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(int i2) {
        this.z.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(int i2) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.d(getContext(), i2));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.h == z) {
            r(z, false);
            return;
        }
        this.h = z;
        setTargetOffsetTopAndBottom((!this.O ? this.E + this.D : this.E) - this.r);
        this.M = false;
        y(this.Q);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.N = (int) (displayMetrics.density * 56.0f);
            } else {
                this.N = (int) (displayMetrics.density * 40.0f);
            }
            this.z.setImageDrawable(null);
            this.G.l(i2);
            this.z.setImageDrawable(this.G);
        }
    }

    public void setSlingshotDistance(int i2) {
        this.F = i2;
    }

    void setTargetOffsetTopAndBottom(int i2) {
        this.z.bringToFront();
        u.Y(this.z, i2);
        this.r = this.z.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return this.m.o(i2);
    }

    @Override // android.view.View, a.h.l.k
    public void stopNestedScroll() {
        this.m.q();
    }

    void w(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.I = cVar;
        cVar.setDuration(150L);
        this.z.b(animationListener);
        this.z.clearAnimation();
        this.z.startAnimation(this.I);
    }
}
