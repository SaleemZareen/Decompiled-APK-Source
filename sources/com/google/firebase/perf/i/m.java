package com.google.firebase.perf.i;

import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r1;
import com.google.protobuf.x;
import com.google.protobuf.y0;
import com.google.protobuf.z;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: TraceMetric.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x<m, b> implements Object {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final m DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0<m> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private k0<String, Long> counters_ = k0.e();
    private k0<String, String> customAttributes_ = k0.e();
    private String name_ = BuildConfig.FLAVOR;
    private z.i<m> subtraces_ = x.C();
    private z.i<k> perfSessions_ = x.C();

    /* JADX INFO: compiled from: TraceMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9438a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9438a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9438a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9438a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9438a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9438a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9438a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9438a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    public static final class b extends x.a<m, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b L(Iterable<? extends k> iterable) {
            C();
            ((m) this.g).a0(iterable);
            return this;
        }

        public b N(Iterable<? extends m> iterable) {
            C();
            ((m) this.g).b0(iterable);
            return this;
        }

        public b O(k kVar) {
            C();
            ((m) this.g).c0(kVar);
            return this;
        }

        public b P(m mVar) {
            C();
            ((m) this.g).d0(mVar);
            return this;
        }

        public b Q(Map<String, Long> map) {
            C();
            ((m) this.g).m0().putAll(map);
            return this;
        }

        public b S(Map<String, String> map) {
            C();
            ((m) this.g).n0().putAll(map);
            return this;
        }

        public b T(String str, long j) {
            str.getClass();
            C();
            ((m) this.g).m0().put(str, Long.valueOf(j));
            return this;
        }

        public b U(long j) {
            C();
            ((m) this.g).x0(j);
            return this;
        }

        public b V(long j) {
            C();
            ((m) this.g).y0(j);
            return this;
        }

        public b X(String str) {
            C();
            ((m) this.g).z0(str);
            return this;
        }

        private b() {
            super(m.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0<String, Long> f9439a = j0.d(r1.b.p, BuildConfig.FLAVOR, r1.b.j, 0L);
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0<String, String> f9440a;

        static {
            r1.b bVar = r1.b.p;
            f9440a = j0.d(bVar, BuildConfig.FLAVOR, bVar, BuildConfig.FLAVOR);
        }
    }

    static {
        m mVar = new m();
        DEFAULT_INSTANCE = mVar;
        x.N(m.class, mVar);
    }

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Iterable<? extends k> iterable) {
        e0();
        com.google.protobuf.a.f(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(Iterable<? extends m> iterable) {
        f0();
        com.google.protobuf.a.f(iterable, this.subtraces_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(k kVar) {
        kVar.getClass();
        e0();
        this.perfSessions_.add(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(m mVar) {
        mVar.getClass();
        f0();
        this.subtraces_.add(mVar);
    }

    private void e0() {
        z.i<k> iVar = this.perfSessions_;
        if (iVar.M1()) {
            return;
        }
        this.perfSessions_ = x.J(iVar);
    }

    private void f0() {
        z.i<m> iVar = this.subtraces_;
        if (iVar.M1()) {
            return;
        }
        this.subtraces_ = x.J(iVar);
    }

    public static m j0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> m0() {
        return u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> n0() {
        return v0();
    }

    private k0<String, Long> s0() {
        return this.counters_;
    }

    private k0<String, String> t0() {
        return this.customAttributes_;
    }

    private k0<String, Long> u0() {
        if (!this.counters_.k()) {
            this.counters_ = this.counters_.p();
        }
        return this.counters_;
    }

    private k0<String, String> v0() {
        if (!this.customAttributes_.k()) {
            this.customAttributes_ = this.customAttributes_.p();
        }
        return this.customAttributes_;
    }

    public static b w0() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9438a[fVar.ordinal()]) {
            case 1:
                return new m();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.f9439a, "subtraces_", m.class, "customAttributes_", d.f9440a, "perfSessions_", k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<m> bVar = PARSER;
                if (bVar == null) {
                    synchronized (m.class) {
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

    public int g0() {
        return s0().size();
    }

    public Map<String, Long> h0() {
        return Collections.unmodifiableMap(s0());
    }

    public Map<String, String> i0() {
        return Collections.unmodifiableMap(t0());
    }

    public long k0() {
        return this.durationUs_;
    }

    public String o0() {
        return this.name_;
    }

    public List<k> p0() {
        return this.perfSessions_;
    }

    public List<m> q0() {
        return this.subtraces_;
    }

    public boolean r0() {
        return (this.bitField0_ & 4) != 0;
    }
}
