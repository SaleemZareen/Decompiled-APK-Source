package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzdx extends zzef {
    private final zzeh zza;
    private final String zzb;
    private final zzgi<AutocompletePrediction> zzc;
    private final Place zzd;
    private final AutocompletePrediction zze;
    private final Status zzf;

    private zzdx(zzeh zzehVar, String str, zzgi<AutocompletePrediction> zzgiVar, Place place, AutocompletePrediction autocompletePrediction, Status status) {
        this.zza = zzehVar;
        this.zzb = str;
        this.zzc = zzgiVar;
        this.zzd = place;
        this.zze = autocompletePrediction;
        this.zzf = status;
    }

    public final boolean equals(Object obj) {
        String str;
        zzgi<AutocompletePrediction> zzgiVar;
        Place place;
        AutocompletePrediction autocompletePrediction;
        Status status;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzef) {
            zzef zzefVar = (zzef) obj;
            if (this.zza.equals(zzefVar.zza()) && ((str = this.zzb) != null ? str.equals(zzefVar.zzb()) : zzefVar.zzb() == null) && ((zzgiVar = this.zzc) != null ? zzgiVar.equals(zzefVar.zzc()) : zzefVar.zzc() == null) && ((place = this.zzd) != null ? place.equals(zzefVar.zzd()) : zzefVar.zzd() == null) && ((autocompletePrediction = this.zze) != null ? autocompletePrediction.equals(zzefVar.zze()) : zzefVar.zze() == null) && ((status = this.zzf) != null ? status.equals(zzefVar.zzf()) : zzefVar.zzf() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        String str = this.zzb;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        zzgi<AutocompletePrediction> zzgiVar = this.zzc;
        int iHashCode3 = (iHashCode2 ^ (zzgiVar == null ? 0 : zzgiVar.hashCode())) * 1000003;
        Place place = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (place == null ? 0 : place.hashCode())) * 1000003;
        AutocompletePrediction autocompletePrediction = this.zze;
        int iHashCode5 = (iHashCode4 ^ (autocompletePrediction == null ? 0 : autocompletePrediction.hashCode())) * 1000003;
        Status status = this.zzf;
        return iHashCode5 ^ (status != null ? status.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String str = this.zzb;
        String strValueOf2 = String.valueOf(this.zzc);
        String strValueOf3 = String.valueOf(this.zzd);
        String strValueOf4 = String.valueOf(this.zze);
        String strValueOf5 = String.valueOf(this.zzf);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 76 + String.valueOf(str).length() + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length());
        sb.append("AutocompleteState{type=");
        sb.append(strValueOf);
        sb.append(", query=");
        sb.append(str);
        sb.append(", predictions=");
        sb.append(strValueOf2);
        sb.append(", place=");
        sb.append(strValueOf3);
        sb.append(", prediction=");
        sb.append(strValueOf4);
        sb.append(", status=");
        sb.append(strValueOf5);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final zzeh zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final zzgi<AutocompletePrediction> zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final Place zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final AutocompletePrediction zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzef
    public final Status zzf() {
        return this.zzf;
    }
}
