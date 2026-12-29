package com.google.android.gms.internal.vision;

import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class v4 implements ListIterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ListIterator<String> f6651f;
    private final /* synthetic */ int g;
    private final /* synthetic */ w4 h;

    v4(w4 w4Var, int i) {
        this.h = w4Var;
        this.g = i;
        this.f6651f = w4Var.f6654f.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6651f.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6651f.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f6651f.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6651f.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f6651f.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6651f.previousIndex();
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
