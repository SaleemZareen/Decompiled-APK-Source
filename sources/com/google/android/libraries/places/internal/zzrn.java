package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzrn {
    private int zza;
    private int zzb;
    private boolean zzc;

    private zzrn() {
        this.zza = 100;
        this.zzb = Integer.MAX_VALUE;
        this.zzc = false;
    }

    static zzrn zza(byte[] bArr, int i, int i2, boolean z) {
        zzrp zzrpVar = new zzrp(bArr, i2);
        try {
            zzrpVar.zza(i2);
            return zzrpVar;
        } catch (zzso e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract int zza();

    public abstract int zza(int i) throws zzso;
}
