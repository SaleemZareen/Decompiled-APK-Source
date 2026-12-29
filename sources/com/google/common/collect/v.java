package com.google.common.collect;

/* JADX INFO: compiled from: SingletonImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
final class v<E> extends j<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient E f7881f;

    v(E e2) {
        com.google.common.base.k.i(e2);
        this.f7881f = e2;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: d */
    public x<E> iterator() {
        return l.e(this.f7881f);
    }

    @Override // java.util.List
    public E get(int i) {
        com.google.common.base.k.g(i, 1);
        return this.f7881f;
    }

    @Override // com.google.common.collect.j, java.util.List
    /* JADX INFO: renamed from: r */
    public j<E> subList(int i, int i2) {
        com.google.common.base.k.n(i, i2, 1);
        return i == i2 ? j.o() : this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f7881f.toString() + ']';
    }
}
