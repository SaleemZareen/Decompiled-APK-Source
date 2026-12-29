package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqt extends zzsf<zzqt, zza> implements zztq {
    private static final zzqt zzf;
    private static volatile zzty<zzqt> zzg;
    private int zzc;
    private int zzd;
    private int zze;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf.zza<zzqt, zza> implements zztq {
        private zza() {
            super(zzqt.zzf);
        }

        /* synthetic */ zza(zzqu zzquVar) {
            this();
        }
    }

    static {
        zzqt zzqtVar = new zzqt();
        zzf = zzqtVar;
        zzsf.zza((Class<zzqt>) zzqt.class, zzqtVar);
    }

    private zzqt() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzqt>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.libraries.places.internal.zzsf
    protected final Object zza(int i, Object obj, Object obj2) {
        ?? r2;
        zzqu zzquVar = null;
        switch (zzqu.zza[i - 1]) {
            case 1:
                return new zzqt();
            case 2:
                return new zza(zzquVar);
            case 3:
                return zzsf.zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                zzty<zzqt> zztyVar = zzg;
                Object obj3 = zztyVar;
                if (zztyVar == null) {
                    synchronized (zzqt.class) {
                        zzty<zzqt> zztyVar2 = zzg;
                        r2 = zztyVar2;
                        if (zztyVar2 == null) {
                            ?? zzcVar = new zzsf.zzc(zzf);
                            zzg = zzcVar;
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
