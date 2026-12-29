package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpz extends zzsf<zzpz, zza> implements zztq {
    private static final zzpz zzd;
    private static volatile zzty<zzpz> zze;
    private zzsp<zzqg> zzc = zzsf.zzk();

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf.zza<zzpz, zza> implements zztq {
        private zza() {
            super(zzpz.zzd);
        }

        /* synthetic */ zza(zzqa zzqaVar) {
            this();
        }
    }

    static {
        zzpz zzpzVar = new zzpz();
        zzd = zzpzVar;
        zzsf.zza((Class<zzpz>) zzpz.class, zzpzVar);
    }

    private zzpz() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzpz>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.libraries.places.internal.zzsf
    protected final Object zza(int i, Object obj, Object obj2) {
        ?? r2;
        zzqa zzqaVar = null;
        switch (zzqa.zza[i - 1]) {
            case 1:
                return new zzpz();
            case 2:
                return new zza(zzqaVar);
            case 3:
                return zzsf.zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzqg.class});
            case 4:
                return zzd;
            case 5:
                zzty<zzpz> zztyVar = zze;
                Object obj3 = zztyVar;
                if (zztyVar == null) {
                    synchronized (zzpz.class) {
                        zzty<zzpz> zztyVar2 = zze;
                        r2 = zztyVar2;
                        if (zztyVar2 == null) {
                            ?? zzcVar = new zzsf.zzc(zzd);
                            zze = zzcVar;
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
