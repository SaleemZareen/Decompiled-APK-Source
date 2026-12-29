package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends c2<n, a> implements l3 {
    private static final n zzj;
    private static volatile w3<n> zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<n, a> implements l3 {
        private a() {
            super(n.zzj);
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public enum b implements f2 {
        CLASSIFICATION_UNKNOWN(0),
        CLASSIFICATION_NONE(1),
        CLASSIFICATION_ALL(2);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f6594f;

        b(int i) {
            this.f6594f = i;
        }

        public static b a(int i) {
            if (i == 0) {
                return CLASSIFICATION_UNKNOWN;
            }
            if (i == 1) {
                return CLASSIFICATION_NONE;
            }
            if (i != 2) {
                return null;
            }
            return CLASSIFICATION_ALL;
        }

        public static h2 g() {
            return b0.f6536a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6594f + " name=" + name() + '>';
        }

        @Override // com.google.android.gms.internal.vision.f2
        public final int zza() {
            return this.f6594f;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public enum c implements f2 {
        LANDMARK_UNKNOWN(0),
        LANDMARK_NONE(1),
        LANDMARK_ALL(2),
        LANDMARK_CONTOUR(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f6595f;

        c(int i) {
            this.f6595f = i;
        }

        public static c a(int i) {
            if (i == 0) {
                return LANDMARK_UNKNOWN;
            }
            if (i == 1) {
                return LANDMARK_NONE;
            }
            if (i == 2) {
                return LANDMARK_ALL;
            }
            if (i != 3) {
                return null;
            }
            return LANDMARK_CONTOUR;
        }

        public static h2 g() {
            return c0.f6537a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + c.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6595f + " name=" + name() + '>';
        }

        @Override // com.google.android.gms.internal.vision.f2
        public final int zza() {
            return this.f6595f;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public enum d implements f2 {
        MODE_UNKNOWN(0),
        MODE_ACCURATE(1),
        MODE_FAST(2),
        MODE_SELFIE(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f6596f;

        d(int i) {
            this.f6596f = i;
        }

        public static d a(int i) {
            if (i == 0) {
                return MODE_UNKNOWN;
            }
            if (i == 1) {
                return MODE_ACCURATE;
            }
            if (i == 2) {
                return MODE_FAST;
            }
            if (i != 3) {
                return null;
            }
            return MODE_SELFIE;
        }

        public static h2 g() {
            return d0.f6554a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + d.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6596f + " name=" + name() + '>';
        }

        @Override // com.google.android.gms.internal.vision.f2
        public final int zza() {
            return this.f6596f;
        }
    }

    static {
        n nVar = new n();
        zzj = nVar;
        c2.p(n.class, nVar);
    }

    private n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.n>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new n();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", d.g(), "zze", c.g(), "zzf", b.g(), "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                w3<n> w3Var = zzk;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (n.class) {
                        w3<n> w3Var2 = zzk;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zzj);
                            zzk = aVar;
                            r2 = aVar;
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
