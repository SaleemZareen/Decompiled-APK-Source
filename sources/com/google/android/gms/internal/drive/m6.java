package com.google.android.gms.internal.drive;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class m6 implements ListIterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ListIterator<String> f5627f;
    private final /* synthetic */ int g;
    private final /* synthetic */ l6 h;

    m6(l6 l6Var, int i) {
        this.h = l6Var;
        this.g = i;
        this.f5627f = l6Var.f5623f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5627f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5627f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f5627f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5627f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f5627f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5627f.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
