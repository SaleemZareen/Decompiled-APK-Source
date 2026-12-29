package com.google.android.gms.internal.auth;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class g4 implements ListIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ListIterator f5268f;
    final /* synthetic */ int g;
    final /* synthetic */ i4 h;

    g4(i4 i4Var, int i) {
        this.h = i4Var;
        this.g = i;
        this.f5268f = i4Var.f5279f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5268f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5268f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f5268f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5268f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f5268f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5268f.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
