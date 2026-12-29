package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes.dex */
public class o1 extends AbstractList<String> implements f0, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f9828f;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ListIterator<String> f9829f;
        final /* synthetic */ int g;

        a(int i) {
            this.g = i;
            this.f9829f = o1.this.f9828f.listIterator(i);
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(String str) {
            e(str);
            throw null;
        }

        public void e(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f9829f.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f9829f.previous();
        }

        public void h(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f9829f.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f9829f.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f9829f.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f9829f.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(String str) {
            h(str);
            throw null;
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Iterator<String> f9830f;

        b() {
            this.f9830f = o1.this.f9828f.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f9830f.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9830f.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public o1(f0 f0Var) {
        this.f9828f = f0Var;
    }

    @Override // com.google.protobuf.f0
    public f0 L0() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int i) {
        return (String) this.f9828f.get(i);
    }

    @Override // com.google.protobuf.f0
    public void h0(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i) {
        return new a(i);
    }

    @Override // com.google.protobuf.f0
    public List<?> s1() {
        return this.f9828f.s1();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9828f.size();
    }

    @Override // com.google.protobuf.f0
    public Object v(int i) {
        return this.f9828f.v(i);
    }
}
