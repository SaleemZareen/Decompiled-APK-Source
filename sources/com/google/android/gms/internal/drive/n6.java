package com.google.android.gms.internal.drive;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class n6 implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<String> f5632f;
    private final /* synthetic */ l6 g;

    n6(l6 l6Var) {
        this.g = l6Var;
        this.f5632f = l6Var.f5623f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5632f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f5632f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
