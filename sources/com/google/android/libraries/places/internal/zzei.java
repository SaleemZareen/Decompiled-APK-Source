package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.b;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzei extends zzer {
    private final b zza;
    private final String zzb;

    zzei(b bVar, String str) {
        this.zza = bVar;
        Objects.requireNonNull(str, "Null query");
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzer) {
            zzer zzerVar = (zzer) obj;
            if (this.zza.equals(zzerVar.zza()) && this.zzb.equals(zzerVar.zzb())) {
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
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 36 + String.valueOf(str).length());
        sb.append("AutocompleteRequest{source=");
        sb.append(strValueOf);
        sb.append(", query=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzet
    public final b zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzer
    public final String zzb() {
        return this.zzb;
    }
}
