package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class w1 extends t<Long> implements j1<Long>, RandomAccess {
    private long[] g;
    private int h;

    static {
        new w1().k();
    }

    w1() {
        this(new long[10], 0);
    }

    private w1(long[] jArr, int i) {
        this.g = jArr;
        this.h = i;
    }

    private final void d(int i) {
        if (i < 0 || i >= this.h) {
            throw new IndexOutOfBoundsException(e(i));
        }
    }

    private final String e(int i) {
        int i2 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void f(int i, long j) {
        int i2;
        b();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        long[] jArr = this.g;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.g, i, jArr2, i + 1, this.h - i);
            this.g = jArr2;
        }
        this.g[i] = j;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.clearcut.j1
    public final /* synthetic */ j1<Long> P(int i) {
        if (i >= this.h) {
            return new w1(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        f(i, ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        b();
        g1.a(collection);
        if (!(collection instanceof w1)) {
            return super.addAll(collection);
        }
        w1 w1Var = (w1) collection;
        int i = w1Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.g;
        if (i3 > jArr.length) {
            this.g = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(w1Var.g, 0, this.g, this.h, w1Var.h);
        this.h = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long c(int i) {
        d(i);
        return this.g[i];
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return super.equals(obj);
        }
        w1 w1Var = (w1) obj;
        if (this.h != w1Var.h) {
            return false;
        }
        long[] jArr = w1Var.g;
        for (int i = 0; i < this.h; i++) {
            if (this.g[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(c(i));
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iJ = 1;
        for (int i = 0; i < this.h; i++) {
            iJ = (iJ * 31) + g1.j(this.g[i]);
        }
        return iJ;
    }

    public final void j(long j) {
        f(this.h, j);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        d(i);
        long[] jArr = this.g;
        long j = jArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, i2 - i);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.clearcut.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        for (int i = 0; i < this.h; i++) {
            if (obj.equals(Long.valueOf(this.g[i]))) {
                long[] jArr = this.g;
                System.arraycopy(jArr, i + 1, jArr, i, this.h - i);
                this.h--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.g;
        System.arraycopy(jArr, i2, jArr, i, this.h - i2);
        this.h -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        d(i);
        long[] jArr = this.g;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }
}
