package com.jude.rollviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class RollPagerView extends RelativeLayout implements ViewPager.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager f11265f;
    private androidx.viewpager.widget.a g;
    private com.jude.rollviewpager.b h;
    private GestureDetector i;
    private long j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private View s;
    private Timer t;
    private e u;
    private g v;

    class a implements e {
        a(RollPagerView rollPagerView) {
        }

        @Override // com.jude.rollviewpager.RollPagerView.e
        public void a(int i, com.jude.rollviewpager.a aVar) {
            if (aVar != null) {
                aVar.setCurrent(i);
            }
        }

        @Override // com.jude.rollviewpager.RollPagerView.e
        public void b(int i, int i2, com.jude.rollviewpager.a aVar) {
            if (aVar != null) {
                aVar.a(i, i2);
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (RollPagerView.this.h != null) {
                if (RollPagerView.this.g instanceof com.jude.rollviewpager.f.a) {
                    RollPagerView.this.h.a(RollPagerView.this.f11265f.getCurrentItem() % ((com.jude.rollviewpager.f.a) RollPagerView.this.g).v());
                } else {
                    RollPagerView.this.h.a(RollPagerView.this.f11265f.getCurrentItem());
                }
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    class c implements Interpolator {
        c(RollPagerView rollPagerView) {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    public interface e {
        void a(int i, com.jude.rollviewpager.a aVar);

        void b(int i, int i2, com.jude.rollviewpager.a aVar);
    }

    private class f extends DataSetObserver {
        private f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RollPagerView.this.n();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            RollPagerView.this.n();
        }

        /* synthetic */ f(RollPagerView rollPagerView, a aVar) {
            this();
        }
    }

    private static final class g extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<RollPagerView> f11270a;

        public g(RollPagerView rollPagerView) {
            this.f11270a = new WeakReference<>(rollPagerView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RollPagerView rollPagerView = this.f11270a.get();
            int currentItem = rollPagerView.getViewPager().getCurrentItem() + 1;
            if (currentItem >= rollPagerView.g.d()) {
                currentItem = 0;
            }
            rollPagerView.getViewPager().setCurrentItem(currentItem);
            rollPagerView.u.a(currentItem, (com.jude.rollviewpager.a) rollPagerView.s);
            if (rollPagerView.g.d() <= 1) {
                rollPagerView.s();
            }
        }
    }

    private static class h extends TimerTask {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<RollPagerView> f11271f;

        public h(RollPagerView rollPagerView) {
            this.f11271f = new WeakReference<>(rollPagerView);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            RollPagerView rollPagerView = this.f11271f.get();
            if (rollPagerView == null) {
                cancel();
            } else {
                if (!rollPagerView.isShown() || System.currentTimeMillis() - rollPagerView.j <= rollPagerView.k) {
                    return;
                }
                rollPagerView.v.sendEmptyMessage(0);
            }
        }
    }

    public RollPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.s != null) {
            this.u.b(this.g.d(), this.l, (com.jude.rollviewpager.a) this.s);
            this.u.a(this.f11265f.getCurrentItem(), (com.jude.rollviewpager.a) this.s);
        }
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(com.jude.rollviewpager.a aVar) {
        View view = this.s;
        if (view != null) {
            removeView(view);
        }
        if (aVar == 0 || !(aVar instanceof com.jude.rollviewpager.a)) {
            return;
        }
        this.s = (View) aVar;
        q();
    }

    private void p(AttributeSet attributeSet) {
        ViewPager viewPager = this.f11265f;
        if (viewPager != null) {
            removeView(viewPager);
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.jude.rollviewpager.d.f11273a);
        this.l = typedArrayObtainStyledAttributes.getInteger(com.jude.rollviewpager.d.f11276d, 1);
        this.k = typedArrayObtainStyledAttributes.getInt(com.jude.rollviewpager.d.i, 0);
        this.m = typedArrayObtainStyledAttributes.getColor(com.jude.rollviewpager.d.f11275c, -16777216);
        this.n = typedArrayObtainStyledAttributes.getInt(com.jude.rollviewpager.d.f11274b, 0);
        this.o = (int) typedArrayObtainStyledAttributes.getDimension(com.jude.rollviewpager.d.f11278f, 0.0f);
        this.q = (int) typedArrayObtainStyledAttributes.getDimension(com.jude.rollviewpager.d.g, 0.0f);
        this.p = (int) typedArrayObtainStyledAttributes.getDimension(com.jude.rollviewpager.d.h, 0.0f);
        this.r = (int) typedArrayObtainStyledAttributes.getDimension(com.jude.rollviewpager.d.f11277e, com.jude.rollviewpager.e.a(getContext(), 4.0f));
        ViewPager viewPager2 = new ViewPager(getContext());
        this.f11265f = viewPager2;
        viewPager2.setId(com.jude.rollviewpager.c.f11272a);
        this.f11265f.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.f11265f);
        typedArrayObtainStyledAttributes.recycle();
        o(new com.jude.rollviewpager.g.a(getContext(), Color.parseColor("#E3AC42"), Color.parseColor("#88ffffff")));
        this.i = new GestureDetector(getContext(), new b());
    }

    private void q() {
        addView(this.s);
        this.s.setPadding(this.o, this.p, this.q, this.r);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        this.s.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.m);
        gradientDrawable.setAlpha(this.n);
        this.s.setBackgroundDrawable(gradientDrawable);
        e eVar = this.u;
        androidx.viewpager.widget.a aVar = this.g;
        eVar.b(aVar == null ? 0 : aVar.d(), this.l, (com.jude.rollviewpager.a) this.s);
    }

    private void r() {
        androidx.viewpager.widget.a aVar;
        if (this.k <= 0 || (aVar = this.g) == null || aVar.d() <= 1) {
            return;
        }
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.t = timer2;
        h hVar = new h(this);
        int i = this.k;
        timer2.schedule(hVar, i, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        Timer timer = this.t;
        if (timer != null) {
            timer.cancel();
            this.t = null;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void a(int i, float f2, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void b(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void c(int i) {
        this.u.a(i, (com.jude.rollviewpager.a) this.s);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.j = System.currentTimeMillis();
        this.i.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewPager getViewPager() {
        return this.f11265f;
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        aVar.l(new f(this, null));
        this.f11265f.setAdapter(aVar);
        this.f11265f.c(this);
        this.g = aVar;
        n();
    }

    public void setAnimationDurtion(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("o");
            declaredField.setAccessible(true);
            declaredField.set(this.f11265f, new d(getContext(), new c(this), i));
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
    }

    public void setHintAlpha(int i) {
        this.n = i;
        o((com.jude.rollviewpager.a) this.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHintView(com.jude.rollviewpager.a aVar) {
        View view = this.s;
        if (view != null) {
            removeView(view);
        }
        this.s = (View) aVar;
        if (aVar == 0 || !(aVar instanceof View)) {
            return;
        }
        o(aVar);
    }

    public void setHintViewDelegate(e eVar) {
        this.u = eVar;
    }

    public void setOnItemClickListener(com.jude.rollviewpager.b bVar) {
        this.h = bVar;
    }

    public void setPlayDelay(int i) {
        this.k = i;
        r();
    }

    public RollPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = new a(this);
        this.v = new g(this);
        p(attributeSet);
    }

    class d extends Scroller {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11267a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, Interpolator interpolator, int i) {
            super(context, interpolator);
            this.f11267a = i;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, System.currentTimeMillis() - RollPagerView.this.j > ((long) RollPagerView.this.k) ? this.f11267a : i5 / 2);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f11267a);
        }
    }
}
