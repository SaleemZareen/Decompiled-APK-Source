package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends c2<i, a> implements l3 {
    private static final j2<Integer, g0> zzd = new y();
    private static final i zze;
    private static volatile w3<i> zzf;
    private k2 zzc = c2.s();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<i, a> implements l3 {
        private a() {
            super(i.zze);
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.vision.j2<java.lang.Integer, com.google.android.gms.internal.vision.g0>, com.google.android.gms.internal.vision.y] */
    static {
        i iVar = new i();
        zze = iVar;
        c2.p(i.class, iVar);
    }

    private i() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.i>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new i();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", g0.g()});
            case 4:
                return zze;
            case 5:
                w3<i> w3Var = zzf;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (i.class) {
                        w3<i> w3Var2 = zzf;
                        r2 = w3Var2;
                        if (w3Var2 == null) {
                            ?? aVar = new c2.a(zze);
                            zzf = aVar;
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
