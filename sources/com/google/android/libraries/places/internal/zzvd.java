package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzvd implements Iterator<String> {
    private Iterator<String> zza;
    private final /* synthetic */ zzvb zzb;

    zzvd(zzvb zzvbVar) {
        this.zzb = zzvbVar;
        this.zza = zzvbVar.zza.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
