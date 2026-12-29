package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
public final class y4 extends e1<y4, a> implements k2 {
    private static final y4 zzbfc;
    private static volatile t2<y4> zzbg;
    private int zzbb;
    private int zzbfa = -1;
    private int zzbfb;

    public static final class a extends e1.a<y4, a> implements k2 {
        private a() {
            super(y4.zzbfc);
        }

        /* synthetic */ a(a5 a5Var) {
            this();
        }
    }

    public enum b implements h1 {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);

        private static final i1<b> B = new b5();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5545f;

        b(int i) {
            this.f5545f = i;
        }

        public static b a(int i) {
            if (i == 100) {
                return COMBINED;
            }
            switch (i) {
                case 0:
                    return UNKNOWN_MOBILE_SUBTYPE;
                case 1:
                    return GPRS;
                case 2:
                    return EDGE;
                case 3:
                    return UMTS;
                case 4:
                    return CDMA;
                case 5:
                    return EVDO_0;
                case 6:
                    return EVDO_A;
                case 7:
                    return RTT;
                case 8:
                    return HSDPA;
                case 9:
                    return HSUPA;
                case 10:
                    return HSPA;
                case 11:
                    return IDEN;
                case 12:
                    return EVDO_B;
                case 13:
                    return LTE;
                case 14:
                    return EHRPD;
                case 15:
                    return HSPAP;
                case 16:
                    return GSM;
                case 17:
                    return TD_SCDMA;
                case 18:
                    return IWLAN;
                case 19:
                    return LTE_CA;
                default:
                    return null;
            }
        }

        public static i1<b> g() {
            return B;
        }

        @Override // com.google.android.gms.internal.clearcut.h1
        public final int zzc() {
            return this.f5545f;
        }
    }

    public enum c implements h1 {
        NONE(-1),
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17);

        private static final i1<c> z = new c5();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5546f;

        c(int i) {
            this.f5546f = i;
        }

        public static c a(int i) {
            switch (i) {
                case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                    return NONE;
                case 0:
                    return MOBILE;
                case 1:
                    return WIFI;
                case 2:
                    return MOBILE_MMS;
                case 3:
                    return MOBILE_SUPL;
                case 4:
                    return MOBILE_DUN;
                case 5:
                    return MOBILE_HIPRI;
                case 6:
                    return WIMAX;
                case 7:
                    return BLUETOOTH;
                case 8:
                    return DUMMY;
                case 9:
                    return ETHERNET;
                case 10:
                    return MOBILE_FOTA;
                case 11:
                    return MOBILE_IMS;
                case 12:
                    return MOBILE_CBS;
                case 13:
                    return WIFI_P2P;
                case 14:
                    return MOBILE_IA;
                case 15:
                    return MOBILE_EMERGENCY;
                case 16:
                    return PROXY;
                case 17:
                    return VPN;
                default:
                    return null;
            }
        }

        public static i1<c> g() {
            return z;
        }

        @Override // com.google.android.gms.internal.clearcut.h1
        public final int zzc() {
            return this.f5546f;
        }
    }

    static {
        y4 y4Var = new y4();
        zzbfc = y4Var;
        e1.n(y4.class, y4Var);
    }

    private y4() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.clearcut.e1$b, com.google.android.gms.internal.clearcut.t2<com.google.android.gms.internal.clearcut.y4>] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.google.android.gms.internal.clearcut.e1
    protected final Object k(int i, Object obj, Object obj2) {
        ?? r2;
        a5 a5Var = null;
        switch (a5.f5381a[i - 1]) {
            case 1:
                return new y4();
            case 2:
                return new a(a5Var);
            case 3:
                return e1.l(zzbfc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001", new Object[]{"zzbb", "zzbfa", c.g(), "zzbfb", b.g()});
            case 4:
                return zzbfc;
            case 5:
                t2<y4> t2Var = zzbg;
                Object obj3 = t2Var;
                if (t2Var == null) {
                    synchronized (y4.class) {
                        t2<y4> t2Var2 = zzbg;
                        r2 = t2Var2;
                        if (t2Var2 == null) {
                            ?? bVar = new e1.b(zzbfc);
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
