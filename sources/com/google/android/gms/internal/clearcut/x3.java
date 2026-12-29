package com.google.android.gms.internal.clearcut;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class x3 implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<String> f5531f;
    private final /* synthetic */ v3 g;

    x3(v3 v3Var) {
        this.g = v3Var;
        this.f5531f = v3Var.f5515f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5531f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f5531f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
