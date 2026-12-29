package com.google.android.gms.internal.clearcut;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class w3 implements ListIterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ListIterator<String> f5521f;
    private final /* synthetic */ int g;
    private final /* synthetic */ v3 h;

    w3(v3 v3Var, int i) {
        this.h = v3Var;
        this.g = i;
        this.f5521f = v3Var.f5515f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5521f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5521f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f5521f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5521f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f5521f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5521f.previousIndex();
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
