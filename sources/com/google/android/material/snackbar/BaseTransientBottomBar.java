package com.google.android.material.snackbar;

import a.h.l.c0;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    static final Handler t;
    private static final boolean u;
    private static final int[] v;
    private static final String w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f7558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f7559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final v f7560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.snackbar.a f7561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7563f;
    private View g;
    private Rect j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private List<r<B>> p;
    private Behavior q;
    private final AccessibilityManager r;
    private boolean h = false;
    private final Runnable i = new k();
    com.google.android.material.snackbar.b.InterfaceC0221b s = new n();

    public static class Behavior extends SwipeDismissBehavior<View> {
        private final s k = new s(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void P(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.k.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean E(View view) {
            return this.k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v vVar = BaseTransientBottomBar.this.f7560c;
            if (vVar == null) {
                return;
            }
            if (vVar.getParent() != null) {
                BaseTransientBottomBar.this.f7560c.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f7560c.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.R();
            } else {
                BaseTransientBottomBar.this.T();
            }
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.J();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7566a;

        c(int i) {
            this.f7566a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.I(this.f7566a);
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f7560c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f7560c.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f7560c.setScaleY(fFloatValue);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.J();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f7561d.a(70, 180);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7572b;

        g(int i) {
            this.f7572b = i;
            this.f7571a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.u) {
                a.h.l.u.Y(BaseTransientBottomBar.this.f7560c, iIntValue - this.f7571a);
            } else {
                BaseTransientBottomBar.this.f7560c.setTranslationY(iIntValue);
            }
            this.f7571a = iIntValue;
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7574a;

        h(int i) {
            this.f7574a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.I(this.f7574a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f7561d.b(0, 180);
        }
    }

    class i implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7576a = 0;

        i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.u) {
                a.h.l.u.Y(BaseTransientBottomBar.this.f7560c, iIntValue - this.f7576a);
            } else {
                BaseTransientBottomBar.this.f7560c.setTranslationY(iIntValue);
            }
            this.f7576a = iIntValue;
        }
    }

    static class j implements Handler.Callback {
        j() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).P();
                return true;
            }
            if (i != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).E(message.arg1);
            return true;
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iY;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f7560c == null || baseTransientBottomBar.f7559b == null || (iY = (BaseTransientBottomBar.this.y() - BaseTransientBottomBar.this.C()) + ((int) BaseTransientBottomBar.this.f7560c.getTranslationY())) >= BaseTransientBottomBar.this.n) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f7560c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.w, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.n - iY;
            BaseTransientBottomBar.this.f7560c.requestLayout();
        }
    }

    class l implements a.h.l.q {
        l() {
        }

        @Override // a.h.l.q
        public c0 a(View view, c0 c0Var) {
            BaseTransientBottomBar.this.k = c0Var.e();
            BaseTransientBottomBar.this.l = c0Var.f();
            BaseTransientBottomBar.this.m = c0Var.g();
            BaseTransientBottomBar.this.V();
            return c0Var;
        }
    }

    class m extends a.h.l.a {
        m() {
        }

        @Override // a.h.l.a
        public void g(View view, a.h.l.d0.c cVar) {
            super.g(view, cVar);
            cVar.a(1048576);
            cVar.f0(true);
        }

        @Override // a.h.l.a
        public boolean j(View view, int i, Bundle bundle) {
            if (i != 1048576) {
                return super.j(view, i, bundle);
            }
            BaseTransientBottomBar.this.s();
            return true;
        }
    }

    class n implements com.google.android.material.snackbar.b.InterfaceC0221b {
        n() {
        }

        @Override // com.google.android.material.snackbar.b.InterfaceC0221b
        public void a() {
            Handler handler = BaseTransientBottomBar.t;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.b.InterfaceC0221b
        public void b(int i) {
            Handler handler = BaseTransientBottomBar.t;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    }

    class o implements t {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseTransientBottomBar.this.I(3);
            }
        }

        o() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.t
        public void onViewAttachedToWindow(View view) {
            WindowInsets rootWindowInsets;
            if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f7560c.getRootWindowInsets()) == null) {
                return;
            }
            BaseTransientBottomBar.this.n = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            BaseTransientBottomBar.this.V();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.t
        public void onViewDetachedFromWindow(View view) {
            if (BaseTransientBottomBar.this.G()) {
                BaseTransientBottomBar.t.post(new a());
            }
        }
    }

    class p implements u {
        p() {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.u
        public void a(View view, int i, int i2, int i3, int i4) {
            BaseTransientBottomBar.this.f7560c.setOnLayoutChangeListener(null);
            BaseTransientBottomBar.this.Q();
        }
    }

    class q implements SwipeDismissBehavior.c {
        q() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.t(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i) {
            if (i == 0) {
                com.google.android.material.snackbar.b.c().l(BaseTransientBottomBar.this.s);
            } else if (i == 1 || i == 2) {
                com.google.android.material.snackbar.b.c().k(BaseTransientBottomBar.this.s);
            }
        }
    }

    public static abstract class r<B> {
        public void a(B b2, int i) {
        }

        public void b(B b2) {
        }
    }

    public static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.material.snackbar.b.InterfaceC0221b f7586a;

        public s(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.J(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof v;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.b.c().k(this.f7586a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.b.c().l(this.f7586a);
            }
        }

        public void c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f7586a = baseTransientBottomBar.s;
        }
    }

    protected interface t {
        void onViewAttachedToWindow(View view);

        void onViewDetachedFromWindow(View view);
    }

    protected interface u {
        void a(View view, int i, int i2, int i3, int i4);
    }

    protected static class v extends FrameLayout {
        private static final View.OnTouchListener m = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private u f7587f;
        private t g;
        private int h;
        private final float i;
        private final float j;
        private ColorStateList k;
        private PorterDuff.Mode l;

        static class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected v(Context context, AttributeSet attributeSet) {
            super(com.google.android.material.theme.a.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, b.d.a.d.l.V3);
            int i = b.d.a.d.l.c4;
            if (typedArrayObtainStyledAttributes.hasValue(i)) {
                a.h.l.u.t0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(i, 0));
            }
            this.h = typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.Y3, 0);
            this.i = typedArrayObtainStyledAttributes.getFloat(b.d.a.d.l.Z3, 1.0f);
            setBackgroundTintList(b.d.a.d.y.c.a(context2, typedArrayObtainStyledAttributes, b.d.a.d.l.a4));
            setBackgroundTintMode(com.google.android.material.internal.p.e(typedArrayObtainStyledAttributes.getInt(b.d.a.d.l.b4, -1), PorterDuff.Mode.SRC_IN));
            this.j = typedArrayObtainStyledAttributes.getFloat(b.d.a.d.l.X3, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(m);
            setFocusable(true);
            if (getBackground() == null) {
                a.h.l.u.p0(this, a());
            }
        }

        private Drawable a() {
            float dimension = getResources().getDimension(b.d.a.d.d.W);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(b.d.a.d.r.a.h(this, b.d.a.d.b.n, b.d.a.d.b.k, getBackgroundOverlayColorAlpha()));
            if (this.k == null) {
                return androidx.core.graphics.drawable.a.r(gradientDrawable);
            }
            Drawable drawableR = androidx.core.graphics.drawable.a.r(gradientDrawable);
            androidx.core.graphics.drawable.a.o(drawableR, this.k);
            return drawableR;
        }

        float getActionTextColorAlpha() {
            return this.j;
        }

        int getAnimationMode() {
            return this.h;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.i;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            t tVar = this.g;
            if (tVar != null) {
                tVar.onViewAttachedToWindow(this);
            }
            a.h.l.u.j0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            t tVar = this.g;
            if (tVar != null) {
                tVar.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            u uVar = this.f7587f;
            if (uVar != null) {
                uVar.a(this, i, i2, i3, i4);
            }
        }

        void setAnimationMode(int i) {
            this.h = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.k != null) {
                drawable = androidx.core.graphics.drawable.a.r(drawable.mutate());
                androidx.core.graphics.drawable.a.o(drawable, this.k);
                androidx.core.graphics.drawable.a.p(drawable, this.l);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.k = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.o(drawableR, colorStateList);
                androidx.core.graphics.drawable.a.p(drawableR, this.l);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.l = mode;
            if (getBackground() != null) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        void setOnAttachStateChangeListener(t tVar) {
            this.g = tVar;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : m);
            super.setOnClickListener(onClickListener);
        }

        void setOnLayoutChangeListener(u uVar) {
            this.f7587f = uVar;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        u = i2 >= 16 && i2 <= 19;
        v = new int[]{b.d.a.d.b.D};
        w = BaseTransientBottomBar.class.getSimpleName();
        t = new Handler(Looper.getMainLooper(), new j());
    }

    protected BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f7558a = viewGroup;
        this.f7561d = aVar;
        this.f7559b = context;
        com.google.android.material.internal.o.a(context);
        v vVar = (v) LayoutInflater.from(context).inflate(z(), viewGroup, false);
        this.f7560c = vVar;
        if (view instanceof SnackbarContentLayout) {
            ((SnackbarContentLayout) view).c(vVar.getActionTextColorAlpha());
        }
        vVar.addView(view);
        ViewGroup.LayoutParams layoutParams = vVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        a.h.l.u.o0(vVar, 1);
        a.h.l.u.w0(vVar, 1);
        a.h.l.u.u0(vVar, true);
        a.h.l.u.y0(vVar, new l());
        a.h.l.u.m0(vVar, new m());
        this.r = (AccessibilityManager) context.getSystemService("accessibility");
    }

    private int A() {
        int height = this.f7560c.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f7560c.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C() {
        int[] iArr = new int[2];
        this.f7560c.getLocationOnScreen(iArr);
        return iArr[1] + this.f7560c.getHeight();
    }

    private boolean H() {
        ViewGroup.LayoutParams layoutParams = this.f7560c.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    private void L(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorW = this.q;
        if (swipeDismissBehaviorW == null) {
            swipeDismissBehaviorW = w();
        }
        if (swipeDismissBehaviorW instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorW).P(this);
        }
        swipeDismissBehaviorW.K(new q());
        fVar.o(swipeDismissBehaviorW);
        if (this.g == null) {
            fVar.g = 80;
        }
    }

    private boolean N() {
        return this.n > 0 && !this.f7563f && H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (M()) {
            p();
            return;
        }
        if (this.f7560c.getParent() != null) {
            this.f7560c.setVisibility(0);
        }
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        ValueAnimator valueAnimatorU = u(0.0f, 1.0f);
        ValueAnimator valueAnimatorX = x(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorU, valueAnimatorX);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new b());
        animatorSet.start();
    }

    private void S(int i2) {
        ValueAnimator valueAnimatorU = u(1.0f, 0.0f);
        valueAnimatorU.setDuration(75L);
        valueAnimatorU.addListener(new c(i2));
        valueAnimatorU.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        int iA = A();
        if (u) {
            a.h.l.u.Y(this.f7560c, iA);
        } else {
            this.f7560c.setTranslationY(iA);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iA, 0);
        valueAnimator.setInterpolator(b.d.a.d.m.a.f2624b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new f());
        valueAnimator.addUpdateListener(new g(iA));
        valueAnimator.start();
    }

    private void U(int i2) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, A());
        valueAnimator.setInterpolator(b.d.a.d.m.a.f2624b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new h(i2));
        valueAnimator.addUpdateListener(new i());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f7560c.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.j) == null) {
            Log.w(w, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.g != null ? this.o : this.k);
        marginLayoutParams.leftMargin = rect.left + this.l;
        marginLayoutParams.rightMargin = rect.right + this.m;
        this.f7560c.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !N()) {
            return;
        }
        this.f7560c.removeCallbacks(this.i);
        this.f7560c.post(this.i);
    }

    private void q(int i2) {
        if (this.f7560c.getAnimationMode() == 1) {
            S(i2);
        } else {
            U(i2);
        }
    }

    private int r() {
        View view = this.g;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i2 = iArr[1];
        int[] iArr2 = new int[2];
        this.f7558a.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f7558a.getHeight()) - i2;
    }

    private ValueAnimator u(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(b.d.a.d.m.a.f2623a);
        valueAnimatorOfFloat.addUpdateListener(new d());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator x(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(b.d.a.d.m.a.f2626d);
        valueAnimatorOfFloat.addUpdateListener(new e());
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y() {
        WindowManager windowManager = (WindowManager) this.f7559b.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public View B() {
        return this.f7560c;
    }

    protected boolean D() {
        TypedArray typedArrayObtainStyledAttributes = this.f7559b.obtainStyledAttributes(v);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void E(int i2) {
        if (M() && this.f7560c.getVisibility() == 0) {
            q(i2);
        } else {
            I(i2);
        }
    }

    public boolean F() {
        return com.google.android.material.snackbar.b.c().e(this.s);
    }

    public boolean G() {
        return com.google.android.material.snackbar.b.c().f(this.s);
    }

    void I(int i2) {
        com.google.android.material.snackbar.b.c().i(this.s);
        List<r<B>> list = this.p;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.p.get(size).a(this, i2);
            }
        }
        ViewParent parent = this.f7560c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f7560c);
        }
    }

    void J() {
        com.google.android.material.snackbar.b.c().j(this.s);
        List<r<B>> list = this.p;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.p.get(size).b(this);
            }
        }
    }

    public B K(int i2) {
        this.f7562e = i2;
        return this;
    }

    boolean M() {
        AccessibilityManager accessibilityManager = this.r;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void O() {
        com.google.android.material.snackbar.b.c().n(v(), this.s);
    }

    final void P() {
        this.f7560c.setOnAttachStateChangeListener(new o());
        if (this.f7560c.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f7560c.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                L((CoordinatorLayout.f) layoutParams);
            }
            this.o = r();
            V();
            this.f7560c.setVisibility(4);
            this.f7558a.addView(this.f7560c);
        }
        if (a.h.l.u.S(this.f7560c)) {
            Q();
        } else {
            this.f7560c.setOnLayoutChangeListener(new p());
        }
    }

    void p() {
        this.f7560c.post(new a());
    }

    public void s() {
        t(3);
    }

    protected void t(int i2) {
        com.google.android.material.snackbar.b.c().b(this.s, i2);
    }

    public int v() {
        return this.f7562e;
    }

    protected SwipeDismissBehavior<? extends View> w() {
        return new Behavior();
    }

    protected int z() {
        return D() ? b.d.a.d.h.y : b.d.a.d.h.f2598a;
    }
}
