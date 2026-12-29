package com.google.android.material.behavior;

import a.h.l.d0.f;
import a.h.l.u;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a.j.a.c f7304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f7305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7306c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7308e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f7307d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f7309f = 2;
    float g = 0.5f;
    float h = 0.0f;
    float i = 0.5f;
    private final a.j.a.c.AbstractC0020c j = new a();

    class a extends a.j.a.c.AbstractC0020c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7311b = -1;

        a() {
        }

        private boolean n(View view, float f2) {
            if (f2 == 0.0f) {
                return Math.abs(view.getLeft() - this.f7310a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.g);
            }
            boolean z = u.B(view) == 1;
            int i = SwipeDismissBehavior.this.f7309f;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    if (f2 >= 0.0f) {
                        return false;
                    }
                } else if (f2 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i != 1) {
                return false;
            }
            if (z) {
                if (f2 <= 0.0f) {
                    return false;
                }
            } else if (f2 >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // a.j.a.c.AbstractC0020c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = u.B(view) == 1;
            int i3 = SwipeDismissBehavior.this.f7309f;
            if (i3 == 0) {
                if (z) {
                    width = this.f7310a - view.getWidth();
                    width2 = this.f7310a;
                } else {
                    width = this.f7310a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.f7310a - view.getWidth();
                width2 = view.getWidth() + this.f7310a;
            } else if (z) {
                width = this.f7310a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f7310a - view.getWidth();
                width2 = this.f7310a;
            }
            return SwipeDismissBehavior.G(width, i, width2);
        }

        @Override // a.j.a.c.AbstractC0020c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // a.j.a.c.AbstractC0020c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // a.j.a.c.AbstractC0020c
        public void i(View view, int i) {
            this.f7311b = i;
            this.f7310a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // a.j.a.c.AbstractC0020c
        public void j(int i) {
            c cVar = SwipeDismissBehavior.this.f7305b;
            if (cVar != null) {
                cVar.b(i);
            }
        }

        @Override // a.j.a.c.AbstractC0020c
        public void k(View view, int i, int i2, int i3, int i4) {
            float width = this.f7310a + (view.getWidth() * SwipeDismissBehavior.this.h);
            float width2 = this.f7310a + (view.getWidth() * SwipeDismissBehavior.this.i);
            float f2 = i;
            if (f2 <= width) {
                view.setAlpha(1.0f);
            } else if (f2 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f2), 1.0f));
            }
        }

        @Override // a.j.a.c.AbstractC0020c
        public void l(View view, float f2, float f3) {
            int i;
            boolean z;
            c cVar;
            this.f7311b = -1;
            int width = view.getWidth();
            if (n(view, f2)) {
                int left = view.getLeft();
                int i2 = this.f7310a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f7310a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f7304a.M(i, view.getTop())) {
                u.e0(view, new d(view, z));
            } else {
                if (!z || (cVar = SwipeDismissBehavior.this.f7305b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // a.j.a.c.AbstractC0020c
        public boolean m(View view, int i) {
            int i2 = this.f7311b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.E(view);
        }
    }

    class b implements f {
        b() {
        }

        @Override // a.h.l.d0.f
        public boolean a(View view, f.a aVar) {
            boolean z = false;
            if (!SwipeDismissBehavior.this.E(view)) {
                return false;
            }
            boolean z2 = u.B(view) == 1;
            int i = SwipeDismissBehavior.this.f7309f;
            if ((i == 0 && z2) || (i == 1 && !z2)) {
                z = true;
            }
            int width = view.getWidth();
            if (z) {
                width = -width;
            }
            u.X(view, width);
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f7305b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final View f7314f;
        private final boolean g;

        d(View view, boolean z) {
            this.f7314f = view;
            this.g = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            a.j.a.c cVar2 = SwipeDismissBehavior.this.f7304a;
            if (cVar2 != null && cVar2.m(true)) {
                u.e0(this.f7314f, this);
            } else {
                if (!this.g || (cVar = SwipeDismissBehavior.this.f7305b) == null) {
                    return;
                }
                cVar.a(this.f7314f);
            }
        }
    }

    static float F(float f2, float f3, float f4) {
        return Math.min(Math.max(f2, f3), f4);
    }

    static int G(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    private void H(ViewGroup viewGroup) {
        if (this.f7304a == null) {
            this.f7304a = this.f7308e ? a.j.a.c.n(viewGroup, this.f7307d, this.j) : a.j.a.c.o(viewGroup, this.j);
        }
    }

    static float I(float f2, float f3, float f4) {
        return (f4 - f2) / (f3 - f2);
    }

    private void N(View view) {
        u.g0(view, 1048576);
        if (E(view)) {
            u.i0(view, a.h.l.d0.c.a.l, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        a.j.a.c cVar = this.f7304a;
        if (cVar == null) {
            return false;
        }
        cVar.E(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f2) {
        this.i = F(0.0f, f2, 1.0f);
    }

    public void K(c cVar) {
        this.f7305b = cVar;
    }

    public void L(float f2) {
        this.h = F(0.0f, f2, 1.0f);
    }

    public void M(int i) {
        this.f7309f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zB = this.f7306c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zB = coordinatorLayout.B(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7306c = zB;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7306c = false;
        }
        if (!zB) {
            return false;
        }
        H(coordinatorLayout);
        return this.f7304a.N(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean zL = super.l(coordinatorLayout, v, i);
        if (u.z(v) == 0) {
            u.w0(v, 1);
            N(v);
        }
        return zL;
    }
}
