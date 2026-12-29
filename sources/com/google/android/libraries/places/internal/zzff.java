package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzff extends zzfg {
    private final char zza = '.';

    zzff(char c2) {
    }

    public final String toString() {
        String strZzd = zzfd.zzd(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzd).length() + 18);
        sb.append("CharMatcher.is('");
        sb.append(strZzd);
        sb.append("')");
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzfd
    public final boolean zzb(char c2) {
        return c2 == this.zza;
    }
}
