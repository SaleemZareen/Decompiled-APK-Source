package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableAsList.java */
/* JADX INFO: loaded from: classes.dex */
class r<E> extends h<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i<E> f7879f;
    private final j<? extends E> g;

    r(i<E> iVar, j<? extends E> jVar) {
        this.f7879f = iVar;
        this.g = jVar;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.i
    int c(Object[] objArr, int i) {
        return this.g.c(objArr, i);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.g.get(i);
    }

    @Override // com.google.common.collect.j, java.util.List
    /* JADX INFO: renamed from: n */
    public y<E> listIterator(int i) {
        return this.g.listIterator(i);
    }

    @Override // com.google.common.collect.h
    i<E> w() {
        return this.f7879f;
    }

    r(i<E> iVar, Object[] objArr) {
        this(iVar, j.e(objArr));
    }
}
