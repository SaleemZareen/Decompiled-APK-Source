package com.google.android.datatransport.cct.f;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f4534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f4535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<l> f4537f;
    private final p g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f4540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<l> f4543f;
        private p g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m a() {
            Long l = this.f4538a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " requestTimeMs";
            }
            if (this.f4539b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f4538a.longValue(), this.f4539b.longValue(), this.f4540c, this.f4541d, this.f4542e, this.f4543f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m.a b(k kVar) {
            this.f4540c = kVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m.a c(List<l> list) {
            this.f4543f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        m.a d(Integer num) {
            this.f4541d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        m.a e(String str) {
            this.f4542e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m.a f(p pVar) {
            this.g = pVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m.a g(long j) {
            this.f4538a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.m.a
        public m.a h(long j) {
            this.f4539b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.f.m
    public k b() {
        return this.f4534c;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public List<l> c() {
        return this.f4537f;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public Integer d() {
        return this.f4535d;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public String e() {
        return this.f4536e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f4532a == mVar.g() && this.f4533b == mVar.h() && ((kVar = this.f4534c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f4535d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f4536e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f4537f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
            p pVar = this.g;
            if (pVar == null) {
                if (mVar.f() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public p f() {
        return this.g;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public long g() {
        return this.f4532a;
    }

    @Override // com.google.android.datatransport.cct.f.m
    public long h() {
        return this.f4533b;
    }

    public int hashCode() {
        long j = this.f4532a;
        long j2 = this.f4533b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        k kVar = this.f4534c;
        int iHashCode = (i ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f4535d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f4536e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f4537f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f4532a + ", requestUptimeMs=" + this.f4533b + ", clientInfo=" + this.f4534c + ", logSource=" + this.f4535d + ", logSourceName=" + this.f4536e + ", logEvents=" + this.f4537f + ", qosTier=" + this.g + "}";
    }

    private g(long j, long j2, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.f4532a = j;
        this.f4533b = j2;
        this.f4534c = kVar;
        this.f4535d = num;
        this.f4536e = str;
        this.f4537f = list;
        this.g = pVar;
    }
}
