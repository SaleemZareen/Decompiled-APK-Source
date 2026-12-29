package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class w0 implements ListIterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ListIterator<String> f6127f;
    final /* synthetic */ int g;
    final /* synthetic */ y0 h;

    w0(y0 y0Var, int i) {
        this.h = y0Var;
        this.g = i;
        this.f6127f = y0Var.f6165f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6127f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6127f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.f6127f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6127f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ String previous() {
        return this.f6127f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6127f.previousIndex();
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
