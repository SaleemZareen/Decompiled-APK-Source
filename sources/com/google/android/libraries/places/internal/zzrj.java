package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzrj {
    private final zzrs zza;
    private final byte[] zzb;

    private zzrj(int i) {
        byte[] bArr = new byte[i];
        this.zzb = bArr;
        this.zza = zzrs.zza(bArr);
    }

    public final zzrb zza() {
        this.zza.zzb();
        return new zzrl(this.zzb);
    }

    public final zzrs zzb() {
        return this.zza;
    }

    /* synthetic */ zzrj(int i, zzre zzreVar) {
        this(i);
    }
}
