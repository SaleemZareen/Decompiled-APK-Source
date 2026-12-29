package com.google.android.gms.internal.clearcut;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class x4 extends e1<x4, a> implements k2 {
    private static volatile t2<x4> zzbg;
    private static final x4 zztx;
    private int zzbb;
    private int zztu;
    private String zztv = BuildConfig.FLAVOR;
    private String zztw = BuildConfig.FLAVOR;

    public static final class a extends e1.a<x4, a> implements k2 {
        private a() {
            super(x4.zztx);
        }

        /* synthetic */ a(a5 a5Var) {
            this();
        }
    }

    static {
        x4 x4Var = new x4();
        zztx = x4Var;
        e1.n(x4.class, x4Var);
    }

    private x4() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.clearcut.e1$b, com.google.android.gms.internal.clearcut.t2<com.google.android.gms.internal.clearcut.x4>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.clearcut.e1
    protected final Object k(int i, Object obj, Object obj2) {
        ?? r2;
        a5 a5Var = null;
        switch (a5.f5381a[i - 1]) {
            case 1:
                return new x4();
            case 2:
                return new a(a5Var);
            case 3:
                return e1.l(zztx, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\b\u0002", new Object[]{"zzbb", "zztu", "zztv", "zztw"});
            case 4:
                return zztx;
            case 5:
                t2<x4> t2Var = zzbg;
                Object obj3 = t2Var;
                if (t2Var == null) {
                    synchronized (x4.class) {
                        t2<x4> t2Var2 = zzbg;
                        r2 = t2Var2;
                        if (t2Var2 == null) {
                            ?? bVar = new e1.b(zztx);
                            zzbg = bVar;
                            r2 = bVar;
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
