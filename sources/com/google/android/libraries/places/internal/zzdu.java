package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzdu extends zzed {
    private final AutocompleteActivityMode zza;
    private final zzgi<Place.Field> zzb;
    private final zzec zzc;
    private final String zzd;
    private final String zze;
    private final LocationBias zzf;
    private final LocationRestriction zzg;
    private final zzgi<String> zzh;
    private final TypeFilter zzi;
    private final int zzj;
    private final int zzk;

    zzdu(AutocompleteActivityMode autocompleteActivityMode, zzgi<Place.Field> zzgiVar, zzec zzecVar, String str, String str2, LocationBias locationBias, LocationRestriction locationRestriction, zzgi<String> zzgiVar2, TypeFilter typeFilter, int i, int i2) {
        Objects.requireNonNull(autocompleteActivityMode, "Null mode");
        this.zza = autocompleteActivityMode;
        Objects.requireNonNull(zzgiVar, "Null placeFields");
        this.zzb = zzgiVar;
        Objects.requireNonNull(zzecVar, "Null origin");
        this.zzc = zzecVar;
        this.zzd = str;
        this.zze = str2;
        this.zzf = locationBias;
        this.zzg = locationRestriction;
        Objects.requireNonNull(zzgiVar2, "Null countries");
        this.zzh = zzgiVar2;
        this.zzi = typeFilter;
        this.zzj = i;
        this.zzk = i2;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        LocationBias locationBias;
        LocationRestriction locationRestriction;
        TypeFilter typeFilter;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzed) {
            zzed zzedVar = (zzed) obj;
            if (this.zza.equals(zzedVar.zza()) && this.zzb.equals(zzedVar.zzb()) && this.zzc.equals(zzedVar.zzc()) && ((str = this.zzd) != null ? str.equals(zzedVar.zzd()) : zzedVar.zzd() == null) && ((str2 = this.zze) != null ? str2.equals(zzedVar.zze()) : zzedVar.zze() == null) && ((locationBias = this.zzf) != null ? locationBias.equals(zzedVar.zzf()) : zzedVar.zzf() == null) && ((locationRestriction = this.zzg) != null ? locationRestriction.equals(zzedVar.zzg()) : zzedVar.zzg() == null) && this.zzh.equals(zzedVar.zzh()) && ((typeFilter = this.zzi) != null ? typeFilter.equals(zzedVar.zzi()) : zzedVar.zzi() == null) && this.zzj == zzedVar.zzj() && this.zzk == zzedVar.zzk()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003;
        String str = this.zzd;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zze;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        LocationBias locationBias = this.zzf;
        int iHashCode4 = (iHashCode3 ^ (locationBias == null ? 0 : locationBias.hashCode())) * 1000003;
        LocationRestriction locationRestriction = this.zzg;
        int iHashCode5 = (((iHashCode4 ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        TypeFilter typeFilter = this.zzi;
        return ((((iHashCode5 ^ (typeFilter != null ? typeFilter.hashCode() : 0)) * 1000003) ^ this.zzj) * 1000003) ^ this.zzk;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String str = this.zzd;
        String str2 = this.zze;
        String strValueOf4 = String.valueOf(this.zzf);
        String strValueOf5 = String.valueOf(this.zzg);
        String strValueOf6 = String.valueOf(this.zzh);
        String strValueOf7 = String.valueOf(this.zzi);
        int i = this.zzj;
        int i2 = this.zzk;
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 189 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strValueOf7).length());
        sb.append("AutocompleteOptions{mode=");
        sb.append(strValueOf);
        sb.append(", placeFields=");
        sb.append(strValueOf2);
        sb.append(", origin=");
        sb.append(strValueOf3);
        sb.append(", initialQuery=");
        sb.append(str);
        sb.append(", hint=");
        sb.append(str2);
        sb.append(", locationBias=");
        sb.append(strValueOf4);
        sb.append(", locationRestriction=");
        sb.append(strValueOf5);
        sb.append(", countries=");
        sb.append(strValueOf6);
        sb.append(", typeFilter=");
        sb.append(strValueOf7);
        sb.append(", primaryColor=");
        sb.append(i);
        sb.append(", primaryColorDark=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final AutocompleteActivityMode zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final zzgi<Place.Field> zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final zzec zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final String zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final String zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final LocationBias zzf() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final LocationRestriction zzg() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final zzgi<String> zzh() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final TypeFilter zzi() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final int zzj() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final int zzk() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final zzed.zza zzl() {
        return new zzdw(this);
    }
}
