package a.j.a;

import a.h.l.u;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.android.volley.o.k;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final Interpolator w = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f526b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f530f;
    private float[] g;
    private int[] h;
    private int[] i;
    private int[] j;
    private int k;
    private VelocityTracker l;
    private float m;
    private float n;
    private int o;
    private int p;
    private OverScroller q;
    private final AbstractC0020c r;
    private View s;
    private boolean t;
    private final ViewGroup u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f527c = -1;
    private final Runnable v = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    static class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.J(0);
        }
    }

    /* JADX INFO: renamed from: a.j.a.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC0020c {
        public abstract int a(View view, int i, int i2);

        public abstract int b(View view, int i, int i2);

        public int c(int i) {
            return i;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i, int i2) {
        }

        public boolean g(int i) {
            return false;
        }

        public void h(int i, int i2) {
        }

        public void i(View view, int i) {
        }

        public abstract void j(int i);

        public abstract void k(View view, int i, int i2, int i3, int i4);

        public abstract void l(View view, float f2, float f3);

        public abstract boolean m(View view, int i);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0020c abstractC0020c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0020c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.u = viewGroup;
        this.r = abstractC0020c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f526b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.q = new OverScroller(context, w);
    }

    private boolean C(int i) {
        if (B(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void F() {
        this.l.computeCurrentVelocity(k.DEFAULT_IMAGE_TIMEOUT_MS, this.m);
        p(g(this.l.getXVelocity(this.f527c), this.n, this.m), g(this.l.getYVelocity(this.f527c), this.n, this.m));
    }

    private void G(float f2, float f3, int i) {
        int i2 = c(f2, f3, i, 1) ? 1 : 0;
        if (c(f3, f2, i, 4)) {
            i2 |= 4;
        }
        if (c(f2, f3, i, 2)) {
            i2 |= 2;
        }
        if (c(f3, f2, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | i2;
            this.r.f(i2, i);
        }
    }

    private void H(float f2, float f3, int i) {
        s(i);
        float[] fArr = this.f528d;
        this.f530f[i] = f2;
        fArr[i] = f2;
        float[] fArr2 = this.f529e;
        this.g[i] = f3;
        fArr2[i] = f3;
        this.h[i] = x((int) f2, (int) f3);
        this.k |= 1 << i;
    }

    private void I(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (C(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f530f[pointerId] = x;
                this.g[pointerId] = y;
            }
        }
    }

    private boolean c(float f2, float f3, int i, int i2) {
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f3);
        if ((this.h[i] & i2) != i2 || (this.p & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f526b;
        if (fAbs <= i3 && fAbs2 <= i3) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.r.g(i2)) {
            return (this.i[i] & i2) == 0 && fAbs > ((float) this.f526b);
        }
        int[] iArr = this.j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    private boolean f(View view, float f2, float f3) {
        if (view == null) {
            return false;
        }
        boolean z = this.r.d(view) > 0;
        boolean z2 = this.r.e(view) > 0;
        if (z && z2) {
            float f4 = (f2 * f2) + (f3 * f3);
            int i = this.f526b;
            return f4 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f2) > ((float) this.f526b);
        }
        return z2 && Math.abs(f3) > ((float) this.f526b);
    }

    private float g(float f2, float f3, float f4) {
        float fAbs = Math.abs(f2);
        if (fAbs < f3) {
            return 0.0f;
        }
        if (fAbs > f4) {
            return f2 > 0.0f ? f4 : -f4;
        }
        return f2;
    }

    private int h(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            return i > 0 ? i3 : -i3;
        }
        return i;
    }

    private void i() {
        float[] fArr = this.f528d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f529e, 0.0f);
        Arrays.fill(this.f530f, 0.0f);
        Arrays.fill(this.g, 0.0f);
        Arrays.fill(this.h, 0);
        Arrays.fill(this.i, 0);
        Arrays.fill(this.j, 0);
        this.k = 0;
    }

    private void j(int i) {
        if (this.f528d == null || !B(i)) {
            return;
        }
        this.f528d[i] = 0.0f;
        this.f529e[i] = 0.0f;
        this.f530f[i] = 0.0f;
        this.g[i] = 0.0f;
        this.h[i] = 0;
        this.i[i] = 0;
        this.j[i] = 0;
        this.k = ((1 << i) ^ (-1)) & this.k;
    }

    private int k(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.u.getWidth();
        float f2 = width / 2;
        float fQ = f2 + (q(Math.min(1.0f, Math.abs(i) / width)) * f2);
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fQ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i, int i2, int i3, int i4) {
        float f2;
        float f3;
        float f4;
        float f5;
        int iH = h(i3, (int) this.n, (int) this.m);
        int iH2 = h(i4, (int) this.n, (int) this.m);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iH);
        int iAbs4 = Math.abs(iH2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iH != 0) {
            f2 = iAbs3;
            f3 = i5;
        } else {
            f2 = iAbs;
            f3 = i6;
        }
        float f6 = f2 / f3;
        if (iH2 != 0) {
            f4 = iAbs4;
            f5 = i5;
        } else {
            f4 = iAbs2;
            f5 = i6;
        }
        return (int) ((k(i, iH, this.r.d(view)) * f6) + (k(i2, iH2, this.r.e(view)) * (f4 / f5)));
    }

    public static c n(ViewGroup viewGroup, float f2, AbstractC0020c abstractC0020c) {
        c cVarO = o(viewGroup, abstractC0020c);
        cVarO.f526b = (int) (cVarO.f526b * (1.0f / f2));
        return cVarO;
    }

    public static c o(ViewGroup viewGroup, AbstractC0020c abstractC0020c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0020c);
    }

    private void p(float f2, float f3) {
        this.t = true;
        this.r.l(this.s, f2, f3);
        this.t = false;
        if (this.f525a == 1) {
            J(0);
        }
    }

    private float q(float f2) {
        return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
    }

    private void r(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top = this.s.getTop();
        if (i3 != 0) {
            i = this.r.a(this.s, i, i3);
            u.X(this.s, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.r.b(this.s, i2, i4);
            u.Y(this.s, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.r.k(this.s, i5, i6, i5 - left, i6 - top);
    }

    private void s(int i) {
        float[] fArr = this.f528d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f529e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f530f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f528d = fArr2;
            this.f529e = fArr3;
            this.f530f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
    }

    private boolean u(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top = this.s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.q.abortAnimation();
            J(0);
            return false;
        }
        this.q.startScroll(left, top, i5, i6, l(this.s, i5, i6, i3, i4));
        J(2);
        return true;
    }

    private int x(int i, int i2) {
        int i3 = i < this.u.getLeft() + this.o ? 1 : 0;
        if (i2 < this.u.getTop() + this.o) {
            i3 |= 4;
        }
        if (i > this.u.getRight() - this.o) {
            i3 |= 2;
        }
        return i2 > this.u.getBottom() - this.o ? i3 | 8 : i3;
    }

    public boolean A(int i, int i2) {
        return D(this.s, i, i2);
    }

    public boolean B(int i) {
        return ((1 << i) & this.k) != 0;
    }

    public boolean D(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    public void E(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewT = t((int) x, (int) y);
            H(x, y, pointerId);
            P(viewT, pointerId);
            int i3 = this.h[pointerId];
            int i4 = this.p;
            if ((i3 & i4) != 0) {
                this.r.h(i3 & i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f525a == 1) {
                F();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f525a == 1) {
                if (C(this.f527c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f527c);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f530f;
                    int i5 = this.f527c;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.g[i5]);
                    r(this.s.getLeft() + i6, this.s.getTop() + i7, i6, i7);
                    I(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i2 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i2);
                if (C(pointerId2)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f2 = x3 - this.f528d[pointerId2];
                    float f3 = y3 - this.f529e[pointerId2];
                    G(f2, f3, pointerId2);
                    if (this.f525a != 1) {
                        View viewT2 = t((int) x3, (int) y3);
                        if (f(viewT2, f2, f3) && P(viewT2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            I(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f525a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x4 = motionEvent.getX(actionIndex);
            float y4 = motionEvent.getY(actionIndex);
            H(x4, y4, pointerId3);
            if (this.f525a != 0) {
                if (A((int) x4, (int) y4)) {
                    P(this.s, pointerId3);
                    return;
                }
                return;
            } else {
                P(t((int) x4, (int) y4), pointerId3);
                int i8 = this.h[pointerId3];
                int i9 = this.p;
                if ((i8 & i9) != 0) {
                    this.r.h(i8 & i9, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f525a == 1 && pointerId4 == this.f527c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i2);
                if (pointerId5 != this.f527c) {
                    View viewT3 = t((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                    View view = this.s;
                    if (viewT3 == view && P(view, pointerId5)) {
                        i = this.f527c;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                F();
            }
        }
        j(pointerId4);
    }

    void J(int i) {
        this.u.removeCallbacks(this.v);
        if (this.f525a != i) {
            this.f525a = i;
            this.r.j(i);
            if (this.f525a == 0) {
                this.s = null;
            }
        }
    }

    public void K(int i) {
        this.p = i;
    }

    public void L(float f2) {
        this.n = f2;
    }

    public boolean M(int i, int i2) {
        if (this.t) {
            return u(i, i2, (int) this.l.getXVelocity(this.f527c), (int) this.l.getYVelocity(this.f527c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    public boolean N(MotionEvent motionEvent) {
        boolean z;
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                a();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    a();
                } else if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    float x = motionEvent.getX(actionIndex);
                    float y = motionEvent.getY(actionIndex);
                    H(x, y, pointerId);
                    int i = this.f525a;
                    if (i == 0) {
                        int i2 = this.h[pointerId];
                        int i3 = this.p;
                        if ((i2 & i3) != 0) {
                            this.r.h(i2 & i3, pointerId);
                        }
                    } else if (i == 2 && (viewT = t((int) x, (int) y)) == this.s) {
                        P(viewT, pointerId);
                    }
                } else if (actionMasked == 6) {
                    j(motionEvent.getPointerId(actionIndex));
                }
            } else if (this.f528d != null && this.f529e != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    int pointerId2 = motionEvent.getPointerId(i4);
                    if (C(pointerId2)) {
                        float x2 = motionEvent.getX(i4);
                        float y2 = motionEvent.getY(i4);
                        float f2 = x2 - this.f528d[pointerId2];
                        float f3 = y2 - this.f529e[pointerId2];
                        View viewT2 = t((int) x2, (int) y2);
                        boolean z2 = viewT2 != null && f(viewT2, f2, f3);
                        if (!z2) {
                            G(f2, f3, pointerId2);
                            if (this.f525a != 1) {
                                break;
                            }
                        } else {
                            int left = viewT2.getLeft();
                            int i5 = (int) f2;
                            int iA = this.r.a(viewT2, left + i5, i5);
                            int top = viewT2.getTop();
                            int i6 = (int) f3;
                            int iB = this.r.b(viewT2, top + i6, i6);
                            int iD = this.r.d(viewT2);
                            int iE = this.r.e(viewT2);
                            if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                                break;
                            }
                            G(f2, f3, pointerId2);
                            if (this.f525a != 1 || (z2 && P(viewT2, pointerId2))) {
                                break;
                            }
                        }
                    }
                }
                I(motionEvent);
            }
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            H(x3, y3, pointerId3);
            View viewT3 = t((int) x3, (int) y3);
            if (viewT3 == this.s && this.f525a == 2) {
                P(viewT3, pointerId3);
            }
            int i7 = this.h[pointerId3];
            int i8 = this.p;
            if ((i7 & i8) != 0) {
                this.r.h(i7 & i8, pointerId3);
            }
        }
        if (this.f525a == 1) {
            return true;
        }
        return z;
    }

    public boolean O(View view, int i, int i2) {
        this.s = view;
        this.f527c = -1;
        boolean zU = u(i, i2, 0, 0);
        if (!zU && this.f525a == 0 && this.s != null) {
            this.s = null;
        }
        return zU;
    }

    boolean P(View view, int i) {
        if (view == this.s && this.f527c == i) {
            return true;
        }
        if (view == null || !this.r.m(view, i)) {
            return false;
        }
        this.f527c = i;
        b(view, i);
        return true;
    }

    public void a() {
        this.f527c = -1;
        i();
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public void b(View view, int i) {
        if (view.getParent() == this.u) {
            this.s = view;
            this.f527c = i;
            this.r.i(view, i);
            J(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.u + ")");
    }

    public boolean d(int i) {
        int length = this.f528d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (e(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i, int i2) {
        if (!B(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f2 = this.f530f[i2] - this.f528d[i2];
        float f3 = this.g[i2] - this.f529e[i2];
        if (z && z2) {
            float f4 = (f2 * f2) + (f3 * f3);
            int i3 = this.f526b;
            return f4 > ((float) (i3 * i3));
        }
        if (z) {
            return Math.abs(f2) > ((float) this.f526b);
        }
        return z2 && Math.abs(f3) > ((float) this.f526b);
    }

    public boolean m(boolean z) {
        if (this.f525a == 2) {
            boolean zComputeScrollOffset = this.q.computeScrollOffset();
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            int left = currX - this.s.getLeft();
            int top = currY - this.s.getTop();
            if (left != 0) {
                u.X(this.s, left);
            }
            if (top != 0) {
                u.Y(this.s, top);
            }
            if (left != 0 || top != 0) {
                this.r.k(this.s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.q.getFinalX() && currY == this.q.getFinalY()) {
                this.q.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.u.post(this.v);
                } else {
                    J(0);
                }
            }
        }
        return this.f525a == 2;
    }

    public View t(int i, int i2) {
        for (int childCount = this.u.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.u;
            this.r.c(childCount);
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.s;
    }

    public int w() {
        return this.o;
    }

    public int y() {
        return this.f526b;
    }

    public int z() {
        return this.f525a;
    }
}
