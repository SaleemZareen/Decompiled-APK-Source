package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
final class t<E> extends k.a<E> {
    static final t<Object> k = new t<>(p.f7878a, 0, null, 0);
    private final transient Object[] g;
    final transient Object[] h;
    private final transient int i;
    private final transient int j;

    t(Object[] objArr, int i, Object[] objArr2, int i2) {
        this.g = objArr;
        this.h = objArr2;
        this.i = i2;
        this.j = i;
    }

    @Override // com.google.common.collect.i
    int c(Object[] objArr, int i) {
        Object[] objArr2 = this.g;
        System.arraycopy(objArr2, 0, objArr, i, objArr2.length);
        return i + this.g.length;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        Object[] objArr = this.h;
        if (obj == null || objArr == null) {
            return false;
        }
        int iB = g.b(obj);
        while (true) {
            int i = iB & this.i;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i + 1;
        }
    }

    @Override // com.google.common.collect.k.a
    E get(int i) {
        return (E) this.g[i];
    }

    @Override // com.google.common.collect.k, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.j;
    }

    @Override // com.google.common.collect.k.a, com.google.common.collect.k
    j<E> l() {
        return this.h == null ? j.o() : new r(this, this.g);
    }

    @Override // com.google.common.collect.k
    boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.g.length;
    }
}
