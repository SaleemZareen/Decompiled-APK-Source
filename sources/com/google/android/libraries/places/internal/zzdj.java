package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzdj {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static abstract class zza {
        abstract zza zza(int i);

        public abstract zza zza(zzb zzbVar);

        abstract zza zza(String str);

        abstract zzdj zza();

        public final zzdj zzb() {
            zzdj zzdjVarZza = zza();
            zzft.zzb(!zzdjVarZza.zza().isEmpty(), "Package name must not be empty.");
            return zzdjVarZza;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public enum zzb {
        PROGRAMMATIC_API,
        AUTOCOMPLETE_WIDGET
    }

    public static zza zza(Context context) {
        zzdd zzddVar = new zzdd(context);
        return new zzdh().zza(zzddVar.zza()).zza(zzddVar.zzb()).zza(zzb.PROGRAMMATIC_API);
    }

    public abstract String zza();

    public abstract int zzb();

    public abstract zzb zzc();
}
