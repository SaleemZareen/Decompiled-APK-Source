package com.google.android.gms.internal.vision;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends c2<m, b> implements l3 {
    private static final m zzl;
    private static volatile w3<m> zzm;
    private int zzc;
    private int zzg;
    private long zzi;
    private long zzj;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private l2<String> zzf = c2.t();
    private String zzh = BuildConfig.FLAVOR;
    private l2<u> zzk = c2.t();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public enum a implements f2 {
        RESULT_UNKNOWN(0),
        RESULT_SUCCESS(1),
        RESULT_FAIL(2),
        RESULT_SKIPPED(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f6590f;

        a(int i) {
            this.f6590f = i;
        }

        public static a a(int i) {
            if (i == 0) {
                return RESULT_UNKNOWN;
            }
            if (i == 1) {
                return RESULT_SUCCESS;
            }
            if (i == 2) {
                return RESULT_FAIL;
            }
            if (i != 3) {
                return null;
            }
            return RESULT_SKIPPED;
        }

        public static h2 g() {
            return a0.f6530a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6590f + " name=" + name() + '>';
        }

        @Override // com.google.android.gms.internal.vision.f2
        public final int zza() {
            return this.f6590f;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class b extends c2.b<m, b> implements l3 {
        private b() {
            super(m.zzl);
        }

        public final b t(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((m) this.g).v(j);
            return this;
        }

        public final b u(Iterable<? extends u> iterable) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((m) this.g).z(iterable);
            return this;
        }

        public final b v(String str) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((m) this.g).A(str);
            return this;
        }

        public final b w(long j) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((m) this.g).C(j);
            return this;
        }

        /* synthetic */ b(x xVar) {
            this();
        }
    }

    static {
        m mVar = new m();
        zzl = mVar;
        c2.p(m.class, mVar);
    }

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }

    public static b u() {
        return zzl.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Iterable<? extends u> iterable) {
        l2<u> l2Var = this.zzk;
        if (!l2Var.zza()) {
            this.zzk = c2.l(l2Var);
        }
        m0.b(iterable, this.zzk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.m>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new m();
            case 2:
                return new b(xVar);
            case 3:
                return c2.n(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", a.g(), "zzh", "zzi", "zzj", "zzk", u.class});
            case 4:
                return zzl;
            case 5:
                w3<m> w3Var = zzm;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (m.class) {
                        w3<m> w3Var2 = zzm;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zzl);
                            zzm = aVar;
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
