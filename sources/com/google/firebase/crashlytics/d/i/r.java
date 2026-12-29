package com.google.firebase.crashlytics.d.i;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* JADX INFO: loaded from: classes.dex */
final class r extends v.d.AbstractC0243d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f8461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f8465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f8466f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    static final class b extends v.d.AbstractC0243d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f8467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f8468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f8469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f8470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f8471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f8472f;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c a() {
            Integer num = this.f8468b;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " batteryVelocity";
            }
            if (this.f8469c == null) {
                str = str + " proximityOn";
            }
            if (this.f8470d == null) {
                str = str + " orientation";
            }
            if (this.f8471e == null) {
                str = str + " ramUsed";
            }
            if (this.f8472f == null) {
                str = str + " diskUsed";
            }
            if (str.isEmpty()) {
                return new r(this.f8467a, this.f8468b.intValue(), this.f8469c.booleanValue(), this.f8470d.intValue(), this.f8471e.longValue(), this.f8472f.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a b(Double d2) {
            this.f8467a = d2;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a c(int i) {
            this.f8468b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a d(long j) {
            this.f8472f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a e(int i) {
            this.f8470d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a f(boolean z) {
            this.f8469c = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a
        public v.d.AbstractC0243d.c.a g(long j) {
            this.f8471e = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public Double b() {
        return this.f8461a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public int c() {
        return this.f8462b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public long d() {
        return this.f8466f;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public int e() {
        return this.f8464d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.c)) {
            return false;
        }
        v.d.AbstractC0243d.c cVar = (v.d.AbstractC0243d.c) obj;
        Double d2 = this.f8461a;
        if (d2 != null ? d2.equals(cVar.b()) : cVar.b() == null) {
            if (this.f8462b == cVar.c() && this.f8463c == cVar.g() && this.f8464d == cVar.e() && this.f8465e == cVar.f() && this.f8466f == cVar.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public long f() {
        return this.f8465e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c
    public boolean g() {
        return this.f8463c;
    }

    public int hashCode() {
        Double d2 = this.f8461a;
        int iHashCode = ((((((((d2 == null ? 0 : d2.hashCode()) ^ 1000003) * 1000003) ^ this.f8462b) * 1000003) ^ (this.f8463c ? 1231 : 1237)) * 1000003) ^ this.f8464d) * 1000003;
        long j = this.f8465e;
        long j2 = this.f8466f;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f8461a + ", batteryVelocity=" + this.f8462b + ", proximityOn=" + this.f8463c + ", orientation=" + this.f8464d + ", ramUsed=" + this.f8465e + ", diskUsed=" + this.f8466f + "}";
    }

    private r(Double d2, int i, boolean z, int i2, long j, long j2) {
        this.f8461a = d2;
        this.f8462b = i;
        this.f8463c = z;
        this.f8464d = i2;
        this.f8465e = j;
        this.f8466f = j2;
    }
}
