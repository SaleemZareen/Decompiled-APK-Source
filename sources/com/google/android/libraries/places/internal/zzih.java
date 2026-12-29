package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzih {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, C0189zza> implements zztq {
        private static final zza zzf;
        private static volatile zzty<zza> zzg;
        private int zzc;
        private int zzd;
        private zzc zze;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzih$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class C0189zza extends zzsf.zza<zza, C0189zza> implements zztq {
            private C0189zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0189zza(zzig zzigVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum zzb implements zzsj {
            UNSPECIFIED(0),
            LOWD(1);

            private static final zzsi<zzb> zzc = new zzii();
            private final int zzd;

            zzb(int i) {
                this.zzd = i;
            }

            public static zzsl zzb() {
                return zzij.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzd;
            }
        }

        static {
            zza zzaVar = new zza();
            zzf = zzaVar;
            zzsf.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzih$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzig zzigVar = null;
            switch (zzig.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0189zza(zzigVar);
                case 3:
                    return zzsf.zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", zzb.zzb(), "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzty<zza> zztyVar = zzg;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zza.class) {
                            zzty<zza> zztyVar2 = zzg;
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

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class zzc extends zzsf<zzc, zzb> implements zztq {
            private static final zzc zzg;
            private static volatile zzty<zzc> zzh;
            private int zzc;
            private int zzd;
            private long zze;
            private long zzf;

            /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzih$zza$zzc$zza, reason: collision with other inner class name */
            /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
            public enum EnumC0190zza implements zzsj {
                UNSPECIFIED(0),
                BACKOFF(1),
                ACCEPT(2),
                REJECT(3);

                private static final zzsi<EnumC0190zza> zze = new zzil();
                private final int zzf;

                EnumC0190zza(int i) {
                    this.zzf = i;
                }

                public static zzsl zzb() {
                    return zzik.zza;
                }

                @Override // java.lang.Enum
                public final String toString() {
                    return "<" + EnumC0190zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
                }

                @Override // com.google.android.libraries.places.internal.zzsj
                public final int zza() {
                    return this.zzf;
                }
            }

            /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
            public static final class zzb extends zzsf.zza<zzc, zzb> implements zztq {
                private zzb() {
                    super(zzc.zzg);
                }

                /* synthetic */ zzb(zzig zzigVar) {
                    this();
                }
            }

            static {
                zzc zzcVar = new zzc();
                zzg = zzcVar;
                zzsf.zza((Class<zzc>) zzc.class, zzcVar);
            }

            private zzc() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzih$zza$zzc>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzsf
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzig zzigVar = null;
                switch (zzig.zza[i - 1]) {
                    case 1:
                        return new zzc();
                    case 2:
                        return new zzb(zzigVar);
                    case 3:
                        return zzsf.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"zzc", "zzd", EnumC0190zza.zzb(), "zze", "zzf"});
                    case 4:
                        return zzg;
                    case 5:
                        zzty<zzc> zztyVar = zzh;
                        Object obj3 = zztyVar;
                        if (zztyVar == null) {
                            synchronized (zzc.class) {
                                zzty<zzc> zztyVar2 = zzh;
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
}
