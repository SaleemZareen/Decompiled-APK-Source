package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final y<Object> f7847a = new c();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    static class a<T> extends com.google.common.collect.a<T> {
        final /* synthetic */ Object[] h;
        final /* synthetic */ int i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i, int i2, Object[] objArr, int i3) {
            super(i, i2);
            this.h = objArr;
            this.i = i3;
        }

        @Override // com.google.common.collect.a
        protected T e(int i) {
            return (T) this.h[this.i + i];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterators.java */
    static class b<T> extends x<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7848f;
        final /* synthetic */ Object g;

        b(Object obj) {
            this.g = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f7848f;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f7848f) {
                throw new NoSuchElementException();
            }
            this.f7848f = true;
            return (T) this.g;
        }
    }

    /* JADX INFO: compiled from: Iterators.java */
    static class c extends y<Object> {
        c() {
        }

        @Override // java.util.Iterator, java.util.ListIterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return false;
        }

        @Override // java.util.Iterator, java.util.ListIterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return 0;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return -1;
        }
    }

    @CanIgnoreReturnValue
    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        com.google.common.base.k.i(collection);
        com.google.common.base.k.i(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static boolean b(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.h.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static <T> y<T> c() {
        return (y<T>) f7847a;
    }

    static <T> y<T> d(T[] tArr, int i, int i2, int i3) {
        com.google.common.base.k.d(i2 >= 0);
        com.google.common.base.k.n(i, i + i2, tArr.length);
        com.google.common.base.k.l(i3, i2);
        return i2 == 0 ? c() : new a(i2, i3, tArr, i);
    }

    public static <T> x<T> e(T t) {
        return new b(t);
    }
}
