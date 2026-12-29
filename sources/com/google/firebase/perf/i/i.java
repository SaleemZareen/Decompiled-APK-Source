package com.google.firebase.perf.i;

import com.google.protobuf.x;
import com.google.protobuf.y0;

/* JADX INFO: compiled from: PerfMetric.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x<i, b> implements j {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final i DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile y0<i> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private c applicationInfo_;
    private int bitField0_;
    private g gaugeMetric_;
    private h networkRequestMetric_;
    private m traceMetric_;
    private n transportInfo_;

    /* JADX INFO: compiled from: PerfMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9434a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9434a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9434a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9434a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9434a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9434a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9434a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9434a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: PerfMetric.java */
    public static final class b extends x.a<i, b> implements j {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b L(c.b bVar) {
            C();
            ((i) this.g).Y(bVar.b());
            return this;
        }

        public b N(g gVar) {
            C();
            ((i) this.g).Z(gVar);
            return this;
        }

        public b O(h hVar) {
            C();
            ((i) this.g).a0(hVar);
            return this;
        }

        public b P(m mVar) {
            C();
            ((i) this.g).b0(mVar);
            return this;
        }

        @Override // com.google.firebase.perf.i.j
        public boolean c() {
            return ((i) this.g).c();
        }

        @Override // com.google.firebase.perf.i.j
        public g h() {
            return ((i) this.g).h();
        }

        @Override // com.google.firebase.perf.i.j
        public boolean k() {
            return ((i) this.g).k();
        }

        @Override // com.google.firebase.perf.i.j
        public m m() {
            return ((i) this.g).m();
        }

        @Override // com.google.firebase.perf.i.j
        public boolean r() {
            return ((i) this.g).r();
        }

        @Override // com.google.firebase.perf.i.j
        public h s() {
            return ((i) this.g).s();
        }

        private b() {
            super(i.DEFAULT_INSTANCE);
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        x.N(i.class, iVar);
    }

    private i() {
    }

    public static b X() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(c cVar) {
        cVar.getClass();
        this.applicationInfo_ = cVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(g gVar) {
        gVar.getClass();
        this.gaugeMetric_ = gVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(h hVar) {
        hVar.getClass();
        this.networkRequestMetric_ = hVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(m mVar) {
        mVar.getClass();
        this.traceMetric_ = mVar;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9434a[fVar.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<i> bVar = PARSER;
                if (bVar == null) {
                    synchronized (i.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new x.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public c V() {
        c cVar = this.applicationInfo_;
        return cVar == null ? c.X() : cVar;
    }

    public boolean W() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.firebase.perf.i.j
    public boolean c() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.firebase.perf.i.j
    public g h() {
        g gVar = this.gaugeMetric_;
        return gVar == null ? g.b0() : gVar;
    }

    @Override // com.google.firebase.perf.i.j
    public boolean k() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.i.j
    public m m() {
        m mVar = this.traceMetric_;
        return mVar == null ? m.j0() : mVar;
    }

    @Override // com.google.firebase.perf.i.j
    public boolean r() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.i.j
    public h s() {
        h hVar = this.networkRequestMetric_;
        return hVar == null ? h.i0() : hVar;
    }
}
