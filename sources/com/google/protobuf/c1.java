package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes.dex */
final class c1<E> extends c<E> implements RandomAccess {
    private static final c1<Object> i;
    private E[] g;
    private int h;

    static {
        c1<Object> c1Var = new c1<>(new Object[0], 0);
        i = c1Var;
        c1Var.T();
    }

    private c1(E[] eArr, int i2) {
        this.g = eArr;
        this.h = i2;
    }

    private static <E> E[] c(int i2) {
        return (E[]) new Object[i2];
    }

    public static <E> c1<E> d() {
        return (c1<E>) i;
    }

    private void e(int i2) {
        if (i2 < 0 || i2 >= this.h) {
            throw new IndexOutOfBoundsException(f(i2));
        }
    }

    private String f(int i2) {
        return "Index:" + i2 + ", Size:" + this.h;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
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
    public E get(int i2) {
        e(i2);
        return this.g[i2];
    }

    @Override // com.google.protobuf.z.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c1<E> p(int i2) {
        if (i2 >= this.h) {
            return new c1<>(Arrays.copyOf(this.g, i2), this.h);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i2) {
        b();
        e(i2);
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
    public E set(int i2, E e2) {
        b();
        e(i2);
        E[] eArr = this.g;
        E e3 = eArr[i2];
        eArr[i2] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.h;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, E e2) {
        int i3;
        b();
        if (i2 >= 0 && i2 <= (i3 = this.h)) {
            E[] eArr = this.g;
            if (i3 < eArr.length) {
                System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
            } else {
                E[] eArr2 = (E[]) c(((i3 * 3) / 2) + 1);
                System.arraycopy(this.g, 0, eArr2, 0, i2);
                System.arraycopy(this.g, i2, eArr2, i2 + 1, this.h - i2);
                this.g = eArr2;
            }
            this.g[i2] = e2;
            this.h++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(f(i2));
    }
}
