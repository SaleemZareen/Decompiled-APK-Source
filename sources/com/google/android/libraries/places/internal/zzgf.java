package com.google.android.libraries.places.internal;

import java.lang.Comparable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgf<C extends Comparable> extends zzgd<C> {
    zzgf(C c2) {
        super((Comparable) zzft.zza(c2));
    }

    @Override // com.google.android.libraries.places.internal.zzgd
    public final int hashCode() {
        return this.zza.hashCode() ^ (-1);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 2);
        sb.append("/");
        sb.append(strValueOf);
        sb.append("\\");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzgd
    final boolean zza(C c2) {
        return zzgr.zzc(this.zza, c2) < 0;
    }

    @Override // com.google.android.libraries.places.internal.zzgd
    final void zzb(StringBuilder sb) {
        sb.append(this.zza);
        sb.append(']');
    }

    @Override // com.google.android.libraries.places.internal.zzgd
    final void zza(StringBuilder sb) {
        sb.append('(');
        sb.append(this.zza);
    }
}
