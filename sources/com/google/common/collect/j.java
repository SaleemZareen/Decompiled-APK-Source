package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<E> extends i<E> implements List<E>, RandomAccess {

    /* JADX INFO: compiled from: ImmutableList.java */
    class a extends com.google.common.collect.a<E> {
        a(int i, int i2) {
            super(i, i2);
        }

        @Override // com.google.common.collect.a
        protected E e(int i) {
            return j.this.get(i);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object[] f7842f;

        b(Object[] objArr) {
            this.f7842f = objArr;
        }

        Object readResolve() {
            return j.j(this.f7842f);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    class c extends j<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final transient int f7843f;
        final transient int g;

        c(int i, int i2) {
            this.f7843f = i;
            this.g = i2;
        }

        @Override // java.util.List
        public E get(int i) {
            com.google.common.base.k.g(i, this.g);
            return j.this.get(i + this.f7843f);
        }

        @Override // com.google.common.collect.j, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.j, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.j, java.util.List
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public j<E> subList(int i, int i2) {
            com.google.common.base.k.n(i, i2, this.g);
            j jVar = j.this;
            int i3 = this.f7843f;
            return jVar.subList(i + i3, i2 + i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.g;
        }

        @Override // com.google.common.collect.j, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    j() {
    }

    static <E> j<E> e(Object[] objArr) {
        return f(objArr, objArr.length);
    }

    static <E> j<E> f(Object[] objArr, int i) {
        if (i == 0) {
            return o();
        }
        if (i == 1) {
            return new v(objArr[0]);
        }
        if (i < objArr.length) {
            objArr = p.a(objArr, i);
        }
        return new s(objArr);
    }

    public static <E> j<E> j(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return o();
        }
        if (length == 1) {
            return new v(eArr[0]);
        }
        Object[] objArr = (Object[]) eArr.clone();
        p.c(objArr);
        return new s(objArr);
    }

    public static <E> j<E> o() {
        return (j<E>) s.g;
    }

    public static <E> j<E> q(E e2) {
        return new v(e2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i
    public final j<E> b() {
        return this;
    }

    @Override // com.google.common.collect.i
    int c(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public x<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return m.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (((iHashCode * 31) + get(i).hashCode()) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.b(this, obj);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public y<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.d(this, obj);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public y<E> listIterator(int i) {
        return new a(size(), i);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: r */
    public j<E> subList(int i, int i2) {
        com.google.common.base.k.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 != 0) {
            return i3 != 1 ? t(i, i2) : q(get(i));
        }
        return o();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E set(int i, E e2) {
        throw new UnsupportedOperationException();
    }

    j<E> t(int i, int i2) {
        return new c(i, i2 - i);
    }

    @Override // com.google.common.collect.i
    Object writeReplace() {
        return new b(toArray());
    }
}
