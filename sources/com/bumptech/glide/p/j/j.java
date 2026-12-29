package com.bumptech.glide.p.j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class j<T extends View, Z> extends com.bumptech.glide.p.j.a<Z> {
    private static Integer g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnAttachStateChangeListener f3614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3616f;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f3617e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f3618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<h> f3619b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0131a f3621d;

        /* JADX INFO: renamed from: com.bumptech.glide.p.j.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0131a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final WeakReference<a> f3622f;

            ViewTreeObserverOnPreDrawListenerC0131a(a aVar) {
                this.f3622f = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f3622f.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f3618a = view;
        }

        private static int c(Context context) {
            if (f3617e == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                com.bumptech.glide.r.j.d(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f3617e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f3617e.intValue();
        }

        private int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f3620c && this.f3618a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f3618a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f3618a.getContext());
        }

        private int f() {
            int paddingTop = this.f3618a.getPaddingTop() + this.f3618a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f3618a.getLayoutParams();
            return e(this.f3618a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f3618a.getPaddingLeft() + this.f3618a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f3618a.getLayoutParams();
            return e(this.f3618a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        private void j(int i, int i2) {
            Iterator it = new ArrayList(this.f3619b).iterator();
            while (it.hasNext()) {
                ((h) it.next()).h(i, i2);
            }
        }

        void a() {
            if (this.f3619b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f3618a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f3621d);
            }
            this.f3621d = null;
            this.f3619b.clear();
        }

        void d(h hVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                hVar.h(iG, iF);
                return;
            }
            if (!this.f3619b.contains(hVar)) {
                this.f3619b.add(hVar);
            }
            if (this.f3621d == null) {
                ViewTreeObserver viewTreeObserver = this.f3618a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0131a viewTreeObserverOnPreDrawListenerC0131a = new ViewTreeObserverOnPreDrawListenerC0131a(this);
                this.f3621d = viewTreeObserverOnPreDrawListenerC0131a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0131a);
            }
        }

        void k(h hVar) {
            this.f3619b.remove(hVar);
        }
    }

    public j(T t) {
        com.bumptech.glide.r.j.d(t);
        this.f3612b = t;
        this.f3613c = new a(t);
    }

    private Object l() {
        Integer num = g;
        return num == null ? this.f3612b.getTag() : this.f3612b.getTag(num.intValue());
    }

    private void m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f3614d;
        if (onAttachStateChangeListener == null || this.f3616f) {
            return;
        }
        this.f3612b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f3616f = true;
    }

    private void n() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f3614d;
        if (onAttachStateChangeListener == null || !this.f3616f) {
            return;
        }
        this.f3612b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f3616f = false;
    }

    private void o(Object obj) {
        Integer num = g;
        if (num == null) {
            this.f3612b.setTag(obj);
        } else {
            this.f3612b.setTag(num.intValue(), obj);
        }
    }

    @Override // com.bumptech.glide.p.j.i
    public void a(h hVar) {
        this.f3613c.k(hVar);
    }

    @Override // com.bumptech.glide.p.j.a, com.bumptech.glide.p.j.i
    public void e(Drawable drawable) {
        super.e(drawable);
        m();
    }

    @Override // com.bumptech.glide.p.j.a, com.bumptech.glide.p.j.i
    public com.bumptech.glide.p.c g() {
        Object objL = l();
        if (objL == null) {
            return null;
        }
        if (objL instanceof com.bumptech.glide.p.c) {
            return (com.bumptech.glide.p.c) objL;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.bumptech.glide.p.j.a, com.bumptech.glide.p.j.i
    public void h(Drawable drawable) {
        super.h(drawable);
        this.f3613c.b();
        if (this.f3615e) {
            return;
        }
        n();
    }

    @Override // com.bumptech.glide.p.j.i
    public void j(h hVar) {
        this.f3613c.d(hVar);
    }

    @Override // com.bumptech.glide.p.j.a, com.bumptech.glide.p.j.i
    public void k(com.bumptech.glide.p.c cVar) {
        o(cVar);
    }

    public String toString() {
        return "Target for: " + this.f3612b;
    }
}
