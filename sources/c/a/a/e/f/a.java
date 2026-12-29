package c.a.a.e.f;

import androidx.recyclerview.widget.RecyclerView;
import c.a.a.e.h.c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements Object<T> {
    static final int n = Integer.getInteger("jctools.spsc.max.lookahead.step", RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT).intValue();
    private static final Object o = new Object();
    int g;
    long h;
    final int i;
    AtomicReferenceArray<Object> j;
    final int k;
    AtomicReferenceArray<Object> l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicLong f2885f = new AtomicLong();
    final AtomicLong m = new AtomicLong();

    public a(int i) {
        int iA = c.a(Math.max(8, i));
        int i2 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.j = atomicReferenceArray;
        this.i = i2;
        a(iA);
        this.l = atomicReferenceArray;
        this.k = i2;
        this.h = i2 - 1;
        r(0L);
    }

    private void a(int i) {
        this.g = Math.min(i / 4, n);
    }

    private static int b(int i) {
        return i;
    }

    private static int c(long j, int i) {
        int i2 = ((int) j) & i;
        b(i2);
        return i2;
    }

    private long d() {
        return this.m.get();
    }

    private long e() {
        return this.f2885f.get();
    }

    private long f() {
        return this.m.get();
    }

    private static Object g(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    private AtomicReferenceArray<Object> j(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, i);
        p(atomicReferenceArray, i, null);
        return atomicReferenceArray2;
    }

    private long l() {
        return this.f2885f.get();
    }

    private T m(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.l = atomicReferenceArray;
        int iC = c(j, i);
        T t = (T) g(atomicReferenceArray, iC);
        if (t != null) {
            p(atomicReferenceArray, iC, null);
            o(j + 1);
        }
        return t;
    }

    private void n(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.j = atomicReferenceArray2;
        this.h = (j2 + j) - 1;
        p(atomicReferenceArray2, i, t);
        q(atomicReferenceArray, atomicReferenceArray2);
        p(atomicReferenceArray, i, o);
        r(j + 1);
    }

    private void o(long j) {
        this.m.lazySet(j);
    }

    private static void p(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    private void q(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        int length = atomicReferenceArray.length() - 1;
        b(length);
        p(atomicReferenceArray, length, atomicReferenceArray2);
    }

    private void r(long j) {
        this.f2885f.lazySet(j);
    }

    private boolean s(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        p(atomicReferenceArray, i, t);
        r(j + 1);
        return true;
    }

    public void clear() {
        while (true) {
            if (i() == null && isEmpty()) {
                return;
            }
        }
    }

    public boolean h(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.j;
        long jE = e();
        int i = this.i;
        int iC = c(jE, i);
        if (jE < this.h) {
            return s(atomicReferenceArray, t, jE, iC);
        }
        long j = ((long) this.g) + jE;
        if (g(atomicReferenceArray, c(j, i)) == null) {
            this.h = j - 1;
            return s(atomicReferenceArray, t, jE, iC);
        }
        if (g(atomicReferenceArray, c(1 + jE, i)) == null) {
            return s(atomicReferenceArray, t, jE, iC);
        }
        n(atomicReferenceArray, jE, iC, t, i);
        return true;
    }

    public T i() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.l;
        long jD = d();
        int i = this.k;
        int iC = c(jD, i);
        T t = (T) g(atomicReferenceArray, iC);
        boolean z = t == o;
        if (t == null || z) {
            if (z) {
                return m(j(atomicReferenceArray, i + 1), jD, i);
            }
            return null;
        }
        p(atomicReferenceArray, iC, null);
        o(jD + 1);
        return t;
    }

    public boolean isEmpty() {
        return l() == f();
    }
}
