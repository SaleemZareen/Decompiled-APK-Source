package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class h4 implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Iterator f5277f;
    final /* synthetic */ i4 g;

    h4(i4 i4Var) {
        this.g = i4Var;
        this.f5277f = i4Var.f5279f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5277f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f5277f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
