package com.google.android.material.tabs;

import a.h.l.s;
import a.h.l.u;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.u0;
import androidx.viewpager.widget.ViewPager;
import b.d.a.d.k;
import b.d.a.d.l;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.o;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {
    private static final int V = k.l;
    private static final a.h.k.e<g> W = new a.h.k.g(16);
    private int A;
    int B;
    int C;
    int D;
    int E;
    boolean F;
    boolean G;
    int H;
    boolean I;
    private com.google.android.material.tabs.b J;
    private c K;
    private final ArrayList<c> L;
    private c M;
    private ValueAnimator N;
    ViewPager O;
    private androidx.viewpager.widget.a P;
    private DataSetObserver Q;
    private h R;
    private b S;
    private boolean T;
    private final a.h.k.e<i> U;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList<g> f7599f;
    private g g;
    final f h;
    int i;
    int j;
    int k;
    int l;
    int m;
    ColorStateList n;
    ColorStateList o;
    ColorStateList p;
    Drawable q;
    private int r;
    PorterDuff.Mode s;
    float t;
    float u;
    final int v;
    int w;
    private final int x;
    private final int y;
    private final int z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7601a;

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.O == viewPager) {
                tabLayout.I(aVar2, this.f7601a);
            }
        }

        void b(boolean z) {
            this.f7601a = z;
        }
    }

    @Deprecated
    public interface c<T extends g> {
        void a(T t);

        void b(T t);

        void c(T t);
    }

    public interface d extends c<g> {
    }

    private class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.A();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.A();
        }
    }

    class f extends LinearLayout {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ValueAnimator f7604f;
        int g;
        float h;
        private int i;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f7605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f7606b;

            a(View view, View view2) {
                this.f7605a = view;
                this.f7606b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.this.g(this.f7605a, this.f7606b, valueAnimator.getAnimatedFraction());
            }
        }

        class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7608a;

            b(int i) {
                this.f7608a = i;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                f.this.g = this.f7608a;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                f.this.g = this.f7608a;
            }
        }

        f(Context context) {
            super(context);
            this.g = -1;
            this.i = -1;
            setWillNotDraw(false);
        }

        private void d() {
            View childAt = getChildAt(this.g);
            com.google.android.material.tabs.b bVar = TabLayout.this.J;
            TabLayout tabLayout = TabLayout.this;
            bVar.d(tabLayout, childAt, tabLayout.q);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(View view, View view2, float f2) {
            if (view != null && view.getWidth() > 0) {
                com.google.android.material.tabs.b bVar = TabLayout.this.J;
                TabLayout tabLayout = TabLayout.this;
                bVar.c(tabLayout, view, view2, f2, tabLayout.q);
            } else {
                Drawable drawable = TabLayout.this.q;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.q.getBounds().bottom);
            }
            u.d0(this);
        }

        private void h(boolean z, int i, int i2) {
            View childAt = getChildAt(this.g);
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                d();
                return;
            }
            a aVar = new a(childAt, childAt2);
            if (!z) {
                this.f7604f.removeAllUpdateListeners();
                this.f7604f.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f7604f = valueAnimator;
            valueAnimator.setInterpolator(b.d.a.d.m.a.f2624b);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.addListener(new b(i));
            valueAnimator.start();
        }

        void b(int i, int i2) {
            ValueAnimator valueAnimator = this.f7604f;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f7604f.cancel();
            }
            h(true, i, i2);
        }

        boolean c() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int iHeight = TabLayout.this.q.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.q.getIntrinsicHeight();
            }
            int i = TabLayout.this.D;
            int height = 0;
            if (i == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i == 1) {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            } else if (i != 2) {
                iHeight = i != 3 ? 0 : getHeight();
            }
            if (TabLayout.this.q.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.q.getBounds();
                TabLayout.this.q.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout tabLayout = TabLayout.this;
                Drawable drawableR = tabLayout.q;
                if (tabLayout.r != 0) {
                    drawableR = androidx.core.graphics.drawable.a.r(drawableR);
                    if (Build.VERSION.SDK_INT == 21) {
                        drawableR.setColorFilter(TabLayout.this.r, PorterDuff.Mode.SRC_IN);
                    } else {
                        androidx.core.graphics.drawable.a.n(drawableR, TabLayout.this.r);
                    }
                }
                drawableR.draw(canvas);
            }
            super.draw(canvas);
        }

        void e(int i, float f2) {
            ValueAnimator valueAnimator = this.f7604f;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f7604f.cancel();
            }
            this.g = i;
            this.h = f2;
            g(getChildAt(i), getChildAt(this.g + 1), this.h);
        }

        void f(int i) {
            Rect bounds = TabLayout.this.q.getBounds();
            TabLayout.this.q.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f7604f;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                d();
            } else {
                h(false, this.g, -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z = true;
            if (tabLayout.B == 1 || tabLayout.E == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) p.b(getContext(), 16)) * 2)) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z2 = true;
                        }
                    }
                    z = z2;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.B = 0;
                    tabLayout2.P(false);
                }
                if (z) {
                    super.onMeasure(i, i2);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.i == i) {
                return;
            }
            requestLayout();
            this.i = i;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f7610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f7611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f7612c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f7614e;
        public TabLayout g;
        public i h;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7613d = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7615f = 1;
        private int i = -1;

        public View e() {
            return this.f7614e;
        }

        public Drawable f() {
            return this.f7610a;
        }

        public int g() {
            return this.f7613d;
        }

        public int h() {
            return this.f7615f;
        }

        public CharSequence i() {
            return this.f7611b;
        }

        public boolean j() {
            TabLayout tabLayout = this.g;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f7613d;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void k() {
            this.g = null;
            this.h = null;
            this.f7610a = null;
            this.i = -1;
            this.f7611b = null;
            this.f7612c = null;
            this.f7613d = -1;
            this.f7614e = null;
        }

        public void l() {
            TabLayout tabLayout = this.g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.G(this);
        }

        public g m(CharSequence charSequence) {
            this.f7612c = charSequence;
            t();
            return this;
        }

        public g n(int i) {
            o(LayoutInflater.from(this.h.getContext()).inflate(i, (ViewGroup) this.h, false));
            return this;
        }

        public g o(View view) {
            this.f7614e = view;
            t();
            return this;
        }

        public g p(int i) {
            TabLayout tabLayout = this.g;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            q(a.a.k.a.a.d(tabLayout.getContext(), i));
            return this;
        }

        public g q(Drawable drawable) {
            this.f7610a = drawable;
            TabLayout tabLayout = this.g;
            if (tabLayout.B == 1 || tabLayout.E == 2) {
                tabLayout.P(true);
            }
            t();
            if (com.google.android.material.badge.a.f7298a && this.h.l() && this.h.j.isVisible()) {
                this.h.invalidate();
            }
            return this;
        }

        void r(int i) {
            this.f7613d = i;
        }

        public g s(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f7612c) && !TextUtils.isEmpty(charSequence)) {
                this.h.setContentDescription(charSequence);
            }
            this.f7611b = charSequence;
            t();
            return this;
        }

        void t() {
            i iVar = this.h;
            if (iVar != null) {
                iVar.t();
            }
        }
    }

    public static class h implements ViewPager.j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WeakReference<TabLayout> f7616f;
        private int g;
        private int h;

        public h(TabLayout tabLayout) {
            this.f7616f = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i, float f2, int i2) {
            TabLayout tabLayout = this.f7616f.get();
            if (tabLayout != null) {
                int i3 = this.h;
                tabLayout.K(i, f2, i3 != 2 || this.g == 1, (i3 == 2 && this.g == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void b(int i) {
            this.g = this.h;
            this.h = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void c(int i) {
            TabLayout tabLayout = this.f7616f.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.h;
            tabLayout.H(tabLayout.x(i), i2 == 0 || (i2 == 2 && this.g == 0));
        }

        void d() {
            this.h = 0;
            this.g = 0;
        }
    }

    public final class i extends LinearLayout {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g f7617f;
        private TextView g;
        private ImageView h;
        private View i;
        private BadgeDrawable j;
        private View k;
        private TextView l;
        private ImageView m;
        private Drawable n;
        private int o;

        class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f7618a;

            a(View view) {
                this.f7618a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.f7618a.getVisibility() == 0) {
                    i.this.s(this.f7618a);
                }
            }
        }

        public i(Context context) {
            super(context);
            this.o = 2;
            u(context);
            u.z0(this, TabLayout.this.i, TabLayout.this.j, TabLayout.this.k, TabLayout.this.l);
            setGravity(17);
            setOrientation(!TabLayout.this.F ? 1 : 0);
            setClickable(true);
            u.A0(this, s.b(getContext(), 1002));
        }

        private void f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float g(Layout layout, int i, float f2) {
            return layout.getLineWidth(i) * (f2 / layout.getPaint().getTextSize());
        }

        private BadgeDrawable getBadge() {
            return this.j;
        }

        private BadgeDrawable getOrCreateBadge() {
            if (this.j == null) {
                this.j = BadgeDrawable.c(getContext());
            }
            r();
            BadgeDrawable badgeDrawable = this.j;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private void h(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        private FrameLayout i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Canvas canvas) {
            Drawable drawable = this.n;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.n.draw(canvas);
            }
        }

        private FrameLayout k(View view) {
            if ((view == this.h || view == this.g) && com.google.android.material.badge.a.f7298a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l() {
            return this.j != null;
        }

        private void m() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f7298a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI, 0);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(b.d.a.d.h.f2600c, viewGroup, false);
            this.h = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void n() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.a.f7298a) {
                FrameLayout frameLayoutI = i();
                addView(frameLayoutI);
                viewGroup = frameLayoutI;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(b.d.a.d.h.f2601d, viewGroup, false);
            this.g = textView;
            viewGroup.addView(textView);
        }

        private void p(View view) {
            if (l() && view != null) {
                h(false);
                com.google.android.material.badge.a.a(this.j, view, k(view));
                this.i = view;
            }
        }

        private void q() {
            if (l()) {
                h(true);
                View view = this.i;
                if (view != null) {
                    com.google.android.material.badge.a.b(this.j, view);
                    this.i = null;
                }
            }
        }

        private void r() {
            g gVar;
            g gVar2;
            if (l()) {
                if (this.k != null) {
                    q();
                    return;
                }
                if (this.h != null && (gVar2 = this.f7617f) != null && gVar2.f() != null) {
                    View view = this.i;
                    ImageView imageView = this.h;
                    if (view == imageView) {
                        s(imageView);
                        return;
                    } else {
                        q();
                        p(this.h);
                        return;
                    }
                }
                if (this.g == null || (gVar = this.f7617f) == null || gVar.h() != 1) {
                    q();
                    return;
                }
                View view2 = this.i;
                TextView textView = this.g;
                if (view2 == textView) {
                    s(textView);
                } else {
                    q();
                    p(this.g);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(View view) {
            if (l() && view == this.i) {
                com.google.android.material.badge.a.c(this.j, view, k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(Context context) {
            GradientDrawable gradientDrawable;
            int i = TabLayout.this.v;
            if (i != 0) {
                Drawable drawableD = a.a.k.a.a.d(context, i);
                this.n = drawableD;
                if (drawableD != null && drawableD.isStateful()) {
                    this.n.setState(getDrawableState());
                }
            } else {
                this.n = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable layerDrawable = gradientDrawable2;
            if (TabLayout.this.p != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListA = b.d.a.d.z.b.a(TabLayout.this.p);
                if (Build.VERSION.SDK_INT >= 21) {
                    boolean z = TabLayout.this.I;
                    if (z) {
                        gradientDrawable = gradientDrawable2;
                        gradientDrawable = null;
                    }
                    layerDrawable = new RippleDrawable(colorStateListA, gradientDrawable, z ? null : gradientDrawable3);
                } else {
                    Drawable drawableR = androidx.core.graphics.drawable.a.r(gradientDrawable3);
                    androidx.core.graphics.drawable.a.o(drawableR, colorStateListA);
                    layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, drawableR});
                }
            }
            u.p0(this, layerDrawable);
            TabLayout.this.invalidate();
        }

        private void w(TextView textView, ImageView imageView) {
            g gVar = this.f7617f;
            Drawable drawableMutate = (gVar == null || gVar.f() == null) ? null : androidx.core.graphics.drawable.a.r(this.f7617f.f()).mutate();
            g gVar2 = this.f7617f;
            CharSequence charSequenceI = gVar2 != null ? gVar2.i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequenceI);
            if (textView != null) {
                if (z) {
                    textView.setText(charSequenceI);
                    if (this.f7617f.f7615f == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iB = (z && imageView.getVisibility() == 0) ? (int) p.b(getContext(), 8) : 0;
                if (TabLayout.this.F) {
                    if (iB != a.h.l.h.a(marginLayoutParams)) {
                        a.h.l.h.c(marginLayoutParams, iB);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iB != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iB;
                    a.h.l.h.c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f7617f;
            CharSequence charSequence = gVar3 != null ? gVar3.f7612c : null;
            if (!z) {
                charSequenceI = charSequence;
            }
            u0.a(this, charSequenceI);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.n;
            boolean state = false;
            if (drawable != null && drawable.isStateful()) {
                state = false | this.n.setState(drawableState);
            }
            if (state) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int getContentHeight() {
            View[] viewArr = {this.g, this.h, this.k};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        int getContentWidth() {
            View[] viewArr = {this.g, this.h, this.k};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        public g getTab() {
            return this.f7617f;
        }

        void o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.j;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.j.g()));
            }
            a.h.l.d0.c cVarD0 = a.h.l.d0.c.D0(accessibilityNodeInfo);
            cVarD0.d0(a.h.l.d0.c.C0015c.a(0, 1, this.f7617f.g(), 1, false, isSelected()));
            if (isSelected()) {
                cVarD0.b0(false);
                cVarD0.S(a.h.l.d0.c.a.g);
            }
            cVarD0.s0(getResources().getString(b.d.a.d.j.h));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.w, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.g != null) {
                float f2 = TabLayout.this.t;
                int i3 = this.o;
                ImageView imageView = this.h;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.g;
                    if (textView != null && textView.getLineCount() > 1) {
                        f2 = TabLayout.this.u;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.g.getTextSize();
                int lineCount = this.g.getLineCount();
                int iD = androidx.core.widget.i.d(this.g);
                if (f2 != textSize || (iD >= 0 && i3 != iD)) {
                    if (TabLayout.this.E == 1 && f2 > textSize && lineCount == 1 && ((layout = this.g.getLayout()) == null || g(layout, 0, f2) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.g.setTextSize(0, f2);
                        this.g.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f7617f == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f7617f.l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.k;
            if (view != null) {
                view.setSelected(z);
            }
        }

        void setTab(g gVar) {
            if (gVar != this.f7617f) {
                this.f7617f = gVar;
                t();
            }
        }

        final void t() {
            g gVar = this.f7617f;
            Drawable drawableMutate = null;
            View viewE = gVar != null ? gVar.e() : null;
            if (viewE != null) {
                ViewParent parent = viewE.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewE);
                    }
                    addView(viewE);
                }
                this.k = viewE;
                TextView textView = this.g;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.h.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewE.findViewById(R.id.text1);
                this.l = textView2;
                if (textView2 != null) {
                    this.o = androidx.core.widget.i.d(textView2);
                }
                this.m = (ImageView) viewE.findViewById(R.id.icon);
            } else {
                View view = this.k;
                if (view != null) {
                    removeView(view);
                    this.k = null;
                }
                this.l = null;
                this.m = null;
            }
            if (this.k == null) {
                if (this.h == null) {
                    m();
                }
                if (gVar != null && gVar.f() != null) {
                    drawableMutate = androidx.core.graphics.drawable.a.r(gVar.f()).mutate();
                }
                if (drawableMutate != null) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, TabLayout.this.o);
                    PorterDuff.Mode mode = TabLayout.this.s;
                    if (mode != null) {
                        androidx.core.graphics.drawable.a.p(drawableMutate, mode);
                    }
                }
                if (this.g == null) {
                    n();
                    this.o = androidx.core.widget.i.d(this.g);
                }
                androidx.core.widget.i.q(this.g, TabLayout.this.m);
                ColorStateList colorStateList = TabLayout.this.n;
                if (colorStateList != null) {
                    this.g.setTextColor(colorStateList);
                }
                w(this.g, this.h);
                r();
                f(this.h);
                f(this.g);
            } else {
                TextView textView3 = this.l;
                if (textView3 != null || this.m != null) {
                    w(textView3, this.m);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f7612c)) {
                setContentDescription(gVar.f7612c);
            }
            setSelected(gVar != null && gVar.j());
        }

        final void v() {
            setOrientation(!TabLayout.this.F ? 1 : 0);
            TextView textView = this.l;
            if (textView == null && this.m == null) {
                w(this.g, this.h);
            } else {
                w(textView, this.m);
            }
        }
    }

    public static class j implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f7620a;

        public j(ViewPager viewPager) {
            this.f7620a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(g gVar) {
            this.f7620a.setCurrentItem(gVar.g());
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.d.a.d.b.K);
    }

    private void F(int i2) {
        i iVar = (i) this.h.getChildAt(i2);
        this.h.removeViewAt(i2);
        if (iVar != null) {
            iVar.o();
            this.U.a(iVar);
        }
        requestLayout();
    }

    private void M(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.O;
        if (viewPager2 != null) {
            h hVar = this.R;
            if (hVar != null) {
                viewPager2.J(hVar);
            }
            b bVar = this.S;
            if (bVar != null) {
                this.O.I(bVar);
            }
        }
        c cVar = this.M;
        if (cVar != null) {
            D(cVar);
            this.M = null;
        }
        if (viewPager != null) {
            this.O = viewPager;
            if (this.R == null) {
                this.R = new h(this);
            }
            this.R.d();
            viewPager.c(this.R);
            j jVar = new j(viewPager);
            this.M = jVar;
            c(jVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                I(adapter, z);
            }
            if (this.S == null) {
                this.S = new b();
            }
            this.S.b(z);
            viewPager.b(this.S);
            J(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.O = null;
            I(null, false);
        }
        this.T = z2;
    }

    private void N() {
        int size = this.f7599f.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f7599f.get(i2).t();
        }
    }

    private void O(LinearLayout.LayoutParams layoutParams) {
        if (this.E == 1 && this.B == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private int getDefaultHeight() {
        int size = this.f7599f.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = this.f7599f.get(i2);
            if (gVar != null && gVar.f() != null && !TextUtils.isEmpty(gVar.i())) {
                z = true;
                break;
            }
        }
        return (!z || this.F) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i2 = this.x;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.E;
        if (i3 == 0 || i3 == 2) {
            return this.z;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.h.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void h(com.google.android.material.tabs.c cVar) {
        g gVarZ = z();
        CharSequence charSequence = cVar.f7621f;
        if (charSequence != null) {
            gVarZ.s(charSequence);
        }
        Drawable drawable = cVar.g;
        if (drawable != null) {
            gVarZ.q(drawable);
        }
        int i2 = cVar.h;
        if (i2 != 0) {
            gVarZ.n(i2);
        }
        if (!TextUtils.isEmpty(cVar.getContentDescription())) {
            gVarZ.m(cVar.getContentDescription());
        }
        e(gVarZ);
    }

    private void i(g gVar) {
        i iVar = gVar.h;
        iVar.setSelected(false);
        iVar.setActivated(false);
        this.h.addView(iVar, gVar.g(), q());
    }

    private void j(View view) {
        if (!(view instanceof com.google.android.material.tabs.c)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        h((com.google.android.material.tabs.c) view);
    }

    private void k(int i2) {
        if (i2 == -1) {
            return;
        }
        if (getWindowToken() == null || !u.S(this) || this.h.c()) {
            J(i2, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iN = n(i2, 0.0f);
        if (scrollX != iN) {
            w();
            this.N.setIntValues(scrollX, iN);
            this.N.start();
        }
        this.h.b(i2, this.C);
    }

    private void l(int i2) {
        if (i2 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i2 == 1) {
            this.h.setGravity(1);
            return;
        } else if (i2 != 2) {
            return;
        }
        this.h.setGravity(8388611);
    }

    private void m() {
        int i2 = this.E;
        u.z0(this.h, (i2 == 0 || i2 == 2) ? Math.max(0, this.A - this.i) : 0, 0, 0, 0);
        int i3 = this.E;
        if (i3 == 0) {
            l(this.B);
        } else if (i3 == 1 || i3 == 2) {
            if (this.B == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.h.setGravity(1);
        }
        P(true);
    }

    private int n(int i2, float f2) {
        int i3 = this.E;
        if (i3 != 0 && i3 != 2) {
            return 0;
        }
        View childAt = this.h.getChildAt(i2);
        int i4 = i2 + 1;
        View childAt2 = i4 < this.h.getChildCount() ? this.h.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i5 = (int) ((width + width2) * 0.5f * f2);
        return u.B(this) == 0 ? left + i5 : left - i5;
    }

    private void o(g gVar, int i2) {
        gVar.r(i2);
        this.f7599f.add(i2, gVar);
        int size = this.f7599f.size();
        while (true) {
            i2++;
            if (i2 >= size) {
                return;
            } else {
                this.f7599f.get(i2).r(i2);
            }
        }
    }

    private static ColorStateList p(int i2, int i3) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i3, i2});
    }

    private LinearLayout.LayoutParams q() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        O(layoutParams);
        return layoutParams;
    }

    private i s(g gVar) {
        a.h.k.e<i> eVar = this.U;
        i iVarB = eVar != null ? eVar.b() : null;
        if (iVarB == null) {
            iVarB = new i(getContext());
        }
        iVarB.setTab(gVar);
        iVarB.setFocusable(true);
        iVarB.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f7612c)) {
            iVarB.setContentDescription(gVar.f7611b);
        } else {
            iVarB.setContentDescription(gVar.f7612c);
        }
        return iVarB;
    }

    private void setSelectedTabView(int i2) {
        int childCount = this.h.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = this.h.getChildAt(i3);
                boolean z = true;
                childAt.setSelected(i3 == i2);
                if (i3 != i2) {
                    z = false;
                }
                childAt.setActivated(z);
                i3++;
            }
        }
    }

    private void t(g gVar) {
        for (int size = this.L.size() - 1; size >= 0; size--) {
            this.L.get(size).a(gVar);
        }
    }

    private void u(g gVar) {
        for (int size = this.L.size() - 1; size >= 0; size--) {
            this.L.get(size).c(gVar);
        }
    }

    private void v(g gVar) {
        for (int size = this.L.size() - 1; size >= 0; size--) {
            this.L.get(size).b(gVar);
        }
    }

    private void w() {
        if (this.N == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N = valueAnimator;
            valueAnimator.setInterpolator(b.d.a.d.m.a.f2624b);
            this.N.setDuration(this.C);
            this.N.addUpdateListener(new a());
        }
    }

    void A() {
        int currentItem;
        C();
        androidx.viewpager.widget.a aVar = this.P;
        if (aVar != null) {
            int iD = aVar.d();
            for (int i2 = 0; i2 < iD; i2++) {
                g gVarZ = z();
                gVarZ.s(this.P.f(i2));
                g(gVarZ, false);
            }
            ViewPager viewPager = this.O;
            if (viewPager == null || iD <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            G(x(currentItem));
        }
    }

    protected boolean B(g gVar) {
        return W.a(gVar);
    }

    public void C() {
        for (int childCount = this.h.getChildCount() - 1; childCount >= 0; childCount--) {
            F(childCount);
        }
        Iterator<g> it = this.f7599f.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.k();
            B(next);
        }
        this.g = null;
    }

    @Deprecated
    public void D(c cVar) {
        this.L.remove(cVar);
    }

    public void E(d dVar) {
        D(dVar);
    }

    public void G(g gVar) {
        H(gVar, true);
    }

    public void H(g gVar, boolean z) {
        g gVar2 = this.g;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                t(gVar);
                k(gVar.g());
                return;
            }
            return;
        }
        int iG = gVar != null ? gVar.g() : -1;
        if (z) {
            if ((gVar2 == null || gVar2.g() == -1) && iG != -1) {
                J(iG, 0.0f, true);
            } else {
                k(iG);
            }
            if (iG != -1) {
                setSelectedTabView(iG);
            }
        }
        this.g = gVar;
        if (gVar2 != null) {
            v(gVar2);
        }
        if (gVar != null) {
            u(gVar);
        }
    }

    void I(androidx.viewpager.widget.a aVar, boolean z) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.P;
        if (aVar2 != null && (dataSetObserver = this.Q) != null) {
            aVar2.t(dataSetObserver);
        }
        this.P = aVar;
        if (z && aVar != null) {
            if (this.Q == null) {
                this.Q = new e();
            }
            aVar.l(this.Q);
        }
        A();
    }

    public void J(int i2, float f2, boolean z) {
        K(i2, f2, z, true);
    }

    public void K(int i2, float f2, boolean z, boolean z2) {
        int iRound = Math.round(i2 + f2);
        if (iRound < 0 || iRound >= this.h.getChildCount()) {
            return;
        }
        if (z2) {
            this.h.e(i2, f2);
        }
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.N.cancel();
        }
        scrollTo(n(i2, f2), 0);
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    public void L(ViewPager viewPager, boolean z) {
        M(viewPager, z, false);
    }

    void P(boolean z) {
        for (int i2 = 0; i2 < this.h.getChildCount(); i2++) {
            View childAt = this.h.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            O((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        j(view);
    }

    @Deprecated
    public void c(c cVar) {
        if (this.L.contains(cVar)) {
            return;
        }
        this.L.add(cVar);
    }

    public void d(d dVar) {
        c(dVar);
    }

    public void e(g gVar) {
        g(gVar, this.f7599f.isEmpty());
    }

    public void f(g gVar, int i2, boolean z) {
        if (gVar.g != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        o(gVar, i2);
        i(gVar);
        if (z) {
            gVar.l();
        }
    }

    public void g(g gVar, boolean z) {
        f(gVar, this.f7599f.size(), z);
    }

    public int getSelectedTabPosition() {
        g gVar = this.g;
        if (gVar != null) {
            return gVar.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f7599f.size();
    }

    public int getTabGravity() {
        return this.B;
    }

    public ColorStateList getTabIconTint() {
        return this.o;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.D;
    }

    int getTabMaxWidth() {
        return this.w;
    }

    public int getTabMode() {
        return this.E;
    }

    public ColorStateList getTabRippleColor() {
        return this.p;
    }

    public Drawable getTabSelectedIndicator() {
        return this.q;
    }

    public ColorStateList getTabTextColors() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b.d.a.d.b0.h.e(this);
        if (this.O == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                M((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.T) {
            setupWithViewPager(null);
            this.T = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i2 = 0; i2 < this.h.getChildCount(); i2++) {
            View childAt = this.h.getChildAt(i2);
            if (childAt instanceof i) {
                ((i) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        a.h.l.d0.c.D0(accessibilityNodeInfo).c0(a.h.l.d0.c.b.b(1, getTabCount(), false, 1));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        int iRound = Math.round(p.b(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i3);
        boolean z = false;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i3 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i3) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) != 0) {
            int iB = this.y;
            if (iB <= 0) {
                iB = (int) (size - p.b(getContext(), 56));
            }
            this.w = iB;
        }
        super.onMeasure(i2, i3);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.E;
            if (i4 == 0) {
                if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                    z = true;
                }
            } else if (i4 != 1) {
                if (i4 == 2) {
                    if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                        z = true;
                    }
                }
            } else if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                z = true;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), HorizontalScrollView.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    protected g r() {
        g gVarB = W.b();
        return gVarB == null ? new g() : gVarB;
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        b.d.a.d.b0.h.d(this, f2);
    }

    public void setInlineLabel(boolean z) {
        if (this.F != z) {
            this.F = z;
            for (int i2 = 0; i2 < this.h.getChildCount(); i2++) {
                View childAt = this.h.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).v();
                }
            }
            m();
        }
    }

    public void setInlineLabelResource(int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        w();
        this.N.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.q != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.q = drawable;
        }
    }

    public void setSelectedTabIndicatorColor(int i2) {
        this.r = i2;
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.D != i2) {
            this.D = i2;
            u.d0(this.h);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        this.h.f(i2);
    }

    public void setTabGravity(int i2) {
        if (this.B != i2) {
            this.B = i2;
            m();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            N();
        }
    }

    public void setTabIconTintResource(int i2) {
        setTabIconTint(a.a.k.a.a.c(getContext(), i2));
    }

    public void setTabIndicatorAnimationMode(int i2) {
        this.H = i2;
        if (i2 == 0) {
            this.J = new com.google.android.material.tabs.b();
        } else {
            if (i2 == 1) {
                this.J = new com.google.android.material.tabs.a();
                return;
            }
            throw new IllegalArgumentException(i2 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.G = z;
        u.d0(this.h);
    }

    public void setTabMode(int i2) {
        if (i2 != this.E) {
            this.E = i2;
            m();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            for (int i2 = 0; i2 < this.h.getChildCount(); i2++) {
                View childAt = this.h.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i2) {
        setTabRippleColor(a.a.k.a.a.c(getContext(), i2));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            N();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        I(aVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.I != z) {
            this.I = z;
            for (int i2 = 0; i2 < this.h.getChildCount(); i2++) {
                View childAt = this.h.getChildAt(i2);
                if (childAt instanceof i) {
                    ((i) childAt).u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        L(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public g x(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return this.f7599f.get(i2);
    }

    public boolean y() {
        return this.G;
    }

    public g z() {
        g gVarR = r();
        gVarR.g = this;
        gVarR.h = s(gVarR);
        if (gVarR.i != -1) {
            gVarR.h.setId(gVarR.i);
        }
        return gVarR;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i2) {
        int i3 = V;
        super(com.google.android.material.theme.a.a.c(context, attributeSet, i2, i3), attributeSet, i2);
        this.f7599f = new ArrayList<>();
        this.q = new GradientDrawable();
        this.r = 0;
        this.w = Integer.MAX_VALUE;
        this.L = new ArrayList<>();
        this.U = new a.h.k.f(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.h = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = l.e4;
        int i4 = l.C4;
        TypedArray typedArrayH = o.h(context2, attributeSet, iArr, i2, i3, i4);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            b.d.a.d.b0.g gVar = new b.d.a.d.b0.g();
            gVar.X(ColorStateList.valueOf(colorDrawable.getColor()));
            gVar.M(context2);
            gVar.W(u.w(this));
            u.p0(this, gVar);
        }
        setSelectedTabIndicator(b.d.a.d.y.c.d(context2, typedArrayH, l.k4));
        setSelectedTabIndicatorColor(typedArrayH.getColor(l.n4, 0));
        fVar.f(typedArrayH.getDimensionPixelSize(l.q4, -1));
        setSelectedTabIndicatorGravity(typedArrayH.getInt(l.p4, 0));
        setTabIndicatorFullWidth(typedArrayH.getBoolean(l.o4, true));
        setTabIndicatorAnimationMode(typedArrayH.getInt(l.m4, 0));
        int dimensionPixelSize = typedArrayH.getDimensionPixelSize(l.v4, 0);
        this.l = dimensionPixelSize;
        this.k = dimensionPixelSize;
        this.j = dimensionPixelSize;
        this.i = dimensionPixelSize;
        this.i = typedArrayH.getDimensionPixelSize(l.y4, dimensionPixelSize);
        this.j = typedArrayH.getDimensionPixelSize(l.z4, this.j);
        this.k = typedArrayH.getDimensionPixelSize(l.x4, this.k);
        this.l = typedArrayH.getDimensionPixelSize(l.w4, this.l);
        int resourceId = typedArrayH.getResourceId(i4, k.f2613c);
        this.m = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a.a.j.S2);
        try {
            this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.a.j.T2, 0);
            this.n = b.d.a.d.y.c.a(context2, typedArrayObtainStyledAttributes, a.a.j.W2);
            typedArrayObtainStyledAttributes.recycle();
            int i5 = l.D4;
            if (typedArrayH.hasValue(i5)) {
                this.n = b.d.a.d.y.c.a(context2, typedArrayH, i5);
            }
            int i6 = l.B4;
            if (typedArrayH.hasValue(i6)) {
                this.n = p(this.n.getDefaultColor(), typedArrayH.getColor(i6, 0));
            }
            this.o = b.d.a.d.y.c.a(context2, typedArrayH, l.i4);
            this.s = p.e(typedArrayH.getInt(l.j4, -1), null);
            this.p = b.d.a.d.y.c.a(context2, typedArrayH, l.A4);
            this.C = typedArrayH.getInt(l.l4, 300);
            this.x = typedArrayH.getDimensionPixelSize(l.t4, -1);
            this.y = typedArrayH.getDimensionPixelSize(l.s4, -1);
            this.v = typedArrayH.getResourceId(l.f4, 0);
            this.A = typedArrayH.getDimensionPixelSize(l.g4, 0);
            this.E = typedArrayH.getInt(l.u4, 1);
            this.B = typedArrayH.getInt(l.h4, 0);
            this.F = typedArrayH.getBoolean(l.r4, false);
            this.I = typedArrayH.getBoolean(l.E4, false);
            typedArrayH.recycle();
            Resources resources = getResources();
            this.u = resources.getDimensionPixelSize(b.d.a.d.d.j);
            this.z = resources.getDimensionPixelSize(b.d.a.d.d.i);
            m();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2) {
        j(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.K;
        if (cVar2 != null) {
            D(cVar2);
        }
        this.K = cVar;
        if (cVar != null) {
            c(cVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }

    public void setSelectedTabIndicator(int i2) {
        if (i2 != 0) {
            setSelectedTabIndicator(a.a.k.a.a.d(getContext(), i2));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        j(view);
    }
}
