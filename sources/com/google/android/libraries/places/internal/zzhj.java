package com.google.android.libraries.places.internal;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhj {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, zzb> implements zztq {
        private static final zza zzm;
        private static volatile zzty<zza> zzn;
        private int zzc;
        private int zze;
        private int zzf;
        private int zzh;
        private int zzi;
        private int zzj;
        private int zzk;
        private int zzl;
        private String zzd = BuildConfig.FLAVOR;
        private String zzg = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzhj$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum EnumC0184zza implements zzsj {
            STATUS_UNKNOWN(0),
            STATUS_TRUE(1),
            STATUS_FALSE(2);

            private static final zzsi<EnumC0184zza> zzd = new zzhn();
            private final int zze;

            EnumC0184zza(int i) {
                this.zze = i;
            }

            public static zzsl zzb() {
                return zzhm.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + EnumC0184zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zze;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class zzb extends zzsf.zza<zza, zzb> implements zztq {
            private zzb() {
                super(zza.zzm);
            }

            public final zzb zza(String str) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(str);
                return this;
            }

            /* synthetic */ zzb(zzhl zzhlVar) {
                this();
            }

            public final zzb zza(int i) {
                if (this.zzb) {
                    zzb();
                    this.zzb = false;
                }
                ((zza) this.zza).zzb(i);
                return this;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum zzc implements zzsj {
            GRANULARITY_UNKNOWN(0),
            NONE(1),
            COARSE(2),
            FINE(3);

            private static final zzsi<zzc> zze = new zzho();
            private final int zzf;

            zzc(int i) {
                this.zzf = i;
            }

            public static zzsl zzb() {
                return zzhp.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum zzd implements zzsj {
            PERMISSION_UNKNOWN(0),
            ALWAYS(1),
            WHILE_IN_USE(2),
            DENY(3);

            private static final zzsi<zzd> zze = new zzhr();
            private final int zzf;

            zzd(int i) {
                this.zzf = i;
            }

            public static zzsl zzb() {
                return zzhq.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum zze implements zzsj {
            PRIORITY_UNKNOWN(0),
            PRIORITY_HIGH_ACCURACY(1),
            PRIORITY_BALANCED_POWER_ACCURACY(2),
            PRIORITY_LOW_POWER(3),
            PRIORITY_NO_POWER(4);

            private static final zzsi<zze> zzf = new zzhs();
            private final int zzg;

            zze(int i) {
                this.zzg = i;
            }

            public static zzsl zzb() {
                return zzhu.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzg;
            }
        }

        static {
            zza zzaVar = new zza();
            zzm = zzaVar;
            zzsf.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            str.getClass();
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 2;
            this.zze = i;
        }

        public static zzb zza() {
            return zzm.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzhj$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzhl zzhlVar = null;
            switch (zzhl.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzb(zzhlVar);
                case 3:
                    return zzsf.zza(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဌ\u0007\tဌ\b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", EnumC0184zza.zzb(), "zzj", zzd.zzb(), "zzk", zzc.zzb(), "zzl", zze.zzb()});
                case 4:
                    return zzm;
                case 5:
                    zzty<zza> zztyVar = zzn;
                    Object obj3 = zztyVar;
                    if (zztyVar == null) {
                        synchronized (zza.class) {
                            zzty<zza> zztyVar2 = zzn;
                            r2 = zztyVar2;
                            if (zztyVar2 == null) {
                                ?? zzcVar = new zzsf.zzc(zzm);
                                zzn = zzcVar;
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
