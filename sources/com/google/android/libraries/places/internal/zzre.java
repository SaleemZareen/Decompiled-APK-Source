package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzre extends zzrg {
    private int zza = 0;
    private final int zzb;
    private final /* synthetic */ zzrb zzc;

    zzre(zzrb zzrbVar) {
        this.zzc = zzrbVar;
        this.zzb = zzrbVar.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzrk
    public final byte zza() {
        int i = this.zza;
        if (i >= this.zzb) {
            throw new NoSuchElementException();
        }
        this.zza = i + 1;
        return this.zzc.zzb(i);
    }
}
