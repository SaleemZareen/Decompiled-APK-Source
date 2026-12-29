package com.google.android.libraries.places.internal;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgu<K, V> extends zzgi<Map.Entry<K, V>> {
    private final /* synthetic */ zzgv zza;

    zzgu(zzgv zzgvVar) {
        this.zza = zzgvVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zzft.zza(i, this.zza.zzd);
        int i2 = i * 2;
        return new AbstractMap.SimpleImmutableEntry(this.zza.zzb[i2], this.zza.zzb[i2 + 1]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public final boolean zzg() {
        return true;
    }
}
