package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class l8 implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Iterator<String> f6380f;
    final /* synthetic */ m8 g;

    l8(m8 m8Var) {
        this.g = m8Var;
        this.f6380f = m8Var.f6391f.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6380f.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.f6380f.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
