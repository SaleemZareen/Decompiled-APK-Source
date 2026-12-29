package com.bumptech.glide.r;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, Y> f3638a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3640c;

    public g(long j) {
        this.f3639b = j;
    }

    private void f() {
        m(this.f3639b);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t) {
        return this.f3638a.get(t);
    }

    public synchronized long h() {
        return this.f3639b;
    }

    protected int i(Y y) {
        return 1;
    }

    protected void j(T t, Y y) {
    }

    public synchronized Y k(T t, Y y) {
        long jI = i(y);
        if (jI >= this.f3639b) {
            j(t, y);
            return null;
        }
        if (y != null) {
            this.f3640c += jI;
        }
        Y yPut = this.f3638a.put(t, y);
        if (yPut != null) {
            this.f3640c -= (long) i(yPut);
            if (!yPut.equals(y)) {
                j(t, yPut);
            }
        }
        f();
        return yPut;
    }

    public synchronized Y l(T t) {
        Y yRemove;
        yRemove = this.f3638a.remove(t);
        if (yRemove != null) {
            this.f3640c -= (long) i(yRemove);
        }
        return yRemove;
    }

    protected synchronized void m(long j) {
        while (this.f3640c > j) {
            Iterator<Map.Entry<T, Y>> it = this.f3638a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f3640c -= (long) i(value);
            T key = next.getKey();
            it.remove();
            j(key, value);
        }
    }
}
