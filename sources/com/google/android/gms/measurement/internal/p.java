package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class p implements Iterator<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Iterator<String> f7014f;
    final /* synthetic */ zzaq g;

    p(zzaq zzaqVar) {
        this.g = zzaqVar;
        this.f7014f = zzaqVar.f7188f.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return this.f7014f.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7014f.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
