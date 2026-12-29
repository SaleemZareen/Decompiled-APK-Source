package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends c2<q, b> implements l3 {
    private static final q zzi;
    private static volatile w3<q> zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public enum a implements f2 {
        FORMAT_UNKNOWN(0),
        FORMAT_LUMINANCE(1),
        FORMAT_RGB8(2),
        FORMAT_MONOCHROME(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f6619f;

        a(int i) {
            this.f6619f = i;
        }

        public static a a(int i) {
            if (i == 0) {
                return FORMAT_UNKNOWN;
            }
            if (i == 1) {
                return FORMAT_LUMINANCE;
            }
            if (i == 2) {
                return FORMAT_RGB8;
            }
            if (i != 3) {
                return null;
            }
            return FORMAT_MONOCHROME;
        }

        public static h2 g() {
            return e0.f6559a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6619f + " name=" + name() + '>';
        }

        @Override // com.google.android.gms.internal.vision.f2
        public final int zza() {
            return this.f6619f;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class b extends c2.b<q, b> implements l3 {
        private b() {
            super(q.zzi);
        }

        public final b t(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((q) this.g).v(j);
            return this;
        }

        public final b u(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((q) this.g).y(j);
            return this;
        }

        public final b v(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((q) this.g).A(j);
            return this;
        }

        public final b w(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((q) this.g).C(j);
            return this;
        }

        /* synthetic */ b(x xVar) {
            this();
        }
    }

    static {
        q qVar = new q();
        zzi = qVar;
        c2.p(q.class, qVar);
    }

    private q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }

    public static b u() {
        return zzi.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.q>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new q();
            case 2:
                return new b(xVar);
            case 3:
                return c2.n(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", a.g(), "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                w3<q> w3Var = zzj;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (q.class) {
                        w3<q> w3Var2 = zzj;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zzi);
                            zzj = aVar;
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
