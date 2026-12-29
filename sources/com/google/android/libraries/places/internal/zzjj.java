package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjj {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, C0198zza> implements zztq {
        private static final zza zzg;
        private static volatile zzty<zza> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private byte zzf = 2;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzjj$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class C0198zza extends zzsf.zza<zza, C0198zza> implements zztq {
            private C0198zza() {
                super(zza.zzg);
            }

            /* synthetic */ C0198zza(zzji zzjiVar) {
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
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzjj$zza>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzji zzjiVar = null;
            switch (zzji.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0198zza(zzjiVar);
                case 3:
                    return zzsf.zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔆ\u0000\u0002ᔆ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzg;
                case 5:
                    zzty<zza> zztyVar = zzh;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zza.class) {
                            zzty<zza> zztyVar2 = zzh;
                            r3 = zztyVar2;
                            if (zztyVar2 == null) {
                                ?? zzcVar = new zzsf.zzc(zzg);
                                zzh = zzcVar;
                                r3 = zzcVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzf);
                case 7:
                    this.zzf = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zzb extends zzsf<zzb, zza> implements zztq {
        private static final zzb zzg;
        private static volatile zzty<zzb> zzh;
        private int zzc;
        private zza zzd;
        private zza zze;
        private byte zzf = 2;

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class zza extends zzsf.zza<zzb, zza> implements zztq {
            private zza() {
                super(zzb.zzg);
            }

            /* synthetic */ zza(zzji zzjiVar) {
                this();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzg = zzbVar;
            zzsf.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzjj$zzb>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzji zzjiVar = null;
            switch (zzji.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzjiVar);
                case 3:
                    return zzsf.zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzg;
                case 5:
                    zzty<zzb> zztyVar = zzh;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zzb.class) {
                            zzty<zzb> zztyVar2 = zzh;
                            r3 = zztyVar2;
                            if (zztyVar2 == null) {
                                ?? zzcVar = new zzsf.zzc(zzg);
                                zzh = zzcVar;
                                r3 = zzcVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzf);
                case 7:
                    this.zzf = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
