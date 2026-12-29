package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Objects;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<g.c> f4587c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends g.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<g.c> f4590c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b a() {
            Long l = this.f4588a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " delta";
            }
            if (this.f4589b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f4590c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new d(this.f4588a.longValue(), this.f4589b.longValue(), this.f4590c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a b(long j) {
            this.f4588a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a c(Set<g.c> set) {
            Objects.requireNonNull(set, "Null flags");
            this.f4590c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a d(long j) {
            this.f4589b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long b() {
        return this.f4585a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    Set<g.c> c() {
        return this.f4587c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long d() {
        return this.f4586b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g.b)) {
            return false;
        }
        g.b bVar = (g.b) obj;
        return this.f4585a == bVar.b() && this.f4586b == bVar.d() && this.f4587c.equals(bVar.c());
    }

    public int hashCode() {
        long j = this.f4585a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f4586b;
        return this.f4587c.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f4585a + ", maxAllowedDelay=" + this.f4586b + ", flags=" + this.f4587c + "}";
    }

    private d(long j, long j2, Set<g.c> set) {
        this.f4585a = j;
        this.f4586b = j2;
        this.f4587c = set;
    }
}
