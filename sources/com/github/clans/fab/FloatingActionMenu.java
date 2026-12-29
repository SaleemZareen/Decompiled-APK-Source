package com.github.clans.fab;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionMenu extends ViewGroup {
    private boolean A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private int F;
    private float G;
    private float H;
    private float I;
    private int J;
    private int K;
    private int L;
    private Drawable M;
    private int N;
    private Interpolator O;
    private Interpolator P;
    private boolean Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private int V;
    private Typeface W;
    private boolean a0;
    private ImageView b0;
    private boolean c0;
    private int d0;
    private h e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AnimatorSet f4352f;
    private ValueAnimator f0;
    private AnimatorSet g;
    private ValueAnimator g0;
    private AnimatorSet h;
    private int h0;
    private int i;
    private int i0;
    private FloatingActionButton j;
    private Context j0;
    private int k;
    private String k0;
    private int l;
    private boolean l0;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private Handler q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private ColorStateList x;
    private float y;
    private int z;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4355c;

        a(int i, int i2, int i3) {
            this.f4353a = i;
            this.f4354b = i2;
            this.f4355c = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f4353a, this.f4354b, this.f4355c));
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4359c;

        b(int i, int i2, int i3) {
            this.f4357a = i;
            this.f4358b = i2;
            this.f4359c = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f4357a, this.f4358b, this.f4359c));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.u(floatingActionMenu.Q);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ FloatingActionButton f4362f;
        final /* synthetic */ boolean g;

        d(FloatingActionButton floatingActionButton, boolean z) {
            this.f4362f = floatingActionButton;
            this.g = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingActionMenu.this.s()) {
                return;
            }
            if (this.f4362f != FloatingActionMenu.this.j) {
                this.f4362f.I(this.g);
            }
            com.github.clans.fab.a aVar = (com.github.clans.fab.a) this.f4362f.getTag(com.github.clans.fab.e.f4381a);
            if (aVar == null || !aVar.r()) {
                return;
            }
            aVar.x(this.g);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatingActionMenu.this.o = true;
            if (FloatingActionMenu.this.e0 != null) {
                FloatingActionMenu.this.e0.a(true);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ FloatingActionButton f4364f;
        final /* synthetic */ boolean g;

        f(FloatingActionButton floatingActionButton, boolean z) {
            this.f4364f = floatingActionButton;
            this.g = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingActionMenu.this.s()) {
                if (this.f4364f != FloatingActionMenu.this.j) {
                    this.f4364f.u(this.g);
                }
                com.github.clans.fab.a aVar = (com.github.clans.fab.a) this.f4364f.getTag(com.github.clans.fab.e.f4381a);
                if (aVar == null || !aVar.r()) {
                    return;
                }
                aVar.q(this.g);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatingActionMenu.this.o = false;
            if (FloatingActionMenu.this.e0 != null) {
                FloatingActionMenu.this.e0.a(false);
            }
        }
    }

    public interface h {
        void a(boolean z);
    }

    public FloatingActionMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e(FloatingActionButton floatingActionButton) {
        String labelText = floatingActionButton.getLabelText();
        if (TextUtils.isEmpty(labelText)) {
            return;
        }
        com.github.clans.fab.a aVar = new com.github.clans.fab.a(this.j0);
        aVar.setClickable(true);
        aVar.setFab(floatingActionButton);
        aVar.setShowAnimation(AnimationUtils.loadAnimation(getContext(), this.r));
        aVar.setHideAnimation(AnimationUtils.loadAnimation(getContext(), this.s));
        if (this.V > 0) {
            aVar.setTextAppearance(getContext(), this.V);
            aVar.setShowShadow(false);
            aVar.setUsingStyle(true);
        } else {
            aVar.w(this.B, this.C, this.D);
            aVar.setShowShadow(this.A);
            aVar.setCornerRadius(this.z);
            if (this.S > 0) {
                setLabelEllipsize(aVar);
            }
            aVar.setMaxLines(this.T);
            aVar.y();
            aVar.setTextSize(0, this.y);
            aVar.setTextColor(this.x);
            int shadowRadius = this.w;
            int shadowRadius2 = this.t;
            if (this.A) {
                shadowRadius += floatingActionButton.getShadowRadius() + Math.abs(floatingActionButton.getShadowXOffset());
                shadowRadius2 += floatingActionButton.getShadowRadius() + Math.abs(floatingActionButton.getShadowYOffset());
            }
            aVar.setPadding(shadowRadius, shadowRadius2, this.w, this.t);
            if (this.T < 0 || this.R) {
                aVar.setSingleLine(this.R);
            }
        }
        Typeface typeface = this.W;
        if (typeface != null) {
            aVar.setTypeface(typeface);
        }
        aVar.setText(labelText);
        aVar.setOnClickListener(floatingActionButton.getOnClickListener());
        addView(aVar);
        floatingActionButton.setTag(com.github.clans.fab.e.f4381a, aVar);
    }

    private int f(int i) {
        double d2 = i;
        Double.isNaN(d2);
        Double.isNaN(d2);
        return (int) ((0.03d * d2) + d2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013 A[PHI: r3
      0x0013: PHI (r3v5 float) = (r3v1 float), (r3v7 float) binds: [B:14:0x001f, B:8:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    private void h() {
        float f2;
        float f3 = 135.0f;
        if (this.d0 == 0) {
            int i = this.i0;
            f2 = i == 0 ? -135.0f : 135.0f;
            if (i == 0) {
                f3 = -135.0f;
            }
        } else {
            int i2 = this.i0;
            f2 = i2 == 0 ? 135.0f : -135.0f;
            if (i2 != 0) {
                f3 = -135.0f;
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b0, "rotation", f2, 0.0f);
        this.f4352f.play(ObjectAnimator.ofFloat(this.b0, "rotation", 0.0f, f3));
        this.g.play(objectAnimatorOfFloat);
        this.f4352f.setInterpolator(this.O);
        this.g.setInterpolator(this.P);
        this.f4352f.setDuration(300L);
        this.g.setDuration(300L);
    }

    private void i() {
        for (int i = 0; i < this.n; i++) {
            if (getChildAt(i) != this.b0) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) getChildAt(i);
                if (floatingActionButton.getTag(com.github.clans.fab.e.f4381a) == null) {
                    e(floatingActionButton);
                    FloatingActionButton floatingActionButton2 = this.j;
                    if (floatingActionButton == floatingActionButton2) {
                        floatingActionButton2.setOnClickListener(new c());
                    }
                }
            }
        }
    }

    private void j() {
        FloatingActionButton floatingActionButton = new FloatingActionButton(getContext());
        this.j = floatingActionButton;
        boolean z = this.E;
        floatingActionButton.g = z;
        if (z) {
            floatingActionButton.i = com.github.clans.fab.g.a(getContext(), this.G);
            this.j.j = com.github.clans.fab.g.a(getContext(), this.H);
            this.j.k = com.github.clans.fab.g.a(getContext(), this.I);
        }
        this.j.E(this.J, this.K, this.L);
        FloatingActionButton floatingActionButton2 = this.j;
        floatingActionButton2.h = this.F;
        floatingActionButton2.f4341f = this.U;
        floatingActionButton2.J();
        this.j.setLabelText(this.k0);
        ImageView imageView = new ImageView(getContext());
        this.b0 = imageView;
        imageView.setImageDrawable(this.M);
        addView(this.j, super.generateDefaultLayoutParams());
        addView(this.b0);
        h();
    }

    private void n(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.github.clans.fab.f.v, 0, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.y, this.i);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.O, this.l);
        int i = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.V, 0);
        this.i0 = i;
        this.r = typedArrayObtainStyledAttributes.getResourceId(com.github.clans.fab.f.W, i == 0 ? com.github.clans.fab.b.f4374d : com.github.clans.fab.b.f4373c);
        this.s = typedArrayObtainStyledAttributes.getResourceId(com.github.clans.fab.f.N, this.i0 == 0 ? com.github.clans.fab.b.f4376f : com.github.clans.fab.b.f4375e);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.U, this.t);
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.T, this.u);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.R, this.v);
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.S, this.w);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(com.github.clans.fab.f.a0);
        this.x = colorStateList;
        if (colorStateList == null) {
            this.x = ColorStateList.valueOf(-1);
        }
        this.y = typedArrayObtainStyledAttributes.getDimension(com.github.clans.fab.f.b0, getResources().getDimension(com.github.clans.fab.c.f4379c));
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.github.clans.fab.f.K, this.z);
        this.A = typedArrayObtainStyledAttributes.getBoolean(com.github.clans.fab.f.X, true);
        this.B = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.H, -13421773);
        this.C = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.I, -12303292);
        this.D = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.J, 1728053247);
        this.E = typedArrayObtainStyledAttributes.getBoolean(com.github.clans.fab.f.h0, true);
        this.F = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.d0, 1711276032);
        this.G = typedArrayObtainStyledAttributes.getDimension(com.github.clans.fab.f.e0, this.G);
        this.H = typedArrayObtainStyledAttributes.getDimension(com.github.clans.fab.f.f0, this.H);
        this.I = typedArrayObtainStyledAttributes.getDimension(com.github.clans.fab.f.g0, this.I);
        this.J = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.z, -2473162);
        this.K = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.A, -1617853);
        this.L = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.B, -1711276033);
        this.N = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.w, 50);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(com.github.clans.fab.f.G);
        this.M = drawable;
        if (drawable == null) {
            this.M = getResources().getDrawable(com.github.clans.fab.d.f4380a);
        }
        this.R = typedArrayObtainStyledAttributes.getBoolean(com.github.clans.fab.f.Y, false);
        this.S = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.M, 0);
        this.T = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.P, -1);
        this.U = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.F, 0);
        this.V = typedArrayObtainStyledAttributes.getResourceId(com.github.clans.fab.f.Z, 0);
        String string = typedArrayObtainStyledAttributes.getString(com.github.clans.fab.f.L);
        try {
            if (!TextUtils.isEmpty(string)) {
                this.W = Typeface.createFromAsset(getContext().getAssets(), string);
            }
            this.d0 = typedArrayObtainStyledAttributes.getInt(com.github.clans.fab.f.c0, 0);
            this.h0 = typedArrayObtainStyledAttributes.getColor(com.github.clans.fab.f.x, 0);
            int i2 = com.github.clans.fab.f.D;
            if (typedArrayObtainStyledAttributes.hasValue(i2)) {
                this.l0 = true;
                this.k0 = typedArrayObtainStyledAttributes.getString(i2);
            }
            int i3 = com.github.clans.fab.f.Q;
            if (typedArrayObtainStyledAttributes.hasValue(i3)) {
                q(typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, 0));
            }
            this.O = new OvershootInterpolator();
            this.P = new AnticipateInterpolator();
            this.j0 = new ContextThemeWrapper(getContext(), this.V);
            o();
            j();
            p(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        } catch (RuntimeException e2) {
            throw new IllegalArgumentException("Unable to load specified custom font: " + string, e2);
        }
    }

    private void o() {
        int iAlpha = Color.alpha(this.h0);
        int iRed = Color.red(this.h0);
        int iGreen = Color.green(this.h0);
        int iBlue = Color.blue(this.h0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iAlpha);
        this.f0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f0.addUpdateListener(new a(iRed, iGreen, iBlue));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iAlpha, 0);
        this.g0 = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(300L);
        this.g0.addUpdateListener(new b(iRed, iGreen, iBlue));
    }

    private void p(TypedArray typedArray) {
        int resourceId = typedArray.getResourceId(com.github.clans.fab.f.E, com.github.clans.fab.b.f4372b);
        setMenuButtonShowAnimation(AnimationUtils.loadAnimation(getContext(), resourceId));
        AnimationUtils.loadAnimation(getContext(), resourceId);
        int resourceId2 = typedArray.getResourceId(com.github.clans.fab.f.C, com.github.clans.fab.b.f4371a);
        setMenuButtonHideAnimation(AnimationUtils.loadAnimation(getContext(), resourceId2));
        AnimationUtils.loadAnimation(getContext(), resourceId2);
    }

    private void q(int i) {
        this.t = i;
        this.u = i;
        this.v = i;
        this.w = i;
    }

    private boolean r() {
        return this.h0 != 0;
    }

    private void setLabelEllipsize(com.github.clans.fab.a aVar) {
        int i = this.S;
        if (i == 1) {
            aVar.setEllipsize(TextUtils.TruncateAt.START);
            return;
        }
        if (i == 2) {
            aVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i == 3) {
            aVar.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            if (i != 4) {
                return;
            }
            aVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    public void g(boolean z) {
        if (s()) {
            if (r()) {
                this.g0.start();
            }
            if (this.a0) {
                AnimatorSet animatorSet = this.h;
                if (animatorSet != null) {
                    animatorSet.start();
                } else {
                    this.g.start();
                    this.f4352f.cancel();
                }
            }
            this.p = false;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                    i++;
                    this.q.postDelayed(new f((FloatingActionButton) childAt, z), i2);
                    i2 += this.N;
                }
            }
            this.q.postDelayed(new g(), (i + 1) * this.N);
        }
    }

    public int getAnimationDelayPerItem() {
        return this.N;
    }

    public AnimatorSet getIconToggleAnimatorSet() {
        return this.h;
    }

    public int getMenuButtonColorNormal() {
        return this.J;
    }

    public int getMenuButtonColorPressed() {
        return this.K;
    }

    public int getMenuButtonColorRipple() {
        return this.L;
    }

    public String getMenuButtonLabelText() {
        return this.k0;
    }

    public ImageView getMenuIconView() {
        return this.b0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        bringChildToFront(this.j);
        bringChildToFront(this.b0);
        this.n = getChildCount();
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingRight = this.i0 == 0 ? ((i3 - i) - (this.k / 2)) - getPaddingRight() : (this.k / 2) + getPaddingLeft();
        boolean z2 = this.d0 == 0;
        int measuredHeight = z2 ? ((i4 - i2) - this.j.getMeasuredHeight()) - getPaddingBottom() : getPaddingTop();
        int measuredWidth = paddingRight - (this.j.getMeasuredWidth() / 2);
        FloatingActionButton floatingActionButton = this.j;
        floatingActionButton.layout(measuredWidth, measuredHeight, floatingActionButton.getMeasuredWidth() + measuredWidth, this.j.getMeasuredHeight() + measuredHeight);
        int measuredWidth2 = paddingRight - (this.b0.getMeasuredWidth() / 2);
        int measuredHeight2 = ((this.j.getMeasuredHeight() / 2) + measuredHeight) - (this.b0.getMeasuredHeight() / 2);
        ImageView imageView = this.b0;
        imageView.layout(measuredWidth2, measuredHeight2, imageView.getMeasuredWidth() + measuredWidth2, this.b0.getMeasuredHeight() + measuredHeight2);
        if (z2) {
            measuredHeight = measuredHeight + this.j.getMeasuredHeight() + this.i;
        }
        for (int i5 = this.n - 1; i5 >= 0; i5--) {
            View childAt = getChildAt(i5);
            if (childAt != this.b0) {
                FloatingActionButton floatingActionButton2 = (FloatingActionButton) childAt;
                if (floatingActionButton2.getVisibility() != 8) {
                    int measuredWidth3 = paddingRight - (floatingActionButton2.getMeasuredWidth() / 2);
                    if (z2) {
                        measuredHeight = (measuredHeight - floatingActionButton2.getMeasuredHeight()) - this.i;
                    }
                    if (floatingActionButton2 != this.j) {
                        floatingActionButton2.layout(measuredWidth3, measuredHeight, floatingActionButton2.getMeasuredWidth() + measuredWidth3, floatingActionButton2.getMeasuredHeight() + measuredHeight);
                        if (!this.p) {
                            floatingActionButton2.u(false);
                        }
                    }
                    View view = (View) floatingActionButton2.getTag(com.github.clans.fab.e.f4381a);
                    if (view != null) {
                        int measuredWidth4 = ((this.l0 ? this.k : floatingActionButton2.getMeasuredWidth()) / 2) + this.l;
                        int i6 = this.i0;
                        int i7 = i6 == 0 ? paddingRight - measuredWidth4 : measuredWidth4 + paddingRight;
                        int measuredWidth5 = i6 == 0 ? i7 - view.getMeasuredWidth() : view.getMeasuredWidth() + i7;
                        int i8 = this.i0;
                        int i9 = i8 == 0 ? measuredWidth5 : i7;
                        if (i8 != 0) {
                            i7 = measuredWidth5;
                        }
                        int measuredHeight3 = (measuredHeight - this.m) + ((floatingActionButton2.getMeasuredHeight() - view.getMeasuredHeight()) / 2);
                        view.layout(i9, measuredHeight3, i7, view.getMeasuredHeight() + measuredHeight3);
                        if (!this.p) {
                            view.setVisibility(4);
                        }
                    }
                    measuredHeight = z2 ? measuredHeight - this.i : measuredHeight + childAt.getMeasuredHeight() + this.i;
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.k = 0;
        measureChildWithMargins(this.b0, i, 0, i2, 0);
        for (int i3 = 0; i3 < this.n; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8 && childAt != this.b0) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                this.k = Math.max(this.k, childAt.getMeasuredWidth());
            }
        }
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        while (true) {
            if (i5 >= this.n) {
                break;
            }
            View childAt2 = getChildAt(i5);
            if (childAt2.getVisibility() != 8 && childAt2 != this.b0) {
                int measuredWidth = childAt2.getMeasuredWidth() + 0;
                int measuredHeight = i4 + childAt2.getMeasuredHeight();
                com.github.clans.fab.a aVar = (com.github.clans.fab.a) childAt2.getTag(com.github.clans.fab.e.f4381a);
                if (aVar != null) {
                    int measuredWidth2 = (this.k - childAt2.getMeasuredWidth()) / (this.l0 ? 1 : 2);
                    measureChildWithMargins(aVar, i, childAt2.getMeasuredWidth() + aVar.n() + this.l + measuredWidth2, i2, 0);
                    iMax = Math.max(iMax, measuredWidth + aVar.getMeasuredWidth() + measuredWidth2);
                }
                i4 = measuredHeight;
            }
            i5++;
        }
        int iMax2 = Math.max(this.k, iMax + this.l) + getPaddingLeft() + getPaddingRight();
        int iF = f(i4 + (this.i * (this.n - 1)) + getPaddingTop() + getPaddingBottom());
        if (getLayoutParams().width == -1) {
            iMax2 = ViewGroup.getDefaultSize(getSuggestedMinimumWidth(), i);
        }
        if (getLayoutParams().height == -1) {
            iF = ViewGroup.getDefaultSize(getSuggestedMinimumHeight(), i2);
        }
        setMeasuredDimension(iMax2, iF);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c0) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            return s();
        }
        if (action != 1) {
            return false;
        }
        g(this.Q);
        return true;
    }

    public boolean s() {
        return this.o;
    }

    public void setAnimated(boolean z) {
        this.Q = z;
        this.f4352f.setDuration(z ? 300L : 0L);
        this.g.setDuration(z ? 300L : 0L);
    }

    public void setAnimationDelayPerItem(int i) {
        this.N = i;
    }

    public void setClosedOnTouchOutside(boolean z) {
        this.c0 = z;
    }

    public void setIconAnimated(boolean z) {
        this.a0 = z;
    }

    public void setIconAnimationCloseInterpolator(Interpolator interpolator) {
        this.g.setInterpolator(interpolator);
    }

    public void setIconAnimationInterpolator(Interpolator interpolator) {
        this.f4352f.setInterpolator(interpolator);
        this.g.setInterpolator(interpolator);
    }

    public void setIconAnimationOpenInterpolator(Interpolator interpolator) {
        this.f4352f.setInterpolator(interpolator);
    }

    public void setIconToggleAnimatorSet(AnimatorSet animatorSet) {
        this.h = animatorSet;
    }

    public void setMenuButtonColorNormal(int i) {
        this.J = i;
        this.j.setColorNormal(i);
    }

    public void setMenuButtonColorNormalResId(int i) {
        this.J = getResources().getColor(i);
        this.j.setColorNormalResId(i);
    }

    public void setMenuButtonColorPressed(int i) {
        this.K = i;
        this.j.setColorPressed(i);
    }

    public void setMenuButtonColorPressedResId(int i) {
        this.K = getResources().getColor(i);
        this.j.setColorPressedResId(i);
    }

    public void setMenuButtonColorRipple(int i) {
        this.L = i;
        this.j.setColorRipple(i);
    }

    public void setMenuButtonColorRippleResId(int i) {
        this.L = getResources().getColor(i);
        this.j.setColorRippleResId(i);
    }

    public void setMenuButtonHideAnimation(Animation animation) {
        this.j.setHideAnimation(animation);
    }

    public void setMenuButtonLabelText(String str) {
        this.j.setLabelText(str);
    }

    public void setMenuButtonShowAnimation(Animation animation) {
        this.j.setShowAnimation(animation);
    }

    public void setOnMenuButtonClickListener(View.OnClickListener onClickListener) {
        this.j.setOnClickListener(onClickListener);
    }

    public void setOnMenuButtonLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.j.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMenuToggleListener(h hVar) {
        this.e0 = hVar;
    }

    public void t(boolean z) {
        if (s()) {
            return;
        }
        if (r()) {
            this.f0.start();
        }
        if (this.a0) {
            AnimatorSet animatorSet = this.h;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.g.cancel();
                this.f4352f.start();
            }
        }
        this.p = true;
        int i = 0;
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i++;
                this.q.postDelayed(new d((FloatingActionButton) childAt, z), i2);
                i2 += this.N;
            }
        }
        this.q.postDelayed(new e(), (i + 1) * this.N);
    }

    public void u(boolean z) {
        if (s()) {
            g(z);
        } else {
            t(z);
        }
    }

    public FloatingActionMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4352f = new AnimatorSet();
        this.g = new AnimatorSet();
        this.i = com.github.clans.fab.g.a(getContext(), 0.0f);
        this.l = com.github.clans.fab.g.a(getContext(), 0.0f);
        this.m = com.github.clans.fab.g.a(getContext(), 0.0f);
        this.q = new Handler();
        this.t = com.github.clans.fab.g.a(getContext(), 4.0f);
        this.u = com.github.clans.fab.g.a(getContext(), 8.0f);
        this.v = com.github.clans.fab.g.a(getContext(), 4.0f);
        this.w = com.github.clans.fab.g.a(getContext(), 8.0f);
        this.z = com.github.clans.fab.g.a(getContext(), 3.0f);
        this.G = 4.0f;
        this.H = 1.0f;
        this.I = 3.0f;
        this.Q = true;
        this.a0 = true;
        n(context, attributeSet);
    }
}
