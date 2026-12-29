package com.google.android.libraries.places.internal;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzif {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, C0188zza> implements zztq {
        private static final zza zzg;
        private static volatile zzty<zza> zzh;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private String zze = BuildConfig.FLAVOR;
        private boolean zzf;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzif$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class C0188zza extends zzsf.zza<zza, C0188zza> implements zztq {
            private C0188zza() {
                super(zza.zzg);
            }

            /* synthetic */ C0188zza(zzie zzieVar) {
                this();
            }
        }

        static {
            zza zzaVar = new zza();
            zzg = zzaVar;
            zzsf.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzif$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzie zzieVar = null;
            switch (zzie.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0188zza(zzieVar);
                case 3:
                    return zzsf.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzty<zza> zztyVar = zzh;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zza.class) {
                            zzty<zza> zztyVar2 = zzh;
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
}
