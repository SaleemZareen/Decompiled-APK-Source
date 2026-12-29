package com.google.android.libraries.places.api.model;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzf extends zzba {
    private Integer zza;
    private Integer zzb;

    zzf() {
    }

    @Override // com.google.android.libraries.places.api.model.zzba
    public final zzba zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzba
    public final zzba zzb(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzba
    public final AutocompletePrediction.zza zza() {
        Integer num = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (num == null) {
            strConcat = BuildConfig.FLAVOR.concat(" offset");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" length");
        }
        if (strConcat.isEmpty()) {
            return new zzaf(this.zza.intValue(), this.zzb.intValue());
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }
}
