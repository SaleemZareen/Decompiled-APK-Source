package b.d.a.a.i.x.j;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f2363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2364f;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f2365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f2366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f2367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f2368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f2369e;

        b() {
        }

        @Override // b.d.a.a.i.x.j.d.a
        d a() {
            Long l = this.f2365a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " maxStorageSizeInBytes";
            }
            if (this.f2366b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f2367c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f2368d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f2369e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f2365a.longValue(), this.f2366b.intValue(), this.f2367c.intValue(), this.f2368d.longValue(), this.f2369e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b.d.a.a.i.x.j.d.a
        d.a b(int i) {
            this.f2367c = Integer.valueOf(i);
            return this;
        }

        @Override // b.d.a.a.i.x.j.d.a
        d.a c(long j) {
            this.f2368d = Long.valueOf(j);
            return this;
        }

        @Override // b.d.a.a.i.x.j.d.a
        d.a d(int i) {
            this.f2366b = Integer.valueOf(i);
            return this;
        }

        @Override // b.d.a.a.i.x.j.d.a
        d.a e(int i) {
            this.f2369e = Integer.valueOf(i);
            return this;
        }

        @Override // b.d.a.a.i.x.j.d.a
        d.a f(long j) {
            this.f2365a = Long.valueOf(j);
            return this;
        }
    }

    @Override // b.d.a.a.i.x.j.d
    int b() {
        return this.f2362d;
    }

    @Override // b.d.a.a.i.x.j.d
    long c() {
        return this.f2363e;
    }

    @Override // b.d.a.a.i.x.j.d
    int d() {
        return this.f2361c;
    }

    @Override // b.d.a.a.i.x.j.d
    int e() {
        return this.f2364f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2360b == dVar.f() && this.f2361c == dVar.d() && this.f2362d == dVar.b() && this.f2363e == dVar.c() && this.f2364f == dVar.e();
    }

    @Override // b.d.a.a.i.x.j.d
    long f() {
        return this.f2360b;
    }

    public int hashCode() {
        long j = this.f2360b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f2361c) * 1000003) ^ this.f2362d) * 1000003;
        long j2 = this.f2363e;
        return this.f2364f ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f2360b + ", loadBatchSize=" + this.f2361c + ", criticalSectionEnterTimeoutMs=" + this.f2362d + ", eventCleanUpAge=" + this.f2363e + ", maxBlobByteSizePerRow=" + this.f2364f + "}";
    }

    private a(long j, int i, int i2, long j2, int i3) {
        this.f2360b = j;
        this.f2361c = i;
        this.f2362d = i2;
        this.f2363e = j2;
        this.f2364f = i3;
    }
}
