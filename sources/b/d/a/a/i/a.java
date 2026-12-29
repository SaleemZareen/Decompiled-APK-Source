package b.d.a.a.i;

import java.util.Map;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f2283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f2284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f2286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f2287f;

    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class b extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f2289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g f2290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f2291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f2292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, String> f2293f;

        b() {
        }

        @Override // b.d.a.a.i.h.a
        public h d() {
            String str = this.f2288a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " transportName";
            }
            if (this.f2290c == null) {
                str2 = str2 + " encodedPayload";
            }
            if (this.f2291d == null) {
                str2 = str2 + " eventMillis";
            }
            if (this.f2292e == null) {
                str2 = str2 + " uptimeMillis";
            }
            if (this.f2293f == null) {
                str2 = str2 + " autoMetadata";
            }
            if (str2.isEmpty()) {
                return new a(this.f2288a, this.f2289b, this.f2290c, this.f2291d.longValue(), this.f2292e.longValue(), this.f2293f);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // b.d.a.a.i.h.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f2293f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // b.d.a.a.i.h.a
        protected h.a f(Map<String, String> map) {
            Objects.requireNonNull(map, "Null autoMetadata");
            this.f2293f = map;
            return this;
        }

        @Override // b.d.a.a.i.h.a
        public h.a g(Integer num) {
            this.f2289b = num;
            return this;
        }

        @Override // b.d.a.a.i.h.a
        public h.a h(g gVar) {
            Objects.requireNonNull(gVar, "Null encodedPayload");
            this.f2290c = gVar;
            return this;
        }

        @Override // b.d.a.a.i.h.a
        public h.a i(long j) {
            this.f2291d = Long.valueOf(j);
            return this;
        }

        @Override // b.d.a.a.i.h.a
        public h.a j(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.f2288a = str;
            return this;
        }

        @Override // b.d.a.a.i.h.a
        public h.a k(long j) {
            this.f2292e = Long.valueOf(j);
            return this;
        }
    }

    @Override // b.d.a.a.i.h
    protected Map<String, String> c() {
        return this.f2287f;
    }

    @Override // b.d.a.a.i.h
    public Integer d() {
        return this.f2283b;
    }

    @Override // b.d.a.a.i.h
    public g e() {
        return this.f2284c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f2282a.equals(hVar.j()) && ((num = this.f2283b) != null ? num.equals(hVar.d()) : hVar.d() == null) && this.f2284c.equals(hVar.e()) && this.f2285d == hVar.f() && this.f2286e == hVar.k() && this.f2287f.equals(hVar.c());
    }

    @Override // b.d.a.a.i.h
    public long f() {
        return this.f2285d;
    }

    public int hashCode() {
        int iHashCode = (this.f2282a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f2283b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f2284c.hashCode()) * 1000003;
        long j = this.f2285d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f2286e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f2287f.hashCode();
    }

    @Override // b.d.a.a.i.h
    public String j() {
        return this.f2282a;
    }

    @Override // b.d.a.a.i.h
    public long k() {
        return this.f2286e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f2282a + ", code=" + this.f2283b + ", encodedPayload=" + this.f2284c + ", eventMillis=" + this.f2285d + ", uptimeMillis=" + this.f2286e + ", autoMetadata=" + this.f2287f + "}";
    }

    private a(String str, Integer num, g gVar, long j, long j2, Map<String, String> map) {
        this.f2282a = str;
        this.f2283b = num;
        this.f2284c = gVar;
        this.f2285d = j;
        this.f2286e = j2;
        this.f2287f = map;
    }
}
