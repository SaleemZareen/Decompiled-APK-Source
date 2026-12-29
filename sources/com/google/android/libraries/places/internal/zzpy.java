package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpy extends zzsf<zzpy, zza> implements zztq {
    private static final zzpy zzk;
    private static volatile zzty<zzpy> zzl;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf.zza<zzpy, zza> implements zztq {
        private zza() {
            super(zzpy.zzk);
        }

        /* synthetic */ zza(zzpx zzpxVar) {
            this();
        }
    }

    static {
        zzpy zzpyVar = new zzpy();
        zzk = zzpyVar;
        zzsf.zza((Class<zzpy>) zzpy.class, zzpyVar);
    }

    private zzpy() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzpy>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.libraries.places.internal.zzsf
    protected final Object zza(int i, Object obj, Object obj2) {
        ?? r2;
        zzpx zzpxVar = null;
        switch (zzpx.zza[i - 1]) {
            case 1:
                return new zzpy();
            case 2:
                return new zza(zzpxVar);
            case 3:
                return zzsf.zza(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzty<zzpy> zztyVar = zzl;
                Object obj3 = zztyVar;
                if (zztyVar == null) {
                    synchronized (zzpy.class) {
                        zzty<zzpy> zztyVar2 = zzl;
                        r2 = zztyVar2;
                        if (zztyVar2 == null) {
                            ?? zzcVar = new zzsf.zzc(zzk);
                            zzl = zzcVar;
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
