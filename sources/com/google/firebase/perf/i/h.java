package com.google.firebase.perf.i;

import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r1;
import com.google.protobuf.x;
import com.google.protobuf.y0;
import com.google.protobuf.z;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: NetworkRequestMetric.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends x<h, b> implements Object {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final h DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile y0<h> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private k0<String, String> customAttributes_ = k0.e();
    private String url_ = BuildConfig.FLAVOR;
    private String responseContentType_ = BuildConfig.FLAVOR;
    private z.i<k> perfSessions_ = x.C();

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9428a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9428a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9428a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9428a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9428a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9428a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9428a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9428a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public static final class b extends x.a<h, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b L(Iterable<? extends k> iterable) {
            C();
            ((h) this.g).e0(iterable);
            return this;
        }

        public b N() {
            C();
            ((h) this.g).f0();
            return this;
        }

        public long O() {
            return ((h) this.g).s0();
        }

        public boolean P() {
            return ((h) this.g).u0();
        }

        public boolean Q() {
            return ((h) this.g).w0();
        }

        public boolean S() {
            return ((h) this.g).A0();
        }

        public b T(long j) {
            C();
            ((h) this.g).D0(j);
            return this;
        }

        public b U(d dVar) {
            C();
            ((h) this.g).E0(dVar);
            return this;
        }

        public b V(int i) {
            C();
            ((h) this.g).F0(i);
            return this;
        }

        public b X(e eVar) {
            C();
            ((h) this.g).G0(eVar);
            return this;
        }

        public b Y(long j) {
            C();
            ((h) this.g).H0(j);
            return this;
        }

        public b Z(String str) {
            C();
            ((h) this.g).I0(str);
            return this;
        }

        public b a0(long j) {
            C();
            ((h) this.g).J0(j);
            return this;
        }

        public b b0(long j) {
            C();
            ((h) this.g).K0(j);
            return this;
        }

        public b d0(long j) {
            C();
            ((h) this.g).L0(j);
            return this;
        }

        public b e0(long j) {
            C();
            ((h) this.g).M0(j);
            return this;
        }

        public b f0(String str) {
            C();
            ((h) this.g).N0(str);
            return this;
        }

        private b() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0<String, String> f9429a;

        static {
            r1.b bVar = r1.b.p;
            f9429a = j0.d(bVar, BuildConfig.FLAVOR, bVar, BuildConfig.FLAVOR);
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public enum d implements z.c {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f9430f;

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        private static final class a implements z.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final z.e f9431a = new a();

            private a() {
            }

            @Override // com.google.protobuf.z.e
            public boolean a(int i) {
                return d.a(i) != null;
            }
        }

        d(int i) {
            this.f9430f = i;
        }

        public static d a(int i) {
            switch (i) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        public static z.e g() {
            return a.f9431a;
        }

        @Override // com.google.protobuf.z.c
        public final int c() {
            return this.f9430f;
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public enum e implements z.c {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f9432f;

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        private static final class a implements z.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final z.e f9433a = new a();

            private a() {
            }

            @Override // com.google.protobuf.z.e
            public boolean a(int i) {
                return e.a(i) != null;
            }
        }

        e(int i2) {
            this.f9432f = i2;
        }

        public static e a(int i2) {
            if (i2 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i2 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        public static z.e g() {
            return a.f9433a;
        }

        @Override // com.google.protobuf.z.c
        public final int c() {
            return this.f9432f;
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        x.N(h.class, hVar);
    }

    private h() {
    }

    public static b C0() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(long j) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(d dVar) {
        this.httpMethod_ = dVar.c();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0(int i) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(e eVar) {
        this.networkClientErrorReason_ = eVar.c();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(long j) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(long j) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(long j) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(long j) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(long j) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(Iterable<? extends k> iterable) {
        g0();
        com.google.protobuf.a.f(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        this.bitField0_ &= -65;
        this.responseContentType_ = i0().o0();
    }

    private void g0() {
        z.i<k> iVar = this.perfSessions_;
        if (iVar.M1()) {
            return;
        }
        this.perfSessions_ = x.J(iVar);
    }

    public static h i0() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9428a[fVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000bဌ\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", d.g(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", e.g(), "customAttributes_", c.f9429a, "perfSessions_", k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<h> bVar = PARSER;
                if (bVar == null) {
                    synchronized (h.class) {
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

    public boolean A0() {
        return (this.bitField0_ & 1024) != 0;
    }

    public boolean B0() {
        return (this.bitField0_ & 512) != 0;
    }

    public long h0() {
        return this.clientStartTimeUs_;
    }

    public d j0() {
        d dVarA = d.a(this.httpMethod_);
        return dVarA == null ? d.HTTP_METHOD_UNKNOWN : dVarA;
    }

    public int k0() {
        return this.httpResponseCode_;
    }

    public List<k> m0() {
        return this.perfSessions_;
    }

    public long n0() {
        return this.requestPayloadBytes_;
    }

    public String o0() {
        return this.responseContentType_;
    }

    public long p0() {
        return this.responsePayloadBytes_;
    }

    public long q0() {
        return this.timeToRequestCompletedUs_;
    }

    public long r0() {
        return this.timeToResponseCompletedUs_;
    }

    public long s0() {
        return this.timeToResponseInitiatedUs_;
    }

    public String t0() {
        return this.url_;
    }

    public boolean u0() {
        return (this.bitField0_ & 128) != 0;
    }

    public boolean v0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean w0() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean x0() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean y0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean z0() {
        return (this.bitField0_ & 256) != 0;
    }
}
