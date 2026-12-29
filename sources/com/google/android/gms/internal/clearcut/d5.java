package com.google.android.gms.internal.clearcut;

import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class d5 extends e1<d5, a> implements k2 {
    private static volatile t2<d5> zzbg;
    private static final d5 zzbir;
    private j1<b> zzbiq = e1.q();

    public static final class a extends e1.a<d5, a> implements k2 {
        private a() {
            super(d5.zzbir);
        }

        /* synthetic */ a(e5 e5Var) {
            this();
        }
    }

    public static final class b extends e1<b, a> implements k2 {
        private static volatile t2<b> zzbg;
        private static final b zzbiv;
        private int zzbb;
        private String zzbis = BuildConfig.FLAVOR;
        private long zzbit;
        private long zzbiu;
        private int zzya;

        public static final class a extends e1.a<b, a> implements k2 {
            private a() {
                super(b.zzbiv);
            }

            /* synthetic */ a(e5 e5Var) {
                this();
            }

            public final a s(String str) {
                p();
                ((b) this.g).C(str);
                return this;
            }

            public final a t(long j) {
                p();
                ((b) this.g).D(j);
                return this;
            }

            public final a u(long j) {
                p();
                ((b) this.g).E(j);
                return this;
            }
        }

        static {
            b bVar = new b();
            zzbiv = bVar;
            e1.n(b.class, bVar);
        }

        private b() {
        }

        public static a A() {
            return (a) ((e1.a) zzbiv.k(e1.e.f5410e, null, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void C(String str) {
            Objects.requireNonNull(str);
            this.zzbb |= 2;
            this.zzbis = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void D(long j) {
            this.zzbb |= 4;
            this.zzbit = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void E(long j) {
            this.zzbb |= 8;
            this.zzbiu = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.clearcut.e1$b, com.google.android.gms.internal.clearcut.t2<com.google.android.gms.internal.clearcut.d5$b>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.clearcut.e1
        protected final Object k(int i, Object obj, Object obj2) {
            ?? r2;
            e5 e5Var = null;
            switch (e5.f5412a[i - 1]) {
                case 1:
                    return new b();
                case 2:
                    return new a(e5Var);
                case 3:
                    return e1.l(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
                case 4:
                    return zzbiv;
                case 5:
                    t2<b> t2Var = zzbg;
                    Object obj3 = t2Var;
                    if (t2Var == null) {
                        synchronized (b.class) {
                            t2<b> t2Var2 = zzbg;
                            r2 = t2Var2;
                            if (t2Var2 == null) {
                                ?? bVar = new e1.b(zzbiv);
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

        public final int s() {
            return this.zzya;
        }

        public final boolean w() {
            return (this.zzbb & 1) == 1;
        }

        public final String x() {
            return this.zzbis;
        }

        public final long y() {
            return this.zzbit;
        }

        public final long z() {
            return this.zzbiu;
        }
    }

    static {
        d5 d5Var = new d5();
        zzbir = d5Var;
        e1.n(d5.class, d5Var);
    }

    private d5() {
    }

    public static d5 t() {
        return zzbir;
    }

    public static d5 v(byte[] bArr) throws zzco {
        return (d5) e1.p(zzbir, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.clearcut.e1$b, com.google.android.gms.internal.clearcut.t2<com.google.android.gms.internal.clearcut.d5>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.clearcut.e1
    protected final Object k(int i, Object obj, Object obj2) {
        ?? r2;
        e5 e5Var = null;
        switch (e5.f5412a[i - 1]) {
            case 1:
                return new d5();
            case 2:
                return new a(e5Var);
            case 3:
                return e1.l(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", b.class});
            case 4:
                return zzbir;
            case 5:
                t2<d5> t2Var = zzbg;
                Object obj3 = t2Var;
                if (t2Var == null) {
                    synchronized (d5.class) {
                        t2<d5> t2Var2 = zzbg;
                        r2 = t2Var2;
                        if (t2Var2 == null) {
                            ?? bVar = new e1.b(zzbir);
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

    public final List<b> s() {
        return this.zzbiq;
    }
}
