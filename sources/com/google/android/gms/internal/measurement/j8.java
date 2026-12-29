package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class j8 implements ListIterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ListIterator<String> f6356f;
    final /* synthetic */ int g;
    final /* synthetic */ m8 h;

    j8(m8 m8Var, int i) {
        this.h = m8Var;
        this.g = i;
        this.f6356f = m8Var.f6391f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6356f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6356f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.f6356f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6356f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ String previous() {
        return this.f6356f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6356f.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
