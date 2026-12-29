package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqd extends zzsf<zzqd, zza> implements zztq {
    private static final zzqd zzg;
    private static volatile zzty<zzqd> zzh;
    private int zzc;
    private zzqt zzd;
    private zzqt zze;
    private zzqt zzf;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf.zza<zzqd, zza> implements zztq {
        private zza() {
            super(zzqd.zzg);
        }

        /* synthetic */ zza(zzqe zzqeVar) {
            this();
        }
    }

    static {
        zzqd zzqdVar = new zzqd();
        zzg = zzqdVar;
        zzsf.zza((Class<zzqd>) zzqd.class, zzqdVar);
    }

    private zzqd() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzqd>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.libraries.places.internal.zzsf
    protected final Object zza(int i, Object obj, Object obj2) {
        ?? r2;
        zzqe zzqeVar = null;
        switch (zzqe.zza[i - 1]) {
            case 1:
                return new zzqd();
            case 2:
                return new zza(zzqeVar);
            case 3:
                return zzsf.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzty<zzqd> zztyVar = zzh;
                Object obj3 = zztyVar;
                if (zztyVar == null) {
                    synchronized (zzqd.class) {
                        zzty<zzqd> zztyVar2 = zzh;
                        r2 = zztyVar2;
                        if (zztyVar2 == null) {
                            ?? zzcVar = new zzsf.zzc(zzg);
                            zzh = zzcVar;
                            r2 = zzcVar;
                        }
                        break;
                    }
                    obj3 = r2;
                }
                return obj3;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
