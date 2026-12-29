package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqg extends zzsf<zzqg, zzb> implements zztq {
    private static final zzqg zzg;
    private static volatile zzty<zzqg> zzh;
    private int zzc;
    private int zzd = 1;
    private int zze = 1;
    private int zzf;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public enum zza implements zzsj {
        RANDOM(1),
        SMART_IN_OUTDOOR_TRANSITION_TIME(2);

        private static final zzsi<zza> zzc = new zzqi();
        private final int zzd;

        zza(int i) {
            this.zzd = i;
        }

        public static zzsl zzb() {
            return zzqh.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
        }

        @Override // com.google.android.libraries.places.internal.zzsj
        public final int zza() {
            return this.zzd;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zzb extends zzsf.zza<zzqg, zzb> implements zztq {
        private zzb() {
            super(zzqg.zzg);
        }

        /* synthetic */ zzb(zzqf zzqfVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public enum zzc implements zzsj {
        SUCCESS(1),
        SUCCESS_INTERRUPTED(2),
        SUCCESS_NO_GPS(3),
        FAIL_WRONG_MOTION(21),
        FAIL_DEVICE_BUSY(22),
        FAIL_BATTERY_LOW(23),
        FAIL_GPS_OFF(24),
        FAIL_INSUFFICIENT_GPS_TOKENS(25),
        FAIL_NO_CALIBRATION(26),
        FAIL_CACHE_FULL(27),
        FAIL_ALARM_TIMED_OUT(28),
        FAIL_COULD_NOT_START(29),
        FAIL_OTHER(99);

        private static final zzsi<zzc> zzn = new zzqj();
        private final int zzo;

        zzc(int i) {
            this.zzo = i;
        }

        public static zzsl zzb() {
            return zzql.zza;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzo + " name=" + name() + '>';
        }

        @Override // com.google.android.libraries.places.internal.zzsj
        public final int zza() {
            return this.zzo;
        }
    }

    static {
        zzqg zzqgVar = new zzqg();
        zzg = zzqgVar;
        zzsf.zza((Class<zzqg>) zzqg.class, zzqgVar);
    }

    private zzqg() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzqg>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.libraries.places.internal.zzsf
    protected final Object zza(int i, Object obj, Object obj2) {
        ?? r2;
        zzqf zzqfVar = null;
        switch (zzqf.zza[i - 1]) {
            case 1:
                return new zzqg();
            case 2:
                return new zzb(zzqfVar);
            case 3:
                return zzsf.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002", new Object[]{"zzc", "zzd", zzc.zzb(), "zze", zza.zzb(), "zzf"});
            case 4:
                return zzg;
            case 5:
                zzty<zzqg> zztyVar = zzh;
                Object obj3 = zztyVar;
                if (zztyVar == null) {
                    synchronized (zzqg.class) {
                        zzty<zzqg> zztyVar2 = zzh;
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
