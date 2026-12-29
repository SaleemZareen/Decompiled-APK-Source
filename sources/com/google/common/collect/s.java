package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
class s<E> extends j<E> {
    static final j<Object> g = new s(p.f7878a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient Object[] f7880f;

    s(Object[] objArr) {
        this.f7880f = objArr;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.i
    int c(Object[] objArr, int i) {
        Object[] objArr2 = this.f7880f;
        System.arraycopy(objArr2, 0, objArr, i, objArr2.length);
        return i + this.f7880f.length;
    }

    @Override // java.util.List
    public E get(int i) {
        return (E) this.f7880f[i];
    }

    @Override // com.google.common.collect.j, java.util.List
    /* JADX INFO: renamed from: n */
    public y<E> listIterator(int i) {
        Object[] objArr = this.f7880f;
        return l.d(objArr, 0, objArr.length, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f7880f.length;
    }
}
