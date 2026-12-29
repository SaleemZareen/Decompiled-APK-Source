package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends c2<o, a> implements l3 {
    private static final o zzj;
    private static volatile w3<o> zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<o, a> implements l3 {
        private a() {
            super(o.zzj);
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        o oVar = new o();
        zzj = oVar;
        c2.p(o.class, oVar);
    }

    private o() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.o>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new o();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                w3<o> w3Var = zzk;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (o.class) {
                        w3<o> w3Var2 = zzk;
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
