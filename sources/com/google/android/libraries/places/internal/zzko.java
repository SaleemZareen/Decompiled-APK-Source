package com.google.android.libraries.places.internal;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzko {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    public static final class zza extends zzsf<zza, zzb> implements zztq {
        private static final zza zzg;
        private static volatile zzty<zza> zzh;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;
        private long zzf;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzko$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public enum EnumC0204zza implements zzsj {
            INVALID(0),
            SHOW_NOTIFICATION(1),
            USER_DISMISSED(2),
            USER_VIEW_DASHBOARD(3);

            private static final zzsi<EnumC0204zza> zze = new zzkr();
            private final int zzf;

            EnumC0204zza(int i) {
                this.zzf = i;
            }

            public static zzsl zzb() {
                return zzkq.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + EnumC0204zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.libraries.places.internal.zzsj
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
        public static final class zzb extends zzsf.zza<zza, zzb> implements zztq {
            private zzb() {
                super(zza.zzg);
            }

            /* synthetic */ zzb(zzkp zzkpVar) {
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
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzsf$zzc, com.google.android.libraries.places.internal.zzty<com.google.android.libraries.places.internal.zzko$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzsf
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkp zzkpVar = null;
            switch (zzkp.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzb(zzkpVar);
                case 3:
                    return zzsf.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002", new Object[]{"zzc", "zzd", "zze", EnumC0204zza.zzb(), "zzf"});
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
