package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends z3<v0, a> implements f5 {
    private static final v0 zzhj;
    private static volatile n5<v0> zzhk;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private long zzhf = -1;
    private long zzhg = -1;
    private long zzhh = -1;

    public static final class a extends z3.a<v0, a> implements f5 {
        private a() {
            super(v0.zzhj);
        }

        public final a r(long j) {
            m();
            ((v0) this.g).r(j);
            return this;
        }

        public final a s(long j) {
            m();
            ((v0) this.g).s(j);
            return this;
        }

        public final a t(long j) {
            m();
            ((v0) this.g).x(j);
            return this;
        }

        public final a u(int i) {
            m();
            ((v0) this.g).A(1);
            return this;
        }

        /* synthetic */ a(w0 w0Var) {
            this();
        }
    }

    static {
        v0 v0Var = new v0();
        zzhj = v0Var;
        z3.m(v0.class, v0Var);
    }

    private v0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(int i) {
        this.zzhd |= 1;
        this.zzhe = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(long j) {
        this.zzhd |= 2;
        this.zzhf = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j) {
        this.zzhd |= 4;
        this.zzhg = j;
    }

    public static a v() {
        return zzhj.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(long j) {
        this.zzhd |= 8;
        this.zzhh = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.gms.internal.drive.n5<com.google.android.gms.internal.drive.v0>, com.google.android.gms.internal.drive.z3$b] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    @Override // com.google.android.gms.internal.drive.z3
    protected final Object j(int i, Object obj, Object obj2) {
        ?? r3;
        w0 w0Var = null;
        switch (w0.f5684a[i - 1]) {
            case 1:
                return new v0();
            case 2:
                return new a(w0Var);
            case 3:
                return z3.k(zzhj, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԑ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003", new Object[]{"zzhd", "zzhe", "zzhf", "zzhg", "zzhh"});
            case 4:
                return zzhj;
            case 5:
                n5<v0> n5Var = zzhk;
                Object obj3 = n5Var;
                if (n5Var == null) {
                    synchronized (v0.class) {
                        n5<v0> n5Var2 = zzhk;
                        r3 = n5Var2;
                        if (n5Var2 == null) {
                            ?? bVar = new z3.b(zzhj);
                            zzhk = bVar;
                            r3 = bVar;
                        }
                        break;
                    }
                    obj3 = r3;
                }
                return obj3;
            case 6:
                return Byte.valueOf(this.zzhi);
            case 7:
                this.zzhi = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
