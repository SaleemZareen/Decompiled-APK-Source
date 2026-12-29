package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends c2<v, a> implements l3 {
    private static final v zzi;
    private static volatile w3<v> zzj;
    private int zzc;
    private l zzd;
    private r zze;
    private p zzf;
    private int zzg;
    private boolean zzh;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<v, a> implements l3 {
        private a() {
            super(v.zzi);
        }

        public final a t(p pVar) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((v) this.g).v(pVar);
            return this;
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        v vVar = new v();
        zzi = vVar;
        c2.p(v.class, vVar);
    }

    private v() {
    }

    public static a u() {
        return zzi.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(p pVar) {
        pVar.getClass();
        this.zzf = pVar;
        this.zzc |= 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.v>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new v();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                w3<v> w3Var = zzj;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (v.class) {
                        w3<v> w3Var2 = zzj;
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
