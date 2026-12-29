package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhh {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, C0183zza> implements zztq {
        private static final zza zzu;
        private static volatile zzty<zza> zzv;
        private int zzc;
        private zzmq.zzs zze;
        private zzix.zza zzf;
        private zzps.zza zzg;
        private zzkv.zzo zzh;
        private zzjo.zzk zzi;
        private zzjc.zzb zzj;
        private zzih.zza zzk;
        private zzhw.zzb zzl;
        private zzja.zzc zzm;
        private zzkf.zzi zzn;
        private zzko.zza zzo;
        private zzkt.zza zzp;
        private zzin.zzb zzq;
        private zzht.zzb zzr;
        private zzjl.zzb zzs;
        private byte zzt = 2;
        private int zzd = 1;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzhh$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class C0183zza extends zzsf.zza<zza, C0183zza> implements zztq {
            private C0183zza() {
                super(zza.zzu);
            }

            public final C0183zza zza(zzb zzbVar) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(zzbVar);
                return this;
            }

            /* synthetic */ C0183zza(zzhg zzhgVar) {
                this();
            }

            public final C0183zza zza(zzmq.zzs zzsVar) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(zzsVar);
                return this;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum zzb implements zzsj {
            PLACES(1),
            ENGINE_STATS(2),
            USER_CONFIG(3),
            PLACE_INFERENCE(4),
            FLP(5),
            GEOCODER_STATS(6),
            DIALOGS(7),
            CHRE(8),
            FOP(9),
            GEOFENCER(10),
            RE_UP(11),
            NANOAPP(12),
            EMERGENCY_ALERT(13),
            BLUEPIXEL(14),
            INERTIAL_ANCHOR(15);

            private static final zzsi<zzb> zzp = new zzhi();
            private final int zzq;

            zzb(int i) {
                this.zzq = i;
            }

            public static zzsl zzb() {
                return zzhk.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzq + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzq;
            }
        }

        static {
            zza zzaVar = new zza();
            zzu = zzaVar;
            zzsf.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzb zzbVar) {
            this.zzd = zzbVar.zza();
            this.zzc |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzmq.zzs zzsVar) {
            zzsVar.getClass();
            this.zze = zzsVar;
            this.zzc |= 2;
        }

        public static C0183zza zza() {
            return zzu.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzhh$zza>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzhg zzhgVar = null;
            switch (zzhg.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0183zza(zzhgVar);
                case 3:
                    return zzsf.zza(zzu, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0002\u0001ဌ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
                case 4:
                    return zzu;
                case 5:
                    zzty<zza> zztyVar = zzv;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zza.class) {
                            zzty<zza> zztyVar2 = zzv;
                            r3 = zztyVar2;
                            if (zztyVar2 == null) {
                                ?? zzcVar = new zzsf.zzc(zzu);
                                zzv = zzcVar;
                                r3 = zzcVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzt);
                case 7:
                    this.zzt = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
