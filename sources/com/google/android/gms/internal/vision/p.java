package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends c2<p, a> implements l3 {
    private static final p zzg;
    private static volatile w3<p> zzh;
    private int zzc;
    private q zzd;
    private s zze;
    private l2<m> zzf = c2.t();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    public static final class a extends c2.b<p, a> implements l3 {
        private a() {
            super(p.zzg);
        }

        public final a t(q qVar) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((p) this.g).x(qVar);
            return this;
        }

        public final a u(Iterable<? extends m> iterable) {
            if (this.h) {
                q();
                this.h = false;
            }
            ((p) this.g).y(iterable);
            return this;
        }

        /* synthetic */ a(x xVar) {
            this();
        }
    }

    static {
        p pVar = new p();
        zzg = pVar;
        c2.p(p.class, pVar);
    }

    private p() {
    }

    private final void A() {
        l2<m> l2Var = this.zzf;
        if (l2Var.zza()) {
            return;
        }
        this.zzf = c2.l(l2Var);
    }

    public static a u() {
        return zzg.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(q qVar) {
        qVar.getClass();
        this.zzd = qVar;
        this.zzc |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Iterable<? extends m> iterable) {
        A();
        m0.b(iterable, this.zzf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.vision.c2$a, com.google.android.gms.internal.vision.w3<com.google.android.gms.internal.vision.p>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.vision.c2
    protected final Object m(int i, Object obj, Object obj2) {
        ?? r2;
        x xVar = null;
        switch (x.f6655a[i - 1]) {
            case 1:
                return new p();
            case 2:
                return new a(xVar);
            case 3:
                return c2.n(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", m.class});
            case 4:
                return zzg;
            case 5:
                w3<p> w3Var = zzh;
                Object obj3 = w3Var;
                if (w3Var == null) {
                    synchronized (p.class) {
                        w3<p> w3Var2 = zzh;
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
