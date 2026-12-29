package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgl<E> extends zzfy<E> {
    private final zzgi<E> zza;

    zzgl(zzgi<E> zzgiVar, int i) {
        super(zzgiVar.size(), i);
        this.zza = zzgiVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfy
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
