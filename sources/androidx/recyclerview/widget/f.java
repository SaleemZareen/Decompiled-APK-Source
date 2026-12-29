package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f1939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f1940b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f1941c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1942a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f1943b;

        a() {
        }

        private void c() {
            if (this.f1943b == null) {
                this.f1943b = new a();
            }
        }

        void a(int i) {
            if (i < 64) {
                this.f1942a &= (1 << i) ^ (-1);
                return;
            }
            a aVar = this.f1943b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        int b(int i) {
            a aVar = this.f1943b;
            if (aVar == null) {
                return i >= 64 ? Long.bitCount(this.f1942a) : Long.bitCount(this.f1942a & ((1 << i) - 1));
            }
            return i < 64 ? Long.bitCount(this.f1942a & ((1 << i) - 1)) : aVar.b(i - 64) + Long.bitCount(this.f1942a);
        }

        boolean d(int i) {
            if (i < 64) {
                return (this.f1942a & (1 << i)) != 0;
            }
            c();
            return this.f1943b.d(i - 64);
        }

        void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f1943b.e(i - 64, z);
                return;
            }
            long j = this.f1942a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f1942a = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f1943b != null) {
                c();
                this.f1943b.e(0, z2);
            }
        }

        boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f1943b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f1942a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.f1942a = j3;
            long j4 = j - 1;
            this.f1942a = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            a aVar = this.f1943b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1943b.f(0);
            }
            return z;
        }

        void g() {
            this.f1942a = 0L;
            a aVar = this.f1943b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i) {
            if (i < 64) {
                this.f1942a |= 1 << i;
            } else {
                c();
                this.f1943b.h(i - 64);
            }
        }

        public String toString() {
            if (this.f1943b == null) {
                return Long.toBinaryString(this.f1942a);
            }
            return this.f1943b.toString() + "xx" + Long.toBinaryString(this.f1942a);
        }
    }

    /* JADX INFO: compiled from: ChildHelper.java */
    interface b {
        void A();

        void B(View view, int i, ViewGroup.LayoutParams layoutParams);

        int C(View view);

        int s();

        View t(int i);

        void u(View view);

        RecyclerView.c0 v(View view);

        void w(int i);

        void x(View view);

        void y(View view, int i);

        void z(int i);
    }

    f(b bVar) {
        this.f1939a = bVar;
    }

    private int h(int i) {
        if (i < 0) {
            return -1;
        }
        int iS = this.f1939a.s();
        int i2 = i;
        while (i2 < iS) {
            int iB = i - (i2 - this.f1940b.b(i2));
            if (iB == 0) {
                while (this.f1940b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f1941c.add(view);
        this.f1939a.u(view);
    }

    private boolean t(View view) {
        if (!this.f1941c.remove(view)) {
            return false;
        }
        this.f1939a.x(view);
        return true;
    }

    void a(View view, int i, boolean z) {
        int iS = i < 0 ? this.f1939a.s() : h(i);
        this.f1940b.e(iS, z);
        if (z) {
            l(view);
        }
        this.f1939a.y(view, iS);
    }

    void b(View view, boolean z) {
        a(view, -1, z);
    }

    void c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iS = i < 0 ? this.f1939a.s() : h(i);
        this.f1940b.e(iS, z);
        if (z) {
            l(view);
        }
        this.f1939a.B(view, iS, layoutParams);
    }

    void d(int i) {
        int iH = h(i);
        this.f1940b.f(iH);
        this.f1939a.w(iH);
    }

    View e(int i) {
        int size = this.f1941c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f1941c.get(i2);
            RecyclerView.c0 c0VarV = this.f1939a.v(view);
            if (c0VarV.getLayoutPosition() == i && !c0VarV.isInvalid() && !c0VarV.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View f(int i) {
        return this.f1939a.t(h(i));
    }

    int g() {
        return this.f1939a.s() - this.f1941c.size();
    }

    View i(int i) {
        return this.f1939a.t(i);
    }

    int j() {
        return this.f1939a.s();
    }

    void k(View view) {
        int iC = this.f1939a.C(view);
        if (iC >= 0) {
            this.f1940b.h(iC);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iC = this.f1939a.C(view);
        if (iC == -1 || this.f1940b.d(iC)) {
            return -1;
        }
        return iC - this.f1940b.b(iC);
    }

    boolean n(View view) {
        return this.f1941c.contains(view);
    }

    void o() {
        this.f1940b.g();
        for (int size = this.f1941c.size() - 1; size >= 0; size--) {
            this.f1939a.x(this.f1941c.get(size));
            this.f1941c.remove(size);
        }
        this.f1939a.A();
    }

    void p(View view) {
        int iC = this.f1939a.C(view);
        if (iC < 0) {
            return;
        }
        if (this.f1940b.f(iC)) {
            t(view);
        }
        this.f1939a.z(iC);
    }

    void q(int i) {
        int iH = h(i);
        View viewT = this.f1939a.t(iH);
        if (viewT == null) {
            return;
        }
        if (this.f1940b.f(iH)) {
            t(viewT);
        }
        this.f1939a.z(iH);
    }

    boolean r(View view) {
        int iC = this.f1939a.C(view);
        if (iC == -1) {
            t(view);
            return true;
        }
        if (!this.f1940b.d(iC)) {
            return false;
        }
        this.f1940b.f(iC);
        t(view);
        this.f1939a.z(iC);
        return true;
    }

    void s(View view) {
        int iC = this.f1939a.C(view);
        if (iC < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f1940b.d(iC)) {
            this.f1940b.a(iC);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f1940b.toString() + ", hidden list:" + this.f1941c.size();
    }
}
