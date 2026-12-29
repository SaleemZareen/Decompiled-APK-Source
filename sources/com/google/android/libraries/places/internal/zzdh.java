package com.google.android.libraries.places.internal;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzdh extends zzdj.zza {
    private String zza;
    private Integer zzb;
    private zzdj.zzb zzc;

    zzdh() {
    }

    @Override // com.google.android.libraries.places.internal.zzdj.zza
    final zzdj.zza zza(String str) {
        Objects.requireNonNull(str, "Null packageName");
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdj.zza
    final zzdj.zza zza(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdj.zza
    public final zzdj.zza zza(zzdj.zzb zzbVar) {
        Objects.requireNonNull(zzbVar, "Null requestSource");
        this.zzc = zzbVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdj.zza
    final zzdj zza() {
        String str = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (str == null) {
            strConcat = BuildConfig.FLAVOR.concat(" packageName");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" versionCode");
        }
        if (this.zzc == null) {
            strConcat = String.valueOf(strConcat).concat(" requestSource");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzdf(this.zza, this.zzb.intValue(), this.zzc);
    }
}
