package com.google.android.gms.internal.vision;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends c2<j, a> implements l3 {
    private static final j zzg;
    private static volatile w3<j> zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<j, a> implements l3 {
        private a() {
            super(j.zzg);
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        j jVar = new j();
        zzg = jVar;
        c2.p(j.class, jVar);
    }

    private j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.j>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new j();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", g0.g(), "zze", i0.g(), "zzf"});
            case 4:
                return zzg;
            case 5:
                w3<j> w3Var = zzh;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (j.class) {
                        w3<j> w3Var2 = zzh;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zzg);
                            zzh = aVar;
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
