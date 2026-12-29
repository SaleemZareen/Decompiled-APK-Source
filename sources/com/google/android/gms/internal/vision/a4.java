package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class a4<E> extends q0<E> implements RandomAccess {
    private static final a4<Object> i;
    private E[] g;
    private int h;

    static {
        a4<Object> a4Var = new a4<>(new Object[0], 0);
        i = a4Var;
        a4Var.zzb();
    }

    private a4(E[] eArr, int i2) {
        this.g = eArr;
        this.h = i2;
    }

    private final void c(int i2) {
        if (i2 < 0 || i2 >= this.h) {
            throw new IndexOutOfBoundsException(d(i2));
        }
    }

    private final String d(int i2) {
        int i3 = this.h;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i2);
        sb.append(", Size:");
        sb.append(i3);
        return sb.toString();
    }

    public static <E> a4<E> e() {
        return (a4<E>) i;
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        b();
        int i2 = this.h;
        E[] eArr = this.g;
        if (i2 == eArr.length) {
            this.g = (E[]) Arrays.copyOf(eArr, ((i2 * 3) / 2) + 1);
        }
        E[] eArr2 = this.g;
        int i3 = this.h;
        this.h = i3 + 1;
        eArr2[i3] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        c(i2);
        return this.g[i2];
    }

    @Override // com.google.android.gms.internal.vision.q0, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        b();
        c(i2);
        E[] eArr = this.g;
        E e2 = eArr[i2];
        int i3 = this.h;
        if (i2 < i3 - 1) {
            System.arraycopy(eArr, i2 + 1, eArr, i2, (i3 - i2) - 1);
        }
        this.h--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        b();
        c(i2);
        E[] eArr = this.g;
        E e3 = eArr[i2];
        eArr[i2] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h;
    }

    @Override // com.google.android.gms.internal.vision.l2
    public final /* synthetic */ l2 zza(int i2) {
        if (i2 >= this.h) {
            return new a4(Arrays.copyOf(this.g, i2), this.h);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        int i3;
        b();
        if (i2 >= 0 && i2 <= (i3 = this.h)) {
            E[] eArr = this.g;
            if (i3 < eArr.length) {
                System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
            } else {
                E[] eArr2 = (E[]) new Object[((i3 * 3) / 2) + 1];
                System.arraycopy(eArr, 0, eArr2, 0, i2);
                System.arraycopy(this.g, i2, eArr2, i2 + 1, this.h - i2);
                this.g = eArr2;
            }
            this.g[i2] = e2;
            this.h++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(d(i2));
    }
}
