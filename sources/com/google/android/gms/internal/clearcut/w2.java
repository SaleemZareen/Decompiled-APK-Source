package com.google.android.gms.internal.clearcut;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class w2<E> extends t<E> {
    private static final w2<Object> h;
    private final List<E> g;

    static {
        w2<Object> w2Var = new w2<>();
        h = w2Var;
        w2Var.k();
    }

    w2() {
        this(new ArrayList(10));
    }

    private w2(List<E> list) {
        this.g = list;
    }

    public static <E> w2<E> c() {
        return (w2<E>) h;
    }

    @Override // com.google.android.gms.internal.clearcut.j1
    public final /* synthetic */ j1 P(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.g);
        return new w2(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e2) {
        b();
        this.g.add(i, e2);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        return this.g.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i) {
        b();
        E eRemove = this.g.remove(i);
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e2) {
        b();
        E e3 = this.g.set(i, e2);
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.g.size();
    }
}
