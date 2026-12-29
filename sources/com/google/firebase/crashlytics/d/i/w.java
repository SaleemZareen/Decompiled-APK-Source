package com.google.firebase.crashlytics.d.i;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
public final class w<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<E> f8486f;

    private w(List<E> list) {
        this.f8486f = Collections.unmodifiableList(list);
    }

    public static <E> w<E> b(List<E> list) {
        return new w<>(list);
    }

    public static <E> w<E> c(E... eArr) {
        return new w<>(Arrays.asList(eArr));
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e2) {
        return this.f8486f.add(e2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f8486f.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f8486f.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f8486f.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f8486f.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f8486f.equals(obj);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.f8486f.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f8486f.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f8486f.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f8486f.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f8486f.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f8486f.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f8486f.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f8486f.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f8486f.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f8486f.retainAll(collection);
    }

    @Override // java.util.List
    public E set(int i, E e2) {
        return this.f8486f.set(i, e2);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f8486f.size();
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return this.f8486f.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f8486f.toArray();
    }

    @Override // java.util.List
    public void add(int i, E e2) {
        this.f8486f.add(i, e2);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        return this.f8486f.addAll(i, collection);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return this.f8486f.listIterator(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        return this.f8486f.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f8486f.toArray(tArr);
    }
}
