package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.b;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzel extends zzeq {
    private final b zza;
    private final String zzb;

    zzel(b bVar, String str) {
        this.zza = bVar;
        Objects.requireNonNull(str, "Null placeId");
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeq) {
            zzeq zzeqVar = (zzeq) obj;
            if (this.zza.equals(zzeqVar.zza()) && this.zzb.equals(zzeqVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 31 + String.valueOf(str).length());
        sb.append("PlaceRequest{source=");
        sb.append(strValueOf);
        sb.append(", placeId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzet
    public final b zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final String zzb() {
        return this.zzb;
    }
}
