package com.google.common.collect;

import com.google.errorprone.annotations.concurrent.LazyInit;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
final class w<E> extends k<E> {
    final transient E g;

    @LazyInit
    private transient int h;

    w(E e2) {
        com.google.common.base.k.i(e2);
        this.g = e2;
    }

    @Override // com.google.common.collect.i
    int c(Object[] objArr, int i) {
        objArr[i] = this.g;
        return i + 1;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.g.equals(obj);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: d */
    public x<E> iterator() {
        return l.e(this.g);
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.h;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.g.hashCode();
        this.h = iHashCode;
        return iHashCode;
    }

    @Override // com.google.common.collect.k
    j<E> l() {
        return j.q(this.g);
    }

    @Override // com.google.common.collect.k
    boolean n() {
        return this.h != 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.g.toString() + ']';
    }

    w(E e2, int i) {
        this.g = e2;
        this.h = i;
    }
}
