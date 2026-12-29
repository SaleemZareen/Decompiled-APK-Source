package com.google.android.gms.internal.vision;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends c2<r, a> implements l3 {
    private static final r zzj;
    private static volatile w3<r> zzk;
    private int zzc;
    private long zze;
    private h zzf;
    private n zzh;
    private i zzi;
    private String zzd = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<r, a> implements l3 {
        private a() {
            super(r.zzj);
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        r rVar = new r();
        zzj = rVar;
        c2.p(r.class, rVar);
    }

    private r() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.r>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new r();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                w3<r> w3Var = zzk;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (r.class) {
                        w3<r> w3Var2 = zzk;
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
