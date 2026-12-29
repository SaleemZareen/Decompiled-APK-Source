package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzsy {
    private static final zzsy zza;
    private static final zzsy zzb;

    static {
        zztb zztbVar = null;
        zza = new zzta();
        zzb = new zztd();
    }

    private zzsy() {
    }

    static zzsy zza() {
        return zza;
    }

    static zzsy zzb() {
        return zzb;
    }

    abstract void zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);
}
