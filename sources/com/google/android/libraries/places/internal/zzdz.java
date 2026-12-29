package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzdz extends zzee {
    private zzeh zza;
    private String zzb;
    private zzgi<AutocompletePrediction> zzc;
    private Place zzd;
    private AutocompletePrediction zze;
    private Status zzf;

    zzdz() {
    }

    public final zzee zza(zzeh zzehVar) {
        Objects.requireNonNull(zzehVar, "Null type");
        this.zza = zzehVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzee zza(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzee zza(List<AutocompletePrediction> list) {
        this.zzc = list == null ? null : zzgi.zza((Collection) list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzee zza(Place place) {
        this.zzd = place;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzee zza(AutocompletePrediction autocompletePrediction) {
        this.zze = autocompletePrediction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzee zza(Status status) {
        this.zzf = status;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzee
    public final zzef zza() {
        zzeh zzehVar = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (zzehVar == null) {
            strConcat = BuildConfig.FLAVOR.concat(" type");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzdx(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
