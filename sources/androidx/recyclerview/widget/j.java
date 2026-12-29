package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {
    static final ThreadLocal<j> j = new ThreadLocal<>();
    static Comparator<c> k = new a();
    long g;
    long h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<RecyclerView> f2010f = new ArrayList<>();
    private ArrayList<c> i = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    static class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f2018d;
            if ((recyclerView == null) != (cVar2.f2018d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = cVar.f2015a;
            if (z != cVar2.f2015a) {
                return z ? -1 : 1;
            }
            int i = cVar2.f2016b - cVar.f2016b;
            if (i != 0) {
                return i;
            }
            int i2 = cVar.f2017c - cVar2.f2017c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f2013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2014d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f2014d * 2;
            int[] iArr = this.f2013c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f2013c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.f2013c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f2013c;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.f2014d++;
        }

        void b() {
            int[] iArr = this.f2013c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2014d = 0;
        }

        void c(RecyclerView recyclerView, boolean z) {
            this.f2014d = 0;
            int[] iArr = this.f2013c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.r;
            if (recyclerView.q == null || oVar == null || !oVar.u0()) {
                return;
            }
            if (z) {
                if (!recyclerView.i.p()) {
                    oVar.p(recyclerView.q.getItemCount(), this);
                }
            } else if (!recyclerView.l0()) {
                oVar.o(this.f2011a, this.f2012b, recyclerView.m0, this);
            }
            int i = this.f2014d;
            if (i > oVar.m) {
                oVar.m = i;
                oVar.n = z;
                recyclerView.g.K();
            }
        }

        boolean d(int i) {
            if (this.f2013c != null) {
                int i2 = this.f2014d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f2013c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i, int i2) {
            this.f2011a = i;
            this.f2012b = i2;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f2018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2019e;

        c() {
        }

        public void a() {
            this.f2015a = false;
            this.f2016b = 0;
            this.f2017c = 0;
            this.f2018d = null;
            this.f2019e = 0;
        }
    }

    j() {
    }

    private void b() {
        c cVar;
        int size = this.f2010f.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f2010f.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.l0.c(recyclerView, false);
                i += recyclerView.l0.f2014d;
            }
        }
        this.i.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f2010f.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.l0;
                int iAbs = Math.abs(bVar.f2011a) + Math.abs(bVar.f2012b);
                for (int i5 = 0; i5 < bVar.f2014d * 2; i5 += 2) {
                    if (i3 >= this.i.size()) {
                        cVar = new c();
                        this.i.add(cVar);
                    } else {
                        cVar = this.i.get(i3);
                    }
                    int[] iArr = bVar.f2013c;
                    int i6 = iArr[i5 + 1];
                    cVar.f2015a = i6 <= iAbs;
                    cVar.f2016b = iAbs;
                    cVar.f2017c = i6;
                    cVar.f2018d = recyclerView2;
                    cVar.f2019e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.i, k);
    }

    private void c(c cVar, long j2) {
        RecyclerView.c0 c0VarI = i(cVar.f2018d, cVar.f2019e, cVar.f2015a ? Long.MAX_VALUE : j2);
        if (c0VarI == null || c0VarI.mNestedRecyclerView == null || !c0VarI.isBound() || c0VarI.isInvalid()) {
            return;
        }
        h(c0VarI.mNestedRecyclerView.get(), j2);
    }

    private void d(long j2) {
        for (int i = 0; i < this.i.size(); i++) {
            c cVar = this.i.get(i);
            if (cVar.f2018d == null) {
                return;
            }
            c(cVar, j2);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i) {
        int iJ = recyclerView.j.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            RecyclerView.c0 c0VarF0 = RecyclerView.f0(recyclerView.j.i(i2));
            if (c0VarF0.mPosition == i && !c0VarF0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j2) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.I && recyclerView.j.j() != 0) {
            recyclerView.T0();
        }
        b bVar = recyclerView.l0;
        bVar.c(recyclerView, true);
        if (bVar.f2014d != 0) {
            try {
                androidx.core.os.i.a("RV Nested Prefetch");
                recyclerView.m0.f(recyclerView.q);
                for (int i = 0; i < bVar.f2014d * 2; i += 2) {
                    i(recyclerView, bVar.f2013c[i], j2);
                }
                androidx.core.os.i.b();
            } catch (Throwable th) {
                androidx.core.os.i.b();
                throw th;
            }
        }
    }

    private RecyclerView.c0 i(RecyclerView recyclerView, int i, long j2) {
        if (e(recyclerView, i)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.g;
        try {
            recyclerView.F0();
            RecyclerView.c0 c0VarI = vVar.I(i, false, j2);
            if (c0VarI != null) {
                if (!c0VarI.isBound() || c0VarI.isInvalid()) {
                    vVar.a(c0VarI, false);
                } else {
                    vVar.B(c0VarI.itemView);
                }
            }
            return c0VarI;
        } finally {
            recyclerView.H0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f2010f.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.g == 0) {
            this.g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.l0.e(i, i2);
    }

    void g(long j2) {
        b();
        d(j2);
    }

    public void j(RecyclerView recyclerView) {
        this.f2010f.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.i.a("RV Prefetch");
            if (!this.f2010f.isEmpty()) {
                int size = this.f2010f.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f2010f.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.h);
                }
            }
        } finally {
            this.g = 0L;
            androidx.core.os.i.b();
        }
    }
}
