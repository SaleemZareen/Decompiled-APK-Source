package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class o1 extends q0<Double> implements l2<Double>, v3, RandomAccess {
    private double[] g;
    private int h;

    static {
        new o1(new double[0], 0).zzb();
    }

    o1() {
        this(new double[10], 0);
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

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i < 0 || i > (i2 = this.h)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        double[] dArr = this.g;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.g, i, dArr2, i + 1, this.h - i);
            this.g = dArr2;
        }
        this.g[i] = dDoubleValue;
        this.h++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        b();
        g2.d(collection);
        if (!(collection instanceof o1)) {
            return super.addAll(collection);
        }
        o1 o1Var = (o1) collection;
        int i = o1Var.h;
        if (i == 0) {
            return false;
        }
        int i2 = this.h;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.g;
        if (i3 > dArr.length) {
            this.g = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(o1Var.g, 0, this.g, this.h, o1Var.h);
        this.h = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(double d2) {
        b();
        int i = this.h;
        double[] dArr = this.g;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.g = dArr2;
        }
        double[] dArr3 = this.g;
        int i2 = this.h;
        this.h = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return super.equals(obj);
        }
        o1 o1Var = (o1) obj;
        if (this.h != o1Var.h) {
            return false;
        }
        double[] dArr = o1Var.g;
        for (int i = 0; i < this.h; i++) {
            if (Double.doubleToLongBits(this.g[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Double.valueOf(this.g[i]);
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i = 0; i < this.h; i++) {
            iB = (iB * 31) + g2.b(Double.doubleToLongBits(this.g[i]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.g[i] == dDoubleValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        d(i);
        double[] dArr = this.g;
        double d2 = dArr[i];
        int i2 = this.h;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.g;
        System.arraycopy(dArr, i2, dArr, i, this.h - i2);
        this.h -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        d(i);
        double[] dArr = this.g;
        double d2 = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }

    @Override // com.google.android.gms.internal.vision.l2
    public final /* synthetic */ l2<Double> zza(int i) {
        if (i >= this.h) {
            return new o1(Arrays.copyOf(this.g, i), this.h);
        }
        throw new IllegalArgumentException();
    }

    private o1(double[] dArr, int i) {
        this.g = dArr;
        this.h = i;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        c(((Double) obj).doubleValue());
        return true;
    }
}
