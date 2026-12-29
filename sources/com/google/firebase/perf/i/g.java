package com.google.firebase.perf.i;

import com.google.protobuf.x;
import com.google.protobuf.y0;
import com.google.protobuf.z;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: GaugeMetric.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends x<g, b> implements Object {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final g DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile y0<g> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private f gaugeMetadata_;
    private String sessionId_ = BuildConfig.FLAVOR;
    private z.i<e> cpuMetricReadings_ = x.C();
    private z.i<com.google.firebase.perf.i.b> androidMemoryReadings_ = x.C();

    /* JADX INFO: compiled from: GaugeMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9427a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9427a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9427a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9427a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9427a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9427a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9427a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9427a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: GaugeMetric.java */
    public static final class b extends x.a<g, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b L(com.google.firebase.perf.i.b bVar) {
            C();
            ((g) this.g).V(bVar);
            return this;
        }

        public b N(e eVar) {
            C();
            ((g) this.g).W(eVar);
            return this;
        }

        public b O(f fVar) {
            C();
            ((g) this.g).g0(fVar);
            return this;
        }

        public b P(String str) {
            C();
            ((g) this.g).h0(str);
            return this;
        }

        private b() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        x.N(g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(com.google.firebase.perf.i.b bVar) {
        bVar.getClass();
        X();
        this.androidMemoryReadings_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(e eVar) {
        eVar.getClass();
        Y();
        this.cpuMetricReadings_.add(eVar);
    }

    private void X() {
        z.i<com.google.firebase.perf.i.b> iVar = this.androidMemoryReadings_;
        if (iVar.M1()) {
            return;
        }
        this.androidMemoryReadings_ = x.J(iVar);
    }

    private void Y() {
        z.i<e> iVar = this.cpuMetricReadings_;
        if (iVar.M1()) {
            return;
        }
        this.cpuMetricReadings_ = x.J(iVar);
    }

    public static g b0() {
        return DEFAULT_INSTANCE;
    }

    public static b f0() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(f fVar) {
        fVar.getClass();
        this.gaugeMetadata_ = fVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9427a[fVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", e.class, "gaugeMetadata_", "androidMemoryReadings_", com.google.firebase.perf.i.b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<g> bVar = PARSER;
                if (bVar == null) {
                    synchronized (g.class) {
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

    public int Z() {
        return this.androidMemoryReadings_.size();
    }

    public int a0() {
        return this.cpuMetricReadings_.size();
    }

    public f c0() {
        f fVar = this.gaugeMetadata_;
        return fVar == null ? f.V() : fVar;
    }

    public boolean d0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean e0() {
        return (this.bitField0_ & 1) != 0;
    }
}
