package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class x0 implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Iterator<String> f6152f;
    final /* synthetic */ y0 g;

    x0(y0 y0Var) {
        this.g = y0Var;
        this.f6152f = y0Var.f6165f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6152f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.f6152f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
